package com.chinaex123.kaleidoscope_fish_feast.data;

import com.chinaex123.kaleidoscope_fish_feast.KaleidoscopeFishFeast;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.DataGenerator;
import net.minecraft.data.PackOutput;
import net.minecraft.data.tags.TagsProvider;
import net.minecraftforge.common.data.ExistingFileHelper;
import net.minecraftforge.data.event.GatherDataEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

import java.util.concurrent.CompletableFuture;

@Mod.EventBusSubscriber(modid = KaleidoscopeFishFeast.MODID, bus = Mod.EventBusSubscriber.Bus.MOD)
public class ModDataGenerator {
    @SubscribeEvent
    public static void gatherData(GatherDataEvent event) {
        DataGenerator generator = event.getGenerator();
        PackOutput output = generator.getPackOutput();
        ExistingFileHelper existing = event.getExistingFileHelper();
        CompletableFuture<HolderLookup.Provider> lookup = event.getLookupProvider();
        generator.addProvider(event.includeClient(), new ModItemModelsProvider(output, existing));
        generator.addProvider(event.includeServer(), new ModRecipesProvider(output, lookup));
        generator.addProvider(event.includeServer(), new ModItemTagsProvider(output, lookup,
                CompletableFuture.completedFuture(TagsProvider.TagLookup.empty()), existing));
        generator.addProvider(event.includeServer(), new ModEnchantmentTagsProvider(output, lookup, existing));
    }
}