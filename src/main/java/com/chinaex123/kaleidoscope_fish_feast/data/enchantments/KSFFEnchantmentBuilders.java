package com.chinaex123.kaleidoscope_fish_feast.data.enchantments;

import net.minecraft.core.HolderSet;
import net.minecraft.world.entity.EquipmentSlotGroup;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.enchantment.Enchantment;

public final class KSFFEnchantmentBuilders {

    /** 丰鳞：每级捕鱼概率 +4% */
    public static Enchantment.Builder plentyScale(HolderSet<Item> harpoons,
                                                  HolderSet<Enchantment> exclusiveSet) {
        return Enchantment.enchantment(Enchantment.definition(
                harpoons, harpoons,
                5, 5,
                Enchantment.constantCost(8),
                Enchantment.dynamicCost(20, 8),
                4,
                EquipmentSlotGroup.MAINHAND
        )).exclusiveWith(exclusiveSet);
    }

    /** 宴获：捕到鱼后每级 5% 概率额外抓一条 */
    public static Enchantment.Builder feastCatch(HolderSet<Item> harpoons) {
        return Enchantment.enchantment(Enchantment.definition(
                harpoons, harpoons,
                5, 3,
                Enchantment.constantCost(10),
                Enchantment.dynamicCost(22, 8),
                4,
                EquipmentSlotGroup.MAINHAND
        ));
    }

    /** 迅投：每级减少 10% 捕获冷却 */
    public static Enchantment.Builder quickCast(HolderSet<Item> harpoons) {
        return Enchantment.enchantment(Enchantment.definition(
                harpoons, harpoons,
                4, 3,
                Enchantment.constantCost(10),
                Enchantment.dynamicCost(22, 8),
                4,
                EquipmentSlotGroup.MAINHAND
        ));
    }

    /** 鳞护：捕到鱼时每级 10% 概率不消耗耐久 */
    public static Enchantment.Builder scaleGuard(HolderSet<Item> harpoons) {
        return Enchantment.enchantment(Enchantment.definition(
                harpoons, harpoons,
                4, 3,
                Enchantment.constantCost(10),
                Enchantment.dynamicCost(22, 8),
                4,
                EquipmentSlotGroup.MAINHAND
        ));
    }

    /** 归巢：拾回鱼叉时捕获的渔获直接进背包 */
    public static Enchantment.Builder homingHaul(HolderSet<Item> harpoons) {
        return Enchantment.enchantment(Enchantment.definition(
                harpoons, harpoons,
                1, 1,
                Enchantment.constantCost(18),
                Enchantment.dynamicCost(30, 0),
                6,
                EquipmentSlotGroup.MAINHAND
        ));
    }

    /** 破鳞：对水生生物及水中目标每级 +1.5 伤害 */
    public static Enchantment.Builder scaleBreaker(HolderSet<Item> harpoons) {
        return Enchantment.enchantment(Enchantment.definition(
                harpoons, harpoons,
                5, 3,
                Enchantment.constantCost(10),
                Enchantment.dynamicCost(22, 8),
                4,
                EquipmentSlotGroup.MAINHAND
        ));
    }

    /** 寻宝：捕鱼时每级 +1 幸运，提升稀有鱼与宝藏权重 */
    public static Enchantment.Builder treasureSense(HolderSet<Item> harpoons,
                                                    HolderSet<Enchantment> exclusiveSet) {
        return Enchantment.enchantment(Enchantment.definition(
                harpoons, harpoons,
                5, 3,
                Enchantment.constantCost(10),
                Enchantment.dynamicCost(22, 8),
                4,
                EquipmentSlotGroup.MAINHAND
        )).exclusiveWith(exclusiveSet);
    }
}
