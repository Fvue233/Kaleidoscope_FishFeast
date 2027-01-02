package com.chinaex123.kaleidoscope_fish_feast.util;

import net.minecraft.world.effect.MobEffectInstance;

import java.util.function.Supplier;

public class EffectPair {

    private final Supplier<MobEffectInstance> effect;

    private final float probability;

    private EffectPair(Supplier<MobEffectInstance> effect, float probability) {
        this.effect = effect;
        this.probability = probability;
    }

    public static EffectPair of(Supplier<MobEffectInstance> effect, float probability) {
        return new EffectPair(effect, probability);
    }

    public Supplier<MobEffectInstance> getEffect() {
        return effect;
    }

    public float getProbability() {
        return probability;
    }
}

