package com.chinaex123.kaleidoscope_fish_feast.init;

import com.chinaex123.kaleidoscope_fish_feast.KaleidoscopeFishFeast;
import com.chinaex123.kaleidoscope_fish_feast.block.LegendaryDragonTable;
import com.chinaex123.kaleidoscope_fish_feast.block.LegendaryTableDish;
import com.chinaex123.kaleidoscope_fish_feast.block.VoidseekerBunTray;
import net.minecraft.ChatFormatting;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.Block;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredItem;

import java.util.List;

/**
 * 传说鱼宴（六道 Tide 传说鱼料理）的方块与物品注册。
 */
public interface KSFFLegendaryDishes {

    /** 龙鱼衔珠宴 */
    DeferredBlock<LegendaryDragonTable> DRAGON_PEARL_BANQUET =
            KSFFBlocks.BLOCKS.register("dragon_pearl_banquet", LegendaryDragonTable::new);
    /** 蓝泉水晶冻 */
    DeferredBlock<LegendaryTableDish.Plate> PUPFISH_CRYSTAL_ASPIC =
            KSFFBlocks.BLOCKS.register("pupfish_crystal_aspic", () -> new LegendaryTableDish.Plate(4, 0.6F));
    /** 点金菊花鱼 */
    DeferredBlock<LegendaryTableDish.Plate> MIDAS_CHRYSANTHEMUM =
            KSFFBlocks.BLOCKS.register("midas_chrysanthemum", () -> new LegendaryTableDish.Plate(6, 0.8F));
    /** 初代青鳞押寿司 */
    DeferredBlock<LegendaryTableDish.Plate> ALPHA_PRESSED_SUSHI =
            KSFFBlocks.BLOCKS.register("alpha_pressed_sushi", () -> new LegendaryTableDish.Plate(5, 0.75F));
    /** 古海腔棘煲 */
    DeferredBlock<LegendaryTableDish.Plate> COELACANTH_CLAYPOT =
            KSFFBlocks.BLOCKS.register("coelacanth_claypot", () -> new LegendaryTableDish.Plate(6, 0.75F));
    /** 寻虚流心包（单只可携带） */
    DeferredItem<Item> VOIDSEEKER_BUN = KSFFItems.ITEMS.register("voidseeker_bun", () ->
            new Item(new Item.Properties().stacksTo(64).food(
                    new FoodProperties.Builder().nutrition(6).saturationModifier(0.7F).build())) {
                @Override
                public void appendHoverText(ItemStack stack, Item.TooltipContext context, List<Component> lines, TooltipFlag flag) {
                    lines.add(Component.translatable("tip." + KaleidoscopeFishFeast.MODID + ".portable")
                            .withStyle(ChatFormatting.AQUA));
                }
            });

    /** 寻虚流心包拼盘 */
    DeferredBlock<VoidseekerBunTray> VOIDSEEKER_BUN_PLATE =
            KSFFBlocks.BLOCKS.register("voidseeker_bun_plate", () -> new VoidseekerBunTray(() -> VOIDSEEKER_BUN.get()));

    DeferredItem<BlockItem> DRAGON_PEARL_BANQUET_ITEM = dishItem("dragon_pearl_banquet", DRAGON_PEARL_BANQUET);
    DeferredItem<BlockItem> PUPFISH_CRYSTAL_ASPIC_ITEM = dishItem("pupfish_crystal_aspic", PUPFISH_CRYSTAL_ASPIC);
    DeferredItem<BlockItem> MIDAS_CHRYSANTHEMUM_ITEM = dishItem("midas_chrysanthemum", MIDAS_CHRYSANTHEMUM);
    DeferredItem<BlockItem> ALPHA_PRESSED_SUSHI_ITEM = dishItem("alpha_pressed_sushi", ALPHA_PRESSED_SUSHI);
    DeferredItem<BlockItem> COELACANTH_CLAYPOT_ITEM = dishItem("coelacanth_claypot", COELACANTH_CLAYPOT);
    DeferredItem<BlockItem> VOIDSEEKER_BUN_PLATE_ITEM = dishItem("voidseeker_bun_plate", VOIDSEEKER_BUN_PLATE);

    private static DeferredItem<BlockItem> dishItem(String name, DeferredBlock<? extends Block> block) {
        return KSFFItems.ITEMS.register(name, () -> new BlockItem(block.get(), new Item.Properties().stacksTo(16)));
    }

    /** 供创造模式标签使用的全部传说鱼宴物品。 */
    static Item[] creativeItems() {
        return new Item[]{
                DRAGON_PEARL_BANQUET_ITEM.get(),
                PUPFISH_CRYSTAL_ASPIC_ITEM.get(),
                MIDAS_CHRYSANTHEMUM_ITEM.get(),
                ALPHA_PRESSED_SUSHI_ITEM.get(),
                COELACANTH_CLAYPOT_ITEM.get(),
                VOIDSEEKER_BUN.get(),
                VOIDSEEKER_BUN_PLATE_ITEM.get()
        };
    }
}
