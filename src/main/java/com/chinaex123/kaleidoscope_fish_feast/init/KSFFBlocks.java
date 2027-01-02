package com.chinaex123.kaleidoscope_fish_feast.init;

import com.chinaex123.kaleidoscope_fish_feast.KaleidoscopeFishFeast;
import com.chinaex123.kaleidoscope_fish_feast.block.DeepFryerBlock;
import com.chinaex123.kaleidoscope_fish_feast.block.DragonPearlBanquetBlock;
import com.chinaex123.kaleidoscope_fish_feast.block.FryingSkimmerBlock;
import com.github.ysbbbbbb.kaleidoscopecookery.block.decoration.CandiedSkewerBlock;
import com.github.ysbbbbbb.kaleidoscopecookery.block.decoration.PlateBlock;
import com.github.ysbbbbbb.kaleidoscopecookery.block.food.FoodBiteBlock;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;

import java.util.List;
import java.util.function.Supplier;

public interface KSFFBlocks {
    DeferredRegister<Block> BLOCKS = DeferredRegister.create(Registries.BLOCK, KaleidoscopeFishFeast.MODID);

    // ==================== 传统鱼宴 ====================
    /** 糖醋鱼 */
    RegistryObject<FoodBiteBlock> SWEET_SOUR_FISH = dish("sweet_sour_fish", KSFFFoods.SWEET_SOUR_FISH);
    /** 剁椒鱼头 */
    RegistryObject<FoodBiteBlock> CHOP_BELL_PEPPER_FISH_HEAD = dish("chop_bell_pepper_fish_head", KSFFFoods.CHOP_BELL_PEPPER_FISH_HEAD);
    /** 水煮鱼片 */
    RegistryObject<FoodBiteBlock> FILLETS_BOILED_IN_HOT_CHILI_OIL = dish("fillets_boiled_in_hot_chili_oil", KSFFFoods.FILLETS_BOILED_IN_HOT_CHILI_OIL);
    /** 酸辣鱼头煲 */
    RegistryObject<FoodBiteBlock> SPICY_SOUR_FISH_HEAD_POT_SOUP = bowl("spicy_sour_fish_head_pot_soup", KSFFFoods.SPICY_SOUR_FISH_HEAD_POT_SOUP);
    /** 豉汁蒸鱼头 */
    RegistryObject<FoodBiteBlock> BLACK_BEAN_FISH_HEAD = dish("black_bean_fish_head", KSFFFoods.BLACK_BEAN_FISH_HEAD);
    /** 葱油清蒸鱼 */
    RegistryObject<FoodBiteBlock> SCALLION_STEAMED_FISH = dish("scallion_steamed_fish", KSFFFoods.SCALLION_STEAMED_FISH);
    /** 糟溜鱼片 */
    RegistryObject<FoodBiteBlock> WINE_SAUCE_FILLET = dish("wine_sauce_fillet", KSFFFoods.WINE_SAUCE_FILLET);
    /** 宋嫂鱼羹 */
    RegistryObject<FoodBiteBlock> SONG_SAO_FISH_SOUP = bowl("song_sao_fish_soup", KSFFFoods.SONG_SAO_FISH_SOUP);
    /** 福州鱼丸汤 */
    RegistryObject<FoodBiteBlock> FUZHOU_FISH_BALL_SOUP = bowl("fuzhou_fish_ball_soup", KSFFFoods.FUZHOU_FISH_BALL_SOUP);
    /** 糯米鱼骨汤 */
    RegistryObject<FoodBiteBlock> FISH_BONE_CONGEE = bowl("fish_bone_congee", KSFFFoods.FISH_BONE_CONGEE);
    /** 顺德凉拌鱼皮 */
    RegistryObject<FoodBiteBlock> SHUNDE_FISH_SKIN = dish("shunde_fish_skin", KSFFFoods.SHUNDE_FISH_SKIN);
    /** 香酥炸鱼皮 */
    RegistryObject<FoodBiteBlock> CRISPY_FISH_SKIN = dish("crispy_fish_skin", KSFFFoods.CRISPY_FISH_SKIN);
    /** 鱼肉天妇罗 */
    RegistryObject<FoodBiteBlock> FISH_TEMPURA = dish("fish_tempura", KSFFFoods.FISH_TEMPURA);
    /** 椒盐鱼骨 */
    RegistryObject<FoodBiteBlock> SALT_PEPPER_FISH_BONES = dish("salt_pepper_fish_bones", KSFFFoods.SALT_PEPPER_FISH_BONES);
    /** 黄金炸鱼丸 */
    RegistryObject<FoodBiteBlock> GOLDEN_FISH_BALLS = dish("golden_fish_balls", KSFFFoods.GOLDEN_FISH_BALLS);
    /** 泡椒鱼杂 */
    RegistryObject<FoodBiteBlock> PICKLED_PEPPER_FISH_OFFAL = dish("pickled_pepper_fish_offal", KSFFFoods.PICKLED_PEPPER_FISH_OFFAL);
    /** 松鼠鳜鱼 */
    RegistryObject<FoodBiteBlock> SQUIRREL_MANDARIN_FISH = dish("squirrel_mandarin_fish", KSFFFoods.SQUIRREL_MANDARIN_FISH);
    /** 香煎三文鱼 */
    RegistryObject<FoodBiteBlock> LIME_SEARED_SALMON = dish("lime_seared_salmon", KSFFFoods.LIME_SEARED_SALMON);
    /** 海苔刺身卷 */
    RegistryObject<FoodBiteBlock> NORI_COD_ROLLS = dish("nori_cod_rolls", KSFFFoods.NORI_COD_ROLLS);
    /** 蒲烧鳗鱼饭 */
    RegistryObject<FoodBiteBlock> KABAYAKI_EEL_RICE = dish("kabayaki_eel_rice", KSFFFoods.KABAYAKI_EEL_RICE);
    /** 番茄龙利鱼 */
    RegistryObject<FoodBiteBlock> TOMATO_SOLE_FILLET = dish("tomato_sole_fillet", KSFFFoods.TOMATO_SOLE_FILLET);
    /** 鱼籽蒸水蛋 */
    RegistryObject<FoodBiteBlock> STEAMED_EGG_WITH_FISH_ROE = dish("steamed_egg_with_fish_roe", KSFFFoods.STEAMED_EGG_WITH_FISH_ROE);
    /** 砂锅鲫鱼豆腐汤 */
    RegistryObject<FoodBiteBlock> CRUCIAN_CARP_TOFU_SOUP = bowl("crucian_carp_tofu_soup", KSFFFoods.CRUCIAN_CARP_TOFU_SOUP);
    /** 蜜汁鱼排 */
    RegistryObject<FoodBiteBlock> HONEY_GLAZED_COD = dish("honey_glazed_cod", KSFFFoods.HONEY_GLAZED_COD);
    /** 双椒炒鱼丁 */
    RegistryObject<FoodBiteBlock> TWIN_PEPPER_FISH = dish("twin_pepper_fish", KSFFFoods.TWIN_PEPPER_FISH);
    /** 海苔鱼籽饭团 */
    RegistryObject<FoodBiteBlock> ROE_RICE_BALLS = dish("roe_rice_balls", KSFFFoods.ROE_RICE_BALLS);
    /** 三文鱼握寿司 */
    RegistryObject<FoodBiteBlock> SALMON_NIGIRI = dish("salmon_nigiri", KSFFFoods.SALMON_NIGIRI);
    /** 紫菜鱼丸面 */
    RegistryObject<FoodBiteBlock> FISH_BALL_NOODLES = bowl("fish_ball_noodles", KSFFFoods.FISH_BALL_NOODLES);
    /** 金黄薯鱼饼 */
    RegistryObject<FoodBiteBlock> POTATO_FISH_CAKES = dish("potato_fish_cakes", KSFFFoods.POTATO_FISH_CAKES);
    /** 菌菇鱼片煲 */
    RegistryObject<FoodBiteBlock> MUSHROOM_FISH_POT = bowl("mushroom_fish_pot", KSFFFoods.MUSHROOM_FISH_POT);
    /** 香辣烤鱼串 */
    RegistryObject<FoodBiteBlock> GRILLED_FISH_SKEWERS = dish("grilled_fish_skewers", KSFFFoods.GRILLED_FISH_SKEWERS);
    /** 鱼籽蛋炒饭 */
    RegistryObject<FoodBiteBlock> ROE_FRIED_RICE = dish("roe_fried_rice", KSFFFoods.ROE_FRIED_RICE);
    /** 生菜鱼松卷 */
    RegistryObject<FoodBiteBlock> LETTUCE_FISH_WRAPS = dish("lettuce_fish_wraps", KSFFFoods.LETTUCE_FISH_WRAPS);
    /** 一盘鲜鱼烧麦：右键取出一只鲜鱼烧麦。此处用 lambda 延迟取 item，避免 KSFFBlocks/KSFFItems 静态字段循环初始化。 */
    RegistryObject<PlateBlock> FISH_SIU_MAI_PLATE = plateBlock("fish_siu_mai_plate",
            () -> KSFFItems.FISH_SIU_MAI.get());

