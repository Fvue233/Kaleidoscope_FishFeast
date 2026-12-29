package com.chinaex123.kaleidoscope_fish_feast.mixin;

import com.chinaex123.kaleidoscope_fish_feast.block.KSFFChoppingBoardPart;
import com.github.ysbbbbbb.kaleidoscopecookery.block.kitchen.ChoppingBoardBlock;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.HorizontalDirectionalBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.EnumProperty;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.ArrayList;
import java.util.List;

@Mixin(ChoppingBoardBlock.class)
public abstract class ChoppingBoardBlockMixin extends HorizontalDirectionalBlock {

    @Unique
    private static final EnumProperty<KSFFChoppingBoardPart> KSFF$BOARD_PART =
            EnumProperty.create("board_part", KSFFChoppingBoardPart.class);

    private ChoppingBoardBlockMixin(Properties properties) {
        super(properties);
    }

    @Inject(method = "createBlockStateDefinition", at = @At("TAIL"))
    private void KSFF$addBoardPart(StateDefinition.Builder<Block, BlockState> builder, CallbackInfo ci) {
        builder.add(KSFF$BOARD_PART);
    }

    @Inject(method = "getStateForPlacement", at = @At("RETURN"), cancellable = true)
    private void KSFF$placementPart(BlockPlaceContext context, CallbackInfoReturnable<BlockState> cir) {
        BlockState state = cir.getReturnValue();
        if (state == null) {
            return;
        }
        if (KSFF$chainLengthWith(context.getLevel(), context.getClickedPos(), state.getValue(FACING)) > 3) {
            cir.setReturnValue(null);
            return;
        }
        cir.setReturnValue(state.setValue(KSFF$BOARD_PART,
                KSFF$computePart(context.getLevel(), context.getClickedPos(), state.getValue(FACING))));
    }

    @Unique
    private static int KSFF$chainLengthWith(LevelAccessor level, BlockPos pos, Direction facing) {
        int count = 1;
        Direction left = facing.getCounterClockWise();
        Direction right = facing.getClockWise();
        for (BlockPos cursor = pos.relative(left); KSFF$isBoard(level.getBlockState(cursor), facing); cursor = cursor.relative(left)) {
            count++;
        }
        for (BlockPos cursor = pos.relative(right); KSFF$isBoard(level.getBlockState(cursor), facing); cursor = cursor.relative(right)) {
            count++;
        }
        return count;
    }

    @Inject(method = "updateShape", at = @At("RETURN"), cancellable = true)
    private void KSFF$neighborPart(BlockState state, Direction direction, BlockState neighborState,
                                   LevelAccessor level, BlockPos pos, BlockPos neighborPos,
                                   CallbackInfoReturnable<BlockState> cir) {
        BlockState updated = cir.getReturnValue();
        if (updated == null) {
            return;
        }
        Direction facing = updated.getValue(FACING);
        cir.setReturnValue(updated.setValue(KSFF$BOARD_PART, KSFF$computePart(level, pos, facing)));
        KSFF$refreshRun(level, pos, facing);
    }

    @Unique
    private static List<BlockPos> KSFF$findRun(LevelAccessor level, BlockPos pos, Direction facing) {
        Direction left = facing.getCounterClockWise();
        Direction right = facing.getClockWise();
        BlockPos start = pos;
        for (int i = 0; i < 16; i++) {
            BlockPos candidate = start.relative(left);
            if (!KSFF$isBoard(level.getBlockState(candidate), facing)) {
                break;
            }
            start = candidate;
        }
        List<BlockPos> run = new ArrayList<>();
        BlockPos cursor = start;
        for (int i = 0; i < 3 && KSFF$isBoard(level.getBlockState(cursor), facing); i++) {
            run.add(cursor);
            cursor = cursor.relative(right);
        }
        return run;
    }

    @Unique
    private static KSFFChoppingBoardPart KSFF$computePart(LevelAccessor level, BlockPos pos, Direction facing) {
        List<BlockPos> run = KSFF$findRun(level, pos, facing);
        int index = run.indexOf(pos);
        if (index < 0 || run.size() < 2) {
            return KSFFChoppingBoardPart.SINGLE;
        }
        if (run.size() == 2) {
            return index == 0 ? KSFFChoppingBoardPart.DOUBLE_LEFT : KSFFChoppingBoardPart.DOUBLE_RIGHT;
        }
        return switch (index) {
            case 0 -> KSFFChoppingBoardPart.TRIPLE_LEFT;
            case 1 -> KSFFChoppingBoardPart.TRIPLE_MIDDLE;
            default -> KSFFChoppingBoardPart.TRIPLE_RIGHT;
        };
    }

    @Unique
    private static void KSFF$refreshRun(LevelAccessor level, BlockPos pos, Direction facing) {
        List<BlockPos> run = KSFF$findRun(level, pos, facing);
        if (run.size() < 2) {
            return;
        }
        for (BlockPos target : run) {
            BlockState state = level.getBlockState(target);
            if (!KSFF$isBoard(state, facing)) {
                continue;
            }
            KSFFChoppingBoardPart part = KSFF$computePart(level, target, facing);
            if (state.getValue(KSFF$BOARD_PART) != part) {
                level.setBlock(target, state.setValue(KSFF$BOARD_PART, part), Block.UPDATE_CLIENTS);
            }
        }
    }

    @Unique
    private static boolean KSFF$isBoard(BlockState state, Direction facing) {
        return state.getBlock() instanceof ChoppingBoardBlock && state.getValue(FACING) == facing;
    }
}
