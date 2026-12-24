package com.chinaex123.kaleidoscope_fish_feast;

import com.chinaex123.kaleidoscope_fish_feast.config.KSFFClientConfig;
import com.chinaex123.kaleidoscope_fish_feast.init.KSFFBlocks;
import com.chinaex123.kaleidoscope_fish_feast.init.KSFFCreativeModeTabs;
import com.chinaex123.kaleidoscope_fish_feast.init.KSFFItems;
import com.chinaex123.kaleidoscope_fish_feast.init.KSFFRecipes;
import com.mojang.logging.LogUtils;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.config.ModConfig;
import org.slf4j.Logger;

@Mod(KaleidoscopeFishFeast.MODID)
public class KaleidoscopeFishFeast {
    public static final String MODID = "kaleidoscope_fish_feast";
    public static final Logger LOGGER = LogUtils.getLogger();

    public KaleidoscopeFishFeast(IEventBus modEventBus, ModContainer modContainer) {
        modContainer.registerConfig(ModConfig.Type.CLIENT, KSFFClientConfig.SPEC);

        KSFFItems.register(modEventBus);
        KSFFBlocks.register(modEventBus);
        KSFFCreativeModeTabs.register(modEventBus);
        KSFFRecipes.register(modEventBus);
    }

    public static ResourceLocation id(String name) {
        return ResourceLocation.fromNamespaceAndPath(MODID, name);
    }
}
