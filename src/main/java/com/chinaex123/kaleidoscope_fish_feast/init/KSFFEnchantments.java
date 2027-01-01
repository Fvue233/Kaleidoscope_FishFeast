package com.chinaex123.kaleidoscope_fish_feast.init;

import com.chinaex123.kaleidoscope_fish_feast.KaleidoscopeFishFeast;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.enchantment.Enchantment;

public class KSFFEnchantments {

    /** 丰鳞：每级捕鱼概率 +4% */
    public static final ResourceKey<Enchantment> PLENTY_SCALE = key("plenty_scale");
    /** 宴获：捕到鱼后每级 5% 概率额外抓一条 */
    public static final ResourceKey<Enchantment> FEAST_CATCH = key("feast_catch");
    /** 迅投：每级减少 10% 捕获冷却 */
    public static final ResourceKey<Enchantment> QUICK_CAST = key("quick_cast");
    /** 鳞护：捕到鱼时每级 10% 概率不消耗耐久 */
    public static final ResourceKey<Enchantment> SCALE_GUARD = key("scale_guard");
    /** 归巢：拾回鱼叉时捕获的渔获直接进背包 */
    public static final ResourceKey<Enchantment> HOMING_HAUL = key("homing_haul");
    /** 破鳞：对水生生物及水中目标每级 +1.5 伤害 */
    public static final ResourceKey<Enchantment> SCALE_BREAKER = key("scale_breaker");
    /** 寻宝：捕鱼时每级 +1 幸运，提升稀有鱼与宝藏权重 */
    public static final ResourceKey<Enchantment> TREASURE_SENSE = key("treasure_sense");

    private static ResourceKey<Enchantment> key(String path) {
        return ResourceKey.create(Registries.ENCHANTMENT, KaleidoscopeFishFeast.id(path));
    }
}
