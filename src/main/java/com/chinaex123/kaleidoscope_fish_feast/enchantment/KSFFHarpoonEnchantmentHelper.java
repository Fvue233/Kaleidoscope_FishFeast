package com.chinaex123.kaleidoscope_fish_feast.enchantment;

import com.chinaex123.kaleidoscope_fish_feast.init.KSFFEnchantments;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.Enchantment;

public final class KSFFHarpoonEnchantmentHelper {

    private static int level(ItemStack stack, ServerLevel level, ResourceKey<Enchantment> key) {
        if (stack == null || stack.isEmpty()) {
            return 0;
        }
        return level.registryAccess().lookupOrThrow(Registries.ENCHANTMENT)
                .get(key)
                .map(stack::getEnchantmentLevel)
                .orElse(0);
    }

    public static int plentyScaleLevel(ItemStack stack, ServerLevel level) {
        return level(stack, level, KSFFEnchantments.PLENTY_SCALE);
    }

    public static int feastCatchLevel(ItemStack stack, ServerLevel level) {
        return level(stack, level, KSFFEnchantments.FEAST_CATCH);
    }

    public static int quickCastLevel(ItemStack stack, ServerLevel level) {
        return level(stack, level, KSFFEnchantments.QUICK_CAST);
    }

    public static int scaleGuardLevel(ItemStack stack, ServerLevel level) {
        return level(stack, level, KSFFEnchantments.SCALE_GUARD);
    }

    public static int homingHaulLevel(ItemStack stack, ServerLevel level) {
        return level(stack, level, KSFFEnchantments.HOMING_HAUL);
    }

    public static int scaleBreakerLevel(ItemStack stack, ServerLevel level) {
        return level(stack, level, KSFFEnchantments.SCALE_BREAKER);
    }

    public static int treasureSenseLevel(ItemStack stack, ServerLevel level) {
        return level(stack, level, KSFFEnchantments.TREASURE_SENSE);
    }
}
