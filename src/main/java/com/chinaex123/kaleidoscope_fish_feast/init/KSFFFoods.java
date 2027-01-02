package com.chinaex123.kaleidoscope_fish_feast.init;

import com.chinaex123.kaleidoscope_fish_feast.util.EffectPair;
import com.chinaex123.kaleidoscope_fish_feast.util.FoodBuilderHelper;
import com.github.ysbbbbbb.kaleidoscopecookery.init.ModEffects;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.food.FoodProperties;

import java.util.function.Supplier;

public interface KSFFFoods {

    // ==================== 食材 ====================
    FoodProperties FISH_MEAT_ITEM = FoodBuilderHelper.simpleAlwaysEdible(3, 0.6F);
    FoodProperties FISH_PART = FoodBuilderHelper.simpleAlwaysEdible(2, 0.4F);
    FoodProperties FISH_ROE_ITEM = FoodBuilderHelper.simpleAlwaysEdible(2, 1.0F);
    FoodProperties RAW_FISH_BALL = FoodBuilderHelper.simpleAlwaysEdible(2, 0.6F);
    /** 鲜鱼烧麦（单只）：从一盘鲜鱼烧麦右键取出，带原本拼盘的效果 */
    FoodProperties SIU_MAI = FoodBuilderHelper.simpleAlwaysEdible(3, 0.8F,
            custom(ModEffects.PRESERVATION), vanilla(MobEffects.SATURATION), custom(KSFFEffect.LUCKY_CATCH));
    /** 海星籽 */
    FoodProperties STARFISH_ROE = FoodBuilderHelper.simpleAlwaysEdible(2, 1.0F);
    /** 章鱼足 */
    FoodProperties PENTAPUS_ARM = FoodBuilderHelper.simpleAlwaysEdible(3, 0.6F);
    /** 水母丝 */
    FoodProperties JELLYFISH_RIBBONS = FoodBuilderHelper.simpleAlwaysEdible(2, 0.6F);
    /** 海螺肉 */
    FoodProperties CONCH_MEAT = FoodBuilderHelper.simpleAlwaysEdible(3, 0.6F);
    /** 基岩虫串 */
    FoodProperties BEDROCK_BUG_SKEWER = FoodBuilderHelper.simpleAlwaysEdible(4, 0.8F);
    /** 白炽幼虫串 */
    FoodProperties INCANDESCENT_LARVA_SKEWER = FoodBuilderHelper.simpleAlwaysEdible(4, 0.8F);
    /** 基岩虫糖葫芦 */
    FoodProperties CANDIED_BEDROCK_BUG_SKEWER = FoodBuilderHelper.simpleAlwaysEdible(6, 1.2F);
    /** 白炽幼虫糖葫芦 */
    FoodProperties CANDIED_INCANDESCENT_LARVA_SKEWER = FoodBuilderHelper.simpleAlwaysEdible(6, 1.2F);

