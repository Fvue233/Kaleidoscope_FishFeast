package com.chinaex123.kaleidoscope_fish_feast.effect;

import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;

public class LuckyCatchEffect extends MobEffect {

    public static final int LUCK_BONUS = 2;
    public static final float BITE_TIME_MULTIPLIER = 0.9F;
    public static final double RARE_FISH_WEIGHT_MULTIPLIER = 1.05;

    public LuckyCatchEffect(MobEffectCategory category, int color) {
        super(category, color);
    }
}
