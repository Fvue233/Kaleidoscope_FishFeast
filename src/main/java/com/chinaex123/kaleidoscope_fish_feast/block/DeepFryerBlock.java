package com.chinaex123.kaleidoscope_fish_feast.block;

import com.chinaex123.kaleidoscope_fish_feast.blockentity.DeepFryerBlockEntity;
import com.chinaex123.kaleidoscope_fish_feast.crafting.recipe.KSFFFryingRecipe;
import com.chinaex123.kaleidoscope_fish_feast.init.KSFFBlockEntityTypes;
import com.chinaex123.kaleidoscope_fish_feast.init.KSFFItems;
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
            return null;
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
        if (hand == InteractionHand.MAIN_HAND && stack.isEmpty() && player.getOffhandItem().is(ModItems.OIL.get())) {
            return ItemInteractionResult.SKIP_DEFAULT_BLOCK_INTERACTION;
        }
        if (level.isClientSide) {
            return ItemInteractionResult.SUCCESS;
        }
        if (stack.is(ModItems.OIL.get())) {
            if (be.addOil(DeepFryerBlockEntity.OIL_PER_SERVING) > 0) {
                stack.consume(1, player);
            }
        } else if (be.hasResult()) {
            InteractionHand containerHand = hand;
            if (!be.matchesResultContainer(player.getItemInHand(containerHand))
                    && be.matchesResultContainer(player.getOffhandItem())) {
                containerHand = InteractionHand.OFF_HAND;
            }
            if (!be.takeResult(player, containerHand)) {
                player.displayClientMessage(Component.translatableWithFallback(
                        "message.kaleidoscope_fish_feast.deep_fryer.need_container", "请手持配方所需的容器取餐"), true);
            }
            return ItemInteractionResult.SUCCESS;
        } else if (hand == InteractionHand.MAIN_HAND && !stack.isEmpty()) {
            if (be.addIngredient(stack)) {
                stack.consume(1, player);
            }
            player.displayClientMessage(Component.translatableWithFallback(
                    "message.kaleidoscope_fish_feast.deep_fryer.ingredients", "锅中原料 %s/%s",
                    be.getIngredientCount(), KSFFFryingRecipe.MAX_INGREDIENTS), true);
            return ItemInteractionResult.SUCCESS;
        }
        if (be.getOil() < be.getRequiredOil()) {
            player.displayClientMessage(Component.translatableWithFallback(
                    "message.kaleidoscope_fish_feast.deep_fryer.no_oil", "油量不足，本锅需要 %s mB", be.getRequiredOil()), true);
        } else {
            player.displayClientMessage(Component.translatableWithFallback(
                    "message.kaleidoscope_fish_feast.deep_fryer.oil", "油量 %s/%s mB",
                    be.getOil(), DeepFryerBlockEntity.MAX_OIL), true);
        }
        return ItemInteractionResult.SUCCESS;
    }

    @Override
    public void appendHoverText(ItemStack stack, Item.TooltipContext context,
                                List<Component> tooltip, TooltipFlag flag) {
        tooltip.add(Component.translatable("tooltip.kaleidoscope_fish_feast.deep_fryer")
                .withStyle(ChatFormatting.GRAY));
    }

    @Override
    protected void onRemove(BlockState state, Level level, BlockPos pos, BlockState newState, boolean movedByPiston) {
        if (!state.is(newState.getBlock()) && !level.isClientSide
                && level.getBlockEntity(pos) instanceof DeepFryerBlockEntity fryer) {
            fryer.dropContentsOnRemove(level, pos);
            level.updateNeighbourForOutputSignal(pos, this);
        }
        super.onRemove(state, level, pos, newState, movedByPiston);
    }

    @Override
    public List<ItemStack> getDrops(BlockState state, LootParams.Builder lootParamsBuilder) {
        List<ItemStack> drops = new ArrayList<>();

        drops.add(new ItemStack(ModBlocks.STOCKPOT.get().asItem()));
        BlockEntity be = lootParamsBuilder.getOptionalParameter(LootContextParams.BLOCK_ENTITY);
        if (be instanceof DeepFryerBlockEntity fryer && !fryer.getSkimmerStack().isEmpty()) {
            drops.add(fryer.getSkimmerStack().copy());
        } else {
            drops.add(new ItemStack(KSFFItems.FRYING_SKIMMER.get()));
        }
        return drops;
    }
}
