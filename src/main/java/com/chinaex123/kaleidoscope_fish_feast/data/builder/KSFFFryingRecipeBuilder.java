package com.chinaex123.kaleidoscope_fish_feast.data.builder;

import com.chinaex123.kaleidoscope_fish_feast.KaleidoscopeFishFeast;
import com.chinaex123.kaleidoscope_fish_feast.crafting.recipe.KSFFFryingRecipe;
import com.chinaex123.kaleidoscope_fish_feast.crafting.serializer.KSFFFryingRecipeSerializer;
import com.chinaex123.kaleidoscope_fish_feast.init.KSFFRecipes;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.data.recipes.FinishedRecipe;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.RecipeSerializer;

import java.util.ArrayList;
import java.util.List;

/**
 * 油炸配方的数据生成构建器。
 * <p>
 * 以链式调用方式设置原料、产出、耗油量、油炸时长、容器与概率额外产出，
 * 支持以物品或标识符形式设置字段，并提供多种保存入口。
 * 耗油量默认 50 mB，时长默认 40 刻，容器默认碗。
 */
public class KSFFFryingRecipeBuilder {

    /** 所需原料 */
    private final List<Ingredient> ingredients = new ArrayList<>();
    /** 产出结果物品 */
    private ItemStack result;
    /** 消耗的油量（mB），默认 50 */
    private int oilCost = KSFFFryingRecipeSerializer.DEFAULT_OIL_COST;
    /** 油炸时长（刻），默认 40 */
    private int duration = KSFFFryingRecipeSerializer.DEFAULT_DURATION;
    /** 是否需要手持容器右键才能取出产物 */
    private boolean requiresContainer = false;
    /** 取成品所需容器，默认碗 */
    private Ingredient container = Ingredient.of(Items.BOWL);
    /** 概率额外产出 */
    private final List<KSFFFryingRecipe.ChanceOutput> extraOutputs = new ArrayList<>();

    /**
     * 创建构建器实例。
     *
     * @return 新的构建器实例
     */
    public static KSFFFryingRecipeBuilder builder() {
        return new KSFFFryingRecipeBuilder();
    }

    /**
     * 设置所需原料。
     *
     * @param ingredient 原料
     * @return 当前构建器实例
     */
    public KSFFFryingRecipeBuilder setIngredient(Ingredient ingredient) {
        this.ingredients.clear();
        return addIngredient(ingredient);
    }

    /**
     * 以物品标签设置所需原料。
     *
     * @param tag 物品标签
     * @return 当前构建器实例
     */
    public KSFFFryingRecipeBuilder setIngredient(TagKey<net.minecraft.world.item.Item> tag) {
        return setIngredient(Ingredient.of(tag));
    }

    /**
     * 以物品标识符设置所需原料。
     *
     * @param itemId 物品标识符
     * @return 当前构建器实例
     */
    public KSFFFryingRecipeBuilder setIngredient(ResourceLocation itemId) {
        return setIngredient(Ingredient.of(BuiltInRegistries.ITEM.get(itemId)));
    }

    /** 多原料配方每份调用一次，允许重复添加同一种原料。 */
    public KSFFFryingRecipeBuilder addIngredient(Ingredient ingredient) {
        if (ingredient.isEmpty() || this.ingredients.size() >= KSFFFryingRecipe.MAX_INGREDIENTS) {
            throw new IllegalArgumentException("油炸配方最多允许 9 份非空原料");
        }
        this.ingredients.add(ingredient);
        return this;
    }

    public KSFFFryingRecipeBuilder addIngredient(TagKey<net.minecraft.world.item.Item> tag) {
        return addIngredient(Ingredient.of(tag));
    }

    public KSFFFryingRecipeBuilder addIngredient(ResourceLocation itemId) {
        return addIngredient(Ingredient.of(BuiltInRegistries.ITEM.get(itemId)));
    }

    /**
     * 设置产出结果物品。
     *
     * @param result 产出物品堆
     * @return 当前构建器实例
     */
    public KSFFFryingRecipeBuilder setResult(ItemStack result) {
        this.result = result;
        return this;
    }

    /**
     * 以物品标识符设置产出结果物品。
     *
     * @param itemId 物品标识符
     * @return 当前构建器实例
     */
    public KSFFFryingRecipeBuilder setResult(ResourceLocation itemId) {
        this.result = new ItemStack(BuiltInRegistries.ITEM.get(itemId));
        return this;
    }

