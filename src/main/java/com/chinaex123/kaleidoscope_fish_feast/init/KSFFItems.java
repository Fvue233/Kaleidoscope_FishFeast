package com.chinaex123.kaleidoscope_fish_feast.init;

import com.chinaex123.kaleidoscope_fish_feast.KaleidoscopeFishFeast;
import com.chinaex123.kaleidoscope_fish_feast.item.FryingSkimmerItem;
import com.chinaex123.kaleidoscope_fish_feast.item.HarpoonItem;
import com.chinaex123.kaleidoscope_fish_feast.item.HarpoonKind;
import com.github.ysbbbbbb.kaleidoscopecookery.item.BowlFoodBlockItem;
import com.github.ysbbbbbb.kaleidoscopecookery.item.CandiedSkewerItem;
import com.github.ysbbbbbb.kaleidoscopecookery.item.FoodWithEffectsItem;
import com.github.ysbbbbbb.kaleidoscopecookery.item.FruitSkewerItem;
import com.github.ysbbbbbb.kaleidoscopecookery.item.PlateBlockItem;
import com.li64.tide.registries.items.FishingHookItem;
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.entity.EquipmentSlotGroup;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.TridentItem;
import net.minecraft.world.item.component.ItemAttributeModifiers;
import net.minecraft.world.level.block.Block;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public interface KSFFItems {
    DeferredRegister.Items ITEMS = DeferredRegister.createItems(KaleidoscopeFishFeast.MODID);

    // ==================== 食材 ====================
    /** 鱼头 */
    DeferredItem<Item> FISH_HEAD = ITEMS.register("fish_head", () -> new Item(new Item.Properties().food(KSFFFoods.FISH_PART)));
    /** 鱼肉 */
    DeferredItem<Item> FISH_MEAT = ITEMS.register("fish_meat", () -> new Item(new Item.Properties().food(KSFFFoods.FISH_MEAT_ITEM)));
    /** 鱼骨 */
    DeferredItem<Item> FISH_BONE = ITEMS.register("fish_bone", () -> new Item(new Item.Properties()));
    /** 鱼籽 */
    DeferredItem<Item> FISH_ROE = ITEMS.register("fish_roe", () -> new Item(new Item.Properties().food(KSFFFoods.FISH_ROE_ITEM)));
    /** 鱼皮 */
    DeferredItem<Item> FISH_SKIN = ITEMS.register("fish_skin", () -> new Item(new Item.Properties().food(KSFFFoods.FISH_PART)));
    /** 鱼杂 */
    DeferredItem<Item> FISH_OFFAL = ITEMS.register("fish_offal", () -> new Item(new Item.Properties().food(KSFFFoods.FISH_PART)));
    /** 生鱼丸 */
    DeferredItem<Item> FISH_BALL = ITEMS.register("fish_ball", () -> new Item(new Item.Properties().food(KSFFFoods.RAW_FISH_BALL)));
    /** 海星籽 */
    DeferredItem<Item> STARFISH_ROE = ITEMS.register("starfish_roe",
            () -> new Item(new Item.Properties().food(KSFFFoods.STARFISH_ROE)));
    /** 章鱼足 */
    DeferredItem<Item> PENTAPUS_ARM = ITEMS.register("pentapus_arm",
            () -> new Item(new Item.Properties().food(KSFFFoods.PENTAPUS_ARM)));
    /** 水母丝 */
    DeferredItem<Item> JELLYFISH_RIBBONS = ITEMS.register("jellyfish_ribbons",
            () -> new Item(new Item.Properties().food(KSFFFoods.JELLYFISH_RIBBONS)));
    /** 海螺肉 */
    DeferredItem<Item> CONCH_MEAT = ITEMS.register("conch_meat",
            () -> new Item(new Item.Properties().food(KSFFFoods.CONCH_MEAT)));

    // ==================== 待加工原料 ====================
    /** 待蒸豉汁鱼头 */
    DeferredItem<Item> RAW_BLACK_BEAN_FISH_HEAD = ITEMS.register("raw_black_bean_fish_head",
            () -> new Item(new Item.Properties()));
    /** 待蒸剁椒鱼头 */
    DeferredItem<Item> RAW_CHOP_BELL_PEPPER_FISH_HEAD = ITEMS.register("raw_chop_bell_pepper_fish_head",
            () -> new Item(new Item.Properties()));
    /** 生鲜鱼烧麦 */
    DeferredItem<Item> RAW_FISH_SIU_MAI = ITEMS.register("raw_fish_siu_mai",
            () -> new Item(new Item.Properties()));
    /** 生寻觅流心包 */
    DeferredItem<Item> RAW_VOIDSEEKER_BUN = ITEMS.register("raw_voidseeker_bun",
            () -> new Item(new Item.Properties()));
    /** 待蒸葱油鱼 */
    DeferredItem<Item> RAW_SCALLION_STEAMED_FISH = ITEMS.register("raw_scallion_steamed_fish",
            () -> new Item(new Item.Properties()));
    /** 鱼籽蛋液 */
    DeferredItem<Item> RAW_STEAMED_EGG_WITH_FISH_ROE = ITEMS.register("raw_steamed_egg_with_fish_roe",
            () -> new Item(new Item.Properties()));
    /** 生海星籽蒸蛋 */
    DeferredItem<Item> RAW_STARFISH_ROE_CUSTARD = ITEMS.register("raw_starfish_roe_custard",
            () -> new Item(new Item.Properties()));

    // ==================== 小食与工具 ====================
    /** 鲜鱼烧麦 */
    DeferredItem<Item> FISH_SIU_MAI = ITEMS.register("fish_siu_mai",
            () -> new FoodWithEffectsItem(KSFFFoods.SIU_MAI));
    /** 基岩虫串 */
    DeferredItem<Item> BEDROCK_BUG_SKEWER = ITEMS.register("bedrock_bug_skewer",
            () -> new FruitSkewerItem(KSFFFoods.BEDROCK_BUG_SKEWER));
    /** 白炽幼虫串 */
    DeferredItem<Item> INCANDESCENT_LARVA_SKEWER = ITEMS.register("incandescent_larva_skewer",
            () -> new FruitSkewerItem(KSFFFoods.INCANDESCENT_LARVA_SKEWER));
    /** 基岩虫糖葫芦 */
    DeferredItem<Item> CANDIED_BEDROCK_BUG_SKEWER = ITEMS.register("candied_bedrock_bug_skewer",
            () -> new CandiedSkewerItem(KSFFBlocks.CANDIED_BEDROCK_BUG_SKEWER_UPRIGHT,
                    KSFFBlocks.CANDIED_BEDROCK_BUG_SKEWER_SIDE, KSFFFoods.CANDIED_BEDROCK_BUG_SKEWER));
    /** 白炽幼虫糖葫芦 */
    DeferredItem<Item> CANDIED_INCANDESCENT_LARVA_SKEWER = ITEMS.register("candied_incandescent_larva_skewer",
            () -> new CandiedSkewerItem(KSFFBlocks.CANDIED_INCANDESCENT_LARVA_SKEWER_UPRIGHT,
                    KSFFBlocks.CANDIED_INCANDESCENT_LARVA_SKEWER_SIDE, KSFFFoods.CANDIED_INCANDESCENT_LARVA_SKEWER));
    /** 油炸漏网。 */
    DeferredItem<Item> FRYING_SKIMMER = ITEMS.register("frying_skimmer",
            () -> new FryingSkimmerItem(KSFFBlocks.FRYING_SKIMMER.get(), new Item.Properties()
                    .durability(ArmorItem.Type.HELMET.getDurability(15))
                    .attributes(ItemAttributeModifiers.builder()
                            .add(Attributes.ARMOR,
                                    new AttributeModifier(KaleidoscopeFishFeast.id("armor.frying_skimmer"),
                                            2.0, AttributeModifier.Operation.ADD_VALUE),
                                    EquipmentSlotGroup.HEAD)
                            .build())));
    /** 油炸锅 */
    DeferredItem<BlockItem> DEEP_FRYER = ITEMS.register("deep_fryer",
            () -> new BlockItem(KSFFBlocks.DEEP_FRYER.get(), new Item.Properties()));

    // ==================== Tide 钓鱼配件 ====================
    /** 自动钩：鱼咬钩后自动收竿 */
    DeferredItem<Item> AUTO_HOOK = ITEMS.register("auto_hook",
            () -> new FishingHookItem(new Item.Properties(), "item.kaleidoscope_fish_feast.auto_hook.desc"));
    /** 双联钩：50% 概率额外钓到一条鱼 */
    DeferredItem<Item> TANDEM_HOOK = ITEMS.register("tandem_hook",
            () -> new FishingHookItem(new Item.Properties(), "item.kaleidoscope_fish_feast.tandem_hook.desc"));
    /** 倒刺钩：上鱼难度降低 40% */
    DeferredItem<Item> BARBED_HOOK = ITEMS.register("barbed_hook",
            () -> new FishingHookItem(new Item.Properties(), "item.kaleidoscope_fish_feast.barbed_hook.desc"));
    /** 猪儿虫鱼饵：作为鱼饵时幸运 +3 */
    DeferredItem<Item> CATERPILLAR_BAIT = ITEMS.register("caterpillar_bait",
            () -> new Item(new Item.Properties()));

    // ==================== 鱼叉 ====================
    /** 鱼叉：主世界水中概率叉鱼，投掷伤害 4，耐久 64 */
    DeferredItem<HarpoonItem> HARPOON = ITEMS.register("harpoon",
            () -> new HarpoonItem(harpoonProperties(HarpoonKind.HARPOON, 64), HarpoonKind.HARPOON));
    /** 烈焰鱼叉：下界岩浆中概率叉鱼，近战 6 / 投掷 12 并点燃目标，耐久 128 */
    DeferredItem<HarpoonItem> BLAZING_HARPOON = ITEMS.register("blazing_harpoon",
            () -> new HarpoonItem(harpoonProperties(HarpoonKind.BLAZING, 128).fireResistant(), HarpoonKind.BLAZING));
    /** 虚空鱼叉：末地虚空中概率叉鱼，近战 6 / 投掷 12，耐久 128 */
    DeferredItem<HarpoonItem> VOID_HARPOON = ITEMS.register("void_harpoon",
            () -> new HarpoonItem(harpoonProperties(HarpoonKind.VOID, 128), HarpoonKind.VOID));

    // ==================== 食物 ====================
    /** 糖醋鱼 */
    DeferredItem<BowlFoodBlockItem> SWEET_SOUR_FISH =
            registerBowlFood("sweet_sour_fish", KSFFBlocks.SWEET_SOUR_FISH, KSFFFoods.SWEET_SOUR_FISH);
    /** 剁椒鱼头 */
    DeferredItem<BowlFoodBlockItem> CHOP_BELL_PEPPER_FISH_HEAD =
            registerBowlFood("chop_bell_pepper_fish_head", KSFFBlocks.CHOP_BELL_PEPPER_FISH_HEAD, KSFFFoods.CHOP_BELL_PEPPER_FISH_HEAD);
    /** 水煮鱼片 */
    DeferredItem<BowlFoodBlockItem> FILLETS_BOILED_IN_HOT_CHILI_OIL =
            registerBowlFood("fillets_boiled_in_hot_chili_oil", KSFFBlocks.FILLETS_BOILED_IN_HOT_CHILI_OIL, KSFFFoods.FILLETS_BOILED_IN_HOT_CHILI_OIL);
    /** 酸辣鱼头煲 */
    DeferredItem<BowlFoodBlockItem> SPICY_SOUR_FISH_HEAD_POT_SOUP =
            registerBowlFood("spicy_sour_fish_head_pot_soup", KSFFBlocks.SPICY_SOUR_FISH_HEAD_POT_SOUP, KSFFFoods.SPICY_SOUR_FISH_HEAD_POT_SOUP);
    /** 豉汁蒸鱼头 */
    DeferredItem<BowlFoodBlockItem> BLACK_BEAN_FISH_HEAD =
            registerBowlFood("black_bean_fish_head", KSFFBlocks.BLACK_BEAN_FISH_HEAD, KSFFFoods.BLACK_BEAN_FISH_HEAD);
    /** 葱油清蒸鱼 */
    DeferredItem<BowlFoodBlockItem> SCALLION_STEAMED_FISH =
            registerBowlFood("scallion_steamed_fish", KSFFBlocks.SCALLION_STEAMED_FISH, KSFFFoods.SCALLION_STEAMED_FISH);
    /** 糟溜鱼片 */
    DeferredItem<BowlFoodBlockItem> WINE_SAUCE_FILLET =
            registerBowlFood("wine_sauce_fillet", KSFFBlocks.WINE_SAUCE_FILLET, KSFFFoods.WINE_SAUCE_FILLET);
    /** 宋嫂鱼羹 */
    DeferredItem<BowlFoodBlockItem> SONG_SAO_FISH_SOUP =
            registerBowlFood("song_sao_fish_soup", KSFFBlocks.SONG_SAO_FISH_SOUP, KSFFFoods.SONG_SAO_FISH_SOUP);
    /** 福州鱼丸汤 */
    DeferredItem<BowlFoodBlockItem> FUZHOU_FISH_BALL_SOUP =
            registerBowlFood("fuzhou_fish_ball_soup", KSFFBlocks.FUZHOU_FISH_BALL_SOUP, KSFFFoods.FUZHOU_FISH_BALL_SOUP);
    /** 糯米鱼骨汤 */
    DeferredItem<BowlFoodBlockItem> FISH_BONE_CONGEE =
            registerBowlFood("fish_bone_congee", KSFFBlocks.FISH_BONE_CONGEE, KSFFFoods.FISH_BONE_CONGEE);
    /** 顺德凉拌鱼皮 */
    DeferredItem<BowlFoodBlockItem> SHUNDE_FISH_SKIN =
            registerBowlFood("shunde_fish_skin", KSFFBlocks.SHUNDE_FISH_SKIN, KSFFFoods.SHUNDE_FISH_SKIN);
    /** 香酥炸鱼皮 */
    DeferredItem<BowlFoodBlockItem> CRISPY_FISH_SKIN =
            registerBowlFood("crispy_fish_skin", KSFFBlocks.CRISPY_FISH_SKIN, KSFFFoods.CRISPY_FISH_SKIN);
    /** 鱼肉天妇罗 */
    DeferredItem<BowlFoodBlockItem> FISH_TEMPURA =
            registerBowlFood("fish_tempura", KSFFBlocks.FISH_TEMPURA, KSFFFoods.FISH_TEMPURA);
    /** 椒盐鱼骨 */
    DeferredItem<BowlFoodBlockItem> SALT_PEPPER_FISH_BONES =
            registerBowlFood("salt_pepper_fish_bones", KSFFBlocks.SALT_PEPPER_FISH_BONES, KSFFFoods.SALT_PEPPER_FISH_BONES);
    /** 黄金炸鱼丸 */
    DeferredItem<BowlFoodBlockItem> GOLDEN_FISH_BALLS =
            registerBowlFood("golden_fish_balls", KSFFBlocks.GOLDEN_FISH_BALLS, KSFFFoods.GOLDEN_FISH_BALLS);
    /** 泡椒鱼杂 */
    DeferredItem<BowlFoodBlockItem> PICKLED_PEPPER_FISH_OFFAL =
            registerBowlFood("pickled_pepper_fish_offal", KSFFBlocks.PICKLED_PEPPER_FISH_OFFAL, KSFFFoods.PICKLED_PEPPER_FISH_OFFAL);
    /** 松鼠鳜鱼 */
    DeferredItem<BowlFoodBlockItem> SQUIRREL_MANDARIN_FISH =
            registerBowlFood("squirrel_mandarin_fish", KSFFBlocks.SQUIRREL_MANDARIN_FISH, KSFFFoods.SQUIRREL_MANDARIN_FISH);
    /** 香煎三文鱼 */
    DeferredItem<BowlFoodBlockItem> LIME_SEARED_SALMON =
            registerBowlFood("lime_seared_salmon", KSFFBlocks.LIME_SEARED_SALMON, KSFFFoods.LIME_SEARED_SALMON);
    /** 海苔刺身卷 */
    DeferredItem<BowlFoodBlockItem> NORI_COD_ROLLS =
            registerBowlFood("nori_cod_rolls", KSFFBlocks.NORI_COD_ROLLS, KSFFFoods.NORI_COD_ROLLS);
    /** 蒲烧鳗鱼饭 */
    DeferredItem<BowlFoodBlockItem> KABAYAKI_EEL_RICE =
            registerBowlFood("kabayaki_eel_rice", KSFFBlocks.KABAYAKI_EEL_RICE, KSFFFoods.KABAYAKI_EEL_RICE);
    /** 番茄龙利鱼 */
    DeferredItem<BowlFoodBlockItem> TOMATO_SOLE_FILLET =
            registerBowlFood("tomato_sole_fillet", KSFFBlocks.TOMATO_SOLE_FILLET, KSFFFoods.TOMATO_SOLE_FILLET);
    /** 鱼籽蒸水蛋 */
    DeferredItem<BowlFoodBlockItem> STEAMED_EGG_WITH_FISH_ROE =
            registerBowlFood("steamed_egg_with_fish_roe", KSFFBlocks.STEAMED_EGG_WITH_FISH_ROE, KSFFFoods.STEAMED_EGG_WITH_FISH_ROE);
    /** 砂锅鲫鱼豆腐汤 */
    DeferredItem<BowlFoodBlockItem> CRUCIAN_CARP_TOFU_SOUP =
            registerBowlFood("crucian_carp_tofu_soup", KSFFBlocks.CRUCIAN_CARP_TOFU_SOUP, KSFFFoods.CRUCIAN_CARP_TOFU_SOUP);
    /** 蜜汁鱼排 */
    DeferredItem<BowlFoodBlockItem> HONEY_GLAZED_COD =
            registerBowlFood("honey_glazed_cod", KSFFBlocks.HONEY_GLAZED_COD, KSFFFoods.HONEY_GLAZED_COD);
    /** 双椒炒鱼丁 */
    DeferredItem<BowlFoodBlockItem> TWIN_PEPPER_FISH =
            registerBowlFood("twin_pepper_fish", KSFFBlocks.TWIN_PEPPER_FISH, KSFFFoods.TWIN_PEPPER_FISH);
    /** 海苔鱼籽饭团 */
    DeferredItem<BowlFoodBlockItem> ROE_RICE_BALLS =
            registerBowlFood("roe_rice_balls", KSFFBlocks.ROE_RICE_BALLS, KSFFFoods.ROE_RICE_BALLS);
    /** 三文鱼握寿司 */
    DeferredItem<BowlFoodBlockItem> SALMON_NIGIRI =
            registerBowlFood("salmon_nigiri", KSFFBlocks.SALMON_NIGIRI, KSFFFoods.SALMON_NIGIRI);
    /** 紫菜鱼丸面 */
    DeferredItem<BowlFoodBlockItem> FISH_BALL_NOODLES =
            registerBowlFood("fish_ball_noodles", KSFFBlocks.FISH_BALL_NOODLES, KSFFFoods.FISH_BALL_NOODLES);
    /** 金黄薯鱼饼 */
    DeferredItem<BowlFoodBlockItem> POTATO_FISH_CAKES =
            registerBowlFood("potato_fish_cakes", KSFFBlocks.POTATO_FISH_CAKES, KSFFFoods.POTATO_FISH_CAKES);
    /** 菌菇鱼片煲 */
    DeferredItem<BowlFoodBlockItem> MUSHROOM_FISH_POT =
            registerBowlFood("mushroom_fish_pot", KSFFBlocks.MUSHROOM_FISH_POT, KSFFFoods.MUSHROOM_FISH_POT);
    /** 香辣烤鱼串 */
    DeferredItem<BowlFoodBlockItem> GRILLED_FISH_SKEWERS =
            registerBowlFood("grilled_fish_skewers", KSFFBlocks.GRILLED_FISH_SKEWERS, KSFFFoods.GRILLED_FISH_SKEWERS);
    /** 鱼籽蛋炒饭 */
    DeferredItem<BowlFoodBlockItem> ROE_FRIED_RICE =
            registerBowlFood("roe_fried_rice", KSFFBlocks.ROE_FRIED_RICE, KSFFFoods.ROE_FRIED_RICE);
    /** 生菜鱼松卷 */
    DeferredItem<BowlFoodBlockItem> LETTUCE_FISH_WRAPS =
            registerBowlFood("lettuce_fish_wraps", KSFFBlocks.LETTUCE_FISH_WRAPS, KSFFFoods.LETTUCE_FISH_WRAPS);
    /** 一盘鲜鱼烧麦：右键取出一只鲜鱼烧麦 */
    DeferredItem<PlateBlockItem> FISH_SIU_MAI_PLATE =
            registerPlate("fish_siu_mai_plate", KSFFBlocks.FISH_SIU_MAI_PLATE);

    // ==================== 传说鱼宴 ====================
    /** 龙鱼衔珠宴 */
    DeferredItem<BowlFoodBlockItem> DRAGON_PEARL_BANQUET =
            registerBowlFood("dragon_pearl_banquet", KSFFBlocks.DRAGON_PEARL_BANQUET, KSFFFoods.DRAGON_PEARL_BANQUET);
    /** 蓝泉水晶冻 */
    DeferredItem<BowlFoodBlockItem> PUPFISH_CRYSTAL_ASPIC =
            registerBowlFood("pupfish_crystal_aspic", KSFFBlocks.PUPFISH_CRYSTAL_ASPIC, KSFFFoods.PUPFISH_CRYSTAL_ASPIC);
    /** 点金菊花鱼 */
    DeferredItem<BowlFoodBlockItem> MIDAS_CHRYSANTHEMUM =
            registerBowlFood("midas_chrysanthemum", KSFFBlocks.MIDAS_CHRYSANTHEMUM, KSFFFoods.MIDAS_CHRYSANTHEMUM);
    /** 初代青鳞押寿司 */
    DeferredItem<BowlFoodBlockItem> ALPHA_PRESSED_SUSHI =
            registerBowlFood("alpha_pressed_sushi", KSFFBlocks.ALPHA_PRESSED_SUSHI, KSFFFoods.ALPHA_PRESSED_SUSHI);
    /** 古海腔棘煲 */
    DeferredItem<BowlFoodBlockItem> COELACANTH_CLAYPOT =
            registerBowlFood("coelacanth_claypot", KSFFBlocks.COELACANTH_CLAYPOT, KSFFFoods.COELACANTH_CLAYPOT);
    /** 寻虚流心包（单只可携带）：同样用前置 FoodWithEffectsItem 展示效果 */
    DeferredItem<Item> VOIDSEEKER_BUN = ITEMS.register("voidseeker_bun", () ->
            new FoodWithEffectsItem(KSFFFoods.VOIDSEEKER_BUN));
    /** 寻虚流心包拼盘：右键取出一只寻虚流心包 */
    DeferredItem<PlateBlockItem> VOIDSEEKER_BUN_PLATE =
            registerPlate("voidseeker_bun_plate", KSFFBlocks.VOIDSEEKER_BUN_PLATE);

    // ==================== 联动 ====================
    /** 酸菜魚 */
    DeferredItem<BowlFoodBlockItem> SAUERKRAUT_FISH =
            registerBowlFood("sauerkraut_fish", KSFFBlocks.SAUERKRAUT_FISH, KSFFFoods.SAUERKRAUT_FISH);

    /** 拔丝金海星 */
    DeferredItem<BowlFoodBlockItem> SUGAR_GLAZED_STARFISH =
            registerBowlFood("sugar_glazed_starfish", KSFFBlocks.SUGAR_GLAZED_STARFISH, KSFFFoods.SUGAR_GLAZED_STARFISH);
    /** 海星籽蒸蛋 */
    DeferredItem<BowlFoodBlockItem> STARFISH_ROE_CUSTARD =
            registerBowlFood("starfish_roe_custard", KSFFBlocks.STARFISH_ROE_CUSTARD, KSFFFoods.STARFISH_ROE_CUSTARD);
    /** 照烧章鱼足 */
    DeferredItem<BowlFoodBlockItem> TERIYAKI_PENTAPUS =
            registerBowlFood("teriyaki_pentapus", KSFFBlocks.TERIYAKI_PENTAPUS, KSFFFoods.TERIYAKI_PENTAPUS);
    /** 章鱼小丸子 */
    DeferredItem<BowlFoodBlockItem> TAKOYAKI =
            registerBowlFood("takoyaki", KSFFBlocks.TAKOYAKI, KSFFFoods.TAKOYAKI);
    /** 冰镇水母丝 */
    DeferredItem<BowlFoodBlockItem> ICED_JELLYFISH_RIBBONS =
            registerBowlFood("iced_jellyfish_ribbons", KSFFBlocks.ICED_JELLYFISH_RIBBONS, KSFFFoods.ICED_JELLYFISH_RIBBONS);
    /** 夜光水母冻 */
    DeferredItem<BowlFoodBlockItem> LUMINOUS_JELLYFISH_JELLY =
            registerBowlFood("luminous_jellyfish_jelly", KSFFBlocks.LUMINOUS_JELLYFISH_JELLY, KSFFFoods.LUMINOUS_JELLYFISH_JELLY);
    /** 蛋黄焗海螺 */
    DeferredItem<BowlFoodBlockItem> YOLK_BAKED_CONCH =
            registerBowlFood("yolk_baked_conch", KSFFBlocks.YOLK_BAKED_CONCH, KSFFFoods.YOLK_BAKED_CONCH);
    /** 螺片鲜鱼汤 */
    DeferredItem<BowlFoodBlockItem> CONCH_FISH_SOUP =
            registerBowlFood("conch_fish_soup", KSFFBlocks.CONCH_FISH_SOUP, KSFFFoods.CONCH_FISH_SOUP);
    /** 章鱼水母双拼 */
    DeferredItem<BowlFoodBlockItem> PENTAPUS_JELLYFISH_PLATTER =
            registerBowlFood("pentapus_jellyfish_platter", KSFFBlocks.PENTAPUS_JELLYFISH_PLATTER, KSFFFoods.PENTAPUS_JELLYFISH_PLATTER);

    private static Item.Properties harpoonProperties(HarpoonKind kind, int durability) {
        return new Item.Properties()
                .stacksTo(1)
                .durability(durability)
                .attributes(HarpoonItem.createHarpoonAttributes(kind))
                .component(DataComponents.TOOL, TridentItem.createToolProperties());
    }

    private static DeferredItem<BowlFoodBlockItem> registerBowlFood(String name, DeferredBlock<? extends Block> block, FoodProperties food) {
        return ITEMS.register(name, () -> new BowlFoodBlockItem(block.get(), food, Items.BOWL));
    }

    private static DeferredItem<PlateBlockItem> registerPlate(String name, DeferredBlock<? extends Block> block) {
        return ITEMS.register(name, () -> new PlateBlockItem(block.get(), name));
    }

    static void register(IEventBus bus) {
        ITEMS.register(bus);
    }
}
