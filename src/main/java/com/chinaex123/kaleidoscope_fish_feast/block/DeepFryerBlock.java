package com.chinaex123.kaleidoscope_fish_feast.block;

import com.chinaex123.kaleidoscope_fish_feast.blockentity.DeepFryerBlockEntity;
import com.chinaex123.kaleidoscope_fish_feast.crafting.recipe.KSFFFryingRecipe;
import com.chinaex123.kaleidoscope_fish_feast.init.KSFFBlockEntityTypes;
import com.chinaex123.kaleidoscope_fish_feast.init.KSFFItems;
import com.chinaex123.kaleidoscope_fish_feast.init.KSFFRecipes;
import com.github.ysbbbbbb.kaleidoscopecookery.block.kitchen.StockpotBlock;
import com.github.ysbbbbbb.kaleidoscopecookery.init.ModBlocks;
import com.github.ysbbbbbb.kaleidoscopecookery.init.ModItems;
import com.mojang.serialization.MapCodec;
import net.minecraft.ChatFormatting;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.ItemInteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.crafting.RecipeHolder;
import net.minecraft.world.item.crafting.SingleRecipeInput;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.HorizontalDirectionalBlock;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityTicker;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.storage.loot.LootParams;
import net.minecraft.world.level.storage.loot.parameters.LootContextParams;
import net.minecraft.world.phys.BlockHitResult;
import org.jetbrains.annotations.Nullable;

import java.util.ArrayList;
import java.util.List;

public class DeepFryerBlock extends StockpotBlock {

    @Override
    protected MapCodec<? extends HorizontalDirectionalBlock> codec() {
        return simpleCodec(properties -> new DeepFryerBlock());
    }

    @Override
    public @Nullable BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
        return new DeepFryerBlockEntity(pos, state);
    }

    @Override
    public <T extends BlockEntity> @Nullable BlockEntityTicker<T> getTicker(Level level, BlockState state,
                                                                            BlockEntityType<T> blockEntityType) {
        if (level.isClientSide) {
            return createTickerHelper(blockEntityType, KSFFBlockEntityTypes.DEEP_FRYER.get(),
                    DeepFryerBlockEntity::clientTick);
        }
        return createTickerHelper(blockEntityType, KSFFBlockEntityTypes.DEEP_FRYER.get(),
                DeepFryerBlockEntity::tick);
    }

    @Override
    public ItemInteractionResult useItemOn(ItemStack stack, BlockState state, Level level, BlockPos pos,
                                           Player player, InteractionHand hand, BlockHitResult hitResult) {
        if (!(level.getBlockEntity(pos) instanceof DeepFryerBlockEntity be)) {
            return ItemInteractionResult.PASS_TO_DEFAULT_BLOCK_INTERACTION;
        }
        if (level.isClientSide) {
            return ItemInteractionResult.SUCCESS;
        }
        if (be.hasResult()) {
            if (be.takeResult(player, hand)) {
                return ItemInteractionResult.SUCCESS;
            }
            player.displayClientMessage(Component.translatable(
                    "message.kaleidoscope_fish_feast.deep_fryer.need_container"), true);
            return ItemInteractionResult.SUCCESS;
        }
        if (hand == InteractionHand.MAIN_HAND && stack.is(ModItems.OIL.get())
                && be.getOil() < DeepFryerBlockEntity.MAX_OIL) {
            be.addOil(DeepFryerBlockEntity.OIL_PER_SERVING);
            stack.shrink(1);
            player.displayClientMessage(Component.translatable(
                    "message.kaleidoscope_fish_feast.deep_fryer.oil", be.getOil(), DeepFryerBlockEntity.MAX_OIL), true);
            return ItemInteractionResult.SUCCESS;
        }
        if (hand == InteractionHand.MAIN_HAND && !stack.isEmpty() && be.getInput().isEmpty()) {
            SingleRecipeInput input = new SingleRecipeInput(stack);
            for (RecipeHolder<KSFFFryingRecipe> holder : level.getRecipeManager().getAllRecipesFor(KSFFRecipes.FRYING_TYPE)) {
                KSFFFryingRecipe recipe = holder.value();
                    if (be.getOil() < recipe.oilCost()) {
                        player.displayClientMessage(Component.translatable(
                                "message.kaleidoscope_fish_feast.deep_fryer.no_oil", recipe.oilCost()), true);
                    } else {
                        // 最多放入 6 个
                        be.setItem(0, stack.split(6));
                    }
                    return ItemInteractionResult.SUCCESS;
            }
        }
        player.displayClientMessage(Component.translatable(
                "message.kaleidoscope_fish_feast.deep_fryer.oil", be.getOil(), DeepFryerBlockEntity.MAX_OIL), true);
        return ItemInteractionResult.SUCCESS;
    }

    @Override
    public void appendHoverText(ItemStack stack, Item.TooltipContext context,
                                List<Component> tooltip, TooltipFlag flag) {
        tooltip.add(Component.translatable("tooltip.kaleidoscope_fish_feast.deep_fryer")
                .withStyle(ChatFormatting.GRAY));
    }

    @Override
    public List<ItemStack> getDrops(BlockState state, LootParams.Builder lootParamsBuilder) {
        List<ItemStack> drops = new ArrayList<>();

        // 油炸锅本身不再掉落，改为归还厨锅 + 漏勺
        drops.add(new ItemStack(ModBlocks.STOCKPOT.get().asItem()));
        drops.add(new ItemStack(KSFFItems.FRYING_SKIMMER.get()));

        BlockEntity be = lootParamsBuilder.getOptionalParameter(LootContextParams.BLOCK_ENTITY);
        if (be instanceof DeepFryerBlockEntity fryer) {
            // 容器内的物品
            for (int i = 0; i < fryer.getContainerSize(); i++) {
                ItemStack stack = fryer.getItem(i);
                if (!stack.isEmpty()) {
                    drops.add(stack.copy());
                }
            }
            // 待掉落物（成品/残留）
            drops.addAll(fryer.getPendingDrops());
            // 剩余油量换算成油桶
            int servings = (fryer.getOil() + DeepFryerBlockEntity.OIL_PER_SERVING - 1)
                    / DeepFryerBlockEntity.OIL_PER_SERVING;
            if (servings > 0) {
                drops.add(new ItemStack(ModItems.OIL.get(), servings));
            }
        }
        return drops;
    }
}