    // ==================== 传统鱼宴 ====================
    /** 糖醋鱼 */
    FoodProperties SWEET_SOUR_FISH = FoodBuilderHelper.simpleAlwaysEdible(12, 1.4F,
            custom(KSFFEffect.WARM_BELLY), custom(ModEffects.VIGOR));
    /** 剁椒鱼头 */
    FoodProperties CHOP_BELL_PEPPER_FISH_HEAD = FoodBuilderHelper.simpleAlwaysEdible(12, 1.4F,
            custom(ModEffects.HINDER), vanilla(MobEffects.DAMAGE_BOOST));
    /** 水煮鱼片 */
    FoodProperties FILLETS_BOILED_IN_HOT_CHILI_OIL = FoodBuilderHelper.simpleAlwaysEdible(13, 1.4F,
            custom(ModEffects.HINDER), vanilla(MobEffects.DAMAGE_BOOST), custom(KSFFEffect.WARM_BELLY));
    /** 酸菜魚 */
    FoodProperties SAUERKRAUT_FISH = FoodBuilderHelper.simpleAlwaysEdible(12, 1.4F,
            custom(KSFFEffect.WARM_BELLY), custom(ModEffects.HINDER));
    /** 酸辣鱼头煲 */
    FoodProperties SPICY_SOUR_FISH_HEAD_POT_SOUP = FoodBuilderHelper.simpleAlwaysEdible(10, 1.6F,
            custom(ModEffects.WARMTH), custom(KSFFEffect.WARM_BELLY));
    /** 豉汁蒸鱼头 */
    FoodProperties BLACK_BEAN_FISH_HEAD = FoodBuilderHelper.simpleAlwaysEdible(11, 1.4F,
            custom(ModEffects.PRESERVATION), vanilla(MobEffects.REGENERATION));
    /** 葱油清蒸鱼 */
    FoodProperties SCALLION_STEAMED_FISH = FoodBuilderHelper.simpleAlwaysEdible(12, 1.4F,
            custom(ModEffects.PRESERVATION), vanilla(MobEffects.REGENERATION));
    /** 糟溜鱼片 */
    FoodProperties WINE_SAUCE_FILLET = FoodBuilderHelper.simpleAlwaysEdible(10, 1.4F,
            custom(KSFFEffect.WARM_BELLY), vanilla(MobEffects.MOVEMENT_SPEED));
    /** 宋嫂鱼羹 */
    FoodProperties SONG_SAO_FISH_SOUP = FoodBuilderHelper.simpleAlwaysEdible(9, 1.6F,
            custom(ModEffects.WARMTH), vanilla(MobEffects.REGENERATION), custom(KSFFEffect.WARM_BELLY));
    /** 福州鱼丸汤 */
    FoodProperties FUZHOU_FISH_BALL_SOUP = FoodBuilderHelper.simpleAlwaysEdible(9, 1.6F,
            custom(ModEffects.WARMTH), vanilla(MobEffects.SATURATION));
    /** 糯米鱼骨汤 */
    FoodProperties FISH_BONE_CONGEE = FoodBuilderHelper.simpleAlwaysEdible(8, 1.6F,
            custom(KSFFEffect.STURDY_BONES), custom(ModEffects.WARMTH));
    /** 顺德凉拌鱼皮 */
    FoodProperties SHUNDE_FISH_SKIN = FoodBuilderHelper.simpleAlwaysEdible(7, 1.2F,
            custom(ModEffects.PRESERVATION), vanilla(MobEffects.MOVEMENT_SPEED));
    /** 香酥炸鱼皮 */
    FoodProperties CRISPY_FISH_SKIN = FoodBuilderHelper.simpleAlwaysEdible(6, 1.2F,
            custom(KSFFEffect.CRISPY_SHELL), custom(ModEffects.VIGOR));
    /** 鱼肉天妇罗 */
    FoodProperties FISH_TEMPURA = FoodBuilderHelper.simpleAlwaysEdible(8, 1.2F,
            custom(KSFFEffect.CRISPY_SHELL), vanilla(MobEffects.MOVEMENT_SPEED));
    /** 椒盐鱼骨 */
    FoodProperties SALT_PEPPER_FISH_BONES = FoodBuilderHelper.simpleAlwaysEdible(6, 1.2F,
            custom(KSFFEffect.STURDY_BONES), custom(ModEffects.HINDER));
    /** 黄金炸鱼丸 */
    FoodProperties GOLDEN_FISH_BALLS = FoodBuilderHelper.simpleAlwaysEdible(8, 1.4F,
            custom(KSFFEffect.CRISPY_SHELL), vanilla(MobEffects.SATURATION));
    /** 泡椒鱼杂 */
    FoodProperties PICKLED_PEPPER_FISH_OFFAL = FoodBuilderHelper.simpleAlwaysEdible(9, 1.4F,
            custom(ModEffects.HINDER), custom(KSFFEffect.WARM_BELLY));
    /** 松鼠鳜鱼 */
    FoodProperties SQUIRREL_MANDARIN_FISH = FoodBuilderHelper.simpleAlwaysEdible(12, 1.4F,
            custom(ModEffects.VIGOR), vanilla(MobEffects.MOVEMENT_SPEED), custom(KSFFEffect.LUCKY_CATCH));
    /** 香煎三文鱼 */
    FoodProperties LIME_SEARED_SALMON = FoodBuilderHelper.simpleAlwaysEdible(11, 1.4F,
            custom(ModEffects.WARMTH), custom(ModEffects.VIGOR), vanilla(MobEffects.WATER_BREATHING));
    /** 海苔刺身卷 */
    FoodProperties NORI_COD_ROLLS = FoodBuilderHelper.simpleAlwaysEdible(8, 1.2F,
            custom(ModEffects.PRESERVATION), vanilla(MobEffects.WATER_BREATHING));
    /** 蒲烧鳗鱼饭 */
    FoodProperties KABAYAKI_EEL_RICE = FoodBuilderHelper.simpleAlwaysEdible(13, 1.4F,
            custom(KSFFEffect.WARM_BELLY), vanilla(MobEffects.SATURATION), custom(ModEffects.VIGOR));
    /** 番茄龙利鱼 */
    FoodProperties TOMATO_SOLE_FILLET = FoodBuilderHelper.simpleAlwaysEdible(10, 1.4F,
            custom(ModEffects.WARMTH), vanilla(MobEffects.REGENERATION));
    /** 鱼籽蒸水蛋 */
    FoodProperties STEAMED_EGG_WITH_FISH_ROE = FoodBuilderHelper.simpleAlwaysEdible(9, 1.4F,
            custom(ModEffects.PRESERVATION), vanilla(MobEffects.REGENERATION));
    /** 砂锅鲫鱼豆腐汤 */
    FoodProperties CRUCIAN_CARP_TOFU_SOUP = FoodBuilderHelper.simpleAlwaysEdible(9, 1.6F,
            custom(ModEffects.WARMTH), custom(KSFFEffect.STURDY_BONES), vanilla(MobEffects.REGENERATION));
    /** 蜜汁鱼排 */
    FoodProperties HONEY_GLAZED_COD = FoodBuilderHelper.simpleAlwaysEdible(11, 1.4F,
            vanilla(MobEffects.SATURATION), custom(ModEffects.VIGOR));
    /** 双椒炒鱼丁 */
    FoodProperties TWIN_PEPPER_FISH = FoodBuilderHelper.simpleAlwaysEdible(10, 1.4F,
            custom(ModEffects.HINDER), vanilla(MobEffects.MOVEMENT_SPEED));
    /** 海苔鱼籽饭团 */
    FoodProperties ROE_RICE_BALLS = FoodBuilderHelper.simpleAlwaysEdible(9, 1.2F,
            custom(ModEffects.PRESERVATION), vanilla(MobEffects.SATURATION));
    /** 三文鱼握寿司 */
    FoodProperties SALMON_NIGIRI = FoodBuilderHelper.simpleAlwaysEdible(8, 1.2F,
            custom(ModEffects.PRESERVATION), vanilla(MobEffects.WATER_BREATHING), custom(KSFFEffect.LUCKY_CATCH));
    /** 紫菜鱼丸面 */
    FoodProperties FISH_BALL_NOODLES = FoodBuilderHelper.simpleAlwaysEdible(10, 1.6F,
            custom(KSFFEffect.WARM_BELLY), vanilla(MobEffects.SATURATION));
    /** 金黄薯鱼饼 */
    FoodProperties POTATO_FISH_CAKES = FoodBuilderHelper.simpleAlwaysEdible(9, 1.4F,
            custom(KSFFEffect.CRISPY_SHELL), vanilla(MobEffects.SATURATION));
    /** 菌菇鱼片煲 */
    FoodProperties MUSHROOM_FISH_POT = FoodBuilderHelper.simpleAlwaysEdible(10, 1.6F,
            custom(ModEffects.WARMTH), vanilla(MobEffects.REGENERATION));
    /** 香辣烤鱼串 */
    FoodProperties GRILLED_FISH_SKEWERS = FoodBuilderHelper.simpleAlwaysEdible(9, 1.4F,
            custom(ModEffects.HINDER), vanilla(MobEffects.DAMAGE_BOOST));
    /** 鱼籽蛋炒饭 */
    FoodProperties ROE_FRIED_RICE = FoodBuilderHelper.simpleAlwaysEdible(11, 1.4F,
            vanilla(MobEffects.SATURATION), custom(ModEffects.VIGOR));
    /** 生菜鱼松卷 */
    FoodProperties LETTUCE_FISH_WRAPS = FoodBuilderHelper.simpleAlwaysEdible(8, 1.2F,
            custom(ModEffects.PRESERVATION), vanilla(MobEffects.MOVEMENT_SPEED));
    /** 拔丝金海星 */
    FoodProperties SUGAR_GLAZED_STARFISH = FoodBuilderHelper.simpleAlwaysEdible(10, 1.4F,
            exclusive(KSFFEffect.WISHING_STAR), custom(KSFFEffect.LUCKY_CATCH));
    /** 海星籽蒸蛋 */
    FoodProperties STARFISH_ROE_CUSTARD = FoodBuilderHelper.simpleAlwaysEdible(9, 1.4F,
            custom(ModEffects.PRESERVATION), vanilla(MobEffects.REGENERATION));
    /** 照烧章鱼足 */
    FoodProperties TERIYAKI_PENTAPUS = FoodBuilderHelper.simpleAlwaysEdible(11, 1.4F,
            vanilla(MobEffects.MOVEMENT_SPEED), vanilla(MobEffects.SATURATION));
    /** 章鱼小丸子 */
    FoodProperties TAKOYAKI = FoodBuilderHelper.simpleAlwaysEdible(9, 1.4F,
            custom(KSFFEffect.CRISPY_SHELL), vanilla(MobEffects.SATURATION), vanilla(MobEffects.MOVEMENT_SPEED));
    /** 冰镇水母丝 */
    FoodProperties ICED_JELLYFISH_RIBBONS = FoodBuilderHelper.simpleAlwaysEdible(6, 1.0F,
            custom(ModEffects.TUNDRA_STRIDER), custom(KSFFEffect.BUBBLE_BLOW));
    /** 夜光水母冻 */
    FoodProperties LUMINOUS_JELLYFISH_JELLY = FoodBuilderHelper.simpleAlwaysEdible(7, 1.0F,
            vanilla(MobEffects.NIGHT_VISION), custom(KSFFEffect.BUBBLE_BLOW), custom(ModEffects.PRESERVATION));
    /** 蛋黄焗海螺 */
    FoodProperties YOLK_BAKED_CONCH = FoodBuilderHelper.simpleAlwaysEdible(10, 1.4F,
            custom(KSFFEffect.STURDY_BONES), vanilla(MobEffects.SATURATION));
    /** 螺片鲜鱼汤 */
    FoodProperties CONCH_FISH_SOUP = FoodBuilderHelper.simpleAlwaysEdible(9, 1.6F,
            custom(ModEffects.WARMTH), vanilla(MobEffects.REGENERATION), custom(KSFFEffect.BUBBLE_BLOW));
    /** 章鱼水母双拼 */
    FoodProperties PENTAPUS_JELLYFISH_PLATTER = FoodBuilderHelper.simpleAlwaysEdible(12, 1.4F,
            custom(KSFFEffect.BUBBLE_BLOW), vanilla(MobEffects.MOVEMENT_SPEED), custom(ModEffects.PRESERVATION));

