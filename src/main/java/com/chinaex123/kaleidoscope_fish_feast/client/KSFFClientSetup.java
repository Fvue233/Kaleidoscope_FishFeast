package com.chinaex123.kaleidoscope_fish_feast.client;

import com.chinaex123.kaleidoscope_fish_feast.KaleidoscopeFishFeast;
import com.chinaex123.kaleidoscope_fish_feast.client.render.KSFFHarpoonItemRenderer;
import com.chinaex123.kaleidoscope_fish_feast.init.KSFFItems;
import net.minecraft.client.renderer.BlockEntityWithoutLevelRenderer;
import net.minecraft.client.renderer.item.ItemProperties;
import net.minecraft.client.renderer.item.ItemPropertyFunction;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.extensions.common.IClientItemExtensions;
import net.neoforged.neoforge.client.extensions.common.RegisterClientExtensionsEvent;
import org.jetbrains.annotations.Nullable;

@EventBusSubscriber(modid = KaleidoscopeFishFeast.MODID, value = Dist.CLIENT)
public final class KSFFClientSetup {

    private static final IClientItemExtensions HARPOON_EXTENSIONS = new IClientItemExtensions() {
        @Nullable
        private KSFFHarpoonItemRenderer renderer;

        @Override
        public BlockEntityWithoutLevelRenderer getCustomRenderer() {
            if (this.renderer == null) {
                this.renderer = new KSFFHarpoonItemRenderer();
            }
            return this.renderer;
        }
    };

    @SubscribeEvent
    public static void onRegisterClientExtensions(RegisterClientExtensionsEvent event) {
        event.registerItem(HARPOON_EXTENSIONS,
                KSFFItems.HARPOON.get(), KSFFItems.BLAZING_HARPOON.get(), KSFFItems.VOID_HARPOON.get());

        ItemPropertyFunction throwing = (stack, level, entity, seed) ->
                entity != null && entity.isUsingItem() && entity.getUseItem() == stack ? 1.0F : 0.0F;
        ResourceLocation key = ResourceLocation.withDefaultNamespace("throwing");
        for (Item item : new Item[]{KSFFItems.HARPOON.get(), KSFFItems.BLAZING_HARPOON.get(), KSFFItems.VOID_HARPOON.get()}) {
            ItemProperties.register(item, key, throwing);
        }
    }
}
