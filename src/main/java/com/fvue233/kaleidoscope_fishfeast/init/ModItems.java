package com.fvue233.kaleidoscope_fishfeast.init;

import com.fvue233.kaleidoscope_fishfeast.KaleidoscopeFishFeast;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.Item;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.List;

/**
 * 不作为食物方块摆盘的独立物品：切菜产物、待加工半成品、可直接食用的小食与工具。
 * 全部注册在 {@link KaleidoscopeFishFeast#MODID} 命名空间，
 * 对应模型为 assets/kaleidoscope_fishfeast/models/item/&lt;名称&gt;.json。
 */
public final class ModItems {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(KaleidoscopeFishFeast.MODID);

    private static final FoodProperties FISH_MEAT = new FoodProperties.Builder()
            .nutrition(3).saturationModifier(0.3F).build();
    private static final FoodProperties FISH_PART = new FoodProperties.Builder()
            .nutrition(2).saturationModifier(0.2F).build();
    private static final FoodProperties FISH_ROE = new FoodProperties.Builder()
            .nutrition(2).saturationModifier(0.5F).build();
    private static final FoodProperties RAW_FISH_BALL = new FoodProperties.Builder()
            .nutrition(2).saturationModifier(0.3F).build();
    private static final FoodProperties SIU_MAI = new FoodProperties.Builder()
            .nutrition(3).saturationModifier(0.4F).build();

    // ===== 切菜 / 食材产物 =====
    public static final DeferredItem<Item> FISH_HEAD = ITEMS.register("fish_head",
            () -> new Item(new Item.Properties().food(FISH_PART)));
    public static final DeferredItem<Item> FISH_MEAT_ITEM = ITEMS.register("fish_meat",
            () -> new Item(new Item.Properties().food(FISH_MEAT)));
    public static final DeferredItem<Item> FISH_SKIN = ITEMS.register("fish_skin",
            () -> new Item(new Item.Properties().food(FISH_PART)));
    public static final DeferredItem<Item> FISH_BONE = ITEMS.register("fish_bone",
            () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> FISH_OFFAL = ITEMS.register("fish_offal",
            () -> new Item(new Item.Properties().food(FISH_PART)));
    public static final DeferredItem<Item> FISH_ROE_ITEM = ITEMS.register("fish_roe",
            () -> new Item(new Item.Properties().food(FISH_ROE)));
    public static final DeferredItem<Item> FISH_BALL = ITEMS.register("fish_ball",
            () -> new Item(new Item.Properties().food(RAW_FISH_BALL)));

    // ===== 待加工原料 =====
    public static final DeferredItem<Item> RAW_BLACK_BEAN_FISH_HEAD = ITEMS.register("raw_black_bean_fish_head",
            () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> RAW_CHOP_BELL_PEPPER_FISH_HEAD = ITEMS.register("raw_chop_bell_pepper_fish_head",
            () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> RAW_FISH_SIU_MAI = ITEMS.register("raw_fish_siu_mai",
            () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> RAW_SCALLION_STEAMED_FISH = ITEMS.register("raw_scallion_steamed_fish",
            () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> RAW_STEAMED_EGG_WITH_FISH_ROE = ITEMS.register("raw_steamed_egg_with_fish_roe",
            () -> new Item(new Item.Properties()));

    // ===== 小食与工具 =====
    public static final DeferredItem<Item> FISH_SIU_MAI = ITEMS.register("fish_siu_mai",
            () -> new Item(new Item.Properties().food(SIU_MAI)));
    public static final DeferredItem<Item> FRYING_SKIMMER = ITEMS.register("frying_skimmer",
            () -> new Item(new Item.Properties()));

    /** 全部独立物品，用于创造物品栏。 */
    public static final List<DeferredItem<Item>> MATERIALS = List.of(
            FISH_HEAD, FISH_MEAT_ITEM, FISH_SKIN, FISH_BONE,
            FISH_OFFAL, FISH_ROE_ITEM, FISH_BALL,
            RAW_BLACK_BEAN_FISH_HEAD, RAW_CHOP_BELL_PEPPER_FISH_HEAD,
            RAW_FISH_SIU_MAI, RAW_SCALLION_STEAMED_FISH, RAW_STEAMED_EGG_WITH_FISH_ROE,
            FISH_SIU_MAI, FRYING_SKIMMER
    );

    private ModItems() {
    }
}
