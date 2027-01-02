package com.chinaex123.kaleidoscope_fish_feast.mixin;

import com.chinaex123.kaleidoscope_fish_feast.blockentity.AnglingTableStorageBlockEntity;
import com.li64.tide.registries.blocks.AnglingTableBlock;
import net.minecraft.core.BlockPos;
import net.minecraft.world.Containers;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(BlockBehaviour.class)
public abstract class BlockBehaviourRemoveMixin {

    @Inject(method = "onRemove", at = @At("HEAD"))
    private void KSFF$dropAnglingTableContents(BlockState state, Level level, BlockPos pos,
                                               BlockState newState, boolean movedByPiston, CallbackInfo ci) {
        if (level.isClientSide || movedByPiston || state.is(newState.getBlock())) {
            return;
        }
        if (!((Object) this instanceof AnglingTableBlock)) {
            return;
        }
        BlockEntity be = level.getBlockEntity(pos);
        if (be instanceof AnglingTableStorageBlockEntity storage) {
            Containers.dropContents(level, pos, storage);
            level.updateNeighbourForOutputSignal(pos, state.getBlock());
        }
    }
}
