package com.chinaex123.kaleidoscope_fish_feast.init;

import com.chinaex123.kaleidoscope_fish_feast.KaleidoscopeFishFeast;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.EnchantedBookItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.EnchantmentInstance;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.TreeSet;
import java.util.function.BiConsumer;
import java.util.function.Supplier;

/**
 * 模组创造模式物品栏分区定义类。
 * <p>
 * 定义本模组物品栏的各分区，每个分区包含名称、图标与物品填充逻辑；
 * 维护当前激活的分区集合，未激活分区的物品仅进入搜索结果而不显示在物品栏中。
 */
public final class KSFFCreativeSections {

    /**
     * 分区定义。
     *
     * @param key     名称本地化键后缀
     * @param icon    分区图标
     * @param content 分区物品填充逻辑
     */
    public record Section(String key, Supplier<ItemStack> icon,
                          BiConsumer<CreativeModeTab.ItemDisplayParameters, CreativeModeTab.Output> content) {

        /**
         * 取得分区名称。
         *
         * @return 本地化名称
         */
        public Component name() {
            return Component.translatable("creative_tab." + KaleidoscopeFishFeast.MODID + "." + this.key);
        }
    }

    /**
     * 全部分区定义，顺序即按钮与物品显示顺序。
     */
    private static final List<Section> SECTIONS = List.of(
            /* 工具分区 */
            new Section("tools", () -> new ItemStack(KSFFItems.FRYING_SKIMMER.get()), (parameters, output) -> {
                // ==================== 厨具 ====================
                output.accept(KSFFItems.FRYING_SKIMMER.get());
                output.accept(KSFFItems.DEEP_FRYER.get());
                // ==================== Tide 钓鱼配件 ====================
                output.accept(KSFFItems.AUTO_HOOK.get());
                output.accept(KSFFItems.TANDEM_HOOK.get());
                output.accept(KSFFItems.BARBED_HOOK.get());
                output.accept(KSFFItems.CATERPILLAR_BAIT.get());
                // ==================== 鱼叉 ====================
                output.accept(KSFFItems.HARPOON.get());
                output.accept(KSFFItems.BLAZING_HARPOON.get());
                output.accept(KSFFItems.VOID_HARPOON.get());
                // ==================== 鱼叉附魔书 ====================
                acceptEnchantmentBook(output, parameters.holders(), KSFFEnchantments.PLENTY_SCALE, 5);
                acceptEnchantmentBook(output, parameters.holders(), KSFFEnchantments.FEAST_CATCH, 3);
                acceptEnchantmentBook(output, parameters.holders(), KSFFEnchantments.QUICK_CAST, 3);
                acceptEnchantmentBook(output, parameters.holders(), KSFFEnchantments.SCALE_GUARD, 3);
                acceptEnchantmentBook(output, parameters.holders(), KSFFEnchantments.HOMING_HAUL, 1);
                acceptEnchantmentBook(output, parameters.holders(), KSFFEnchantments.SCALE_BREAKER, 3);
                acceptEnchantmentBook(output, parameters.holders(), KSFFEnchantments.TREASURE_SENSE, 3);
            }),
            /* 食材分区 */
            new Section("ingredients", () -> new ItemStack(KSFFItems.FISH_HEAD.get()), (parameters, output) -> {
                // ==================== 食材 ====================
                output.accept(KSFFItems.FISH_HEAD.get());
                output.accept(KSFFItems.FISH_MEAT.get());
                output.accept(KSFFItems.FISH_BONE.get());
                output.accept(KSFFItems.FISH_ROE.get());
                output.accept(KSFFItems.FISH_SKIN.get());
                output.accept(KSFFItems.FISH_OFFAL.get());
                output.accept(KSFFItems.FISH_BALL.get());
                output.accept(KSFFItems.STARFISH_ROE.get());
                output.accept(KSFFItems.PENTAPUS_ARM.get());
                output.accept(KSFFItems.JELLYFISH_RIBBONS.get());
                output.accept(KSFFItems.CONCH_MEAT.get());

                // ==================== 待加工原料 ====================
                output.accept(KSFFItems.RAW_BLACK_BEAN_FISH_HEAD.get());
                output.accept(KSFFItems.RAW_CHOP_BELL_PEPPER_FISH_HEAD.get());
                output.accept(KSFFItems.RAW_FISH_SIU_MAI.get());
                output.accept(KSFFItems.RAW_VOIDSEEKER_BUN.get());
                output.accept(KSFFItems.RAW_SCALLION_STEAMED_FISH.get());
                output.accept(KSFFItems.RAW_STEAMED_EGG_WITH_FISH_ROE.get());
                output.accept(KSFFItems.RAW_STARFISH_ROE_CUSTARD.get());

                // ==================== 小食 ====================
                output.accept(KSFFItems.BEDROCK_BUG_SKEWER.get());
                output.accept(KSFFItems.INCANDESCENT_LARVA_SKEWER.get());
            }),
            /* 食物分区 */
            new Section("foods", () -> new ItemStack(KSFFItems.SWEET_SOUR_FISH.get()), (parameters, output) -> {
                // ==================== 传统鱼宴 ====================
                output.accept(KSFFItems.SWEET_SOUR_FISH.get());
                output.accept(KSFFItems.CHOP_BELL_PEPPER_FISH_HEAD.get());
                output.accept(KSFFItems.FILLETS_BOILED_IN_HOT_CHILI_OIL.get());
                output.accept(KSFFItems.SPICY_SOUR_FISH_HEAD_POT_SOUP.get());
                output.accept(KSFFItems.BLACK_BEAN_FISH_HEAD.get());
                output.accept(KSFFItems.SCALLION_STEAMED_FISH.get());
                output.accept(KSFFItems.WINE_SAUCE_FILLET.get());
                output.accept(KSFFItems.SONG_SAO_FISH_SOUP.get());
                output.accept(KSFFItems.FUZHOU_FISH_BALL_SOUP.get());
                output.accept(KSFFItems.FISH_BONE_CONGEE.get());
                output.accept(KSFFItems.SHUNDE_FISH_SKIN.get());
                output.accept(KSFFItems.CRISPY_FISH_SKIN.get());
                output.accept(KSFFItems.FISH_TEMPURA.get());
                output.accept(KSFFItems.SALT_PEPPER_FISH_BONES.get());
                output.accept(KSFFItems.GOLDEN_FISH_BALLS.get());
                output.accept(KSFFItems.PICKLED_PEPPER_FISH_OFFAL.get());
                output.accept(KSFFItems.SQUIRREL_MANDARIN_FISH.get());
                output.accept(KSFFItems.LIME_SEARED_SALMON.get());
                output.accept(KSFFItems.NORI_COD_ROLLS.get());
                output.accept(KSFFItems.KABAYAKI_EEL_RICE.get());
                output.accept(KSFFItems.TOMATO_SOLE_FILLET.get());
                output.accept(KSFFItems.STEAMED_EGG_WITH_FISH_ROE.get());
                output.accept(KSFFItems.CRUCIAN_CARP_TOFU_SOUP.get());
                output.accept(KSFFItems.HONEY_GLAZED_COD.get());
                output.accept(KSFFItems.TWIN_PEPPER_FISH.get());
                output.accept(KSFFItems.ROE_RICE_BALLS.get());
                output.accept(KSFFItems.SALMON_NIGIRI.get());
                output.accept(KSFFItems.FISH_BALL_NOODLES.get());
                output.accept(KSFFItems.POTATO_FISH_CAKES.get());
                output.accept(KSFFItems.MUSHROOM_FISH_POT.get());
                output.accept(KSFFItems.GRILLED_FISH_SKEWERS.get());
                output.accept(KSFFItems.ROE_FRIED_RICE.get());
                output.accept(KSFFItems.LETTUCE_FISH_WRAPS.get());
                output.accept(KSFFItems.FISH_SIU_MAI.get());
                output.accept(KSFFItems.FISH_SIU_MAI_PLATE.get());

                // ==================== 联动 ====================
                output.accept(KSFFItems.SAUERKRAUT_FISH.get());
                output.accept(KSFFItems.SUGAR_GLAZED_STARFISH.get());
                output.accept(KSFFItems.STARFISH_ROE_CUSTARD.get());
                output.accept(KSFFItems.TERIYAKI_PENTAPUS.get());
                output.accept(KSFFItems.TAKOYAKI.get());
                output.accept(KSFFItems.ICED_JELLYFISH_RIBBONS.get());
                output.accept(KSFFItems.LUMINOUS_JELLYFISH_JELLY.get());
                output.accept(KSFFItems.YOLK_BAKED_CONCH.get());
                output.accept(KSFFItems.CONCH_FISH_SOUP.get());
                output.accept(KSFFItems.PENTAPUS_JELLYFISH_PLATTER.get());

                output.accept(KSFFItems.CANDIED_BEDROCK_BUG_SKEWER.get());
                output.accept(KSFFItems.CANDIED_INCANDESCENT_LARVA_SKEWER.get());

                // ==================== 传说鱼宴 ====================
                output.accept(KSFFItems.DRAGON_PEARL_BANQUET.get());
                output.accept(KSFFItems.PUPFISH_CRYSTAL_ASPIC.get());
                output.accept(KSFFItems.MIDAS_CHRYSANTHEMUM.get());
                output.accept(KSFFItems.ALPHA_PRESSED_SUSHI.get());
                output.accept(KSFFItems.COELACANTH_CLAYPOT.get());
                output.accept(KSFFItems.VOIDSEEKER_BUN.get());
                output.accept(KSFFItems.VOIDSEEKER_BUN_PLATE.get());
            }));

