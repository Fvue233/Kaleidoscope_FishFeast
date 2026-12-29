package com.chinaex123.kaleidoscope_fish_feast.effect;

import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;

public class WarmBellyEffect extends MobEffect {

    public static final float EXHAUSTION_MULTIPLIER = 0.9F;

    public WarmBellyEffect(MobEffectCategory category, int color) {
        super(category, color);
    }

    @Override
    public void onEffectStarted(LivingEntity livingEntity, int amplifier) {
        if (!livingEntity.level().isClientSide) {
            livingEntity.removeEffect(MobEffects.HUNGER);
        }
    }
}
