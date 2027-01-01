package com.chinaex123.kaleidoscope_fish_feast.init;

import com.chinaex123.kaleidoscope_fish_feast.KaleidoscopeFishFeast;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.enchantment.Enchantment;

public interface KSFFEnchantmentTags {

    /** 丰鳞与寻宝互斥 */
    TagKey<Enchantment> HARPOON_CATCH_EXCLUSIVE = TagKey.create(
            Registries.ENCHANTMENT, KaleidoscopeFishFeast.id("exclusive_set/harpoon_catch"));
}
