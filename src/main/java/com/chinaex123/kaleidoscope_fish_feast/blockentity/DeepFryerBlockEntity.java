package com.chinaex123.kaleidoscope_fish_feast.blockentity;

import com.chinaex123.kaleidoscope_fish_feast.crafting.recipe.KSFFFryingRecipe;
import com.chinaex123.kaleidoscope_fish_feast.init.KSFFBlockEntityTypes;
import com.chinaex123.kaleidoscope_fish_feast.init.KSFFRecipes;
import net.minecraft.core.BlockPos;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.NonNullList;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.nbt.NbtOps;
import net.minecraft.nbt.Tag;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientGamePacketListener;
import net.minecraft.network.protocol.game.ClientboundBlockEntityDataPacket;
import net.minecraft.world.Container;
import net.minecraft.world.ContainerHelper;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.RecipeHolder;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;

import java.util.ArrayList;
import java.util.List;

public class DeepFryerBlockEntity extends BlockEntity implements Container {

    public static final int MAX_OIL = 1000;
    public static final int OIL_PER_SERVING = 125;
    private static final int RESULT_SLOT = KSFFFryingRecipe.MAX_INGREDIENTS;

    // 0 至 8 各放一件原料，9 只存放成品。
    private final NonNullList<ItemStack> items = NonNullList.withSize(RESULT_SLOT + 1, ItemStack.EMPTY);
    private final List<ItemStack> inputs = this.items.subList(0, RESULT_SLOT);
    private final List<ItemStack> pendingDrops = new ArrayList<>();
    private int oil;
    private int progress;
    private int duration;
    private int requiredOil;
    private boolean resultRequiresContainer;
    private Ingredient resultContainer = Ingredient.EMPTY;

    public DeepFryerBlockEntity(BlockPos pos, BlockState state) {
        super(KSFFBlockEntityTypes.DEEP_FRYER.get(), pos, state);
    }

    @Override
    public void setChanged() {
        super.setChanged();
        if (this.level != null && !this.level.isClientSide) {
            BlockState state = this.getBlockState();
            this.level.sendBlockUpdated(this.worldPosition, state, state, Block.UPDATE_CLIENTS);
        }
    }

    public int getOil() {
        return this.oil;
    }

    public int getRequiredOil() {
        return this.requiredOil;
    }

    public void setOil(int amount) {
        int next = Math.clamp(amount, 0, MAX_OIL);
        if (this.oil != next) {
            this.oil = next;
            this.setChanged();
        }
    }

    public int addOil(int amount) {
        int before = this.oil;
        this.setOil(this.oil + amount);
        return this.oil - before;
    }

    public int getIngredientCount() {
        return (int) this.inputs.stream().filter(stack -> !stack.isEmpty()).count();
    }

    /** 只复制一件，调用方在成功后再扣除手持物。 */
    public boolean addIngredient(ItemStack stack) {
        for (int i = 0; i < RESULT_SLOT; i++) {
            if (this.canPlaceItem(i, stack)) {
                this.setItem(i, stack);
                return true;
            }
        }
        return false;
    }

    public ItemStack getResult() {
        return this.items.get(RESULT_SLOT);
    }

    public int getProgress() {
        return this.progress;
    }

    public int getDuration() {
        return this.duration;
    }

    public boolean hasResult() {
        return !this.getResult().isEmpty();
    }

    private void resetTimer() {
        this.progress = 0;
        this.requiredOil = 0;
        this.duration = this.hasResult() || this.isEmpty() ? 0 : KSFFFryingRecipe.CHECK_DELAY_TICKS;
    }

    public static void tick(Level level, BlockPos pos, BlockState state, DeepFryerBlockEntity be) {
        // 无油时不进行任何加工或失败结算，避免原料在空锅中被烧成骨粉。
        if (level.isClientSide || be.duration == 0 || be.hasResult() || be.oil <= 0 || be.oil < be.requiredOil) {
            return;
        }
        // 仅在原料变化时重新计时。补油、空手查看和满锅时的点击不影响倒计时。
        if (be.progress < be.duration) {
            be.progress++;
            if (be.progress < be.duration) {
                level.blockEntityChanged(pos);
                return;
            }
        }
        be.checkRecipe(level);
    }