    // ==================== 传说鱼宴 ====================
    /** 龙鱼衔珠宴 */
    RegistryObject<FoodBiteBlock> DRAGON_PEARL_BANQUET = BLOCKS.register("dragon_pearl_banquet",
            () -> new DragonPearlBanquetBlock(KSFFFoods.DRAGON_PEARL_BANQUET, 6));
    /** 蓝泉水晶冻 */
    RegistryObject<FoodBiteBlock> PUPFISH_CRYSTAL_ASPIC = smallPlate("pupfish_crystal_aspic", KSFFFoods.PUPFISH_CRYSTAL_ASPIC);
    /** 点金菊花鱼 */
    RegistryObject<FoodBiteBlock> MIDAS_CHRYSANTHEMUM = smallPlate("midas_chrysanthemum", KSFFFoods.MIDAS_CHRYSANTHEMUM);
    /** 初代青鳞押寿司 */
    RegistryObject<FoodBiteBlock> ALPHA_PRESSED_SUSHI = smallPlate("alpha_pressed_sushi", KSFFFoods.ALPHA_PRESSED_SUSHI);
    /** 古海腔棘煲 */
    RegistryObject<FoodBiteBlock> COELACANTH_CLAYPOT = smallPlate("coelacanth_claypot", KSFFFoods.COELACANTH_CLAYPOT);
    /** 寻虚流心包拼盘：右键取出一只寻虚流心包 */
    RegistryObject<PlateBlock> VOIDSEEKER_BUN_PLATE = plateBlock("voidseeker_bun_plate",
            () -> KSFFItems.VOIDSEEKER_BUN.get());

