package com.chinaex123.kaleidoscope_fish_feast.blockentity;

import com.chinaex123.kaleidoscope_fish_feast.crafting.recipe.KSFFFryingRecipe;
import com.chinaex123.kaleidoscope_fish_feast.crafting.serializer.KSFFFryingRecipeSerializer;
import com.chinaex123.kaleidoscope_fish_feast.init.KSFFBlockEntityTypes;
import com.chinaex123.kaleidoscope_fish_feast.init.KSFFRecipes;
import net.minecraft.core.BlockPos;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.NonNullList;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.nbt.Tag;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientGamePacketListener;
import net.minecraft.network.protocol.game.ClientboundBlockEntityDataPacket;
import net.minecraft.world.Container;
import net.minecraft.world.ContainerHelper;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.RecipeHolder;
import net.minecraft.world.item.crafting.SingleRecipeInput;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class DeepFryerBlockEntity extends BlockEntity implements Container {

    public static final int MAX_OIL = 1000;
    public static final int OIL_PER_SERVING = 125;
    private static final int INPUT_SLOT = 0;
    private static final int RESULT_SLOT = 1;

    private final NonNullList<ItemStack> items = NonNullList.withSize(2, ItemStack.EMPTY);
    private int oil;
    private int progress;
    private int duration;
    private final List<ItemStack> pendingDrops = new ArrayList<>();
    private boolean resultRequiresContainer;
    private Ingredient resultContainer = Ingredient.EMPTY;

    public DeepFryerBlockEntity(BlockPos pos, BlockState state) {
        super((BlockEntityType<?>) KSFFBlockEntityTypes.DEEP_FRYER.get(), pos, state);
    }

    @Override
    public void setChanged() {
        super.setChanged();
        if (this.level != null && !this.level.isClientSide) {
            BlockState state = this.getBlockState();
            this.level.sendBlockUpdated(this.worldPosition, state, state, net.minecraft.world.level.block.Block.UPDATE_CLIENTS);
        }
    }

    public int getOil() {
        return this.oil;
    }

    public void setOil(int amount) {
        this.oil = Math.clamp(amount, 0, MAX_OIL);
        this.setChanged();
    }

    public int addOil(int amount) {
        int before = this.oil;
        this.setOil(this.oil + amount);
        return this.oil - before;
    }

    public ItemStack getInput() {
        return this.items.get(INPUT_SLOT);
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
        return !this.items.get(RESULT_SLOT).isEmpty();
    }

    public static void tick(Level level, BlockPos pos, BlockState state, DeepFryerBlockEntity be) {
        if (level.isClientSide) {
            return;
        }
        if (be.getInput().isEmpty()) {
            be.progress = 0;
            be.duration = 0;
            return;
        }
        if (be.hasResult()) {
            return;
        }
        KSFFFryingRecipe recipe = be.findRecipe(level);
        if (recipe == null || be.oil < recipe.oilCost()) {
            be.progress = 0;
            be.duration = 0;
            return;
        }
        be.duration = recipe.duration();
        be.progress++;
        if (be.progress >= Math.max(1, recipe.duration())) {
            be.progress = 0;
            be.duration = 0;
            be.oil -= recipe.oilCost();
            be.items.get(INPUT_SLOT).shrink(1);
            be.items.set(RESULT_SLOT, recipe.result().copy());
            be.resultRequiresContainer = recipe.requiresContainer();
            be.resultContainer = recipe.container();
            be.pendingDrops.clear();
            be.pendingDrops.addAll(recipe.rollExtraOutputs(level.random));
            be.setChanged();
        }
    }

    public static void clientTick(Level level, BlockPos pos, BlockState state, DeepFryerBlockEntity be) {
        if (!be.hasResult() && !be.getInput().isEmpty() && be.duration <= 0) {
            be.duration = KSFFFryingRecipeSerializer.DEFAULT_DURATION;
        }
    }

    public KSFFFryingRecipe findRecipe(Level level) {
        ItemStack input = this.getInput();
        if (input.isEmpty()) {
            return null;
        }
        SingleRecipeInput recipeInput = new SingleRecipeInput(input);
        for (RecipeHolder<KSFFFryingRecipe> holder : level.getRecipeManager().getAllRecipesFor(KSFFRecipes.FRYING_TYPE)) {
            if (holder.value().matches(recipeInput, level)) {
                return holder.value();
            }
        }
        return null;
    }

    public List<ItemStack> getPendingDrops() {
        return this.pendingDrops;
    }

    public boolean takeResult(Player player, InteractionHand hand) {
        if (!this.hasResult()) {
            return false;
        }
        if (this.resultRequiresContainer) {
            ItemStack held = player.getItemBySlot(hand == InteractionHand.OFF_HAND
                    ? EquipmentSlot.OFFHAND : EquipmentSlot.MAINHAND);
            if (!this.resultContainer.test(held)) {
                return false;
            }
            held.shrink(1);
        }
        giveToPlayer(player, this.getResult().copy());
        for (ItemStack drop : this.pendingDrops) {
            giveToPlayer(player, drop.copy());
        }
        this.pendingDrops.clear();
        this.resultRequiresContainer = false;
        this.resultContainer = Ingredient.EMPTY;
        this.items.set(RESULT_SLOT, ItemStack.EMPTY);
        this.setChanged();
        return true;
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
        return 64;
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
            this.setChanged();
        }
        return stack;
    }

    @Override
    public ItemStack removeItemNoUpdate(int index) {
        return ContainerHelper.takeItem(this.items, index);
    }

    @Override
    public void setItem(int index, ItemStack stack) {
        if (index < 0 || index >= this.items.size()) {
            return;
        }
        this.items.set(index, stack);
        this.setChanged();
    }

    @Override
    public void clearContent() {
        Collections.fill(this.items, ItemStack.EMPTY);
        this.setChanged();
    }

    @Override
    public boolean stillValid(Player player) {
        return this.level != null && this.level.getBlockEntity(this.worldPosition) == this
                && player.canInteractWithBlock(this.worldPosition, 4.0);
    }

    @Override
    protected void saveAdditional(CompoundTag tag, HolderLookup.Provider registries) {
        super.saveAdditional(tag, registries);
        tag.putInt("Oil", this.oil);
        tag.putInt("Progress", this.progress);
        tag.putInt("Duration", this.duration);
        tag.putBoolean("ResultRequiresContainer", this.resultRequiresContainer);
        Ingredient.CODEC.encodeStart(net.minecraft.nbt.NbtOps.INSTANCE, this.resultContainer)
                .result().ifPresent(encoded -> tag.put("ResultContainer", encoded));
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
        this.progress = tag.getInt("Progress");
        this.duration = tag.getInt("Duration");
        this.resultRequiresContainer = tag.getBoolean("ResultRequiresContainer");
        this.resultContainer = tag.contains("ResultContainer")
                ? Ingredient.CODEC.parse(net.minecraft.nbt.NbtOps.INSTANCE, tag.get("ResultContainer"))
                        .result().orElse(Ingredient.EMPTY)
                : Ingredient.EMPTY;
        ContainerHelper.loadAllItems(tag, this.items, registries);
        this.pendingDrops.clear();
        ListTag drops = tag.getList("PendingDrops", Tag.TAG_COMPOUND);
        for (int i = 0; i < drops.size(); i++) {
            this.pendingDrops.add(ItemStack.parseOptional(registries, drops.getCompound(i)));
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
