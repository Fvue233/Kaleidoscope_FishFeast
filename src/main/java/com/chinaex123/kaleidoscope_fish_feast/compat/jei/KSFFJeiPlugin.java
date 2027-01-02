package com.chinaex123.kaleidoscope_fish_feast.compat.jei;

import com.chinaex123.kaleidoscope_fish_feast.KaleidoscopeFishFeast;
import com.chinaex123.kaleidoscope_fish_feast.compat.jei.category.KSFFFryingRecipeCategory;
import com.chinaex123.kaleidoscope_fish_feast.init.KSFFItems;
import mezz.jei.api.IModPlugin;
import mezz.jei.api.JeiPlugin;
import mezz.jei.api.registration.IRecipeCatalystRegistration;
import mezz.jei.api.registration.IRecipeCategoryRegistration;
import mezz.jei.api.registration.IRecipeRegistration;
import net.minecraft.resources.ResourceLocation;

@JeiPlugin
public class KSFFJeiPlugin implements IModPlugin {

    private static final ResourceLocation UID = KaleidoscopeFishFeast.id("jei");

    @Override
    public void registerCategories(IRecipeCategoryRegistration registration) {
        registration.addRecipeCategories(new KSFFFryingRecipeCategory(registration.getJeiHelpers().getGuiHelper()));
    }

    @Override
    public void registerRecipes(IRecipeRegistration registration) {
        registration.addRecipes(KSFFFryingRecipeCategory.TYPE, KSFFFryingRecipeCategory.getRecipes());
    }

    @Override
    public void registerRecipeCatalysts(IRecipeCatalystRegistration registration) {
        registration.addRecipeCatalyst(KSFFItems.DEEP_FRYER.get(), KSFFFryingRecipeCategory.TYPE);
        registration.addRecipeCatalyst(KSFFItems.FRYING_SKIMMER.get(), KSFFFryingRecipeCategory.TYPE);
    }

    @Override
    public ResourceLocation getPluginUid() {
        return UID;
    }
}