    /** 当前激活的分区下标，默认全选。 */
    private static final Set<Integer> ACTIVE_SECTIONS = new TreeSet<>();

    static {
        for (int i = 0; i < SECTIONS.size(); i++) {
            ACTIVE_SECTIONS.add(i);
        }
    }

    private KSFFCreativeSections() {
    }

    /**
     * 取得全部分区（按按钮与物品顺序）。
     *
     * @return 不可变分区列表
     */
    public static List<Section> sections() {
        return SECTIONS;
    }

    /**
     * 判断指定分区是否处于激活状态。
     *
     * @param index 分区下标
     * @return 是否激活
     */
    public static boolean isActive(int index) {
        return ACTIVE_SECTIONS.contains(index);
    }

    /**
     * 只保留一个分区。
     *
     * @param index 分区下标
     */
    public static void selectSection(int index) {
        ACTIVE_SECTIONS.clear();
        ACTIVE_SECTIONS.add(index);
    }

    /**
     * 切换一个分区的激活状态（至少保留一个）。
     *
     * @param index 分区下标
     */
    public static void toggleSection(int index) {
        if (ACTIVE_SECTIONS.contains(index)) {
            if (ACTIVE_SECTIONS.size() > 1) {
                ACTIVE_SECTIONS.remove(index);
            }
        } else {
            ACTIVE_SECTIONS.add(index);
        }
    }

