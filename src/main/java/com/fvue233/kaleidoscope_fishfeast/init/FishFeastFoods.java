package com.fvue233.kaleidoscope_fishfeast.init;

import com.github.ysbbbbbb.kaleidoscopecookery.init.registry.FoodBiteRegistry;
import com.fvue233.kaleidoscope_fishfeast.KaleidoscopeFishFeast;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.food.FoodProperties;

import java.util.List;

/**
 * 三十五道鱼宴菜品。
 *
 * <p>前置模组 KaleidoscopeCookery 的 CommonRegistry 会在 RegisterEvent 中遍历
 * {@link FoodBiteRegistry#FOOD_DATA_MAP}，为其中每一项注册 FoodBiteBlock 与 BowlFoodBlockItem，
 * 因此这里只需注入 FoodData 即可完成方块与物品的注册。</p>
 *
 * <p>全部内容统一在 {@link KaleidoscopeFishFeast#MODID} 命名空间：
 * 方块状态为 assets/kaleidoscope_fishfeast/blockstates/&lt;菜名&gt;.json，
 * 摆盘模型为 models/block/&lt;菜名&gt;_&lt;阶段&gt;.json，
 * 碗装物品模型为 models/item/&lt;菜名&gt;.json。</p>
 */
public final class FishFeastFoods {
    /** 普通菜品的啃食阶段上界（bites = 0..4，共 5 个模型）。 */
    private static final int DEFAULT_MAX_BITES = 4;
    /** 盘装烧麦比普通菜多一份，bites = 0..5，共 6 个模型。 */
    private static final int PLATE_MAX_BITES = 5;

    private record Dish(String name, int maxBites, FoodProperties food, boolean bowlShape) {
    }

    private static FoodProperties food(int nutrition, float saturation) {
        return new FoodProperties.Builder().nutrition(nutrition).saturationModifier(saturation).build();
    }

    private static Dish dish(String name, int nutrition, float saturation) {
        return new Dish(name, DEFAULT_MAX_BITES, food(nutrition, saturation), false);
    }

    /** 汤羹类：使用碗形碰撞箱。 */
    private static Dish bowl(String name, int nutrition, float saturation) {
        return new Dish(name, DEFAULT_MAX_BITES, food(nutrition, saturation), true);
    }

    /** 盘装烧麦：6 个啃食阶段，使用碗形碰撞箱。 */
    private static Dish plate(String name, int nutrition, float saturation) {
        return new Dish(name, PLATE_MAX_BITES, food(nutrition, saturation), true);
    }

    private static final List<Dish> DISH_DATA = List.of(
            // ===== 传统鱼宴 =====
            dish("sweet_sour_fish", 12, 0.7F),
            dish("sauerkraut_fish", 12, 0.7F),
            dish("fillets_boiled_in_hot_chili_oil", 13, 0.7F),
            dish("chop_bell_pepper_fish_head", 12, 0.7F),
            dish("black_bean_fish_head", 11, 0.7F),
            bowl("spicy_sour_fish_head_pot_soup", 10, 0.8F),
            dish("scallion_steamed_fish", 12, 0.7F),
            dish("wine_sauce_fillet", 10, 0.7F),
            bowl("song_sao_fish_soup", 9, 0.8F),
            bowl("fuzhou_fish_ball_soup", 9, 0.8F),
            bowl("fish_bone_congee", 8, 0.8F),
            dish("shunde_fish_skin", 7, 0.6F),
            dish("crispy_fish_skin", 6, 0.6F),
            dish("fish_tempura", 8, 0.6F),
            dish("salt_pepper_fish_bones", 6, 0.6F),
            dish("golden_fish_balls", 8, 0.7F),
            dish("pickled_pepper_fish_offal", 9, 0.7F),
            // ===== 第二批 =====
            dish("squirrel_mandarin_fish", 12, 0.7F),
            dish("lime_seared_salmon", 11, 0.7F),
            dish("nori_cod_rolls", 8, 0.6F),
            dish("kabayaki_eel_rice", 13, 0.7F),
            dish("tomato_sole_fillet", 10, 0.7F),
            dish("steamed_egg_with_fish_roe", 9, 0.7F),
            bowl("crucian_carp_tofu_soup", 9, 0.8F),
            // ===== 第三批（重新划分命名空间后新增）=====
            dish("honey_glazed_cod", 11, 0.7F),
            dish("twin_pepper_fish", 10, 0.7F),
            dish("roe_rice_balls", 9, 0.6F),
            dish("salmon_nigiri", 8, 0.6F),
            bowl("fish_ball_noodles", 10, 0.8F),
            dish("potato_fish_cakes", 9, 0.7F),
            bowl("mushroom_fish_pot", 10, 0.8F),
            dish("grilled_fish_skewers", 9, 0.7F),
            dish("roe_fried_rice", 11, 0.7F),
            dish("lettuce_fish_wraps", 8, 0.6F),
            plate("fish_siu_mai_plate", 10, 0.7F)
    );

    /** 菜品 ID 列表（kaleidoscope_fishfeast 命名空间）。 */
    public static final List<ResourceLocation> DISHES = DISH_DATA.stream()
            .map(dish -> KaleidoscopeFishFeast.id(dish.name()))
            .toList();

    /**
     * 必须在模组构造阶段调用（早于 RegisterEvent）。
     */
    public static void init() {
        for (Dish dish : DISH_DATA) {
            FoodBiteRegistry.FoodData data = FoodBiteRegistry.FoodData
                    .create(dish.maxBites(), dish.food(), dish.food());
            if (dish.bowlShape()) {
                data.bowlAABB();
            }
            FoodBiteRegistry.FOOD_DATA_MAP.put(KaleidoscopeFishFeast.id(dish.name()), data);
        }
    }

    private FishFeastFoods() {
    }
}
