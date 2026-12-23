package com.chinaex123.kaleidoscope_fish_feast.data;

import com.chinaex123.kaleidoscope_fish_feast.KaleidoscopeFishFeast;
import com.chinaex123.kaleidoscope_fish_feast.data.builder.KSFFFryingRecipeBuilder;
import com.chinaex123.kaleidoscope_fish_feast.init.KSFFItemTags;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;
import net.neoforged.neoforge.common.conditions.IConditionBuilder;

import java.util.concurrent.CompletableFuture;

/**
 * 本模组配方数据生成器。
 */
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

        KSFFFryingRecipeBuilder.builder()
                .setIngredient(KSFFItemTags.C_FISH_SKIN)
                .setResult(KaleidoscopeFishFeast.id("crispy_fish_skin"))
                .setOilCost(50)
                .setDuration(40)
                .addExtraOutput(KaleidoscopeFishFeast.id("fish_bone"), 0.25F)
                .save(output, KaleidoscopeFishFeast.id("frying/crispy_fish_skin"));

        KSFFFryingRecipeBuilder.builder()
                .setIngredient(KaleidoscopeFishFeast.id("fish_ball"))
                .setResult(KaleidoscopeFishFeast.id("golden_fish_balls"))
                .setOilCost(50)
                .setDuration(40)
                .setRequiresContainer(true)
                .setContainer(Ingredient.of(Items.BOWL))
                .save(output, KaleidoscopeFishFeast.id("frying/golden_fish_balls"));

        // 铁锭 → 绿宝石
        KSFFFryingRecipeBuilder.builder()
                .setIngredient(Ingredient.of(Items.IRON_INGOT))
                .setResult(new ItemStack(Items.EMERALD))
                .setRequiresContainer(true)
                .save(output, KaleidoscopeFishFeast.id("frying/iron_ingot"));

        // 煤炭 → 钻石
        KSFFFryingRecipeBuilder.builder()
                .setIngredient(Ingredient.of(Items.COAL))
                .setResult(new ItemStack(Items.DIAMOND))
                .setOilCost(100)
                .addExtraOutput(new ItemStack(Items.EMERALD), 0.25F)
                .save(output, KaleidoscopeFishFeast.id("frying/coal"));
    }
}
