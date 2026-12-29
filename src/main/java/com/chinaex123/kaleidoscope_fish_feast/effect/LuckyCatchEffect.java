package com.chinaex123.kaleidoscope_fish_feast.effect;

import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;

/**
 * 鱼来运转：针对 Tide 钓鱼机制。
 * <ul>
 *   <li>钓鱼幸运值 +2</li>
 *   <li>咬钩速度 +10%（咬钩等待时间 × 0.9）</li>
 *   <li>稀有鱼上钩率 +5%（稀有及以上鱼权重 × 1.05）</li>
 * </ul>
 * 实际逻辑见 {@code TideFishingHookMixin}、{@code TideFishDataMixin}。
 */
public class LuckyCatchEffect extends MobEffect {

    /** 钓鱼幸运值加成。 */
    public static final int LUCK_BONUS = 2;
    /** 咬钩等待时间倍率：速度 +10% = 时间 × 0.9。 */
    public static final float BITE_TIME_MULTIPLIER = 0.9F;
    /** 稀有鱼权重倍率：上钩率 +5%。 */
    public static final double RARE_FISH_WEIGHT_MULTIPLIER = 1.05;

    public LuckyCatchEffect(MobEffectCategory category, int color) {
        super(category, color);
    }
}
