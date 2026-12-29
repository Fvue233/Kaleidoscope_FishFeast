package com.chinaex123.kaleidoscope_fish_feast.init;

import com.chinaex123.kaleidoscope_fish_feast.KaleidoscopeFishFeast;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public interface KSFFCreativeModeTabs {
    DeferredRegister<CreativeModeTab> CREATIVE_MODE_TABS = DeferredRegister.create(Registries.CREATIVE_MODE_TAB, KaleidoscopeFishFeast.MODID);

    ResourceKey<CreativeModeTab> COOKERY_FOOD = ResourceKey.create(
            Registries.CREATIVE_MODE_TAB,
            ResourceLocation.fromNamespaceAndPath("kaleidoscope_cookery", "cookery_food"));

    DeferredHolder<CreativeModeTab, CreativeModeTab> FLORA_TAB =
            CREATIVE_MODE_TABS.register("flora", () -> CreativeModeTab.builder()
                    .icon(() -> new ItemStack(KSFFItems.FISH_BONE.get()))
                    .title(Component.translatable("itemGroup." + KaleidoscopeFishFeast.MODID))
                    .withTabsBefore(ResourceLocation.fromNamespaceAndPath("kaleidoscope_cookery", "cookery_main"))
                    .displayItems((parameters, output) -> KSFFCreativeSections.addItems(output))
                    .build());

    private static void onBuildCreativeModeTabContents(BuildCreativeModeTabContentsEvent event) {
        if (COOKERY_FOOD.equals(event.getTabKey())) {
            // ==================== 食材与工具 ====================
            event.accept(KSFFItems.FISH_HEAD.get());
            event.accept(KSFFItems.FISH_MEAT.get());
            event.accept(KSFFItems.FISH_BONE.get());
            event.accept(KSFFItems.FISH_ROE.get());
            event.accept(KSFFItems.FISH_SKIN.get());
            event.accept(KSFFItems.FISH_OFFAL.get());
            event.accept(KSFFItems.FISH_BALL.get());
            event.accept(KSFFItems.STARFISH_ROE.get());
            event.accept(KSFFItems.PENTAPUS_ARM.get());
            event.accept(KSFFItems.JELLYFISH_RIBBONS.get());
            event.accept(KSFFItems.CONCH_MEAT.get());
            event.accept(KSFFItems.RAW_BLACK_BEAN_FISH_HEAD.get());
            event.accept(KSFFItems.RAW_CHOP_BELL_PEPPER_FISH_HEAD.get());
            event.accept(KSFFItems.RAW_FISH_SIU_MAI.get());
            event.accept(KSFFItems.RAW_VOIDSEEKER_BUN.get());
            event.accept(KSFFItems.RAW_SCALLION_STEAMED_FISH.get());
            event.accept(KSFFItems.RAW_STEAMED_EGG_WITH_FISH_ROE.get());
            event.accept(KSFFItems.RAW_STARFISH_ROE_CUSTARD.get());
            event.accept(KSFFItems.BEDROCK_BUG_SKEWER.get());
            event.accept(KSFFItems.INCANDESCENT_LARVA_SKEWER.get());
            event.accept(KSFFItems.CANDIED_BEDROCK_BUG_SKEWER.get());
            event.accept(KSFFItems.CANDIED_INCANDESCENT_LARVA_SKEWER.get());
            event.accept(KSFFItems.FRYING_SKIMMER.get());
            event.accept(KSFFItems.DEEP_FRYER.get());

            // ==================== 传统鱼宴 ====================
            event.accept(KSFFItems.SWEET_SOUR_FISH.get());
            event.accept(KSFFItems.CHOP_BELL_PEPPER_FISH_HEAD.get());
            event.accept(KSFFItems.FILLETS_BOILED_IN_HOT_CHILI_OIL.get());
            event.accept(KSFFItems.SPICY_SOUR_FISH_HEAD_POT_SOUP.get());
            event.accept(KSFFItems.BLACK_BEAN_FISH_HEAD.get());
            event.accept(KSFFItems.SCALLION_STEAMED_FISH.get());
            event.accept(KSFFItems.WINE_SAUCE_FILLET.get());
            event.accept(KSFFItems.SONG_SAO_FISH_SOUP.get());
            event.accept(KSFFItems.FUZHOU_FISH_BALL_SOUP.get());
            event.accept(KSFFItems.FISH_BONE_CONGEE.get());
            event.accept(KSFFItems.SHUNDE_FISH_SKIN.get());
            event.accept(KSFFItems.CRISPY_FISH_SKIN.get());
            event.accept(KSFFItems.FISH_TEMPURA.get());
            event.accept(KSFFItems.SALT_PEPPER_FISH_BONES.get());
            event.accept(KSFFItems.GOLDEN_FISH_BALLS.get());
            event.accept(KSFFItems.PICKLED_PEPPER_FISH_OFFAL.get());

            // ==================== 第二批 ====================
            event.accept(KSFFItems.SQUIRREL_MANDARIN_FISH.get());
            event.accept(KSFFItems.LIME_SEARED_SALMON.get());
            event.accept(KSFFItems.NORI_COD_ROLLS.get());
            event.accept(KSFFItems.KABAYAKI_EEL_RICE.get());
            event.accept(KSFFItems.TOMATO_SOLE_FILLET.get());
            event.accept(KSFFItems.STEAMED_EGG_WITH_FISH_ROE.get());
            event.accept(KSFFItems.CRUCIAN_CARP_TOFU_SOUP.get());

            // ==================== 第三批 ====================
            event.accept(KSFFItems.HONEY_GLAZED_COD.get());
            event.accept(KSFFItems.TWIN_PEPPER_FISH.get());
            event.accept(KSFFItems.ROE_RICE_BALLS.get());
            event.accept(KSFFItems.SALMON_NIGIRI.get());
            event.accept(KSFFItems.FISH_BALL_NOODLES.get());
            event.accept(KSFFItems.POTATO_FISH_CAKES.get());
            event.accept(KSFFItems.MUSHROOM_FISH_POT.get());
            event.accept(KSFFItems.GRILLED_FISH_SKEWERS.get());
            event.accept(KSFFItems.ROE_FRIED_RICE.get());
            event.accept(KSFFItems.LETTUCE_FISH_WRAPS.get());
            event.accept(KSFFItems.FISH_SIU_MAI.get());
            event.accept(KSFFItems.FISH_SIU_MAI_PLATE.get());

            // ==================== 联动 ====================
            event.accept(KSFFItems.SAUERKRAUT_FISH.get());
            event.accept(KSFFItems.SUGAR_GLAZED_STARFISH.get());
            event.accept(KSFFItems.STARFISH_ROE_CUSTARD.get());
            event.accept(KSFFItems.TERIYAKI_PENTAPUS.get());
            event.accept(KSFFItems.TAKOYAKI.get());
            event.accept(KSFFItems.ICED_JELLYFISH_RIBBONS.get());
            event.accept(KSFFItems.LUMINOUS_JELLYFISH_JELLY.get());
            event.accept(KSFFItems.YOLK_BAKED_CONCH.get());
            event.accept(KSFFItems.CONCH_FISH_SOUP.get());
            event.accept(KSFFItems.PENTAPUS_JELLYFISH_PLATTER.get());

            // ==================== 传说鱼宴 ====================
            event.accept(KSFFItems.DRAGON_PEARL_BANQUET.get());
            event.accept(KSFFItems.PUPFISH_CRYSTAL_ASPIC.get());
            event.accept(KSFFItems.MIDAS_CHRYSANTHEMUM.get());
            event.accept(KSFFItems.ALPHA_PRESSED_SUSHI.get());
            event.accept(KSFFItems.COELACANTH_CLAYPOT.get());
            event.accept(KSFFItems.VOIDSEEKER_BUN.get());
            event.accept(KSFFItems.VOIDSEEKER_BUN_PLATE.get());
        }
    }

    static void register(IEventBus bus) {
        CREATIVE_MODE_TABS.register(bus);
        bus.addListener(KSFFCreativeModeTabs::onBuildCreativeModeTabContents);
    }
}
