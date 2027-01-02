package com.chinaex123.kaleidoscope_fish_feast.init;

import com.chinaex123.kaleidoscope_fish_feast.KaleidoscopeFishFeast;
import com.chinaex123.kaleidoscope_fish_feast.item.FryingSkimmerItem;
import com.chinaex123.kaleidoscope_fish_feast.item.HarpoonItem;
import com.chinaex123.kaleidoscope_fish_feast.item.HarpoonKind;
import com.github.ysbbbbbb.kaleidoscopecookery.item.*;
import com.li64.tide.registries.items.FishingHookItem;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;

public interface KSFFItems {
    DeferredRegister<Item> ITEMS = DeferredRegister.create(Registries.ITEM, KaleidoscopeFishFeast.MODID);

    // ==================== 食材 ====================
    /** 鱼头 */
    RegistryObject<Item> FISH_HEAD = ITEMS.register("fish_head", () -> new Item(new Item.Properties().food(KSFFFoods.FISH_PART)));
    /** 鱼肉 */
    RegistryObject<Item> FISH_MEAT = ITEMS.register("fish_meat", () -> new Item(new Item.Properties().food(KSFFFoods.FISH_MEAT_ITEM)));
    /** 鱼骨 */
    RegistryObject<Item> FISH_BONE = ITEMS.register("fish_bone", () -> new Item(new Item.Properties()));
    /** 鱼籽 */
    RegistryObject<Item> FISH_ROE = ITEMS.register("fish_roe", () -> new Item(new Item.Properties().food(KSFFFoods.FISH_ROE_ITEM)));
    /** 鱼皮 */
    RegistryObject<Item> FISH_SKIN = ITEMS.register("fish_skin", () -> new Item(new Item.Properties().food(KSFFFoods.FISH_PART)));
    /** 鱼杂 */
    RegistryObject<Item> FISH_OFFAL = ITEMS.register("fish_offal", () -> new Item(new Item.Properties().food(KSFFFoods.FISH_PART)));
    /** 生鱼丸 */
    RegistryObject<Item> FISH_BALL = ITEMS.register("fish_ball", () -> new Item(new Item.Properties().food(KSFFFoods.RAW_FISH_BALL)));
    /** 海星籽 */
    RegistryObject<Item> STARFISH_ROE = ITEMS.register("starfish_roe",
            () -> new Item(new Item.Properties().food(KSFFFoods.STARFISH_ROE)));
    /** 章鱼足 */
    RegistryObject<Item> PENTAPUS_ARM = ITEMS.register("pentapus_arm",
            () -> new Item(new Item.Properties().food(KSFFFoods.PENTAPUS_ARM)));
    /** 水母丝 */
    RegistryObject<Item> JELLYFISH_RIBBONS = ITEMS.register("jellyfish_ribbons",
            () -> new Item(new Item.Properties().food(KSFFFoods.JELLYFISH_RIBBONS)));
    /** 海螺肉 */
    RegistryObject<Item> CONCH_MEAT = ITEMS.register("conch_meat",
            () -> new Item(new Item.Properties().food(KSFFFoods.CONCH_MEAT)));

    // ==================== 待加工原料 ====================
    /** 待蒸豉汁鱼头 */
    RegistryObject<Item> RAW_BLACK_BEAN_FISH_HEAD = ITEMS.register("raw_black_bean_fish_head",
            () -> new Item(new Item.Properties()));
    /** 待蒸剁椒鱼头 */
    RegistryObject<Item> RAW_CHOP_BELL_PEPPER_FISH_HEAD = ITEMS.register("raw_chop_bell_pepper_fish_head",
            () -> new Item(new Item.Properties()));
    /** 生鲜鱼烧麦 */
    RegistryObject<Item> RAW_FISH_SIU_MAI = ITEMS.register("raw_fish_siu_mai",
            () -> new Item(new Item.Properties()));
    /** 生寻觅流心包 */
    RegistryObject<Item> RAW_VOIDSEEKER_BUN = ITEMS.register("raw_voidseeker_bun",
            () -> new Item(new Item.Properties()));
    /** 待蒸葱油鱼 */
    RegistryObject<Item> RAW_SCALLION_STEAMED_FISH = ITEMS.register("raw_scallion_steamed_fish",
            () -> new Item(new Item.Properties()));
    /** 鱼籽蛋液 */
    RegistryObject<Item> RAW_STEAMED_EGG_WITH_FISH_ROE = ITEMS.register("raw_steamed_egg_with_fish_roe",
            () -> new Item(new Item.Properties()));
    /** 生海星籽蒸蛋 */
    RegistryObject<Item> RAW_STARFISH_ROE_CUSTARD = ITEMS.register("raw_starfish_roe_custard",
            () -> new Item(new Item.Properties()));

