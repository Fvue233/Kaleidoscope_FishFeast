package com.chinaex123.kaleidoscope_fish_feast.compat.jei.category;

import com.chinaex123.kaleidoscope_fish_feast.KaleidoscopeFishFeast;
import com.chinaex123.kaleidoscope_fish_feast.blockentity.DeepFryerBlockEntity;
import com.chinaex123.kaleidoscope_fish_feast.crafting.recipe.KSFFFryingRecipe;
import com.chinaex123.kaleidoscope_fish_feast.init.KSFFItems;
import com.chinaex123.kaleidoscope_fish_feast.init.KSFFRecipes;
import com.github.ysbbbbbb.kaleidoscopecookery.init.ModItems;
import mezz.jei.api.gui.builder.IRecipeLayoutBuilder;
import mezz.jei.api.gui.builder.IRecipeSlotBuilder;
import mezz.jei.api.gui.drawable.IDrawable;
import mezz.jei.api.gui.ingredient.IRecipeSlotsView;
import mezz.jei.api.gui.placement.VerticalAlignment;
import mezz.jei.api.gui.widgets.IRecipeExtrasBuilder;
import mezz.jei.api.helpers.IGuiHelper;
import mezz.jei.api.recipe.IFocusGroup;
import mezz.jei.api.recipe.RecipeIngredientRole;
import mezz.jei.api.recipe.RecipeType;
import mezz.jei.api.recipe.category.IRecipeCategory;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.network.chat.CommonComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.ComponentUtils;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.crafting.RecipeHolder;

import java.util.Arrays;
import java.util.List;

public class KSFFFryingRecipeCategory implements IRecipeCategory<RecipeHolder<KSFFFryingRecipe>> {

    public static final RecipeType<RecipeHolder<KSFFFryingRecipe>> TYPE =
            RecipeType.createRecipeHolderType(KaleidoscopeFishFeast.id("frying"));

    private static final ResourceLocation BG = KaleidoscopeFishFeast.id("textures/gui/jei/frying.png");
    private static final Component TITLE = ComponentUtils.formatList(List.of(
            Component.translatable("jei.kaleidoscope_cookery.strict_recipe"),
            Component.translatableWithFallback("block." + KaleidoscopeFishFeast.MODID + ".deep_fryer", "油炸锅")
    ), CommonComponents.SPACE);

    public static final int WIDTH = 176;
    public static final int HEIGHT = 102;
    private static final int SLOT_STEP = 18;
    private static final int EXTRA_COLUMNS = 8;

    private final IDrawable bgDraw;
    private final IDrawable slotDraw;
    private final IDrawable iconDraw;

    public KSFFFryingRecipeCategory(IGuiHelper guiHelper) {
        this.bgDraw = guiHelper.createDrawable(BG, 0, 0, WIDTH, HEIGHT);
        this.slotDraw = guiHelper.getSlotDrawable();
        this.iconDraw = guiHelper.createDrawableItemStack(KSFFItems.DEEP_FRYER.get().getDefaultInstance());
    }

    public static List<RecipeHolder<KSFFFryingRecipe>> getRecipes() {
        ClientLevel level = Minecraft.getInstance().level;
        if (level == null) {
            return List.of();
        }
        return level.getRecipeManager().getAllRecipesFor(KSFFRecipes.FRYING_TYPE.get());
    }

    @Override
    public boolean isHandled(RecipeHolder<KSFFFryingRecipe> holder) {
        KSFFFryingRecipe recipe = holder.value();
        return !recipe.isIncomplete() && recipe.ingredients().stream().allMatch(ingredient ->
                Arrays.stream(ingredient.getItems()).anyMatch(KSFFFryingRecipe::isValidIngredient));
    }

    @Override
    public void draw(RecipeHolder<KSFFFryingRecipe> holder, IRecipeSlotsView recipeSlotsView,
                     GuiGraphics guiGraphics, double mouseX, double mouseY) {
        this.bgDraw.draw(guiGraphics);
    }

