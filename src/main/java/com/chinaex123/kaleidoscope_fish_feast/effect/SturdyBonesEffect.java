package com.chinaex123.kaleidoscope_fish_feast.effect;

import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;

public class SturdyBonesEffect extends MobEffect {

    public static final float IMMUNITY_THRESHOLD = 5.0F;

    public SturdyBonesEffect(MobEffectCategory category, int color) {
        super(category, color);
    }
}
