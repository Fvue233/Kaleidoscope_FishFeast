package com.chinaex123.kaleidoscope_fish_feast.util;

public final class KSFFTideFishingConstants {

    /** 双联钩额外钓到一条鱼的概率。 */
    public static final float TANDEM_HOOK_EXTRA_CHANCE = 0.5F;
    /** 倒刺钩上鱼难度倍率（降低 40%）。 */
    public static final float BARBED_HOOK_DIFFICULTY_MULTIPLIER = 0.6F;
    /** 猪儿虫鱼饵提供的幸运值。 */
    public static final int CATERPILLAR_BAIT_LUCK_BONUS = 3;

    /** 鱼叉在对应介质中叉到鱼的概率。 */
    public static final float HARPOON_CATCH_CHANCE = 0.15F;
    /** 鱼叉每次投掷未捕到鱼时的耐久消耗（投出时扣）。 */
    public static final int HARPOON_MISS_DURABILITY_COST = 1;
    /** 鱼叉每次捕到鱼时的总耐久消耗（投出时已扣 1，捕获时补齐剩余部分）。 */
    public static final int HARPOON_CATCH_DURABILITY_COST = 3;

    /** 丰鳞：每级增加的捕鱼概率。 */
    public static final float PLENTY_SCALE_CHANCE_PER_LEVEL = 0.04F;
    /** 宴获：每级额外抓一条鱼的概率。 */
    public static final float FEAST_CATCH_EXTRA_CHANCE_PER_LEVEL = 0.05F;
    /** 迅投：每级减少的捕获冷却比例。 */
    public static final float QUICK_CAST_COOLDOWN_REDUCTION_PER_LEVEL = 0.10F;
    /** 鳞护：每级触发不耗耐久概率。 */
    public static final float SCALE_GUARD_NO_DURABILITY_CHANCE_PER_LEVEL = 0.10F;
    /** 破鳞：对水生生物及水中目标每级增加的伤害。 */
    public static final float SCALE_BREAKER_DAMAGE_PER_LEVEL = 1.5F;
    /** 寻宝：每级增加的 Tide 幸运值。 */
    public static final int TREASURE_SENSE_LUCK_PER_LEVEL = 1;
}