    private void checkRecipe(Level level) {
        KSFFFryingRecipe.Input input = new KSFFFryingRecipe.Input(
                this.inputs.stream().filter(stack -> !stack.isEmpty()).toList());
        if (input.isEmpty()) {
            this.resetTimer();
            return;
        }
        KSFFFryingRecipe recipe = level.getRecipeManager().getRecipeFor(KSFFRecipes.FRYING_TYPE.get(), input, level)
                .map(RecipeHolder::value).orElse(null);
        if (recipe != null) {
            this.requiredOil = recipe.oilCost();
            this.duration = recipe.totalTicks();
            // 匹配成功但缺油时保留整锅原料，补足油后再结算。
            if (this.oil < this.requiredOil || this.progress < this.duration) {
                this.setChanged();
                return;
            }
        }

        this.clearResultData();
        if (recipe == null) {
            this.items.set(RESULT_SLOT, new ItemStack(Items.BONE_MEAL));
        } else {
            this.items.set(RESULT_SLOT, recipe.assemble(input, level.registryAccess()));
            this.oil -= this.requiredOil;
            this.resultRequiresContainer = recipe.requiresContainer();
            this.resultContainer = recipe.container();
            this.pendingDrops.addAll(recipe.rollExtraOutputs(level.random));
        }
        this.inputs.replaceAll(stack -> ItemStack.EMPTY);
        this.resetTimer();
        this.setChanged();
    }

    public List<ItemStack> getPendingDrops() {
        return this.pendingDrops;
    }

    public boolean takeResult(Player player, InteractionHand hand) {
        if (!this.hasResult()) {
            return false;
        }
        if (this.resultRequiresContainer) {
            ItemStack held = player.getItemInHand(hand);
            if (!this.resultContainer.test(held)) {
                return false;
            }
            held.consume(1, player);
        }
        giveToPlayer(player, this.getResult().copy());
        for (ItemStack drop : this.pendingDrops) {
            giveToPlayer(player, drop.copy());
        }
        this.items.set(RESULT_SLOT, ItemStack.EMPTY);
        this.clearResultData();
        this.resetTimer();
        this.setChanged();
        return true;
    }

    private void clearResultData() {
        this.pendingDrops.clear();
        this.resultRequiresContainer = false;
        this.resultContainer = Ingredient.EMPTY;
    }

    private static void giveToPlayer(Player player, ItemStack stack) {
        if (!player.addItem(stack) && !stack.isEmpty()) {
            player.drop(stack, false);
        }
    }

    @Override
    public int getContainerSize() {
        return this.items.size();
    }

    @Override
    public int getMaxStackSize() {
        return 1;
    }

    @Override
    public boolean canPlaceItem(int index, ItemStack stack) {
        return index >= 0 && index < RESULT_SLOT && !this.hasResult()
                && this.items.get(index).isEmpty() && KSFFFryingRecipe.isValidIngredient(stack);
    }

    @Override
    public boolean canTakeItem(Container target, int index, ItemStack stack) {
        // 需要容器或附带副产物时，由玩家一次性取走。
        return index == RESULT_SLOT && !this.resultRequiresContainer && this.pendingDrops.isEmpty();
    }

    @Override
    public boolean isEmpty() {
        return this.items.stream().allMatch(ItemStack::isEmpty);
    }

    @Override
    public ItemStack getItem(int index) {
        return this.items.get(index);
    }

    @Override
    public ItemStack removeItem(int index, int amount) {
        ItemStack stack = ContainerHelper.removeItem(this.items, index, amount);
        if (!stack.isEmpty()) {
            this.onItemRemoved(index);
            this.setChanged();
        }
        return stack;
    }

    @Override
    public ItemStack removeItemNoUpdate(int index) {
        ItemStack stack = ContainerHelper.takeItem(this.items, index);
        if (!stack.isEmpty()) {
            this.onItemRemoved(index);
        }
        return stack;
    }

