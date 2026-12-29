package com.chinaex123.kaleidoscope_fish_feast.effect;

import com.chinaex123.kaleidoscope_fish_feast.KaleidoscopeFishFeast;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;

public class CrispyShellEffect extends MobEffect {

    public static final String TICK_KEY = "ksff_crispy_shell_ticks";
    public static final int MAX_HEARTS = 10;
    private static final float ABSORPTION_PER_HEART = 2.0F;
    private static final float MAX_ABSORPTION = MAX_HEARTS * ABSORPTION_PER_HEART;
    private static final int GENERATE_INTERVAL_TICKS = 200;

    public CrispyShellEffect(MobEffectCategory category, int color) {
        super(category, color);
        this.addAttributeModifier(
                Attributes.MAX_ABSORPTION,
                KaleidoscopeFishFeast.id("effect.crispy_shell.max_absorption"),
                AttributeModifier.Operation.ADD_VALUE,
                amplifier -> (double) MAX_ABSORPTION
        );
    }

    @Override
    public boolean shouldApplyEffectTickThisTick(int duration, int amplifier) {
        return true;
    }

    @Override
    public boolean applyEffectTick(LivingEntity livingEntity, int amplifier) {
        if (!livingEntity.level().isClientSide) {
            CompoundTag data = livingEntity.getPersistentData();
            int elapsed = data.getInt(TICK_KEY) + 1;
            data.putInt(TICK_KEY, elapsed);
            if (elapsed % GENERATE_INTERVAL_TICKS == 0) {
                float current = livingEntity.getAbsorptionAmount();
                if (current < MAX_ABSORPTION) {
                    livingEntity.setAbsorptionAmount(Math.min(MAX_ABSORPTION, current + ABSORPTION_PER_HEART));
                }
            }
        }
        return true;
    }
}