    @Override
    public void setRecipe(IRecipeLayoutBuilder builder, RecipeHolder<KSFFFryingRecipe> holder, IFocusGroup focuses) {
        KSFFFryingRecipe recipe = holder.value();
        if (recipe.ingredients().size() > 1) {
            builder.setShapeless();
        }
        // frying.png 自带九宫格和成品槽的边框，物品从边框内侧第一个像素开始绘制。
        for (int i = 0; i < recipe.ingredients().size(); i++) {
            int x = 15 + (i % 3) * SLOT_STEP;
            int y = 24 + (i / 3) * SLOT_STEP;
            builder.addSlot(RecipeIngredientRole.INPUT, x, y)
                    .addItemStacks(Arrays.stream(recipe.ingredients().get(i).getItems())
                            .filter(KSFFFryingRecipe::isValidIngredient).toList());
        }
        if (recipe.oilCost() > 0) {
            builder.addSlot(RecipeIngredientRole.CATALYST, 70, 60)
                    .addItemStack(ModItems.OIL.get().getDefaultInstance())
                    .addRichTooltipCallback((slot, tooltip) -> tooltip.add(Component.translatableWithFallback(
                            "jei.kaleidoscope_fish_feast.frying.oil", "手持油脂右键加油，每次最多 %s mB",
                            DeepFryerBlockEntity.OIL_PER_SERVING)));
        }
        if (recipe.requiresContainer()) {
            builder.addSlot(RecipeIngredientRole.INPUT, 135, 15)
                    .addIngredients(recipe.container())
                    .setBackground(this.slotDraw, -1, -1)
                    .addRichTooltipCallback((slot, tooltip) -> tooltip.add(Component.translatableWithFallback(
                            "jei.kaleidoscope_fish_feast.frying.container", "出锅后手持此容器右键取餐")));
        }
        builder.addSlot(RecipeIngredientRole.OUTPUT, 143, 60).addItemStack(recipe.result().copy());

        int count = recipe.extraOutputs().size();
        for (int i = 0; i < count; i++) {
            KSFFFryingRecipe.ChanceOutput extra = recipe.extraOutputs().get(i);
            IRecipeSlotBuilder slot = builder.addSlot(RecipeIngredientRole.OUTPUT);
            if (count <= EXTRA_COLUMNS) {
                slot.setPosition(143 - (count - 1 - i) * SLOT_STEP, 83).setBackground(this.slotDraw, -1, -1);
            }
            slot.addItemStack(extra.stack().copy()).addRichTooltipCallback((view, tooltip) ->
                    tooltip.add(Component.translatableWithFallback("jei.kaleidoscope_fish_feast.frying.chance",
                            "额外产出概率 %s%%", Math.round(extra.chance() * 100))));
        }
    }

    @Override
    public void createRecipeExtras(IRecipeExtrasBuilder builder, RecipeHolder<KSFFFryingRecipe> holder, IFocusGroup focuses) {
        KSFFFryingRecipe recipe = holder.value();
        int ticks = recipe.totalTicks();
        String seconds = ticks % 20 == 0 ? Integer.toString(ticks / 20) : Float.toString(ticks / 20.0F);
        Component info = Component.translatableWithFallback("jei.kaleidoscope_fish_feast.frying.info",
                "耗油 %s mB    %s 秒", recipe.oilCost(), seconds);
        builder.addText(info, 112, 18).setPosition(3, 1)
                .setTextAlignment(VerticalAlignment.CENTER).setColor(0xFF555555).setShadow(false);
        if (recipe.extraOutputs().size() > EXTRA_COLUMNS) {
            // 第一个输出槽固定显示主菜，只有额外产物参与滚动。
            var extras = builder.getRecipeSlots().getSlots(RecipeIngredientRole.OUTPUT).stream().skip(1).toList();
            builder.addScrollGridWidget(extras, EXTRA_COLUMNS, 1).setPosition(9, 81);
        }
    }

    @Override
    public RecipeType<RecipeHolder<KSFFFryingRecipe>> getRecipeType() {
        return TYPE;
    }

    @Override
    public Component getTitle() {
        return TITLE;
    }

    @Override
    public int getWidth() {
        return WIDTH;
    }

    @Override
    public int getHeight() {
        return HEIGHT;
    }

    @Override
    public IDrawable getIcon() {
        return iconDraw;
    }
}