    // ==================== 小食与工具 ====================
    /** 鲜鱼烧麦 */
    RegistryObject<Item> FISH_SIU_MAI = ITEMS.register("fish_siu_mai",
            () -> new FoodWithEffectsItem(KSFFFoods.SIU_MAI));
    /** 基岩虫串 */
    RegistryObject<Item> BEDROCK_BUG_SKEWER = ITEMS.register("bedrock_bug_skewer",
            () -> new FruitSkewerItem(KSFFFoods.BEDROCK_BUG_SKEWER));
    /** 白炽幼虫串 */
    RegistryObject<Item> INCANDESCENT_LARVA_SKEWER = ITEMS.register("incandescent_larva_skewer",
            () -> new FruitSkewerItem(KSFFFoods.INCANDESCENT_LARVA_SKEWER));
    /** 基岩虫糖葫芦 */
    RegistryObject<Item> CANDIED_BEDROCK_BUG_SKEWER = ITEMS.register("candied_bedrock_bug_skewer",
            () -> new CandiedSkewerItem(KSFFBlocks.CANDIED_BEDROCK_BUG_SKEWER_UPRIGHT,
                    KSFFBlocks.CANDIED_BEDROCK_BUG_SKEWER_SIDE, KSFFFoods.CANDIED_BEDROCK_BUG_SKEWER));
    /** 白炽幼虫糖葫芦 */
    RegistryObject<Item> CANDIED_INCANDESCENT_LARVA_SKEWER = ITEMS.register("candied_incandescent_larva_skewer",
            () -> new CandiedSkewerItem(KSFFBlocks.CANDIED_INCANDESCENT_LARVA_SKEWER_UPRIGHT,
                    KSFFBlocks.CANDIED_INCANDESCENT_LARVA_SKEWER_SIDE, KSFFFoods.CANDIED_INCANDESCENT_LARVA_SKEWER));
    /** 油炸漏网。 */
    RegistryObject<Item> FRYING_SKIMMER = ITEMS.register("frying_skimmer",
            () -> new FryingSkimmerItem(KSFFBlocks.FRYING_SKIMMER.get(), new Item.Properties()
                    .durability(165)));
    /** 油炸锅 */
    RegistryObject<BlockItem> DEEP_FRYER = ITEMS.register("deep_fryer",
            () -> new BlockItem(KSFFBlocks.DEEP_FRYER.get(), new Item.Properties()));

    // ==================== Tide 钓鱼配件 ====================
    /** 自动钩：鱼咬钩后自动收竿 */
    RegistryObject<Item> AUTO_HOOK = ITEMS.register("auto_hook",
            () -> new FishingHookItem(new Item.Properties(), "item.kaleidoscope_fish_feast.auto_hook.desc"));
    /** 双联钩：50% 概率额外钓到一条鱼 */
    RegistryObject<Item> TANDEM_HOOK = ITEMS.register("tandem_hook",
            () -> new FishingHookItem(new Item.Properties(), "item.kaleidoscope_fish_feast.tandem_hook.desc"));
    /** 倒刺钩：上鱼难度降低 40% */
    RegistryObject<Item> BARBED_HOOK = ITEMS.register("barbed_hook",
            () -> new FishingHookItem(new Item.Properties(), "item.kaleidoscope_fish_feast.barbed_hook.desc"));
    /** 猪儿虫鱼饵：作为鱼饵时幸运 +3 */
    RegistryObject<Item> CATERPILLAR_BAIT = ITEMS.register("caterpillar_bait",
            () -> new Item(new Item.Properties()));

