package com.chinaex123.kaleidoscope_fish_feast.init;

import com.chinaex123.kaleidoscope_fish_feast.util.FoodBuilderHelper;
import net.minecraft.world.food.FoodProperties;

public interface KSFFFoods {

    // ==================== 食材 ====================
    FoodProperties FISH_MEAT_ITEM = FoodBuilderHelper.simple(3, 0.6F);
    FoodProperties FISH_PART = FoodBuilderHelper.simple(2, 0.4F);
    FoodProperties FISH_ROE_ITEM = FoodBuilderHelper.simple(2, 1.0F);
    FoodProperties RAW_FISH_BALL = FoodBuilderHelper.simple(2, 0.6F);
    FoodProperties SIU_MAI = FoodBuilderHelper.simple(3, 0.8F);
    /** 海星籽 */
    FoodProperties STARFISH_ROE = FoodBuilderHelper.simple(2, 1.0F);
    /** 章鱼足 */
    FoodProperties PENTAPUS_ARM = FoodBuilderHelper.simple(3, 0.6F);
    /** 水母丝 */
    FoodProperties JELLYFISH_RIBBONS = FoodBuilderHelper.simple(2, 0.6F);
    /** 海螺肉 */
    FoodProperties CONCH_MEAT = FoodBuilderHelper.simple(3, 0.6F);
    /** 基岩虫串 */
    FoodProperties BEDROCK_BUG_SKEWER = FoodBuilderHelper.simple(4, 0.8F);
    /** 白炽幼虫串 */
    FoodProperties INCANDESCENT_LARVA_SKEWER = FoodBuilderHelper.simple(4, 0.8F);
    /** 基岩虫糖葫芦 */
    FoodProperties CANDIED_BEDROCK_BUG_SKEWER = FoodBuilderHelper.simple(6, 1.2F);
    /** 白炽幼虫糖葫芦 */
    FoodProperties CANDIED_INCANDESCENT_LARVA_SKEWER = FoodBuilderHelper.simple(6, 1.2F);

    // ==================== 传统鱼宴 ====================
    /** 糖醋鱼 */
    FoodProperties SWEET_SOUR_FISH = FoodBuilderHelper.simple(12, 1.4F);
    /** 剁椒鱼头 */
    FoodProperties CHOP_BELL_PEPPER_FISH_HEAD = FoodBuilderHelper.simple(12, 1.4F);
    /** 水煮鱼片 */
    FoodProperties FILLETS_BOILED_IN_HOT_CHILI_OIL = FoodBuilderHelper.simple(13, 1.4F);
    /** 酸菜魚 */
    FoodProperties SAUERKRAUT_FISH = FoodBuilderHelper.simple(12, 1.4F);
    /** 酸辣鱼头煲 */
    FoodProperties SPICY_SOUR_FISH_HEAD_POT_SOUP = FoodBuilderHelper.simple(10, 1.6F);
    /** 豉汁蒸鱼头 */
    FoodProperties BLACK_BEAN_FISH_HEAD = FoodBuilderHelper.simple(11, 1.4F);
    /** 葱油清蒸鱼 */
    FoodProperties SCALLION_STEAMED_FISH = FoodBuilderHelper.simple(12, 1.4F);
    /** 糟溜鱼片 */
    FoodProperties WINE_SAUCE_FILLET = FoodBuilderHelper.simple(10, 1.4F);
    /** 宋嫂鱼羹 */
    FoodProperties SONG_SAO_FISH_SOUP = FoodBuilderHelper.simple(9, 1.6F);
    /** 福州鱼丸汤 */
    FoodProperties FUZHOU_FISH_BALL_SOUP = FoodBuilderHelper.simple(9, 1.6F);
    /** 糯米鱼骨汤 */
    FoodProperties FISH_BONE_CONGEE = FoodBuilderHelper.simple(8, 1.6F);
    /** 顺德凉拌鱼皮 */
    FoodProperties SHUNDE_FISH_SKIN = FoodBuilderHelper.simple(7, 1.2F);
    /** 香酥炸鱼皮 */
    FoodProperties CRISPY_FISH_SKIN = FoodBuilderHelper.simple(6, 1.2F);
    /** 鱼肉天妇罗 */
    FoodProperties FISH_TEMPURA = FoodBuilderHelper.simple(8, 1.2F);
    /** 椒盐鱼骨 */
    FoodProperties SALT_PEPPER_FISH_BONES = FoodBuilderHelper.simple(6, 1.2F);
    /** 黄金炸鱼丸 */
    FoodProperties GOLDEN_FISH_BALLS = FoodBuilderHelper.simple(8, 1.4F);
    /** 泡椒鱼杂 */
    FoodProperties PICKLED_PEPPER_FISH_OFFAL = FoodBuilderHelper.simple(9, 1.4F);
    /** 松鼠鳜鱼 */
    FoodProperties SQUIRREL_MANDARIN_FISH = FoodBuilderHelper.simple(12, 1.4F);
    /** 香煎三文鱼 */
    FoodProperties LIME_SEARED_SALMON = FoodBuilderHelper.simple(11, 1.4F);
    /** 海苔刺身卷 */
    FoodProperties NORI_COD_ROLLS = FoodBuilderHelper.simple(8, 1.2F);
    /** 蒲烧鳗鱼饭 */
    FoodProperties KABAYAKI_EEL_RICE = FoodBuilderHelper.simple(13, 1.4F);
    /** 番茄龙利鱼 */
    FoodProperties TOMATO_SOLE_FILLET = FoodBuilderHelper.simple(10, 1.4F);
    /** 鱼籽蒸水蛋 */
    FoodProperties STEAMED_EGG_WITH_FISH_ROE = FoodBuilderHelper.simple(9, 1.4F);
    /** 砂锅鲫鱼豆腐汤 */
    FoodProperties CRUCIAN_CARP_TOFU_SOUP = FoodBuilderHelper.simple(9, 1.6F);
    /** 蜜汁鱼排 */
    FoodProperties HONEY_GLAZED_COD = FoodBuilderHelper.simple(11, 1.4F);
    /** 双椒炒鱼丁 */
    FoodProperties TWIN_PEPPER_FISH = FoodBuilderHelper.simple(10, 1.4F);
    /** 海苔鱼籽饭团 */
    FoodProperties ROE_RICE_BALLS = FoodBuilderHelper.simple(9, 1.2F);
    /** 三文鱼握寿司 */
    FoodProperties SALMON_NIGIRI = FoodBuilderHelper.simple(8, 1.2F);
    /** 紫菜鱼丸面 */
    FoodProperties FISH_BALL_NOODLES = FoodBuilderHelper.simple(10, 1.6F);
    /** 金黄薯鱼饼 */
    FoodProperties POTATO_FISH_CAKES = FoodBuilderHelper.simple(9, 1.4F);
    /** 菌菇鱼片煲 */
    FoodProperties MUSHROOM_FISH_POT = FoodBuilderHelper.simple(10, 1.6F);
    /** 香辣烤鱼串 */
    FoodProperties GRILLED_FISH_SKEWERS = FoodBuilderHelper.simple(9, 1.4F);
    /** 鱼籽蛋炒饭 */
    FoodProperties ROE_FRIED_RICE = FoodBuilderHelper.simple(11, 1.4F);
    /** 生菜鱼松卷 */
    FoodProperties LETTUCE_FISH_WRAPS = FoodBuilderHelper.simple(8, 1.2F);
    /** 一盘鲜鱼烧麦 */
    FoodProperties FISH_SIU_MAI_PLATE = FoodBuilderHelper.simple(10, 1.4F);