    /**
     * 设置耗油量（mB）。
     *
     * @param oilCost 耗油量
     * @return 当前构建器实例
     */
    public KSFFFryingRecipeBuilder setOilCost(int oilCost) {
        this.oilCost = oilCost;
        return this;
    }

    /**
     * 设置油炸时长（刻）。
     *
     * @param duration 油炸时长
     * @return 当前构建器实例
     */
    public KSFFFryingRecipeBuilder setDuration(int duration) {
        this.duration = duration;
        return this;
    }

    /**
     * 设置是否需要手持容器取出产物。
     *
     * @param requiresContainer 是否需要容器
     * @return 当前构建器实例
     */
    public KSFFFryingRecipeBuilder setRequiresContainer(boolean requiresContainer) {
        this.requiresContainer = requiresContainer;
        return this;
    }

    /**
     * 设置取成品所需容器。
     *
     * @param container 容器原料
     * @return 当前构建器实例
     */
    public KSFFFryingRecipeBuilder setContainer(Ingredient container) {
        this.container = container;
        return this;
    }

    /**
     * 以物品标识符设置取成品所需容器。
     *
     * @param itemId 容器物品标识符
     * @return 当前构建器实例
     */
    public KSFFFryingRecipeBuilder setContainer(ResourceLocation itemId) {
        this.container = Ingredient.of(BuiltInRegistries.ITEM.get(itemId));
        return this;
    }

    /**
     * 添加一项概率额外产出。
     *
     * @param stack  额外产出物品堆
     * @param chance 产出概率（0~1）
     * @return 当前构建器实例
     */
    public KSFFFryingRecipeBuilder addExtraOutput(ItemStack stack, float chance) {
        this.extraOutputs.add(new KSFFFryingRecipe.ChanceOutput(stack, chance));
        return this;
    }

    /**
     * 以物品标识符添加一项概率额外产出。
     *
     * @param itemId 额外产出物品标识符
     * @param chance 产出概率（0~1）
     * @return 当前构建器实例
     */
    public KSFFFryingRecipeBuilder addExtraOutput(ResourceLocation itemId, float chance) {
        return addExtraOutput(new ItemStack(BuiltInRegistries.ITEM.get(itemId)), chance);
    }

    /**
     * 保存配方，使用基于产出物品路径自动生成的标识符。
     *
     * @param output 配方输出
     */
    public void save(java.util.function.Consumer<FinishedRecipe> output) {
        ResourceLocation itemId = BuiltInRegistries.ITEM.getKey(result.getItem());
        ResourceLocation id = ResourceLocation.fromNamespaceAndPath(KaleidoscopeFishFeast.MODID, "frying/" + itemId.getPath());
        save(output, id);
    }

    /**
     * 保存配方，使用指定标识符。
     *
     * @param output 配方输出
     * @param id     配方标识符
     */
    public void save(java.util.function.Consumer<FinishedRecipe> output, ResourceLocation id) {
        KSFFFryingRecipe recipe = new KSFFFryingRecipe(
                id, ingredients, result, oilCost, duration, requiresContainer, container, extraOutputs);
        output.accept(new FinishedRecipe() {
            @Override public void serializeRecipeData(JsonObject json) {
                JsonArray inputs = new JsonArray();
                recipe.ingredients().forEach(ingredient -> inputs.add(ingredient.toJson()));
                json.add("ingredients", inputs);
                json.add("result", KSFFFryingRecipeSerializer.stackToJson(recipe.result()));
                json.addProperty("oil_cost", recipe.oilCost());
                json.addProperty("duration", recipe.duration());
                json.addProperty("requires_container", recipe.requiresContainer());
                json.add("container", recipe.container().toJson());
                JsonArray extras = new JsonArray();
                recipe.extraOutputs().forEach(entry -> {
                    JsonObject extra = new JsonObject();
                    extra.add("item", KSFFFryingRecipeSerializer.stackToJson(entry.stack()));
                    extra.addProperty("chance", entry.chance());
                    extras.add(extra);
                });
                json.add("extra_outputs", extras);
            }
            @Override public ResourceLocation getId() { return id; }
            @Override public RecipeSerializer<?> getType() { return KSFFRecipes.FRYING_SERIALIZER.get(); }
            @Override public JsonObject serializeAdvancement() { return null; }
            @Override public ResourceLocation getAdvancementId() { return null; }
        });
    }

    /**
     * 保存配方，使用字符串解析为标识符。
     *
     * @param output 配方输出
     * @param name   配方标识符字符串
     */
    public void save(java.util.function.Consumer<FinishedRecipe> output, String name) {
        save(output, ResourceLocation.parse(name));
    }
}
