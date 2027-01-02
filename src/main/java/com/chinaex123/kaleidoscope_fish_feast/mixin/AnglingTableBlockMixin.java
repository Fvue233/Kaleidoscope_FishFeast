package com.chinaex123.kaleidoscope_fish_feast.mixin;

import com.chinaex123.kaleidoscope_fish_feast.init.KSFFBlockEntityTypes;
import com.li64.tide.registries.blocks.AnglingTableBlock;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.EntityBlock;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;

@Mixin(AnglingTableBlock.class)
public abstract class AnglingTableBlockMixin implements EntityBlock {

    @Override
    public BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
        return ((BlockEntityType<?>) KSFFBlockEntityTypes.ANGLING_TABLE_STORAGE.get()).create(pos, state);
    }
}
