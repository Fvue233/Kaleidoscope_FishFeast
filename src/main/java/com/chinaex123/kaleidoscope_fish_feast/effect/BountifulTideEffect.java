package com.chinaex123.kaleidoscope_fish_feast.effect;

import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;

public class BountifulTideEffect extends MobEffect {

    public static final int CATCH_MULTIPLIER = 2;
    public static final double CRATE_WEIGHT_MULTIPLIER = 1.10;

    public BountifulTideEffect(MobEffectCategory category, int color) {
        super(category, color);
    }
}