    // ==================== 鱼叉 ====================
    /** 鱼叉：主世界水中概率叉鱼 */
    RegistryObject<HarpoonItem> HARPOON = ITEMS.register("harpoon",
            () -> new HarpoonItem(harpoonProperties(HarpoonKind.HARPOON, 32), HarpoonKind.HARPOON));
    /** 烈焰鱼叉：下界岩浆中概率叉鱼 */
    RegistryObject<HarpoonItem> BLAZING_HARPOON = ITEMS.register("blazing_harpoon",
            () -> new HarpoonItem(harpoonProperties(HarpoonKind.BLAZING, 64).fireResistant(), HarpoonKind.BLAZING));
    /** 虚空鱼叉：末地虚空中概率叉鱼 */
    RegistryObject<HarpoonItem> VOID_HARPOON = ITEMS.register("void_harpoon",
            () -> new HarpoonItem(harpoonProperties(HarpoonKind.VOID, 64), HarpoonKind.VOID));

    // ==================== 食物 ====================
    /** 糖醋鱼 */
    RegistryObject<BowlFoodBlockItem> SWEET_SOUR_FISH =
            registerBowlFood("sweet_sour_fish", KSFFBlocks.SWEET_SOUR_FISH, KSFFFoods.SWEET_SOUR_FISH);
    /** 剁椒鱼头 */
    RegistryObject<BowlFoodBlockItem> CHOP_BELL_PEPPER_FISH_HEAD =
            registerBowlFood("chop_bell_pepper_fish_head", KSFFBlocks.CHOP_BELL_PEPPER_FISH_HEAD, KSFFFoods.CHOP_BELL_PEPPER_FISH_HEAD);
    /** 水煮鱼片 */
    RegistryObject<BowlFoodBlockItem> FILLETS_BOILED_IN_HOT_CHILI_OIL =
            registerBowlFood("fillets_boiled_in_hot_chili_oil", KSFFBlocks.FILLETS_BOILED_IN_HOT_CHILI_OIL, KSFFFoods.FILLETS_BOILED_IN_HOT_CHILI_OIL);
    /** 酸辣鱼头煲 */
    RegistryObject<BowlFoodBlockItem> SPICY_SOUR_FISH_HEAD_POT_SOUP =
            registerBowlFood("spicy_sour_fish_head_pot_soup", KSFFBlocks.SPICY_SOUR_FISH_HEAD_POT_SOUP, KSFFFoods.SPICY_SOUR_FISH_HEAD_POT_SOUP);
    /** 豉汁蒸鱼头 */
    RegistryObject<BowlFoodBlockItem> BLACK_BEAN_FISH_HEAD =
            registerBowlFood("black_bean_fish_head", KSFFBlocks.BLACK_BEAN_FISH_HEAD, KSFFFoods.BLACK_BEAN_FISH_HEAD);
    /** 葱油清蒸鱼 */
    RegistryObject<BowlFoodBlockItem> SCALLION_STEAMED_FISH =
            registerBowlFood("scallion_steamed_fish", KSFFBlocks.SCALLION_STEAMED_FISH, KSFFFoods.SCALLION_STEAMED_FISH);
    /** 糟溜鱼片 */
    RegistryObject<BowlFoodBlockItem> WINE_SAUCE_FILLET =
            registerBowlFood("wine_sauce_fillet", KSFFBlocks.WINE_SAUCE_FILLET, KSFFFoods.WINE_SAUCE_FILLET);
    /** 宋嫂鱼羹 */
    RegistryObject<BowlFoodBlockItem> SONG_SAO_FISH_SOUP =
            registerBowlFood("song_sao_fish_soup", KSFFBlocks.SONG_SAO_FISH_SOUP, KSFFFoods.SONG_SAO_FISH_SOUP);
    /** 福州鱼丸汤 */
    RegistryObject<BowlFoodBlockItem> FUZHOU_FISH_BALL_SOUP =
            registerBowlFood("fuzhou_fish_ball_soup", KSFFBlocks.FUZHOU_FISH_BALL_SOUP, KSFFFoods.FUZHOU_FISH_BALL_SOUP);
    /** 糯米鱼骨汤 */
    RegistryObject<BowlFoodBlockItem> FISH_BONE_CONGEE =
            registerBowlFood("fish_bone_congee", KSFFBlocks.FISH_BONE_CONGEE, KSFFFoods.FISH_BONE_CONGEE);
    /** 顺德凉拌鱼皮 */
    RegistryObject<BowlFoodBlockItem> SHUNDE_FISH_SKIN =
            registerBowlFood("shunde_fish_skin", KSFFBlocks.SHUNDE_FISH_SKIN, KSFFFoods.SHUNDE_FISH_SKIN);
    /** 香酥炸鱼皮 */
    RegistryObject<BowlFoodBlockItem> CRISPY_FISH_SKIN =
            registerBowlFood("crispy_fish_skin", KSFFBlocks.CRISPY_FISH_SKIN, KSFFFoods.CRISPY_FISH_SKIN);
    /** 鱼肉天妇罗 */
    RegistryObject<BowlFoodBlockItem> FISH_TEMPURA =
            registerBowlFood("fish_tempura", KSFFBlocks.FISH_TEMPURA, KSFFFoods.FISH_TEMPURA);
    /** 椒盐鱼骨 */
    RegistryObject<BowlFoodBlockItem> SALT_PEPPER_FISH_BONES =
            registerBowlFood("salt_pepper_fish_bones", KSFFBlocks.SALT_PEPPER_FISH_BONES, KSFFFoods.SALT_PEPPER_FISH_BONES);
    /** 黄金炸鱼丸 */
    RegistryObject<BowlFoodBlockItem> GOLDEN_FISH_BALLS =
            registerBowlFood("golden_fish_balls", KSFFBlocks.GOLDEN_FISH_BALLS, KSFFFoods.GOLDEN_FISH_BALLS);
    /** 泡椒鱼杂 */
    RegistryObject<BowlFoodBlockItem> PICKLED_PEPPER_FISH_OFFAL =
            registerBowlFood("pickled_pepper_fish_offal", KSFFBlocks.PICKLED_PEPPER_FISH_OFFAL, KSFFFoods.PICKLED_PEPPER_FISH_OFFAL);
    /** 松鼠鳜鱼 */
    RegistryObject<BowlFoodBlockItem> SQUIRREL_MANDARIN_FISH =
            registerBowlFood("squirrel_mandarin_fish", KSFFBlocks.SQUIRREL_MANDARIN_FISH, KSFFFoods.SQUIRREL_MANDARIN_FISH);
    /** 香煎三文鱼 */
    RegistryObject<BowlFoodBlockItem> LIME_SEARED_SALMON =
            registerBowlFood("lime_seared_salmon", KSFFBlocks.LIME_SEARED_SALMON, KSFFFoods.LIME_SEARED_SALMON);
    /** 海苔刺身卷 */
    RegistryObject<BowlFoodBlockItem> NORI_COD_ROLLS =
            registerBowlFood("nori_cod_rolls", KSFFBlocks.NORI_COD_ROLLS, KSFFFoods.NORI_COD_ROLLS);
    /** 蒲烧鳗鱼饭 */
    RegistryObject<BowlFoodBlockItem> KABAYAKI_EEL_RICE =
            registerBowlFood("kabayaki_eel_rice", KSFFBlocks.KABAYAKI_EEL_RICE, KSFFFoods.KABAYAKI_EEL_RICE);
    /** 番茄龙利鱼 */
    RegistryObject<BowlFoodBlockItem> TOMATO_SOLE_FILLET =
            registerBowlFood("tomato_sole_fillet", KSFFBlocks.TOMATO_SOLE_FILLET, KSFFFoods.TOMATO_SOLE_FILLET);
    /** 鱼籽蒸水蛋 */
    RegistryObject<BowlFoodBlockItem> STEAMED_EGG_WITH_FISH_ROE =
            registerBowlFood("steamed_egg_with_fish_roe", KSFFBlocks.STEAMED_EGG_WITH_FISH_ROE, KSFFFoods.STEAMED_EGG_WITH_FISH_ROE);
    /** 砂锅鲫鱼豆腐汤 */
    RegistryObject<BowlFoodBlockItem> CRUCIAN_CARP_TOFU_SOUP =
            registerBowlFood("crucian_carp_tofu_soup", KSFFBlocks.CRUCIAN_CARP_TOFU_SOUP, KSFFFoods.CRUCIAN_CARP_TOFU_SOUP);
    /** 蜜汁鱼排 */
    RegistryObject<BowlFoodBlockItem> HONEY_GLAZED_COD =
            registerBowlFood("honey_glazed_cod", KSFFBlocks.HONEY_GLAZED_COD, KSFFFoods.HONEY_GLAZED_COD);
    /** 双椒炒鱼丁 */
    RegistryObject<BowlFoodBlockItem> TWIN_PEPPER_FISH =
            registerBowlFood("twin_pepper_fish", KSFFBlocks.TWIN_PEPPER_FISH, KSFFFoods.TWIN_PEPPER_FISH);
    /** 海苔鱼籽饭团 */
    RegistryObject<BowlFoodBlockItem> ROE_RICE_BALLS =
            registerBowlFood("roe_rice_balls", KSFFBlocks.ROE_RICE_BALLS, KSFFFoods.ROE_RICE_BALLS);
    /** 三文鱼握寿司 */
    RegistryObject<BowlFoodBlockItem> SALMON_NIGIRI =
            registerBowlFood("salmon_nigiri", KSFFBlocks.SALMON_NIGIRI, KSFFFoods.SALMON_NIGIRI);
    /** 紫菜鱼丸面 */
    RegistryObject<BowlFoodBlockItem> FISH_BALL_NOODLES =
            registerBowlFood("fish_ball_noodles", KSFFBlocks.FISH_BALL_NOODLES, KSFFFoods.FISH_BALL_NOODLES);
    /** 金黄薯鱼饼 */
    RegistryObject<BowlFoodBlockItem> POTATO_FISH_CAKES =
            registerBowlFood("potato_fish_cakes", KSFFBlocks.POTATO_FISH_CAKES, KSFFFoods.POTATO_FISH_CAKES);
    /** 菌菇鱼片煲 */
    RegistryObject<BowlFoodBlockItem> MUSHROOM_FISH_POT =
            registerBowlFood("mushroom_fish_pot", KSFFBlocks.MUSHROOM_FISH_POT, KSFFFoods.MUSHROOM_FISH_POT);
    /** 香辣烤鱼串 */
    RegistryObject<BowlFoodBlockItem> GRILLED_FISH_SKEWERS =
            registerBowlFood("grilled_fish_skewers", KSFFBlocks.GRILLED_FISH_SKEWERS, KSFFFoods.GRILLED_FISH_SKEWERS);
    /** 鱼籽蛋炒饭 */
    RegistryObject<BowlFoodBlockItem> ROE_FRIED_RICE =
            registerBowlFood("roe_fried_rice", KSFFBlocks.ROE_FRIED_RICE, KSFFFoods.ROE_FRIED_RICE);
    /** 生菜鱼松卷 */
    RegistryObject<BowlFoodBlockItem> LETTUCE_FISH_WRAPS =
            registerBowlFood("lettuce_fish_wraps", KSFFBlocks.LETTUCE_FISH_WRAPS, KSFFFoods.LETTUCE_FISH_WRAPS);
    /** 一盘鲜鱼烧麦：右键取出一只鲜鱼烧麦 */
    RegistryObject<PlateBlockItem> FISH_SIU_MAI_PLATE =
            registerPlate("fish_siu_mai_plate", KSFFBlocks.FISH_SIU_MAI_PLATE);

