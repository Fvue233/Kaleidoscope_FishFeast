package com.chinaex123.kaleidoscope_fish_feast.data;

import com.chinaex123.kaleidoscope_fish_feast.KaleidoscopeFishFeast;
import com.chinaex123.kaleidoscope_fish_feast.init.KSFFItems;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.neoforged.neoforge.client.model.generators.ItemModelBuilder;
import net.neoforged.neoforge.client.model.generators.ItemModelProvider;
import net.neoforged.neoforge.common.data.ExistingFileHelper;

public class ModItemModelsProvider extends ItemModelProvider {
    public ModItemModelsProvider(PackOutput output, ExistingFileHelper existingFileHelper) {
        super(output, KaleidoscopeFishFeast.MODID, existingFileHelper);
    }

    @Override
    protected void registerModels() {
        // ==================== 食材 ====================
        basicItem(KSFFItems.FISH_HEAD.get());
        basicItem(KSFFItems.FISH_MEAT.get());
        basicItem(KSFFItems.FISH_BONE.get());
        basicItem(KSFFItems.FISH_ROE.get());
        basicItem(KSFFItems.FISH_SKIN.get());
        basicItem(KSFFItems.FISH_OFFAL.get());
        basicItem(KSFFItems.FISH_BALL.get());

        // ==================== 待加工原料 ====================
        basicItem(KSFFItems.RAW_BLACK_BEAN_FISH_HEAD.get());
        basicItem(KSFFItems.RAW_CHOP_BELL_PEPPER_FISH_HEAD.get());
        basicItem(KSFFItems.RAW_FISH_SIU_MAI.get());
        basicItem(KSFFItems.RAW_VOIDSEEKER_BUN.get());
        basicItem(KSFFItems.RAW_SCALLION_STEAMED_FISH.get());
        basicItem(KSFFItems.RAW_STEAMED_EGG_WITH_FISH_ROE.get());

        // ==================== 小食与工具 ====================
        basicItem(KSFFItems.FISH_SIU_MAI.get());
        // frying_skimmer 使用手写分视角模型：手持 3D、物品栏 2D，不走 datagen
    }

    private void foodItem(Item item) {
        ResourceLocation key = BuiltInRegistries.ITEM.getKey(item);
        String itemName = key.getPath();
        ItemModelBuilder builder = withExistingParent(itemName, ResourceLocation.withDefaultNamespace("item/generated"));
        builder.texture("layer0", KaleidoscopeFishFeast.id("item/food/" + itemName));
    }
}
