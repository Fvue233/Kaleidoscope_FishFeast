package com.chinaex123.kaleidoscope_fish_feast.effect;

import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;

/**
 * 丰饶潮汐：针对 Tide 钓鱼机制。
 * <ul>
 *   <li>渔获数量翻倍（每份非空渔获在收竿时产出两份）</li>
 *   <li>奖励箱概率 +10%（板条箱权重 × 1.10）</li>
 * </ul>
 * 实际逻辑见 {@code TideFishingHookMixin}、{@code TideCrateSelectorMixin}。
 */
public class BountifulTideEffect extends MobEffect {

    /** 渔获数量倍率。 */
    public static final int CATCH_MULTIPLIER = 2;
    /** 奖励箱权重倍率：概率 +10%。 */
    public static final double CRATE_WEIGHT_MULTIPLIER = 1.10;

    public BountifulTideEffect(MobEffectCategory category, int color) {
        super(category, color);
    }
}
