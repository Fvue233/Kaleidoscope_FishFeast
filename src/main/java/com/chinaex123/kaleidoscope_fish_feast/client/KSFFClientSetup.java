package com.chinaex123.kaleidoscope_fish_feast.client;

import com.chinaex123.kaleidoscope_fish_feast.KaleidoscopeFishFeast;
import com.chinaex123.kaleidoscope_fish_feast.init.KSFFItems;
import net.minecraft.client.renderer.item.ItemProperties;
import net.minecraft.client.renderer.item.ItemPropertyFunction;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod.EventBusSubscriber;
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;

@EventBusSubscriber(modid = KaleidoscopeFishFeast.MODID, value = Dist.CLIENT, bus = EventBusSubscriber.Bus.MOD)
public final class KSFFClientSetup {

    @SubscribeEvent
    public static void onClientSetup(FMLClientSetupEvent event) {
        event.enqueueWork(() -> {
            ItemPropertyFunction throwing = (stack, level, entity, seed) ->
                    entity != null && entity.isUsingItem() && entity.getUseItem() == stack ? 1.0F : 0.0F;
            ResourceLocation key = ResourceLocation.fromNamespaceAndPath("minecraft", "throwing");
            for (Item item : new Item[]{KSFFItems.HARPOON.get(), KSFFItems.BLAZING_HARPOON.get(), KSFFItems.VOID_HARPOON.get()}) {
                ItemProperties.register(item, key, throwing);
            }
        });
    }
}
