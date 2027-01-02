package com.chinaex123.kaleidoscope_fish_feast.block;

import com.chinaex123.kaleidoscope_fish_feast.blockentity.DeepFryerBlockEntity;
import com.chinaex123.kaleidoscope_fish_feast.crafting.recipe.KSFFFryingRecipe;
import com.chinaex123.kaleidoscope_fish_feast.init.KSFFBlockEntityTypes;
import com.chinaex123.kaleidoscope_fish_feast.init.KSFFItems;
import com.github.ysbbbbbb.kaleidoscopecookery.block.kitchen.StockpotBlock;
import com.github.ysbbbbbb.kaleidoscopecookery.init.ModBlocks;
import com.github.ysbbbbbb.kaleidoscopecookery.init.ModItems;
import net.minecraft.ChatFormatting;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.Level;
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
    public InteractionResult use(BlockState state, Level level, BlockPos pos,
                                 Player player, InteractionHand hand, BlockHitResult hitResult) {
        ItemStack stack = player.getItemInHand(hand);
        if (!(level.getBlockEntity(pos) instanceof DeepFryerBlockEntity be)) {
            return InteractionResult.PASS;
        }
        if (hand == InteractionHand.MAIN_HAND && stack.isEmpty() && player.getOffhandItem().is(ModItems.OIL.get())) {
            return InteractionResult.PASS;
        }
        if (level.isClientSide) {
            return InteractionResult.SUCCESS;
        }
        if (stack.is(ModItems.OIL.get())) {
            if (be.addOil(DeepFryerBlockEntity.OIL_PER_SERVING) > 0) {
                if (!player.getAbilities().instabuild) stack.shrink(1);
            }
        } else if (be.hasResult()) {
            InteractionHand containerHand = hand;
            if (!be.matchesResultContainer(player.getItemInHand(containerHand))
                    && be.matchesResultContainer(player.getOffhandItem())) {
                containerHand = InteractionHand.OFF_HAND;
            }
            if (!be.takeResult(player, containerHand)) {
                player.displayClientMessage(Component.translatable(
                        "message.kaleidoscope_fish_feast.deep_fryer.need_container"), true);
            }
            return InteractionResult.SUCCESS;
        } else if (hand == InteractionHand.MAIN_HAND && !stack.isEmpty()) {
            if (be.addIngredient(stack)) {
                if (!player.getAbilities().instabuild) stack.shrink(1);
            }
            player.displayClientMessage(Component.translatable(
                    "message.kaleidoscope_fish_feast.deep_fryer.ingredients",
                    be.getIngredientCount(), KSFFFryingRecipe.MAX_INGREDIENTS), true);
            return InteractionResult.SUCCESS;
        }
        if (be.getOil() < be.getRequiredOil()) {
            player.displayClientMessage(Component.translatable(
                    "message.kaleidoscope_fish_feast.deep_fryer.no_oil", be.getRequiredOil()), true);
        } else {
            player.displayClientMessage(Component.translatable(
                    "message.kaleidoscope_fish_feast.deep_fryer.oil",
                    be.getOil(), DeepFryerBlockEntity.MAX_OIL), true);
        }
        return InteractionResult.SUCCESS;
    }

    @Override
    public void appendHoverText(ItemStack stack, @Nullable net.minecraft.world.level.BlockGetter level,
                                List<Component> tooltip, TooltipFlag flag) {
        tooltip.add(Component.translatable("tooltip.kaleidoscope_fish_feast.deep_fryer")
                .withStyle(ChatFormatting.GRAY));
    }

    @Override
    public void onRemove(BlockState state, Level level, BlockPos pos, BlockState newState, boolean movedByPiston) {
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
