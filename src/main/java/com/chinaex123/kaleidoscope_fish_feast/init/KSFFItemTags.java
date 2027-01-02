package com.chinaex123.kaleidoscope_fish_feast.init;

import com.chinaex123.kaleidoscope_fish_feast.KaleidoscopeFishFeast;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;

public interface KSFFItemTags {

    // ==================== 模组本体 ====================
    /** 许愿星掉落池 */
    TagKey<Item> WISHING_STAR_DROPS = modTag("wishing_star_drops");
    /** 鱼叉类物品 */
    TagKey<Item> HARPOONS = modTag("harpoons");

    // ==================== neoforge ====================
    /** 鱼头 */
    TagKey<Item> C_FISH_HEAD = neoforgeItemTag("fish_head");
    /** 鱼肉 */
    TagKey<Item> C_FISH_MEAT = neoforgeItemTag("fish_meat");
    /** 鱼骨 */
    TagKey<Item> C_FISH_BONE = neoforgeItemTag("fish_bone");
    /** 鱼籽 */
    TagKey<Item> C_FISH_ROE = neoforgeItemTag("fish_roe");
    /** 鱼皮 */
    TagKey<Item> C_FISH_SKIN = neoforgeItemTag("fish_skin");
    /** 鱼丸 */
    TagKey<Item> C_FISH_BALL = neoforgeItemTag("fish_ball");

    private static TagKey<Item> modTag(String name) {
        return TagKey.create(Registries.ITEM, KaleidoscopeFishFeast.id(name));
    }

    private static TagKey<Item> neoforgeItemTag(String name) {
        return TagKey.create(Registries.ITEM, ResourceLocation.fromNamespaceAndPath("c", name));
    }

    private static TagKey<Item> dietItemTag(String name) {
        return TagKey.create(Registries.ITEM, ResourceLocation.fromNamespaceAndPath("diet", name));
    }
}
