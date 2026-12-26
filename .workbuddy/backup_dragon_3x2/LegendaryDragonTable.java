package com.chinaex123.kaleidoscope_fish_feast.block;

import net.minecraft.ChatFormatting;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.network.chat.Component;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;

import java.util.List;

/**
 * 龙鱼衔珠宴：3 × 2 格共用六份进度，任意一格空手右键均可分食。
 */
public class LegendaryDragonTable extends LegendaryTableDish {
    public static final int ORIGIN = 4;
    private static final VoxelShape TABLE = box(0, 0, 0, 16, 11, 16);
    private static final ThreadLocal<Boolean> DISMANTLING = ThreadLocal.withInitial(() -> false);

    public LegendaryDragonTable() {
        super(8, 0.8F);
        registerDefaultState(stateDefinition.any().setValue(FACING, Direction.NORTH)
                .setValue(PART, ORIGIN).setValue(LARGE_BITES, 0));
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(FACING, PART, LARGE_BITES);
    }

    @Override public int portions() { return 6; }
    @Override public int remaining(BlockState state) { return 6 - state.getValue(LARGE_BITES); }

    public static BlockPos cell(BlockPos pos, Direction face, int index) {
        return pos.relative(face.getClockWise(), index % 3 - 1).relative(face, 1 - index / 3);
    }

    public static BlockPos origin(BlockPos pos, BlockState state) {
        Direction dir = state.getValue(FACING);
        int i = state.getValue(PART);
        return pos.relative(dir.getClockWise(), 1 - i % 3).relative(dir, i / 3 - 1);
    }

    private boolean matches(BlockState state, Direction facing, int part) {
        return state.is(this) && state.getValue(FACING) == facing && state.getValue(PART) == part;
    }

    @Override
    public VoxelShape getShape(BlockState state, BlockGetter world, BlockPos pos, CollisionContext ctx) {
        return TABLE;
    }

    @Override
    public BlockState getStateForPlacement(BlockPlaceContext ctx) {
        Direction facing = ctx.getHorizontalDirection();
        Level world = ctx.getLevel();
        Player player = ctx.getPlayer();
        BlockPos start = ctx.getClickedPos();
        BlockState main = defaultBlockState().setValue(FACING, facing);
        for (int i = 0; i < 6; i++) {
            BlockPos p = cell(start, facing, i);
            if (!world.hasChunkAt(p) || !world.getWorldBorder().isWithinBounds(p)
                    || !world.getBlockState(p).isAir() || !supported(world, p)
                    || !world.isUnobstructed(main, p, CollisionContext.empty())
                    || (player != null && (!world.mayInteract(player, p) || !player.mayUseItemAt(p, Direction.UP, ctx.getItemInHand())))) {
                if (world.isClientSide && player != null) {
                    player.displayClientMessage(Component.translatable(tipKey("space")), true);
                }
                return null;
            }
        }
        return main;
    }

    @Override
    public void setPlacedBy(Level world, BlockPos pos, BlockState state, LivingEntity placer, ItemStack stack) {
        if (world.isClientSide) return;
        Direction facing = state.getValue(FACING);
        for (int i = 0; i < 6; i++) {
            if (i == ORIGIN) continue;
            BlockPos p = cell(pos, facing, i);
            if (!world.getBlockState(p).isAir() || !world.setBlock(p, state.setValue(PART, i), Block.UPDATE_ALL)) {
                world.removeBlock(pos, false);
                return;
            }
        }
    }

    @Override
    protected InteractionResult useWithoutItem(BlockState state, Level world, BlockPos pos, Player player,
                                               BlockHitResult hit) {
        Direction facing = state.getValue(FACING);
        BlockPos start = origin(pos, state);
        for (int i = 0; i < 6; i++) {
            BlockPos q = cell(start, facing, i);
            BlockState other = world.getBlockState(q);
            if (!matches(other, facing, i) || remaining(other) != remaining(state)) return InteractionResult.FAIL;
        }
        return super.useWithoutItem(state, world, pos, player, hit);
    }

    @Override
    protected void serve(Level level, BlockPos pos, BlockState state) {
        BlockPos start = origin(pos, state);
        Direction facing = state.getValue(FACING);
        BlockState next = state.setValue(LARGE_BITES, state.getValue(LARGE_BITES) + 1);
        for (int i = 0; i < 6; i++) {
            level.setBlock(cell(start, facing, i), next.setValue(PART, i), Block.UPDATE_CLIENTS);
        }
    }

    @Override
    public void onRemove(BlockState oldState, Level world, BlockPos pos, BlockState replacement, boolean moved) {
        if (!world.isClientSide && !replacement.is(this) && !DISMANTLING.get()) {
            DISMANTLING.set(true);
            try {
                Direction facing = oldState.getValue(FACING);
                BlockPos start = origin(pos, oldState);
                for (int i = 0; i < 6; i++) {
                    BlockPos q = cell(start, facing, i);
                    if (!q.equals(pos) && matches(world.getBlockState(q), facing, i)) {
                        world.removeBlock(q, false);
                    }
                }
            } finally {
                DISMANTLING.remove();
            }
        }
        super.onRemove(oldState, world, pos, replacement, moved);
    }

    @Override
    public void appendHoverText(ItemStack stack, Item.TooltipContext context, List<Component> lines, TooltipFlag flag) {
        lines.add(Component.translatable(tipKey("tray")).withStyle(ChatFormatting.LIGHT_PURPLE));
        super.appendHoverText(stack, context, lines, flag);
    }
}
