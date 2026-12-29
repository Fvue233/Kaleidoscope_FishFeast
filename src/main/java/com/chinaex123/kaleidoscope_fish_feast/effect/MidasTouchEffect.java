package com.chinaex123.kaleidoscope_fish_feast.effect;

import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;

public class MidasTouchEffect extends MobEffect {

    public static final String TICK_KEY = "ksff_midas_touch_ticks";
    private static final int INTERVAL_TICKS = 20;
    private static final int RADIUS = 4;

    public MidasTouchEffect(MobEffectCategory category, int color) {
        super(category, color);
    }

    @Override
    public boolean shouldApplyEffectTickThisTick(int duration, int amplifier) {
        return true;
    }

    @Override
    public boolean applyEffectTick(LivingEntity livingEntity, int amplifier) {
        if (livingEntity.level() instanceof ServerLevel serverLevel) {
            CompoundTag data = livingEntity.getPersistentData();
            int elapsed = data.getInt(TICK_KEY) + 1;
            data.putInt(TICK_KEY, elapsed);
            if (elapsed % INTERVAL_TICKS != 0) {
                return true;
            }
            BlockPos origin = livingEntity.blockPosition();
            int radiusSq = RADIUS * RADIUS;
            for (BlockPos pos : BlockPos.betweenClosed(
                    origin.offset(-RADIUS, -RADIUS, -RADIUS),
                    origin.offset(RADIUS, RADIUS, RADIUS))) {
                if (pos.distSqr(origin) > radiusSq) {
                    continue;
                }
                if (serverLevel.getBlockState(pos).is(Blocks.BLACKSTONE)) {
                    serverLevel.setBlock(pos, Blocks.GILDED_BLACKSTONE.defaultBlockState(), Block.UPDATE_ALL);
                }
            }
        }
        return true;
    }
}
