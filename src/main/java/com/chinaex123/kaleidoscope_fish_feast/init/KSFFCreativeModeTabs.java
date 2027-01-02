package com.chinaex123.kaleidoscope_fish_feast.init;

import com.chinaex123.kaleidoscope_fish_feast.KaleidoscopeFishFeast;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;

public interface KSFFCreativeModeTabs {
    DeferredRegister<CreativeModeTab> CREATIVE_MODE_TABS = DeferredRegister.create(Registries.CREATIVE_MODE_TAB, KaleidoscopeFishFeast.MODID);

    ResourceKey<CreativeModeTab> COOKERY_FOOD = ResourceKey.create(
            Registries.CREATIVE_MODE_TAB,
            ResourceLocation.fromNamespaceAndPath("kaleidoscope_cookery", "cookery_food"));

    RegistryObject<CreativeModeTab> FLORA_TAB =
            CREATIVE_MODE_TABS.register("flora", () -> CreativeModeTab.builder()
                    .icon(() -> new ItemStack(KSFFItems.FISH_BONE.get()))
                    .title(Component.translatable("itemGroup." + KaleidoscopeFishFeast.MODID))
                    .withTabsBefore(ResourceLocation.fromNamespaceAndPath("kaleidoscope_cookery", "cookery_main"))
                    .displayItems(KSFFCreativeSections::addItems)
                    .build());

    static void register(IEventBus bus) {
        CREATIVE_MODE_TABS.register(bus);
    }
}
