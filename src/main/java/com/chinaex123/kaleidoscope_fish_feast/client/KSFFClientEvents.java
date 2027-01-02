package com.chinaex123.kaleidoscope_fish_feast.client;

import com.chinaex123.kaleidoscope_fish_feast.KaleidoscopeFishFeast;
import com.chinaex123.kaleidoscope_fish_feast.client.hud.KSFFDeepFryerOverlay;
import com.chinaex123.kaleidoscope_fish_feast.client.model.KSFFHarpoonProjectileModel;
import com.chinaex123.kaleidoscope_fish_feast.client.render.KSFFDeepFryerRenderer;
import com.chinaex123.kaleidoscope_fish_feast.client.render.KSFFHarpoonRenderer;
import com.chinaex123.kaleidoscope_fish_feast.init.KSFFBlockEntityTypes;
import com.chinaex123.kaleidoscope_fish_feast.init.KSFFEntityTypes;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.EntityRenderersEvent;
import net.minecraftforge.client.event.RenderGuiEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod.EventBusSubscriber;

@EventBusSubscriber(modid = KaleidoscopeFishFeast.MODID, value = Dist.CLIENT, bus = EventBusSubscriber.Bus.MOD)
public final class KSFFClientEvents {

    @SubscribeEvent
    public static void onRegisterLayerDefinitions(EntityRenderersEvent.RegisterLayerDefinitions event) {
        event.registerLayerDefinition(KSFFHarpoonProjectileModel.LAYER_LOCATION, KSFFHarpoonProjectileModel::createBodyLayer);
    }

    @SubscribeEvent
    public static void onRegisterRenderers(EntityRenderersEvent.RegisterRenderers event) {
        event.registerBlockEntityRenderer(KSFFBlockEntityTypes.DEEP_FRYER.get(), KSFFDeepFryerRenderer::new);
        event.registerEntityRenderer(KSFFEntityTypes.HARPOON.get(), KSFFHarpoonRenderer::new);
    }

    @EventBusSubscriber(modid = KaleidoscopeFishFeast.MODID, value = Dist.CLIENT, bus = EventBusSubscriber.Bus.FORGE)
    public static final class GuiEvents {
        @SubscribeEvent
        public static void onRenderGui(RenderGuiEvent.Post event) {
            KSFFDeepFryerOverlay.render(event.getGuiGraphics(), event.getPartialTick());
        }
    }
}
