package com.chinaex123.kaleidoscope_fish_feast.effect;

import com.chinaex123.kaleidoscope_fish_feast.KaleidoscopeFishFeast;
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
                KaleidoscopeFishFeast.id("effect.bewitched.attack_damage"),
                ATTACK_DAMAGE_BONUS,
                AttributeModifier.Operation.ADD_MULTIPLIED_TOTAL
        );
        this.addAttributeModifier(
                Attributes.ATTACK_SPEED,
                KaleidoscopeFishFeast.id("effect.bewitched.attack_speed"),
                ATTACK_SPEED_BONUS,
                AttributeModifier.Operation.ADD_MULTIPLIED_TOTAL
        );
        this.addAttributeModifier(
                Attributes.MOVEMENT_SPEED,
                KaleidoscopeFishFeast.id("effect.bewitched.movement_speed"),
                MOVEMENT_SPEED_BONUS,
                AttributeModifier.Operation.ADD_MULTIPLIED_TOTAL
        );
        this.addAttributeModifier(
                Attributes.ARMOR,
                KaleidoscopeFishFeast.id("effect.bewitched.armor"),
                ARMOR_PENALTY,
                AttributeModifier.Operation.ADD_MULTIPLIED_TOTAL
        );
    }
}
