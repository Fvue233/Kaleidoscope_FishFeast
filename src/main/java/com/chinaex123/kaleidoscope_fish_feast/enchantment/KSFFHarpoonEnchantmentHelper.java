package com.chinaex123.kaleidoscope_fish_feast.enchantment;

import com.chinaex123.kaleidoscope_fish_feast.init.KSFFEnchantments;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraftforge.registries.RegistryObject;

public final class KSFFHarpoonEnchantmentHelper {

    private static int level(ItemStack stack, ServerLevel level, RegistryObject<Enchantment> key) {
        if (stack == null || stack.isEmpty()) {
            return 0;
        }
        return EnchantmentHelper.getItemEnchantmentLevel(key.get(), stack);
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


