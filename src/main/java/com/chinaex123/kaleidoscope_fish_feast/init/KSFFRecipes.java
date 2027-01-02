package com.chinaex123.kaleidoscope_fish_feast.init;

import com.chinaex123.kaleidoscope_fish_feast.KaleidoscopeFishFeast;
import com.chinaex123.kaleidoscope_fish_feast.crafting.recipe.KSFFFryingRecipe;
import com.chinaex123.kaleidoscope_fish_feast.crafting.serializer.KSFFFryingRecipeSerializer;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.item.crafting.RecipeType;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;

public interface KSFFRecipes {
    DeferredRegister<RecipeType<?>> RECIPE_TYPES =
            DeferredRegister.create(Registries.RECIPE_TYPE, KaleidoscopeFishFeast.MODID);
    DeferredRegister<RecipeSerializer<?>> RECIPE_SERIALIZERS =
            DeferredRegister.create(Registries.RECIPE_SERIALIZER, KaleidoscopeFishFeast.MODID);

    /** 油炸 */
    ResourceLocation FRYING_ID = KaleidoscopeFishFeast.id("frying");

    RegistryObject<RecipeSerializer<KSFFFryingRecipe>> FRYING_SERIALIZER =
            RECIPE_SERIALIZERS.register("frying", KSFFFryingRecipeSerializer::new);

    RegistryObject<RecipeType<KSFFFryingRecipe>> FRYING_TYPE =
            RECIPE_TYPES.register("frying", () -> RecipeType.simple(FRYING_ID));

    static void register(IEventBus bus) {
        RECIPE_TYPES.register(bus);
        RECIPE_SERIALIZERS.register(bus);
    }
}
