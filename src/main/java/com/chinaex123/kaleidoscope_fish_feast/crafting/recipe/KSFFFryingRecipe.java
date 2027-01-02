package com.chinaex123.kaleidoscope_fish_feast.crafting.recipe;

import com.chinaex123.kaleidoscope_fish_feast.init.KSFFRecipes;
import com.github.ysbbbbbb.kaleidoscopecookery.init.ModItems;
import net.minecraft.core.NonNullList;
import net.minecraft.core.RegistryAccess;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.RandomSource;
import net.minecraft.world.Container;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.item.crafting.RecipeType;
import net.minecraft.world.level.Level;
import net.minecraftforge.common.util.RecipeMatcher;

import java.util.ArrayList;
import java.util.List;

public record KSFFFryingRecipe(ResourceLocation id, List<Ingredient> ingredients, ItemStack result,
                               int oilCost, int duration, boolean requiresContainer, Ingredient container,
                               List<ChanceOutput> extraOutputs) implements Recipe<KSFFFryingRecipe.Input> {
    public static final int MAX_INGREDIENTS = 9;
    public static final int CHECK_DELAY_TICKS = 40;

    public KSFFFryingRecipe {
        ingredients = List.copyOf(ingredients);
        if (ingredients.isEmpty() || ingredients.size() > MAX_INGREDIENTS) {
            throw new IllegalArgumentException("油炸配方需要 1 到 9 份原料");
        }
        extraOutputs = List.copyOf(extraOutputs);
    }

    public record Input(List<ItemStack> items) implements Container {
        public Input {
            items = new ArrayList<>(items);
        }

        public int size() {
            return items.size();
        }

        @Override
        public int getContainerSize() {
            return items.size();
        }

        @Override
        public ItemStack getItem(int index) {
            return items.get(index);
        }

        @Override
        public boolean isEmpty() {
            return items.stream().allMatch(ItemStack::isEmpty);
        }

        @Override
        public ItemStack removeItem(int index, int count) {
            return items.get(index).split(count);
        }

        @Override
        public ItemStack removeItemNoUpdate(int index) {
            return items.set(index, ItemStack.EMPTY);
        }

        @Override
        public void setItem(int index, ItemStack stack) {
            items.set(index, stack);
        }

        @Override
        public void setChanged() { /* Recipe input is a detached snapshot. */ }

        @Override
        public boolean stillValid(Player player) {
            return true;
        }

        @Override
        public void clearContent() {
            items.replaceAll(stack -> ItemStack.EMPTY);
        }
    }

    public record ChanceOutput(ItemStack stack, float chance) {
    }

    @Override
    public boolean matches(Input input, Level level) {
        if (input.size() != ingredients.size()) return false;
        for (ItemStack stack : input.items()) {
            if (stack.getCount() != 1 || !isValidIngredient(stack)) return false;
        }
        return RecipeMatcher.findMatches(input.items(), ingredients) != null;
    }

    @Override
    public ItemStack assemble(Input input, RegistryAccess registries) {
        return result.copy();
    }

    @Override
    public NonNullList<Ingredient> getIngredients() {
        NonNullList<Ingredient> list = NonNullList.create();
        list.addAll(ingredients);
        return list;
    }

    @Override
    public boolean canCraftInDimensions(int width, int height) {
        return width * height >= ingredients.size();
    }

    @Override
    public ItemStack getResultItem(RegistryAccess registries) {
        return result;
    }

    @Override
    public ResourceLocation getId() {
        return id;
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

    public boolean matchesContainer(ItemStack stack) {
        return !requiresContainer || container.test(stack);
    }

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