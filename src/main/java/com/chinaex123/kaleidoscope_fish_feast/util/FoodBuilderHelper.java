package com.chinaex123.kaleidoscope_fish_feast.util;

import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.Item;

public class FoodBuilderHelper {

    public static FoodProperties.Builder food(int nutrition, float saturationMultiplier) {
        return new FoodProperties.Builder()
                .nutrition(nutrition)
                .saturationModifier(saturationMultiplier / 2.0F);
    }

    public static FoodProperties simple(int nutrition, float saturationMultiplier) {
        return food(nutrition, saturationMultiplier).build();
    }

    public static FoodProperties simple(int nutrition, float saturationMultiplier, EffectPair... effects) {
        FoodProperties.Builder builder = food(nutrition, saturationMultiplier);
        for (EffectPair effect : effects) {
            builder.effect(effect.getEffect(), effect.getProbability());
        }
        return builder.build();
    }

    public static FoodProperties simpleAlwaysEdible(int nutrition, float saturationMultiplier) {
        return food(nutrition, saturationMultiplier)
                .alwaysEdible()
                .build();
    }

    public static FoodProperties simpleAlwaysEdible(int nutrition, float saturationMultiplier, EffectPair... effects) {
        FoodProperties.Builder builder = food(nutrition, saturationMultiplier)
                .alwaysEdible();
        for (EffectPair effect : effects) {
            builder.effect(effect.getEffect(), effect.getProbability());
        }
        return builder.build();
    }

    public static FoodProperties simpleWithContainer(int nutrition, float saturationMultiplier,
                                                     Item container, EffectPair... effects) {
        FoodProperties.Builder builder = food(nutrition, saturationMultiplier).usingConvertsTo(container);
        for (EffectPair effect : effects) {
            builder.effect(effect.getEffect(), effect.getProbability());
        }
        return builder.build();
    }
}
