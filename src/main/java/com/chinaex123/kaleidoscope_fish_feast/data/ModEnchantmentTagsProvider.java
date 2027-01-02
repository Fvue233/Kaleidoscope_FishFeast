package com.chinaex123.kaleidoscope_fish_feast.data;

import com.chinaex123.kaleidoscope_fish_feast.KaleidoscopeFishFeast;
import com.chinaex123.kaleidoscope_fish_feast.init.KSFFEnchantmentTags;
import com.chinaex123.kaleidoscope_fish_feast.init.KSFFEnchantments;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.PackOutput;
import net.minecraft.data.tags.TagsProvider;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraftforge.common.data.ExistingFileHelper;
import org.jetbrains.annotations.Nullable;
import java.util.concurrent.CompletableFuture;

public class ModEnchantmentTagsProvider extends TagsProvider<Enchantment> {
    public ModEnchantmentTagsProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> lookup,
                                      @Nullable ExistingFileHelper existing) {
        super(output, Registries.ENCHANTMENT, lookup, KaleidoscopeFishFeast.MODID, existing);
    }
    @Override protected void addTags(HolderLookup.Provider provider) {
        tag(KSFFEnchantmentTags.HARPOON_CATCH_EXCLUSIVE)
                .add(KSFFEnchantments.PLENTY_SCALE.getKey())
                .add(KSFFEnchantments.TREASURE_SENSE.getKey());
    }
}