package com.chinaex123.kaleidoscope_fish_feast.data;

import com.chinaex123.kaleidoscope_fish_feast.KaleidoscopeFishFeast;
import com.chinaex123.kaleidoscope_fish_feast.init.KSFFItemTags;
import com.chinaex123.kaleidoscope_fish_feast.init.KSFFItems;
import com.li64.tide.data.TideTags;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.tags.ItemTagsProvider;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.ItemTags;
import net.minecraft.tags.TagEntry;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Block;
import net.neoforged.neoforge.common.Tags;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.concurrent.CompletableFuture;

public class ModItemTagsProvider extends ItemTagsProvider {
    public ModItemTagsProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider,
                               CompletableFuture<TagLookup<Block>> blockTags, @Nullable ExistingFileHelper existingFileHelper) {
        super(output, lookupProvider, blockTags, KaleidoscopeFishFeast.MODID, existingFileHelper);
    }

    @Override
    protected void addTags(HolderLookup.@NotNull Provider provider) {

        tag(KSFFItemTags.C_FISH_HEAD).add(KSFFItems.FISH_HEAD.get());
        tag(KSFFItemTags.C_FISH_MEAT).add(KSFFItems.FISH_MEAT.get());
        tag(KSFFItemTags.C_FISH_BONE)
                .add(KSFFItems.FISH_BONE.get())
                .add(TagEntry.element(ResourceLocation.fromNamespaceAndPath("tide", "fish_bone")));
        tag(KSFFItemTags.C_FISH_ROE).add(KSFFItems.FISH_ROE.get());
        tag(KSFFItemTags.C_FISH_SKIN).add(KSFFItems.FISH_SKIN.get());
        tag(KSFFItemTags.C_FISH_BALL).add(KSFFItems.FISH_BALL.get());
        tag(KSFFItemTags.WISHING_STAR_DROPS)
                .addTag(Tags.Items.ORES);
        tag(KSFFItemTags.HARPOONS)
                .add(KSFFItems.HARPOON.get())
                .add(KSFFItems.BLAZING_HARPOON.get())
                .add(KSFFItems.VOID_HARPOON.get());
        tag(ItemTags.TRIDENT_ENCHANTABLE)
                .add(KSFFItems.HARPOON.get())
                .add(KSFFItems.BLAZING_HARPOON.get())
                .add(KSFFItems.VOID_HARPOON.get());
        tag(ItemTags.DURABILITY_ENCHANTABLE)
                .add(KSFFItems.HARPOON.get())
                .add(KSFFItems.BLAZING_HARPOON.get())
                .add(KSFFItems.VOID_HARPOON.get());
        tag(Tags.Items.ENCHANTABLES)
                .add(KSFFItems.HARPOON.get())
                .add(KSFFItems.BLAZING_HARPOON.get())
                .add(KSFFItems.VOID_HARPOON.get());

        // ==================== Tide 钓鱼配件 ====================
        tag(TideTags.Items.HOOKS)
                .add(KSFFItems.AUTO_HOOK.get())
                .add(KSFFItems.TANDEM_HOOK.get())
                .add(KSFFItems.BARBED_HOOK.get());
        tag(TideTags.Items.BAIT_ITEMS).add(KSFFItems.CATERPILLAR_BAIT.get());

    }
}
