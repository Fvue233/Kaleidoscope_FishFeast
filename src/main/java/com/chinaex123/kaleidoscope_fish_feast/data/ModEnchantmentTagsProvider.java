package com.chinaex123.kaleidoscope_fish_feast.data;

import com.chinaex123.kaleidoscope_fish_feast.KaleidoscopeFishFeast;
import com.chinaex123.kaleidoscope_fish_feast.init.KSFFEnchantmentTags;
import com.chinaex123.kaleidoscope_fish_feast.init.KSFFEnchantments;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.tags.EnchantmentTagsProvider;
import net.minecraft.tags.EnchantmentTags;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import org.jetbrains.annotations.Nullable;

import java.util.concurrent.CompletableFuture;

public class ModEnchantmentTagsProvider extends EnchantmentTagsProvider {
    public ModEnchantmentTagsProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider,
                                      @Nullable ExistingFileHelper existingFileHelper) {
        super(output, lookupProvider, KaleidoscopeFishFeast.MODID, existingFileHelper);
    }

    @Override
    protected void addTags(HolderLookup.Provider provider) {
        tag(EnchantmentTags.IN_ENCHANTING_TABLE)
                .add(KSFFEnchantments.PLENTY_SCALE)
                .add(KSFFEnchantments.FEAST_CATCH)
                .add(KSFFEnchantments.QUICK_CAST)
                .add(KSFFEnchantments.SCALE_GUARD)
                .add(KSFFEnchantments.HOMING_HAUL)
                .add(KSFFEnchantments.SCALE_BREAKER)
                .add(KSFFEnchantments.TREASURE_SENSE);
        tag(EnchantmentTags.NON_TREASURE)
                .add(KSFFEnchantments.PLENTY_SCALE)
                .add(KSFFEnchantments.FEAST_CATCH)
                .add(KSFFEnchantments.QUICK_CAST)
                .add(KSFFEnchantments.SCALE_GUARD)
                .add(KSFFEnchantments.HOMING_HAUL)
                .add(KSFFEnchantments.SCALE_BREAKER)
                .add(KSFFEnchantments.TREASURE_SENSE);
        tag(EnchantmentTags.TRADEABLE)
                .add(KSFFEnchantments.PLENTY_SCALE)
                .add(KSFFEnchantments.FEAST_CATCH)
                .add(KSFFEnchantments.QUICK_CAST)
                .add(KSFFEnchantments.SCALE_GUARD)
                .add(KSFFEnchantments.HOMING_HAUL)
                .add(KSFFEnchantments.SCALE_BREAKER)
                .add(KSFFEnchantments.TREASURE_SENSE);
        tag(EnchantmentTags.ON_RANDOM_LOOT)
                .add(KSFFEnchantments.PLENTY_SCALE)
                .add(KSFFEnchantments.FEAST_CATCH)
                .add(KSFFEnchantments.QUICK_CAST)
                .add(KSFFEnchantments.SCALE_GUARD)
                .add(KSFFEnchantments.HOMING_HAUL)
                .add(KSFFEnchantments.SCALE_BREAKER)
                .add(KSFFEnchantments.TREASURE_SENSE);
        tag(KSFFEnchantmentTags.HARPOON_CATCH_EXCLUSIVE)
                .add(KSFFEnchantments.PLENTY_SCALE)
                .add(KSFFEnchantments.TREASURE_SENSE);
    }
}
