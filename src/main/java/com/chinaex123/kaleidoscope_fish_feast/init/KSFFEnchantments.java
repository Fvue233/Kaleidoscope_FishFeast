package com.chinaex123.kaleidoscope_fish_feast.init;

import com.chinaex123.kaleidoscope_fish_feast.KaleidoscopeFishFeast;
import com.chinaex123.kaleidoscope_fish_feast.item.HarpoonItem;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.EnchantmentCategory;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;

public final class KSFFEnchantments {
    public static final DeferredRegister<Enchantment> ENCHANTMENTS = DeferredRegister.create(Registries.ENCHANTMENT, KaleidoscopeFishFeast.MODID);
    private static final EnchantmentCategory HARPOONS = EnchantmentCategory.create("KSFF_HARPOONS", item -> item instanceof HarpoonItem);

    public static final RegistryObject<Enchantment> PLENTY_SCALE = register("plenty_scale", 5, 8, 20, 8, false);
    public static final RegistryObject<Enchantment> FEAST_CATCH = register("feast_catch", 3, 10, 22, 8, false);
    public static final RegistryObject<Enchantment> QUICK_CAST = register("quick_cast", 3, 10, 22, 8, false);
    public static final RegistryObject<Enchantment> SCALE_GUARD = register("scale_guard", 3, 10, 22, 8, false);
    public static final RegistryObject<Enchantment> HOMING_HAUL = register("homing_haul", 1, 18, 30, 0, true);
    public static final RegistryObject<Enchantment> SCALE_BREAKER = register("scale_breaker", 3, 10, 22, 8, false);
    public static final RegistryObject<Enchantment> TREASURE_SENSE = register("treasure_sense", 3, 10, 22, 8, false);

    private static RegistryObject<Enchantment> register(String name, int maxLevel, int minCost, int maxCost, int step, boolean rare) {
        return ENCHANTMENTS.register(name, () -> new Enchantment(rare ? Enchantment.Rarity.VERY_RARE : Enchantment.Rarity.UNCOMMON,
                HARPOONS, new EquipmentSlot[]{EquipmentSlot.MAINHAND}) {
            @Override
            public int getMaxLevel() {
                return maxLevel;
            }

            @Override
            public int getMinCost(int level) {
                return minCost;
            }

            @Override
            public int getMaxCost(int level) {
                return maxCost + (level - 1) * step;
            }

            @Override
            protected boolean checkCompatibility(Enchantment other) {
                if ((this == PLENTY_SCALE.get() && other == TREASURE_SENSE.get())
                        || (this == TREASURE_SENSE.get() && other == PLENTY_SCALE.get())) {
                    return false;
                }
                return super.checkCompatibility(other);
            }
        });
    }

    public static void register(IEventBus bus) {
        ENCHANTMENTS.register(bus);
    }
}
