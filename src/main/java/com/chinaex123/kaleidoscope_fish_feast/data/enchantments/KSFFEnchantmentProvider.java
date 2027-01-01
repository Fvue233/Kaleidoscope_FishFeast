package com.chinaex123.kaleidoscope_fish_feast.data.enchantments;

import com.chinaex123.kaleidoscope_fish_feast.init.KSFFEnchantmentTags;
import com.chinaex123.kaleidoscope_fish_feast.init.KSFFEnchantments;
import com.chinaex123.kaleidoscope_fish_feast.init.KSFFItemTags;
import net.minecraft.core.HolderGetter;
import net.minecraft.core.HolderSet;
import net.minecraft.core.RegistrySetBuilder;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.enchantment.Enchantment;

public final class KSFFEnchantmentProvider {

    public static final RegistrySetBuilder DATA_BUILDER = new RegistrySetBuilder()
            .add(Registries.ENCHANTMENT, KSFFEnchantmentProvider::bootstrap);

    private static void bootstrap(BootstrapContext<Enchantment> context) {
        HolderGetter<Item> items = context.lookup(Registries.ITEM);
        HolderGetter<Enchantment> enchantments = context.lookup(Registries.ENCHANTMENT);
        HolderSet<Item> harpoons = items.getOrThrow(KSFFItemTags.HARPOONS);
        HolderSet<Enchantment> harpoonCatchExclusive =
                enchantments.getOrThrow(KSFFEnchantmentTags.HARPOON_CATCH_EXCLUSIVE);

        register(context, KSFFEnchantments.PLENTY_SCALE,
                KSFFEnchantmentBuilders.plentyScale(harpoons, harpoonCatchExclusive));
        register(context, KSFFEnchantments.FEAST_CATCH, KSFFEnchantmentBuilders.feastCatch(harpoons));
        register(context, KSFFEnchantments.QUICK_CAST, KSFFEnchantmentBuilders.quickCast(harpoons));
        register(context, KSFFEnchantments.SCALE_GUARD, KSFFEnchantmentBuilders.scaleGuard(harpoons));
        register(context, KSFFEnchantments.HOMING_HAUL, KSFFEnchantmentBuilders.homingHaul(harpoons));
        register(context, KSFFEnchantments.SCALE_BREAKER, KSFFEnchantmentBuilders.scaleBreaker(harpoons));
        register(context, KSFFEnchantments.TREASURE_SENSE,
                KSFFEnchantmentBuilders.treasureSense(harpoons, harpoonCatchExclusive));
    }

    private static void register(BootstrapContext<Enchantment> context, ResourceKey<Enchantment> key, Enchantment.Builder builder) {
        context.register(key, builder.build(key.location()));
    }
}
