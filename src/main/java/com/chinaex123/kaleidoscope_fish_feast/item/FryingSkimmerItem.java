package com.chinaex123.kaleidoscope_fish_feast.item;

import com.chinaex123.kaleidoscope_fish_feast.block.DeepFryerBlock;
import com.chinaex123.kaleidoscope_fish_feast.init.KSFFBlocks;
import com.github.ysbbbbbb.kaleidoscopecookery.block.kitchen.StockpotBlock;
import net.minecraft.core.BlockPos;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.neoforge.common.extensions.IItemExtension;

public class FryingSkimmerItem extends Item implements IItemExtension {

    public FryingSkimmerItem(Properties properties) {
        super(properties);
    }

    @Override
    public InteractionResult onItemUseFirst(ItemStack stack, UseOnContext context) {
        Level level = context.getLevel();
        BlockPos pos = context.getClickedPos();
        BlockState state = level.getBlockState(pos);

        // 只对“厨锅”生效，且不能已经是油炸锅
        if (!(state.getBlock() instanceof StockpotBlock) || state.getBlock() instanceof DeepFryerBlock) {
            return InteractionResult.PASS;
        }

        if (!level.isClientSide) {
            // 构造油炸锅的方块状态，保留朝向，重置锅盖/底座等状态
            BlockState newState = KSFFBlocks.DEEP_FRYER.get().defaultBlockState()
                    .setValue(StockpotBlock.FACING, state.getValue(StockpotBlock.FACING))
                    .setValue(StockpotBlock.WATERLOGGED, state.getValue(StockpotBlock.WATERLOGGED));

            level.setBlock(pos, newState, Block.UPDATE_ALL);

            // 播放音效
            level.playSound(null, pos, SoundEvents.ITEM_FRAME_REMOVE_ITEM, SoundSource.BLOCKS, 0.8F, 1.0F);

            // 生存模式消耗漏勺
            if (context.getPlayer() != null && !context.getPlayer().isCreative()) {
                stack.shrink(1);
            }
        }

        // 返回 SUCCESS 会截断后续的 Block#useItemOn
        return InteractionResult.SUCCESS;
    }
}