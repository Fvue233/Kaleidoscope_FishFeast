package com.chinaex123.kaleidoscope_fish_feast.crafting.serializer;

import com.chinaex123.kaleidoscope_fish_feast.blockentity.DeepFryerBlockEntity;
import com.chinaex123.kaleidoscope_fish_feast.crafting.recipe.KSFFFryingRecipe;
import com.mojang.datafixers.util.Either;
import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.RecipeSerializer;

import java.util.List;

/**
 * 油炸配方序列化器。
 * <p>
 * 定义油炸配方的数据编解码器与网络流编解码器。
 * 支持原料物品或标签、油耗（默认 50 mB）、油炸时长、是否需要容器、
 * 容器类型以及概率额外产出。
 */
public class KSFFFryingRecipeSerializer implements RecipeSerializer<KSFFFryingRecipe> {

    /** 默认耗油量（mB）。 */
    public static final int DEFAULT_OIL_COST = 50;
    /** 默认油炸时长（刻）。 */
    public static final int DEFAULT_DURATION = KSFFFryingRecipe.CHECK_DELAY_TICKS;

    // 旧版 ingredient 的数组表示同一格的多个候选项，不能拆成多份原料。
    private static final MapCodec<List<Ingredient>> INGREDIENTS = Codec.mapEither(
            Ingredient.CODEC_NONEMPTY.listOf(1, KSFFFryingRecipe.MAX_INGREDIENTS).fieldOf("ingredients"),
            Ingredient.CODEC_NONEMPTY.fieldOf("ingredient")
    ).xmap(value -> value.map(list -> list, List::of),
            list -> list.size() == 1 ? Either.right(list.getFirst()) : Either.left(list));

    private static final StreamCodec<RegistryFriendlyByteBuf, List<Ingredient>> INGREDIENTS_STREAM_CODEC =
            Ingredient.CONTENTS_STREAM_CODEC.apply(ByteBufCodecs.list(KSFFFryingRecipe.MAX_INGREDIENTS));

    /** 概率额外产出的编解码器。 */
    private static final MapCodec<KSFFFryingRecipe.ChanceOutput> CHANCE_OUTPUT_CODEC =
            RecordCodecBuilder.mapCodec(instance -> instance.group(
                    ItemStack.CODEC.fieldOf("item").forGetter(KSFFFryingRecipe.ChanceOutput::stack),
                    Codec.FLOAT.optionalFieldOf("chance", 1.0F).forGetter(KSFFFryingRecipe.ChanceOutput::chance)
            ).apply(instance, KSFFFryingRecipe.ChanceOutput::new));

    /** 概率额外产出的网络流编解码器。 */
    private static final StreamCodec<RegistryFriendlyByteBuf, KSFFFryingRecipe.ChanceOutput> CHANCE_OUTPUT_STREAM_CODEC =
            StreamCodec.composite(
                    ItemStack.STREAM_CODEC, KSFFFryingRecipe.ChanceOutput::stack,
                    ByteBufCodecs.FLOAT, KSFFFryingRecipe.ChanceOutput::chance,
                    KSFFFryingRecipe.ChanceOutput::new);

    /** 配方数据编解码器。 */
    private static final MapCodec<KSFFFryingRecipe> CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group(
            INGREDIENTS.forGetter(KSFFFryingRecipe::ingredients),
            ItemStack.CODEC.fieldOf("result").forGetter(KSFFFryingRecipe::result),
            Codec.intRange(0, DeepFryerBlockEntity.MAX_OIL).optionalFieldOf("oil_cost", DEFAULT_OIL_COST)
                    .forGetter(KSFFFryingRecipe::oilCost),
            Codec.INT.optionalFieldOf("duration", DEFAULT_DURATION).forGetter(KSFFFryingRecipe::duration),
            Codec.BOOL.optionalFieldOf("requires_container", false).forGetter(KSFFFryingRecipe::requiresContainer),
            Ingredient.CODEC.optionalFieldOf("container", Ingredient.of(Items.BOWL)).forGetter(KSFFFryingRecipe::container),
            CHANCE_OUTPUT_CODEC.codec().listOf().optionalFieldOf("extra_outputs", List.of()).forGetter(KSFFFryingRecipe::extraOutputs)
    ).apply(instance, KSFFFryingRecipe::new));

    /** 配方网络流编解码器（7 个字段，手写编解码避免 composite 的 6 参数上限）。 */
    private static final StreamCodec<RegistryFriendlyByteBuf, KSFFFryingRecipe> STREAM_CODEC =
            new StreamCodec<>() {
                @Override
                public void encode(RegistryFriendlyByteBuf buf, KSFFFryingRecipe recipe) {
                    INGREDIENTS_STREAM_CODEC.encode(buf, recipe.ingredients());
                    ItemStack.STREAM_CODEC.encode(buf, recipe.result());
                    buf.writeVarInt(recipe.oilCost());
                    buf.writeVarInt(recipe.duration());
                    buf.writeBoolean(recipe.requiresContainer());
                    Ingredient.CONTENTS_STREAM_CODEC.encode(buf, recipe.container());
                    CHANCE_OUTPUT_STREAM_CODEC.apply(ByteBufCodecs.list()).encode(buf, recipe.extraOutputs());
                }

                @Override
                public KSFFFryingRecipe decode(RegistryFriendlyByteBuf buf) {
                    return new KSFFFryingRecipe(
                            INGREDIENTS_STREAM_CODEC.decode(buf),
                            ItemStack.STREAM_CODEC.decode(buf),
                            buf.readVarInt(),
                            buf.readVarInt(),
                            buf.readBoolean(),
                            Ingredient.CONTENTS_STREAM_CODEC.decode(buf),
                            CHANCE_OUTPUT_STREAM_CODEC.apply(ByteBufCodecs.list()).decode(buf));
                }
            };

    @Override
    public MapCodec<KSFFFryingRecipe> codec() {
        return CODEC;
    }

    @Override
    public StreamCodec<RegistryFriendlyByteBuf, KSFFFryingRecipe> streamCodec() {
        return STREAM_CODEC;
    }
}
