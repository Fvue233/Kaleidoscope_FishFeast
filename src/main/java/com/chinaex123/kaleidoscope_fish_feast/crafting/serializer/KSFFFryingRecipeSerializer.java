package com.chinaex123.kaleidoscope_fish_feast.crafting.serializer;

import com.chinaex123.kaleidoscope_fish_feast.blockentity.DeepFryerBlockEntity;
import com.chinaex123.kaleidoscope_fish_feast.crafting.recipe.KSFFFryingRecipe;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonSyntaxException;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.GsonHelper;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.item.crafting.ShapedRecipe;

import java.util.ArrayList;
import java.util.List;

public class KSFFFryingRecipeSerializer implements RecipeSerializer<KSFFFryingRecipe> {
    public static final int DEFAULT_OIL_COST = 50;
    public static final int DEFAULT_DURATION = KSFFFryingRecipe.CHECK_DELAY_TICKS;

    @Override
    public KSFFFryingRecipe fromJson(ResourceLocation id, JsonObject json) {
        List<Ingredient> ingredients = new ArrayList<>();
        if (json.has("ingredients")) {
            for (JsonElement entry : GsonHelper.getAsJsonArray(json, "ingredients")) {
                ingredients.add(Ingredient.fromJson(entry));
            }
        } else {
            ingredients.add(Ingredient.fromJson(json.get("ingredient")));
        }
        int oilCost = GsonHelper.getAsInt(json, "oil_cost", DEFAULT_OIL_COST);
        if (oilCost < 0 || oilCost > DeepFryerBlockEntity.MAX_OIL) {
            throw new JsonSyntaxException("oil_cost must be between 0 and " + DeepFryerBlockEntity.MAX_OIL);
        }
        List<KSFFFryingRecipe.ChanceOutput> extra = new ArrayList<>();
        if (json.has("extra_outputs")) {
            for (JsonElement entry : GsonHelper.getAsJsonArray(json, "extra_outputs")) {
                JsonObject object = GsonHelper.convertToJsonObject(entry, "extra_output");
                extra.add(new KSFFFryingRecipe.ChanceOutput(readStack(object.get("item")),
                        GsonHelper.getAsFloat(object, "chance", 1.0F)));
            }
        }
        return new KSFFFryingRecipe(id, ingredients, readStack(json.get("result")), oilCost,
                GsonHelper.getAsInt(json, "duration", DEFAULT_DURATION),
                GsonHelper.getAsBoolean(json, "requires_container", false),
                json.has("container") ? Ingredient.fromJson(json.get("container")) : Ingredient.of(Items.BOWL), extra);
    }

    private static ItemStack readStack(JsonElement element) {
        if (element == null) throw new JsonSyntaxException("Missing item stack");
        if (element.isJsonPrimitive()) {
            ResourceLocation id = ResourceLocation.parse(element.getAsString());
            if (!BuiltInRegistries.ITEM.containsKey(id)) throw new JsonSyntaxException("Unknown item " + id);
            return new ItemStack(BuiltInRegistries.ITEM.get(id));
        }
        JsonObject object = element.getAsJsonObject().deepCopy();
        if (!object.has("item") && object.has("id")) object.add("item", object.get("id"));
        return ShapedRecipe.itemStackFromJson(object);
    }

    @Override
    public KSFFFryingRecipe fromNetwork(ResourceLocation id, FriendlyByteBuf buf) {
        int count = buf.readVarInt();
        if (count < 1 || count > KSFFFryingRecipe.MAX_INGREDIENTS)
            throw new IllegalArgumentException("Invalid ingredient count");
        List<Ingredient> ingredients = new ArrayList<>();
        for (int i = 0; i < count; i++) ingredients.add(Ingredient.fromNetwork(buf));
        ItemStack result = buf.readItem();
        int oilCost = buf.readVarInt();
        int duration = buf.readVarInt();
        boolean requiresContainer = buf.readBoolean();
        Ingredient container = Ingredient.fromNetwork(buf);
        List<KSFFFryingRecipe.ChanceOutput> extra = buf.readList(buffer ->
                new KSFFFryingRecipe.ChanceOutput(buffer.readItem(), buffer.readFloat()));
        return new KSFFFryingRecipe(id, ingredients, result, oilCost, duration, requiresContainer, container, extra);
    }

    @Override
    public void toNetwork(FriendlyByteBuf buf, KSFFFryingRecipe recipe) {
        buf.writeVarInt(recipe.ingredients().size());
        recipe.ingredients().forEach(ingredient -> ingredient.toNetwork(buf));
        buf.writeItem(recipe.result());
        buf.writeVarInt(recipe.oilCost());
        buf.writeVarInt(recipe.duration());
        buf.writeBoolean(recipe.requiresContainer());
        recipe.container().toNetwork(buf);
        buf.writeCollection(recipe.extraOutputs(), (buffer, output) -> {
            buffer.writeItem(output.stack());
            buffer.writeFloat(output.chance());
        });
    }

    public static JsonObject stackToJson(ItemStack stack) {
        JsonObject json = new JsonObject();
        json.addProperty("item", BuiltInRegistries.ITEM.getKey(stack.getItem()).toString());
        if (stack.getCount() != 1) json.addProperty("count", stack.getCount());
        if (stack.hasTag()) json.addProperty("nbt", stack.getTag().toString());
        return json;
    }
}
