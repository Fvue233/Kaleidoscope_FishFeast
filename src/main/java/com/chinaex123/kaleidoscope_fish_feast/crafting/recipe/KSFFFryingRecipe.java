package com.chinaex123.kaleidoscope_fish_feast.crafting.recipe;

import com.chinaex123.kaleidoscope_fish_feast.init.KSFFRecipes;
import net.minecraft.core.HolderLookup;
import net.minecraft.util.RandomSource;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.*;
import net.minecraft.world.level.Level;

import java.util.ArrayList;
import java.util.List;

/**
 * 油炸配方。
 * <p>
 * 油炸锅中的单个原料在消耗指定油量并经过一定时长后转化为结果，
 * 可选要求手持容器右键取出，并可配置若干概率产出的额外物品。
 *
 * @param ingredient       所需原料（物品或标签）
 * @param result           主产物
 * @param oilCost          消耗的油量（mB，默认 50）
 * @param duration         油炸时长（刻）
 * @param requiresContainer 是否需要手持容器右键才能取出产物
 * @param container        所需容器（默认碗）
 * @param extraOutputs     概率额外产出列表
 */
public record KSFFFryingRecipe(
        Ingredient ingredient,
        ItemStack result,
        int oilCost,
        int duration,
        boolean requiresContainer,
        Ingredient container,
        List<ChanceOutput> extraOutputs
) implements Recipe<SingleRecipeInput> {

    /** 概率额外产出。 */
    public record ChanceOutput(ItemStack stack, float chance) {
    }

    @Override
    public boolean matches(SingleRecipeInput inv, Level level) {
        return ingredient.test(inv.getItem(0));
    }

    @Override
    public ItemStack assemble(SingleRecipeInput inv, HolderLookup.Provider registries) {
        return result.copy();
    }

    @Override
    public boolean canCraftInDimensions(int width, int height) {
        return true;
    }

    @Override
    public ItemStack getResultItem(HolderLookup.Provider registries) {
        return result;
    }

    @Override
    public RecipeSerializer<?> getSerializer() {
        return KSFFRecipes.FRYING_SERIALIZER.get();
    }

    @Override
    public RecipeType<?> getType() {
        return KSFFRecipes.FRYING_TYPE;
    }

    /** 判断原料是否匹配本配方。 */
    public boolean matchesIngredient(ItemStack stack) {
        return ingredient.test(stack);
    }

    /** 判断容器是否满足取出条件。 */
    public boolean matchesContainer(ItemStack stack) {
        return !requiresContainer || container.test(stack);
    }

    /** 按概率掷出额外产出。 */
    public List<ItemStack> rollExtraOutputs(RandomSource random) {
        List<ItemStack> drops = new ArrayList<>();
        for (ChanceOutput entry : extraOutputs) {
            if (entry.chance() >= 1.0F || (entry.chance() > 0.0F && random.nextFloat() < entry.chance())) {
                drops.add(entry.stack().copy());
            }
        }
        return drops;
    }
}
