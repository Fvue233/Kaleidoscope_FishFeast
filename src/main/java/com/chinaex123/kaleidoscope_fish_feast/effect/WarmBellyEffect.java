package com.chinaex123.kaleidoscope_fish_feast.effect;

import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;

public class WarmBellyEffect extends MobEffect {

    public static final float EXHAUSTION_MULTIPLIER = 0.9F;

    public WarmBellyEffect(MobEffectCategory category, int color) {
        super(category, color);
    }

}