    // ==================== 传说鱼宴 ====================
    /** 龙鱼衔珠宴（每份） */
    FoodProperties DRAGON_PEARL_BANQUET = FoodBuilderHelper.simpleAlwaysEdible(8, 0.8F,
            exclusive(KSFFEffect.VOID_WALK), custom(ModEffects.VIGOR));
    /** 蓝泉水晶冻 */
    FoodProperties PUPFISH_CRYSTAL_ASPIC = FoodBuilderHelper.simpleAlwaysEdible(4, 0.6F,
            exclusive(KSFFEffect.BEWITCHED), custom(ModEffects.PROJECTILE_DODGE));
    /** 点金菊花鱼 */
    FoodProperties MIDAS_CHRYSANTHEMUM = FoodBuilderHelper.simpleAlwaysEdible(6, 0.8F,
            exclusive(KSFFEffect.MIDAS_TOUCH), custom(KSFFEffect.LUCKY_CATCH));
    /** 初代青鳞押寿司 */
    FoodProperties ALPHA_PRESSED_SUSHI = FoodBuilderHelper.simpleAlwaysEdible(5, 0.75F,
            exclusive(KSFFEffect.BOUNTIFUL_TIDE), custom(ModEffects.PRESERVATION));
    /** 古海腔棘煲 */
    FoodProperties COELACANTH_CLAYPOT = FoodBuilderHelper.simpleAlwaysEdible(6, 0.75F,
            exclusive(KSFFEffect.ANCIENT_SCALES), custom(KSFFEffect.STURDY_BONES));
    /** 寻虚流心包（单只）：从寻虚流心包拼盘右键取出，专属效果加在单只上 */
    FoodProperties VOIDSEEKER_BUN = FoodBuilderHelper.simpleAlwaysEdible(6, 0.7F,
            exclusive(KSFFEffect.VOID_TRANSIT), custom(ModEffects.PROJECTILE_DODGE));

    /** 原版效果：等级 2（II）、5 分钟（6000 ticks）。 */
    static EffectPair vanilla(MobEffect effect) {
        return EffectPair.of(() -> new MobEffectInstance(effect, 6000, 1), 1.0F);
    }

    /** 本模组 / 森罗厨房效果：等级 1、3 分钟（3600 ticks）。 */
    static EffectPair custom(Supplier<? extends MobEffect> effect) {
        return EffectPair.of(() -> new MobEffectInstance(effect.get(), 3600, 0), 1.0F);
    }

    /** 传说鱼专属效果：等级 1、8 分钟（9600 ticks）。 */
    static EffectPair exclusive(Supplier<? extends MobEffect> effect) {
        return EffectPair.of(() -> new MobEffectInstance(effect.get(), 9600, 0), 1.0F);
    }
}