    // ==================== 传说鱼宴 ====================
    /** 龙鱼衔珠宴 */
    RegistryObject<BowlFoodBlockItem> DRAGON_PEARL_BANQUET =
            registerBowlFood("dragon_pearl_banquet", KSFFBlocks.DRAGON_PEARL_BANQUET, KSFFFoods.DRAGON_PEARL_BANQUET);
    /** 蓝泉水晶冻 */
    RegistryObject<BowlFoodBlockItem> PUPFISH_CRYSTAL_ASPIC =
            registerBowlFood("pupfish_crystal_aspic", KSFFBlocks.PUPFISH_CRYSTAL_ASPIC, KSFFFoods.PUPFISH_CRYSTAL_ASPIC);
    /** 点金菊花鱼 */
    RegistryObject<BowlFoodBlockItem> MIDAS_CHRYSANTHEMUM =
            registerBowlFood("midas_chrysanthemum", KSFFBlocks.MIDAS_CHRYSANTHEMUM, KSFFFoods.MIDAS_CHRYSANTHEMUM);
    /** 初代青鳞押寿司 */
    RegistryObject<BowlFoodBlockItem> ALPHA_PRESSED_SUSHI =
            registerBowlFood("alpha_pressed_sushi", KSFFBlocks.ALPHA_PRESSED_SUSHI, KSFFFoods.ALPHA_PRESSED_SUSHI);
    /** 古海腔棘煲 */
    RegistryObject<BowlFoodBlockItem> COELACANTH_CLAYPOT =
            registerBowlFood("coelacanth_claypot", KSFFBlocks.COELACANTH_CLAYPOT, KSFFFoods.COELACANTH_CLAYPOT);
    /** 寻虚流心包（单只可携带）：同样用前置 FoodWithEffectsItem 展示效果 */
    RegistryObject<Item> VOIDSEEKER_BUN = ITEMS.register("voidseeker_bun", () ->
            new FoodWithEffectsItem(KSFFFoods.VOIDSEEKER_BUN));
    /** 寻虚流心包拼盘：右键取出一只寻虚流心包 */
    RegistryObject<PlateBlockItem> VOIDSEEKER_BUN_PLATE =
            registerPlate("voidseeker_bun_plate", KSFFBlocks.VOIDSEEKER_BUN_PLATE);

