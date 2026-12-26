package com.chinaex123.kaleidoscope_fish_feast.block;

import com.chinaex123.kaleidoscope_fish_feast.KaleidoscopeFishFeast;
import net.minecraft.ChatFormatting;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.network.chat.Component;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.Mirror;
import net.minecraft.world.level.block.Rotation;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.DirectionProperty;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import net.minecraft.world.level.gameevent.GameEvent;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.material.PushReaction;
import net.minecraft.world.level.storage.loot.LootParams;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;

import java.util.List;

/**
 * 传说鱼宴餐盘基类：支持平坦台面摆放、逐份取食与空手收碗。
 */
public abstract class LegendaryTableDish extends Block {
    public static final DirectionProperty FACING = BlockStateProperties.HORIZONTAL_FACING;
    public static final IntegerProperty BITES = IntegerProperty.create("bites", 0, 3);
    public static final IntegerProperty LARGE_BITES = IntegerProperty.create("bites", 0, 6);
    public static final IntegerProperty COUNT = IntegerProperty.create("count", 0, 5);
    public static final IntegerProperty PART = IntegerProperty.create("part", 0, 5);

    private static final VoxelShape PLATE = box(1, 0, 1, 15, 2, 15);
    private static final VoxelShape FOOD = Shapes.or(PLATE, box(2, 2, 2, 14, 10, 14));

    protected final int nutrition;
    protected final float saturation;

    protected LegendaryTableDish(int nutrition, float saturation) {
        super(BlockBehaviour.Properties.of()
                .mapColor(MapColor.SAND)
                .strength(0.45F)
                .noOcclusion()
                .sound(SoundType.WOOD)
                .pushReaction(PushReaction.BLOCK)
                .noLootTable());
        this.nutrition = nutrition;
        this.saturation = saturation;
    }

    public static boolean supported(LevelReader world, BlockPos target) {
        BlockPos below = target.below();
        BlockState base = world.getBlockState(below);
        if (base.getBlock() instanceof LegendaryTableDish) return false;
        if (base.isFaceSturdy(world, below, Direction.UP)) return true;
        VoxelShape shape = base.getCollisionShape(world, below);
        return !shape.isEmpty() && shape.max(Direction.Axis.Y) >= 0.999;
    }

    @Override
    public boolean canSurvive(BlockState state, LevelReader world, BlockPos pos) {
        return supported(world, pos);
    }

    @Override
    public BlockState updateShape(BlockState state, Direction direction, BlockState neighbor,
                                  LevelAccessor world, BlockPos here, BlockPos there) {
        if (direction == Direction.DOWN && !supported(world, here)) return Blocks.AIR.defaultBlockState();
        return state;
    }

    @Override
    public BlockState getStateForPlacement(BlockPlaceContext ctx) {
        if (!ctx.getLevel().getFluidState(ctx.getClickedPos()).isEmpty()) return null;
        return defaultBlockState().setValue(FACING, ctx.getHorizontalDirection());
    }

    @Override
    public BlockState rotate(BlockState state, Rotation rotation) {
        return state.setValue(FACING, rotation.rotate(state.getValue(FACING)));
    }

    @Override
    public BlockState mirror(BlockState state, Mirror mirror) {
        return rotate(state, mirror.getRotation(state.getValue(FACING)));
    }

    @Override
    public VoxelShape getShape(BlockState state, BlockGetter world, BlockPos pos, CollisionContext ctx) {
        return remaining(state) == 0 ? PLATE : FOOD;
    }

    /** 对齐森罗物语 FoodBiteBlock：剩余份数可由比较器读取。 */
    @Override
    public boolean hasAnalogOutputSignal(BlockState state) {
        return true;
    }

    @Override
    public int getAnalogOutputSignal(BlockState state, Level world, BlockPos pos) {
        return remaining(state) * 5;
    }

    @Override
    protected boolean isPathfindable(BlockState state, net.minecraft.world.level.pathfinder.PathComputationType type) {
        return false;
    }

    public abstract int remaining(BlockState state);

    public abstract int portions();

    protected abstract void serve(Level level, BlockPos pos, BlockState state);

    public static void give(Player player, ItemStack stack) {
        if (!player.addItem(stack)) player.drop(stack, false);
    }

    protected InteractionResult clear(Level world, BlockPos pos, Player player) {
        if (!world.isClientSide && world.removeBlock(pos, false) && !player.getAbilities().instabuild) {
            give(player, new ItemStack(Items.BOWL));
        }
        return InteractionResult.sidedSuccess(world.isClientSide);
    }

    @Override
    protected InteractionResult useWithoutItem(BlockState state, Level world, BlockPos pos, Player player,
                                               BlockHitResult hit) {
        if (remaining(state) == 0) return clear(world, pos, player);
        if (!player.canEat(false)) return InteractionResult.PASS;
        if (!world.isClientSide) {
            serve(world, pos, state);
            player.getFoodData().eat(nutrition, saturation);
            world.playSound(null, pos, SoundEvents.GENERIC_EAT, SoundSource.PLAYERS, 0.9F, 1.0F);
            world.gameEvent(player, GameEvent.EAT, pos);
        }
        return InteractionResult.sidedSuccess(world.isClientSide);
    }

    protected String tipKey(String suffix) {
        return "tip." + KaleidoscopeFishFeast.MODID + "." + suffix;
    }

    @Override
    public void appendHoverText(ItemStack stack, Item.TooltipContext context, List<Component> lines, TooltipFlag flag) {
        lines.add(Component.translatable(tipKey("servings"), portions()).withStyle(ChatFormatting.GOLD));
    }

    @Override
    public List<ItemStack> getDrops(BlockState state, LootParams.Builder params) {
        return List.of(remaining(state) == portions() ? new ItemStack(this) : new ItemStack(Items.BOWL));
    }

    /** 三份正餐用的普通餐盘。 */
    public static class Plate extends LegendaryTableDish {
        public Plate(int nutrition, float saturation) {
            super(nutrition, saturation);
            registerDefaultState(stateDefinition.any().setValue(FACING, Direction.NORTH).setValue(BITES, 0));
        }

        @Override
        protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
            builder.add(FACING, BITES);
        }

        @Override public int portions() { return 3; }
        @Override public int remaining(BlockState state) { return portions() - state.getValue(BITES); }

        @Override
        protected void serve(Level level, BlockPos pos, BlockState state) {
            level.setBlockAndUpdate(pos, state.setValue(BITES, state.getValue(BITES) + 1));
        }
    }
}
