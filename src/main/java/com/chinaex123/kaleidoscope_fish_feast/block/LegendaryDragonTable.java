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
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.storage.loot.LootParams;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;

import java.util.List;

/**
 * 龙鱼衔珠宴：3 列 × 2 行共六格，共用六份进度，任意一格空手右键均能分食。
 *
 * <p>交互逻辑对齐「森罗物语：厨房」1.8.0 的 {@code kaleidoscope_cookery:hercules_ham_bat}
 * （FoodBiteThreeByThreeBlock + NinePart + loot table），把九宫格缩成 3 × 2：
 * 以近侧正中（part = 4）为主格，其余五格为部件格；放置检查整片区域、setPlacedBy 铺满、
 * 任意格交互反推主格、吃完后整片拆除且仅主格参与掉落、创造模式破坏与爆炸同样整体拆除。</p>
 */
public class LegendaryDragonTable extends LegendaryTableDish {
    /** 主格编号：近侧正中，等价于森罗物语 3×3 的 CENTER。 */
    public static final int ORIGIN = 4;
    public static final int COLUMNS = 3;
    public static final int ROWS = 2;
    public static final int CELLS = COLUMNS * ROWS;

    private static final VoxelShape TABLE = box(0, 0, 0, 16, 11, 16);
    /** 防止整体拆除与 onRemove 联动互相递归。 */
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

    @Override public int portions() { return CELLS; }
    @Override public int remaining(BlockState state) { return CELLS - state.getValue(LARGE_BITES); }

    /** part = 行 * 3 + 列；行 0 为远侧，行 1 为近侧。 */
    public static int partX(int index) { return index % COLUMNS; }
    public static int partZ(int index) { return index / COLUMNS; }

    /** 由主格坐标与朝向算出第 index 格的坐标（对齐 NinePart.getPosX/getPosY 的逆运算）。 */
    public static BlockPos cell(BlockPos start, Direction facing, int index) {
        return start.relative(facing.getClockWise(), partX(index) - 1)
                .relative(facing, ROWS - 1 - partZ(index));
    }

    /** 由任意一格反推主格坐标（对齐森罗物语从 part 反推中心格）。 */
    public static BlockPos origin(BlockPos pos, BlockState state) {
        Direction dir = state.getValue(FACING);
        int i = state.getValue(PART);
        return pos.relative(dir.getClockWise(), 1 - partX(i))
                .relative(dir, partZ(i) - (ROWS - 1));
    }

    private boolean matches(BlockState state, Direction facing, int part) {
        return state.is(this) && state.getValue(FACING) == facing && state.getValue(PART) == part;
    }

    @Override
    public VoxelShape getShape(BlockState state, BlockGetter world, BlockPos pos, CollisionContext ctx) {
        return TABLE;
    }

    /** 摆放点为近侧正中格；检查整片 3×2 台面（对齐 3×3 的 getStateForPlacement）。 */
    @Override
    public BlockState getStateForPlacement(BlockPlaceContext ctx) {
        Direction facing = ctx.getHorizontalDirection();
        Level world = ctx.getLevel();
        Player player = ctx.getPlayer();
        BlockPos start = ctx.getClickedPos();
        BlockState main = defaultBlockState().setValue(FACING, facing);
        for (int i = 0; i < CELLS; i++) {
            BlockPos p = cell(start, facing, i);
            if (!world.hasChunkAt(p) || !world.getWorldBorder().isWithinBounds(p)
                    || !world.getBlockState(p).canBeReplaced(ctx) || !supported(world, p)
                    || !world.isUnobstructed(main, p, CollisionContext.empty())
                    || (player != null && (!world.mayInteract(player, p)
                    || !player.mayUseItemAt(p, Direction.UP, ctx.getItemInHand())))) {
                if (world.isClientSide && player != null) {
                    player.displayClientMessage(Component.translatable(tipKey("space")), true);
                }
                return null;
            }
        }
        return main;
    }

    /** 主格先落地，其余五格由 setPlacedBy 铺满（对齐 3×3 的 setPlacedBy）。 */
    @Override
    public void setPlacedBy(Level world, BlockPos pos, BlockState state, LivingEntity placer, ItemStack stack) {
        if (world.isClientSide) return;
        Direction facing = state.getValue(FACING);
        for (int i = 0; i < CELLS; i++) {
            if (i == ORIGIN) continue;
            BlockPos p = cell(pos, facing, i);
            if (!world.getBlockState(p).canBeReplaced() || !world.setBlock(p, state.setValue(PART, i), Block.UPDATE_ALL)) {
                world.removeBlock(pos, false);
                return;
            }
        }
    }