    // ==================== 联动 ====================
    /** 酸菜魚 */
    RegistryObject<BowlFoodBlockItem> SAUERKRAUT_FISH =
            registerBowlFood("sauerkraut_fish", KSFFBlocks.SAUERKRAUT_FISH, KSFFFoods.SAUERKRAUT_FISH);

    /** 拔丝金海星 */
    RegistryObject<BowlFoodBlockItem> SUGAR_GLAZED_STARFISH =
            registerBowlFood("sugar_glazed_starfish", KSFFBlocks.SUGAR_GLAZED_STARFISH, KSFFFoods.SUGAR_GLAZED_STARFISH);
    /** 海星籽蒸蛋 */
    RegistryObject<BowlFoodBlockItem> STARFISH_ROE_CUSTARD =
            registerBowlFood("starfish_roe_custard", KSFFBlocks.STARFISH_ROE_CUSTARD, KSFFFoods.STARFISH_ROE_CUSTARD);
    /** 照烧章鱼足 */
    RegistryObject<BowlFoodBlockItem> TERIYAKI_PENTAPUS =
            registerBowlFood("teriyaki_pentapus", KSFFBlocks.TERIYAKI_PENTAPUS, KSFFFoods.TERIYAKI_PENTAPUS);
    /** 章鱼小丸子 */
    RegistryObject<BowlFoodBlockItem> TAKOYAKI =
            registerBowlFood("takoyaki", KSFFBlocks.TAKOYAKI, KSFFFoods.TAKOYAKI);
    /** 冰镇水母丝 */
    RegistryObject<BowlFoodBlockItem> ICED_JELLYFISH_RIBBONS =
            registerBowlFood("iced_jellyfish_ribbons", KSFFBlocks.ICED_JELLYFISH_RIBBONS, KSFFFoods.ICED_JELLYFISH_RIBBONS);
    /** 夜光水母冻 */
    RegistryObject<BowlFoodBlockItem> LUMINOUS_JELLYFISH_JELLY =
            registerBowlFood("luminous_jellyfish_jelly", KSFFBlocks.LUMINOUS_JELLYFISH_JELLY, KSFFFoods.LUMINOUS_JELLYFISH_JELLY);
    /** 蛋黄焗海螺 */
    RegistryObject<BowlFoodBlockItem> YOLK_BAKED_CONCH =
            registerBowlFood("yolk_baked_conch", KSFFBlocks.YOLK_BAKED_CONCH, KSFFFoods.YOLK_BAKED_CONCH);
    /** 螺片鲜鱼汤 */
    RegistryObject<BowlFoodBlockItem> CONCH_FISH_SOUP =
            registerBowlFood("conch_fish_soup", KSFFBlocks.CONCH_FISH_SOUP, KSFFFoods.CONCH_FISH_SOUP);
    /** 章鱼水母双拼 */
    RegistryObject<BowlFoodBlockItem> PENTAPUS_JELLYFISH_PLATTER =
            registerBowlFood("pentapus_jellyfish_platter", KSFFBlocks.PENTAPUS_JELLYFISH_PLATTER, KSFFFoods.PENTAPUS_JELLYFISH_PLATTER);

    private static Item.Properties harpoonProperties(HarpoonKind kind, int durability) {
        return new Item.Properties()
                .stacksTo(1)
                .durability(durability);
    }

    private static RegistryObject<BowlFoodBlockItem> registerBowlFood(String name, RegistryObject<? extends Block> block, FoodProperties food) {
        return ITEMS.register(name, () -> new BowlFoodBlockItem(block.get(), food));
    }

    private static RegistryObject<PlateBlockItem> registerPlate(String name, RegistryObject<? extends Block> block) {
        return ITEMS.register(name, () -> new PlateBlockItem(block.get(), name));
    }

    static void register(IEventBus bus) {
        ITEMS.register(bus);
    }
}