    /** 拔丝金海星 */
    FoodProperties SUGAR_GLAZED_STARFISH = FoodBuilderHelper.simple(10, 1.4F);
    /** 海星籽蒸蛋 */
    FoodProperties STARFISH_ROE_CUSTARD = FoodBuilderHelper.simple(9, 1.4F);
    /** 照烧章鱼足 */
    FoodProperties TERIYAKI_PENTAPUS = FoodBuilderHelper.simple(11, 1.4F);
    /** 章鱼小丸子 */
    FoodProperties TAKOYAKI = FoodBuilderHelper.simple(9, 1.4F);
    /** 冰镇水母丝 */
    FoodProperties ICED_JELLYFISH_RIBBONS = FoodBuilderHelper.simple(6, 1.0F);
    /** 夜光水母冻 */
    FoodProperties LUMINOUS_JELLYFISH_JELLY = FoodBuilderHelper.simple(7, 1.0F);
    /** 蛋黄焗海螺 */
    FoodProperties YOLK_BAKED_CONCH = FoodBuilderHelper.simple(10, 1.4F);
    /** 螺片鲜鱼汤 */
    FoodProperties CONCH_FISH_SOUP = FoodBuilderHelper.simple(9, 1.6F);
    /** 章鱼水母双拼 */
    FoodProperties PENTAPUS_JELLYFISH_PLATTER = FoodBuilderHelper.simple(12, 1.4F);

    // ==================== 传说鱼宴 ====================
    /** 龙鱼衔珠宴（每份） */
    FoodProperties DRAGON_PEARL_BANQUET = FoodBuilderHelper.simple(8, 0.8F);
    /** 蓝泉水晶冻 */
    FoodProperties PUPFISH_CRYSTAL_ASPIC = FoodBuilderHelper.simple(4, 0.6F);
    /** 点金菊花鱼 */
    FoodProperties MIDAS_CHRYSANTHEMUM = FoodBuilderHelper.simple(6, 0.8F);
    /** 初代青鳞押寿司 */
    FoodProperties ALPHA_PRESSED_SUSHI = FoodBuilderHelper.simple(5, 0.75F);
    /** 古海腔棘煲 */
    FoodProperties COELACANTH_CLAYPOT = FoodBuilderHelper.simple(6, 0.75F);
    /** 寻虚流心包（单只 / 拼盘每份） */
    FoodProperties VOIDSEEKER_BUN = FoodBuilderHelper.simple(6, 0.7F);
}
