package com.chinaex123.kaleidoscope_fish_feast.effect;

import com.chinaex123.kaleidoscope_fish_feast.KaleidoscopeFishFeast;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.neoforged.neoforge.common.NeoForgeMod;

public class VoidWalkEffect extends MobEffect {

    private static final double CREATIVE_FLIGHT_BONUS = 1.0;

    public VoidWalkEffect(MobEffectCategory category, int color) {
        super(category, color);
        this.addAttributeModifier(
                NeoForgeMod.CREATIVE_FLIGHT,
                KaleidoscopeFishFeast.id("effect.void_walk.creative_flight"),
                AttributeModifier.Operation.ADD_VALUE,
                amplifier -> CREATIVE_FLIGHT_BONUS
        );
    }
}
