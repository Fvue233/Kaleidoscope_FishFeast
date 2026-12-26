package com.chinaex123.kaleidoscope_fish_feast.crafting.recipe;

import com.chinaex123.kaleidoscope_fish_feast.init.KSFFRecipes;
import com.github.ysbbbbbb.kaleidoscopecookery.init.ModItems;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.NonNullList;
import net.minecraft.util.RandomSource;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.*;
import net.minecraft.world.level.Level;
import net.neoforged.neoforge.common.util.RecipeMatcher;

import java.util.ArrayList;
import java.util.List;

/**
 * 油炸配方。
 * <p>
 * 一锅使用 1 到 9 份原料，顺序不限。重复的原料需要分别投入。
 *
 * @param ingredients      每一份所需的原料（物品、标签或候选项）
 * @param result           主产物
 * @param oilCost          消耗的油量（mB，默认 50）
 * @param duration         从最后一次投料算起的总时长（刻）
 * @param requiresContainer 是否需要手持容器右键才能取出产物
 * @param container        所需容器（默认碗）
 * @param extraOutputs     概率额外产出列表
 */
public record KSFFFryingRecipe(
        List<Ingredient> ingredients,
        ItemStack result,
        int oilCost,
        int duration,
        boolean requiresContainer,
        Ingredient container,
        List<ChanceOutput> extraOutputs
) implements Recipe<KSFFFryingRecipe.Input> {

    public static final int MAX_INGREDIENTS = 9;
    public static final int CHECK_DELAY_TICKS = 40;

    public KSFFFryingRecipe {
        ingredients = List.copyOf(ingredients);
        if (ingredients.isEmpty() || ingredients.size() > MAX_INGREDIENTS) {
            throw new IllegalArgumentException("油炸配方需要 1 到 9 份原料");
        }
        extraOutputs = List.copyOf(extraOutputs);
    }

    /** 只传入本锅实际占用的原料槽。油和取餐容器单独处理。 */
    public record Input(List<ItemStack> items) implements RecipeInput {
        @Override
        public ItemStack getItem(int index) {
            return items.get(index);
        }

        @Override
        public int size() {
            return items.size();
        }
    }

    /** 概率额外产出。 */
    public record ChanceOutput(ItemStack stack, float chance) {
    }

    @Override
    public boolean matches(Input input, Level level) {
        if (input.size() != ingredients.size()) {
            return false;
        }
        for (ItemStack stack : input.items()) {
            if (stack.getCount() != 1 || !isValidIngredient(stack)) {
                return false;
            }
        }
        // 一一匹配，处理同一物品同时命中标签和指定物品的情况。
        return RecipeMatcher.findMatches(input.items(), ingredients) != null;
    }

    @Override
    public ItemStack assemble(Input input, HolderLookup.Provider registries) {
        return result.copy();
    }

    @Override
    public NonNullList<Ingredient> getIngredients() {
        return NonNullList.copyOf(ingredients);
    }

    @Override
    public boolean canCraftInDimensions(int width, int height) {
        return width * height >= ingredients.size();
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
        return KSFFRecipes.FRYING_TYPE.get();
    }

    public static boolean isValidIngredient(ItemStack stack) {
        return !stack.isEmpty() && !stack.is(ModItems.OIL.get());
    }

    public int totalTicks() {
        return Math.max(CHECK_DELAY_TICKS, duration);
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
