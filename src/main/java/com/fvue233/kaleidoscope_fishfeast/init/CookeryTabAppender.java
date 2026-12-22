package com.fvue233.kaleidoscope_fishfeast.init;

import com.fvue233.kaleidoscope_fishfeast.KaleidoscopeFishFeast;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.CreativeModeTab;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;

/**
 * 把鱼类食材追加到 KaleidoscopeCookery 的食物创造物品栏。
 * 前置模组会把 FOOD_DATA_MAP 中的菜品自动加入该物品栏，这里只补充食材与工具。
 */
@EventBusSubscriber(modid = KaleidoscopeFishFeast.MODID)
public final class CookeryTabAppender {
    private static final ResourceKey<CreativeModeTab> COOKERY_FOOD = ResourceKey.create(
            Registries.CREATIVE_MODE_TAB,
            ResourceLocation.fromNamespaceAndPath("kaleidoscope_cookery", "cookery_food"));

    @SubscribeEvent
    public static void onBuildContents(BuildCreativeModeTabContentsEvent event) {
        if (COOKERY_FOOD.equals(event.getTabKey())) {
            ModItems.MATERIALS.forEach(item -> event.accept(item.get()));
        }
    }

    private CookeryTabAppender() {
    }
}