    // ==================== 联动 ====================
    /** 酸菜魚 */
    RegistryObject<FoodBiteBlock> SAUERKRAUT_FISH = dish("sauerkraut_fish", KSFFFoods.SAUERKRAUT_FISH);

    /** 拔丝金海星 */
    RegistryObject<FoodBiteBlock> SUGAR_GLAZED_STARFISH = dish("sugar_glazed_starfish", KSFFFoods.SUGAR_GLAZED_STARFISH);
    /** 海星籽蒸蛋 */
    RegistryObject<FoodBiteBlock> STARFISH_ROE_CUSTARD = dish("starfish_roe_custard", KSFFFoods.STARFISH_ROE_CUSTARD);
    /** 照烧章鱼足 */
    RegistryObject<FoodBiteBlock> TERIYAKI_PENTAPUS = dish("teriyaki_pentapus", KSFFFoods.TERIYAKI_PENTAPUS);
    /** 章鱼小丸子 */
    RegistryObject<FoodBiteBlock> TAKOYAKI = dish("takoyaki", KSFFFoods.TAKOYAKI);
    /** 冰镇水母丝 */
    RegistryObject<FoodBiteBlock> ICED_JELLYFISH_RIBBONS = bowl("iced_jellyfish_ribbons", KSFFFoods.ICED_JELLYFISH_RIBBONS);
    /** 夜光水母冻 */
    RegistryObject<FoodBiteBlock> LUMINOUS_JELLYFISH_JELLY = bowl("luminous_jellyfish_jelly", KSFFFoods.LUMINOUS_JELLYFISH_JELLY);
    /** 蛋黄焗海螺 */
    RegistryObject<FoodBiteBlock> YOLK_BAKED_CONCH = dish("yolk_baked_conch", KSFFFoods.YOLK_BAKED_CONCH);
    /** 螺片鲜鱼汤 */
    RegistryObject<FoodBiteBlock> CONCH_FISH_SOUP = bowl("conch_fish_soup", KSFFFoods.CONCH_FISH_SOUP);
    /** 章鱼水母双拼 */
    RegistryObject<FoodBiteBlock> PENTAPUS_JELLYFISH_PLATTER = dish("pentapus_jellyfish_platter", KSFFFoods.PENTAPUS_JELLYFISH_PLATTER);