    /**
     * 把当前激活的分区写入物品栏。
     * <p>
     * 未激活的分区以「仅搜索」可见性注册，避免它们在创造栏里出现，但搜索仍然可用。
     *
     * @param output 物品栏输出
     */
    public static void addItems(CreativeModeTab.ItemDisplayParameters parameters, CreativeModeTab.Output output) {
        List<Section> sections = new ArrayList<>(SECTIONS);
        for (int i = 0; i < sections.size(); i++) {
            Section section = sections.get(i);
            if (ACTIVE_SECTIONS.contains(i)) {
                section.content().accept(parameters, output);
            } else {
                section.content().accept(parameters, new SearchOnlyOutput(output));
            }
        }
    }

    /** 构造指定附魔与等级的附魔书，附魔缺失时跳过以避免创造栏构建崩溃。 */
    private static void acceptEnchantmentBook(CreativeModeTab.Output output, HolderLookup.Provider lookup,
                                              ResourceKey<Enchantment> key, int level) {
        lookup.lookupOrThrow(Registries.ENCHANTMENT).get(key)
                .ifPresent(holder -> output.accept(EnchantedBookItem.createForEnchantment(
                        new EnchantmentInstance(holder, level))));
    }

    /**
     * 只把物品放进搜索结果的输出包装。
     *
     * @param delegate 真实输出
     */
    private record SearchOnlyOutput(CreativeModeTab.Output delegate) implements CreativeModeTab.Output {

        @Override
        public void accept(ItemStack stack, CreativeModeTab.TabVisibility visibility) {
            this.delegate.accept(stack, CreativeModeTab.TabVisibility.SEARCH_TAB_ONLY);
        }
    }
}