    /**
     * 任意一格空手右键：反推主格，读主格进度；吃尽则整片拆除，否则按主格状态分食。
     * 对齐森罗物语 3×3 的 useWithoutItem（把点击坐标换成中心坐标再 eat/handleRemove）。
     */
    @Override
    protected InteractionResult useWithoutItem(BlockState state, Level world, BlockPos pos, Player player,
                                               BlockHitResult hit) {
        BlockPos start = origin(pos, state);
        BlockState main = world.getBlockState(start);
        if (!main.is(this)) return InteractionResult.PASS;
        if (remaining(main) == 0) {
            if (!world.isClientSide) dismantle(world, pos, state, player);
            return InteractionResult.sidedSuccess(world.isClientSide);
        }
        return super.useWithoutItem(main, world, start, player, hit);
    }

    /** 六份共用进度：一口同步更新整片 3×2（分格模型随 bites 变化，与资源约定一致）。 */
    @Override
    protected void serve(Level level, BlockPos pos, BlockState state) {
        BlockPos start = origin(pos, state);
        Direction facing = state.getValue(FACING);
        BlockState next = state.setValue(LARGE_BITES, state.getValue(LARGE_BITES) + 1);
        for (int i = 0; i < CELLS; i++) {
            level.setBlock(cell(start, facing, i), next.setValue(PART, i), Block.UPDATE_CLIENTS);
        }
    }

    /**
     * 整体拆除：主格走 destroyBlock 触发掉落与破坏效果，其余格直接设空气。
     * 对齐森罗物语 3×3 的 handleRemove（中心 destroyBlock(..., true, player)，其余 setBlock(AIR, 35)）。
     */
    private void dismantle(Level world, BlockPos pos, BlockState state, Player player) {
        if (world.isClientSide) return;
        Direction facing = state.getValue(FACING);
        BlockPos start = origin(pos, state);
        if (!world.getBlockState(start).is(this)) return;
        DISMANTLING.set(true);
        try {
            for (int i = 0; i < CELLS; i++) {
                BlockPos q = cell(start, facing, i);
                if (i == ORIGIN) {
                    world.destroyBlock(q, true, player);
                } else if (matches(world.getBlockState(q), facing, i)) {
                    world.setBlock(q, Blocks.AIR.defaultBlockState(), 35);
                }
            }
        } finally {
            DISMANTLING.remove();
        }
    }

    /** 创造模式破坏、爆炸等也要整片拆除（对齐 3×3 的 playerWillDestroy / onBlockExploded）。 */
    @Override
    public BlockState playerWillDestroy(Level world, BlockPos pos, BlockState state, Player player) {
        dismantle(world, pos, state, player);
        return super.playerWillDestroy(world, pos, state, player);
    }

    @Override
    public void onBlockExploded(BlockState state, Level world, BlockPos pos, net.minecraft.world.level.Explosion explosion) {
        dismantle(world, pos, state, null);
        super.onBlockExploded(state, world, pos, explosion);
    }

    /** 邻格更新时兜底：主格没了，部件格不留半盘（对齐森罗物语 1×2 的 updateShape 断联处理）。 */
    @Override
    public BlockState updateShape(BlockState state, Direction direction, BlockState neighbor,
                                  LevelAccessor world, BlockPos here, BlockPos there) {
        if (direction == Direction.DOWN && !supported(world, here)) return Blocks.AIR.defaultBlockState();
        BlockPos start = origin(here, state);
        if (!start.equals(here) && !world.getBlockState(start).is(this)) return Blocks.AIR.defaultBlockState();
        return state;
    }

    /** onRemove 兜底：非整体拆除路径（/setblock、活塞、流体）也连带清掉其余格。 */
    @Override
    public void onRemove(BlockState oldState, Level world, BlockPos pos, BlockState replacement, boolean moved) {
        if (!world.isClientSide && !replacement.is(this) && !DISMANTLING.get()) {
            DISMANTLING.set(true);
            try {
                Direction facing = oldState.getValue(FACING);
                BlockPos start = origin(pos, oldState);
                for (int i = 0; i < CELLS; i++) {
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

    /** 只让主格参与掉落，避免多格重复给碗（对齐 3×3 只 destroyBlock 中心格）。 */
    @Override
    public List<ItemStack> getDrops(BlockState state, LootParams.Builder params) {
        if (state.getValue(PART) != ORIGIN) return List.of();
        return super.getDrops(state, params);
    }

    @Override
    public void appendHoverText(ItemStack stack, Item.TooltipContext context, List<Component> lines, TooltipFlag flag) {
        lines.add(Component.translatable(tipKey("tray")).withStyle(ChatFormatting.LIGHT_PURPLE));
        super.appendHoverText(stack, context, lines, flag);
    }
}
