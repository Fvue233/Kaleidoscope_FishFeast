package com.chinaex123.kaleidoscope_fish_feast.effect;

import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;

public class BewitchedEffect extends MobEffect {

    public static final int KILL_EXTENSION_TICKS = 40;

    private static final double ATTACK_DAMAGE_BONUS = 0.10;
    private static final double ATTACK_SPEED_BONUS = 0.10;
    private static final double MOVEMENT_SPEED_BONUS = 0.10;
    private static final double ARMOR_PENALTY = -0.20;

    public BewitchedEffect(MobEffectCategory category, int color) {
        super(category, color);
        this.addAttributeModifier(
                Attributes.ATTACK_DAMAGE,
                java.util.UUID.nameUUIDFromBytes("kaleidoscope_fish_feast:effect.bewitched.attack_damage".getBytes(java.nio.charset.StandardCharsets.UTF_8)).toString(),
                ATTACK_DAMAGE_BONUS,
                AttributeModifier.Operation.MULTIPLY_TOTAL
        );
        this.addAttributeModifier(
                Attributes.ATTACK_SPEED,
                java.util.UUID.nameUUIDFromBytes("kaleidoscope_fish_feast:effect.bewitched.attack_speed".getBytes(java.nio.charset.StandardCharsets.UTF_8)).toString(),
                ATTACK_SPEED_BONUS,
                AttributeModifier.Operation.MULTIPLY_TOTAL
        );
        this.addAttributeModifier(
                Attributes.MOVEMENT_SPEED,
                java.util.UUID.nameUUIDFromBytes("kaleidoscope_fish_feast:effect.bewitched.movement_speed".getBytes(java.nio.charset.StandardCharsets.UTF_8)).toString(),
                MOVEMENT_SPEED_BONUS,
                AttributeModifier.Operation.MULTIPLY_TOTAL
        );
        this.addAttributeModifier(
                Attributes.ARMOR,
                java.util.UUID.nameUUIDFromBytes("kaleidoscope_fish_feast:effect.bewitched.armor".getBytes(java.nio.charset.StandardCharsets.UTF_8)).toString(),
                ARMOR_PENALTY,
                AttributeModifier.Operation.MULTIPLY_TOTAL
        );
    }
}
