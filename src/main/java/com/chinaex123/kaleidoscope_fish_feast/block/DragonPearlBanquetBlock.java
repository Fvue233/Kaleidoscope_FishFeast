package com.chinaex123.kaleidoscope_fish_feast.block;

import com.github.ysbbbbbb.kaleidoscopecookery.block.food.FoodBiteThreeByThreeBlock;
import com.github.ysbbbbbb.kaleidoscopecookery.block.kitchen.NinePart;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.storage.loot.LootParams;
import net.minecraft.world.level.storage.loot.parameters.LootContextParams;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;

import java.util.Collections;
import java.util.List;

public class DragonPearlBanquetBlock extends FoodBiteThreeByThreeBlock {

    private static final double HEIGHT = 2.0 / 16.0;

    private static final double[][] MODEL_BOUNDS = {
            {-15.0 / 16.0, 31.0 / 16.0, -7.0 / 16.0, 23.0 / 16.0},
            {-7.0 / 16.0, 23.0 / 16.0, -15.0 / 16.0, 31.0 / 16.0},
            {-15.0 / 16.0, 31.0 / 16.0, -7.0 / 16.0, 23.0 / 16.0},
            {-7.0 / 16.0, 23.0 / 16.0, -15.0 / 16.0, 31.0 / 16.0}
    };

    private static final VoxelShape[][] SHAPES = new VoxelShape[4][NinePart.values().length];

    static {
        for (Direction facing : Direction.Plane.HORIZONTAL) {
            int facingIndex = facing.get2DDataValue();
            double minX = MODEL_BOUNDS[facingIndex][0];
            double maxX = MODEL_BOUNDS[facingIndex][1];
            double minZ = MODEL_BOUNDS[facingIndex][2];
            double maxZ = MODEL_BOUNDS[facingIndex][3];
            for (NinePart part : NinePart.values()) {
                int dx = part.getPosX();
                int dz = part.getPosY();
                double x1 = Math.max(minX, dx) - dx;
                double x2 = Math.min(maxX, dx + 1) - dx;
                double z1 = Math.max(minZ, dz) - dz;
                double z2 = Math.min(maxZ, dz + 1) - dz;
                SHAPES[facingIndex][part.ordinal()] =
                        (x2 <= x1 || z2 <= z1) ? Shapes.empty() : Shapes.box(x1, 0.0, z1, x2, HEIGHT, z2);
            }
        }
    }

    public DragonPearlBanquetBlock(FoodProperties food, int maxBites) {
        super(food, maxBites, null);
    }

    @Override
    public VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        NinePart part = state.getValue(PART);
        int facingIndex = state.getValue(FACING).get2DDataValue();
        return SHAPES[facingIndex][part.ordinal()];
    }

    @Override
    public List<ItemStack> getDrops(BlockState state, LootParams.Builder builder) {
        Entity entity = builder.getOptionalParameter(LootContextParams.THIS_ENTITY);
        if (entity instanceof Player player && player.isCreative()) {
            return Collections.emptyList();
        }
        return super.getDrops(state, builder);
    }
}
