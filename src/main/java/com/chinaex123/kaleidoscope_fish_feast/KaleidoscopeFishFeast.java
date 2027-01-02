package com.chinaex123.kaleidoscope_fish_feast;

import com.chinaex123.kaleidoscope_fish_feast.config.KSFFClientConfig;
import com.chinaex123.kaleidoscope_fish_feast.config.KSFFServerConfig;
import com.chinaex123.kaleidoscope_fish_feast.event.KSFFEffectEvents;
import com.chinaex123.kaleidoscope_fish_feast.event.KSFFHarpoonEnchantmentEvents;
import com.chinaex123.kaleidoscope_fish_feast.init.*;
import com.chinaex123.kaleidoscope_fish_feast.item.HarpoonItem;
import com.mojang.logging.LogUtils;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.config.ModConfig;
import net.minecraftforge.common.MinecraftForge;
import org.slf4j.Logger;

@Mod(KaleidoscopeFishFeast.MODID)
public class KaleidoscopeFishFeast {
    public static final String MODID = "kaleidoscope_fish_feast";
    public static final Logger LOGGER = LogUtils.getLogger();

    public KaleidoscopeFishFeast(FMLJavaModLoadingContext context) {
        IEventBus modEventBus = context.getModEventBus();
        context.registerConfig(ModConfig.Type.CLIENT, KSFFClientConfig.SPEC);
        context.registerConfig(ModConfig.Type.SERVER, KSFFServerConfig.SPEC);
        KSFFItems.register(modEventBus);
        KSFFBlocks.register(modEventBus);
        KSFFEntityTypes.register(modEventBus);
        KSFFCreativeModeTabs.register(modEventBus);
        KSFFRecipes.register(modEventBus);
        KSFFEffect.register(modEventBus);
        KSFFEnchantments.register(modEventBus);
        modEventBus.addListener((FMLCommonSetupEvent event) -> event.enqueueWork(() -> {
            HarpoonItem.registerDispenserBehavior(KSFFItems.HARPOON.get());
            HarpoonItem.registerDispenserBehavior(KSFFItems.BLAZING_HARPOON.get());
            HarpoonItem.registerDispenserBehavior(KSFFItems.VOID_HARPOON.get());
        }));
        MinecraftForge.EVENT_BUS.register(KSFFEffectEvents.class);
        MinecraftForge.EVENT_BUS.register(KSFFHarpoonEnchantmentEvents.class);
    }

    public static ResourceLocation id(String name) {
        return ResourceLocation.fromNamespaceAndPath(MODID, name);
    }
}