    private void onItemRemoved(int index) {
        if (index == RESULT_SLOT && !this.hasResult()) {
            this.clearResultData();
        }
        this.resetTimer();
    }

    @Override
    public void setItem(int index, ItemStack stack) {
        if (stack.isEmpty()) {
            if (!this.removeItemNoUpdate(index).isEmpty()) {
                this.setChanged();
            }
        } else if (this.canPlaceItem(index, stack)) {
            this.items.set(index, stack.copyWithCount(1));
            this.resetTimer();
            this.setChanged();
        }
    }

    @Override
    public void clearContent() {
        this.items.clear();
        this.clearResultData();
        this.resetTimer();
        this.setChanged();
    }

    @Override
    public boolean stillValid(Player player) {
        return Container.stillValidBlockEntity(this, player);
    }

    @Override
    protected void saveAdditional(CompoundTag tag, HolderLookup.Provider registries) {
        super.saveAdditional(tag, registries);
        tag.putInt("InputSlots", RESULT_SLOT);
        tag.putInt("Oil", this.oil);
        tag.putInt("Progress", this.progress);
        tag.putInt("Duration", this.duration);
        tag.putInt("RequiredOil", this.requiredOil);
        tag.putBoolean("ResultRequiresContainer", this.resultRequiresContainer);
        if (this.resultRequiresContainer) {
            Ingredient.CODEC.encodeStart(registries.createSerializationContext(NbtOps.INSTANCE), this.resultContainer)
                    .result().ifPresent(encoded -> tag.put("ResultContainer", encoded));
        }
        ContainerHelper.saveAllItems(tag, this.items, registries);
        ListTag drops = new ListTag();
        for (ItemStack stack : this.pendingDrops) {
            drops.add(stack.saveOptional(registries));
        }
        tag.put("PendingDrops", drops);
    }

    @Override
    protected void loadAdditional(CompoundTag tag, HolderLookup.Provider registries) {
        super.loadAdditional(tag, registries);
        this.oil = Math.clamp(tag.getInt("Oil"), 0, MAX_OIL);
        this.items.clear();
        this.clearResultData();
        ContainerHelper.loadAllItems(tag, this.items, registries);
        this.resultRequiresContainer = tag.getBoolean("ResultRequiresContainer");
        if (this.resultRequiresContainer && tag.contains("ResultContainer")) {
            this.resultContainer = Ingredient.CODEC.parse(registries.createSerializationContext(NbtOps.INSTANCE),
                    tag.get("ResultContainer")).result().orElse(Ingredient.EMPTY);
        }
        ListTag drops = tag.getList("PendingDrops", Tag.TAG_COMPOUND);
        for (int i = 0; i < drops.size(); i++) {
            this.pendingDrops.add(ItemStack.parseOptional(registries, drops.getCompound(i)));
        }

        if (!tag.contains("InputSlots")) {
            this.items.set(RESULT_SLOT, ContainerHelper.takeItem(this.items, 1));
            ItemStack old = this.items.get(0);
            if (!old.isEmpty() && (old.getCount() > 1 || !KSFFFryingRecipe.isValidIngredient(old))) {
                this.items.set(0, ItemStack.EMPTY);
                if (this.hasResult()) {
                    this.pendingDrops.add(old);
                } else {
                    this.items.set(RESULT_SLOT, old);
                }
            }
            this.resetTimer();
        } else if (this.hasResult() || this.isEmpty()) {
            this.resetTimer();
        } else {
            this.duration = Math.max(KSFFFryingRecipe.CHECK_DELAY_TICKS, tag.getInt("Duration"));
            this.progress = Math.clamp(tag.getInt("Progress"), 0, this.duration);
            this.requiredOil = Math.clamp(tag.getInt("RequiredOil"), 0, MAX_OIL);
        }
    }

    @Override
    public CompoundTag getUpdateTag(HolderLookup.Provider registries) {
        return this.saveWithoutMetadata(registries);
    }

    @Override
    public Packet<ClientGamePacketListener> getUpdatePacket() {
        return ClientboundBlockEntityDataPacket.create(this);
    }
}