    // ==================== 糖葫芦 ====================
    /** 基岩虫糖葫芦（直立） */
    RegistryObject<Block> CANDIED_BEDROCK_BUG_SKEWER_UPRIGHT = candiedSkewer(
            "candied_bedrock_bug_skewer_upright", 12, true,
            () -> KSFFItems.CANDIED_BEDROCK_BUG_SKEWER.get(), 8);
    /** 基岩虫糖葫芦（横放） */
    RegistryObject<Block> CANDIED_BEDROCK_BUG_SKEWER_SIDE = candiedSkewer(
            "candied_bedrock_bug_skewer_side", 5, false,
            () -> KSFFItems.CANDIED_BEDROCK_BUG_SKEWER.get(), 8);
    /** 白炽幼虫糖葫芦（直立） */
    RegistryObject<Block> CANDIED_INCANDESCENT_LARVA_SKEWER_UPRIGHT = candiedSkewer(
            "candied_incandescent_larva_skewer_upright", 12, true,
            () -> KSFFItems.CANDIED_INCANDESCENT_LARVA_SKEWER.get(), 8);
    /** 白炽幼虫糖葫芦（横放） */
    RegistryObject<Block> CANDIED_INCANDESCENT_LARVA_SKEWER_SIDE = candiedSkewer(
            "candied_incandescent_larva_skewer_side", 5, false,
            () -> KSFFItems.CANDIED_INCANDESCENT_LARVA_SKEWER.get(), 8);

    // ==================== 厨具 ====================
    /** 油炸锅 */
    RegistryObject<DeepFryerBlock> DEEP_FRYER = BLOCKS.register("deep_fryer", DeepFryerBlock::new);
    /** 油炸漏网 */
    RegistryObject<FryingSkimmerBlock> FRYING_SKIMMER = BLOCKS.register("frying_skimmer",
            () -> new FryingSkimmerBlock(BlockBehaviour.Properties.of()
                    .mapColor(MapColor.METAL)
                    .strength(1.0F)
                    .sound(SoundType.METAL)
                    .noOcclusion()));

    private static RegistryObject<FoodBiteBlock> dish(String name, FoodProperties food) {
        return registerFood(name, food, 4, false);
    }

    private static RegistryObject<FoodBiteBlock> bowl(String name, FoodProperties food) {
        return registerFood(name, food, 4, true);
    }

    private static RegistryObject<PlateBlock> plateBlock(String name, Supplier<Item> item) {
        return BLOCKS.register(name, () -> new PlateBlock(5, List.<Supplier<Item>>of(item)));
    }

    private static RegistryObject<FoodBiteBlock> largeDish(String name, FoodProperties food) {
        return registerFood(name, food, 6, false);
    }

    private static RegistryObject<FoodBiteBlock> smallPlate(String name, FoodProperties food) {
        return registerFood(name, food, 3, false);
    }

    private static RegistryObject<FoodBiteBlock> registerFood(String name, FoodProperties food, int maxBites, boolean bowlShape) {
        return BLOCKS.register(name, () -> {
            FoodBiteBlock block = new FoodBiteBlock(food, maxBites, null);
            return bowlShape ? block.setAABB(Block.box(2, 0, 2, 14, 6, 14)) : block;
        });
    }

    private static RegistryObject<Block> candiedSkewer(String name, int maxCount, boolean upright,
                                                       Supplier<Item> item, int lightLevel) {
        return BLOCKS.register(name, () -> new CandiedSkewerBlock(maxCount, item, lightLevel, upright));
    }

    static void register(IEventBus bus) {
        BLOCKS.register(bus);
        KSFFBlockEntityTypes.register(bus);
    }
}
