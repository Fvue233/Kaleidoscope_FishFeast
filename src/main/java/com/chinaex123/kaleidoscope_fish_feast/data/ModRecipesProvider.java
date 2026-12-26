package com.chinaex123.kaleidoscope_fish_feast.data;

import com.chinaex123.kaleidoscope_fish_feast.KaleidoscopeFishFeast;
import com.chinaex123.kaleidoscope_fish_feast.data.builder.KSFFFryingRecipeBuilder;
import com.chinaex123.kaleidoscope_fish_feast.init.KSFFItemTags;
import com.github.ysbbbbbb.kaleidoscopecookery.KaleidoscopeCookery;
import com.github.ysbbbbbb.kaleidoscopecookery.init.tag.TagCommon;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;
import net.neoforged.neoforge.common.conditions.IConditionBuilder;

import java.util.concurrent.CompletableFuture;

public class ModRecipesProvider extends RecipeProvider implements IConditionBuilder {

    public ModRecipesProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> registries) {
        super(output, registries);
    }

    @Override
    public void buildRecipes(RecipeOutput output) {
//        modRecipes(output);
        FryingRecipes(output);
    }

    /** 油炸配方 */
    private void FryingRecipes(RecipeOutput output) {
        /*
        KSFFFryingRecipeBuilder.builder()
                .setIngredient(KSFFItemTags.C_FISH_SKIN)
                .setIngredient(KSFFItemTags.C_FISH_SKIN)
                .setIngredient(KSFFItemTags.C_FISH_SKIN)
                .setIngredient(KSFFItemTags.C_FISH_SKIN)
                .setIngredient(TagCommon.FLOUR)
                .setIngredient(TagCommon.CROPS_CHILI_PEPPER)
                .setResult(KaleidoscopeFishFeast.id("crispy_fish_skin"))
                .setOilCost(100)
                .setDuration(40)
                .addExtraOutput(KaleidoscopeFishFeast.id("fish_bone"), 0.25F)
                .save(output, KaleidoscopeFishFeast.id("frying/crispy_fish_skin"));

        KSFFFryingRecipeBuilder.builder()
                .setIngredient(KaleidoscopeFishFeast.id("fish_ball"))
                .setIngredient(KaleidoscopeFishFeast.id("fish_ball"))
                .setIngredient(KaleidoscopeFishFeast.id("fish_ball"))
                .setIngredient(KaleidoscopeFishFeast.id("fish_ball"))
                .setIngredient(TagCommon.FLOUR)
                .setIngredient(TagCommon.VEGETABLES_LETTUCE)
                .setResult(KaleidoscopeFishFeast.id("golden_fish_balls"))
                .setOilCost(100)
                .setDuration(40)
                .setRequiresContainer(true)
                .setContainer(Ingredient.of(Items.BOWL))
                .save(output, KaleidoscopeFishFeast.id("frying/golden_fish_balls"));

        KSFFFryingRecipeBuilder.builder()
                .setIngredient(KSFFItemTags.C_FISH_BONE)
                .setIngredient(KSFFItemTags.C_FISH_BONE)
                .setIngredient(KSFFItemTags.C_FISH_BONE)
                .setIngredient(KSFFItemTags.C_FISH_BONE)
                .setIngredient(TagCommon.FLOUR)
                .setIngredient(TagCommon.CROPS_CHILI_PEPPER)
                .setIngredient(TagCommon.CROPS_CHILI_PEPPER)
                .setResult(KaleidoscopeFishFeast.id("salt_pepper_fish_bones"))
                .setOilCost(100)
                .setDuration(40)
                .setRequiresContainer(true)
                .setContainer(Ingredient.of(Items.BOWL))
                .save(output, KaleidoscopeFishFeast.id("frying/salt_pepper_fish_bones"));

        KSFFFryingRecipeBuilder.builder()
                .setIngredient(Ingredient.of(Items.POTATO))
                .setIngredient(Ingredient.of(Items.POTATO))
                .setIngredient(KSFFItemTags.C_FISH_MEAT)
                .setIngredient(KSFFItemTags.C_FISH_MEAT)
                .setIngredient(TagCommon.FLOUR)
                .setIngredient(Ingredient.of(Items.EGG))
                .setResult(KaleidoscopeFishFeast.id("potato_fish_cakes"))
                .setOilCost(100)
                .setDuration(40)
                .setRequiresContainer(true)
                .setContainer(Ingredient.of(Items.BOWL))
                .save(output, KaleidoscopeFishFeast.id("frying/potato_fish_cakes"));

        KSFFFryingRecipeBuilder.builder()
                .setIngredient(Ingredient.of(Items.CARROT))
                .setIngredient(Ingredient.of(Items.CARROT))
                .setIngredient(KSFFItemTags.C_FISH_MEAT)
                .setIngredient(KSFFItemTags.C_FISH_MEAT)
                .setIngredient(TagCommon.FLOUR)
                .setIngredient(Ingredient.of(Items.EGG))
                .setResult(KaleidoscopeFishFeast.id("fish_tempura"))
                .setOilCost(100)
                .setDuration(40)
                .setRequiresContainer(true)
                .setContainer(Ingredient.of(Items.BOWL))
                .save(output, KaleidoscopeFishFeast.id("frying/fish_tempura"));
    */
    }
}
