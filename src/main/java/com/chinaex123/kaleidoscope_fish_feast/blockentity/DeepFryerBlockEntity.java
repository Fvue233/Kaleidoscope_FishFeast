package com.chinaex123.kaleidoscope_fish_feast.blockentity;

import com.chinaex123.kaleidoscope_fish_feast.init.KSFFBlockEntityTypes;
import com.github.ysbbbbbb.kaleidoscopecookery.blockentity.kitchen.StockpotBlockEntity;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;

public class DeepFryerBlockEntity extends StockpotBlockEntity {

    public DeepFryerBlockEntity(BlockPos pos, BlockState state) {
        super(pos, state);
    }

    @Override
    public BlockEntityType<?> getType() {
        return KSFFBlockEntityTypes.DEEP_FRYER.get();
    }
}
