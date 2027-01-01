package com.chinaex123.kaleidoscope_fish_feast;

import com.chinaex123.kaleidoscope_fish_feast.config.KSFFClientConfig;
import com.chinaex123.kaleidoscope_fish_feast.config.KSFFServerConfig;
import com.chinaex123.kaleidoscope_fish_feast.event.KSFFEffectEvents;
import com.chinaex123.kaleidoscope_fish_feast.event.KSFFHarpoonEnchantmentEvents;
import com.chinaex123.kaleidoscope_fish_feast.init.*;
import com.mojang.logging.LogUtils;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.neoforge.common.NeoForge;
import org.slf4j.Logger;

@Mod(KaleidoscopeFishFeast.MODID)
public class KaleidoscopeFishFeast {
    public static final String MODID = "kaleidoscope_fish_feast";
    public static final Logger LOGGER = LogUtils.getLogger();

    public KaleidoscopeFishFeast(IEventBus modEventBus, ModContainer modContainer) {
        modContainer.registerConfig(ModConfig.Type.CLIENT, KSFFClientConfig.SPEC);
        modContainer.registerConfig(ModConfig.Type.SERVER, KSFFServerConfig.SPEC);
        KSFFItems.register(modEventBus);
        KSFFBlocks.register(modEventBus);
        KSFFEntityTypes.register(modEventBus);
        KSFFCreativeModeTabs.register(modEventBus);
        KSFFRecipes.register(modEventBus);
        KSFFEffect.register(modEventBus);
        NeoForge.EVENT_BUS.register(KSFFEffectEvents.class);
        NeoForge.EVENT_BUS.register(KSFFHarpoonEnchantmentEvents.class);
    }

    public static ResourceLocation id(String name) {
        return ResourceLocation.fromNamespaceAndPath(MODID, name);
    }
}
