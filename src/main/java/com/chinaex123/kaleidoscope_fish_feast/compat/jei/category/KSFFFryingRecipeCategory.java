package com.chinaex123.kaleidoscope_fish_feast.compat.jei.category;

import com.chinaex123.kaleidoscope_fish_feast.KaleidoscopeFishFeast;
import com.chinaex123.kaleidoscope_fish_feast.crafting.recipe.KSFFFryingRecipe;
import com.chinaex123.kaleidoscope_fish_feast.init.KSFFItems;
import com.chinaex123.kaleidoscope_fish_feast.init.KSFFRecipes;
import com.google.common.collect.Lists;
import mezz.jei.api.gui.builder.IRecipeLayoutBuilder;
import mezz.jei.api.gui.builder.IRecipeSlotBuilder;
import mezz.jei.api.gui.drawable.IDrawable;
import mezz.jei.api.gui.ingredient.IRecipeSlotsView;
import mezz.jei.api.helpers.IGuiHelper;
import mezz.jei.api.recipe.IFocusGroup;
import mezz.jei.api.recipe.RecipeIngredientRole;
import mezz.jei.api.recipe.RecipeType;
import mezz.jei.api.recipe.category.IRecipeCategory;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.network.chat.CommonComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.ComponentUtils;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.FormattedCharSequence;
import net.minecraft.world.item.crafting.RecipeHolder;
import org.jetbrains.annotations.Nullable;

import java.util.List;

public class KSFFFryingRecipeCategory implements IRecipeCategory<RecipeHolder<KSFFFryingRecipe>> {

    public static final RecipeType<RecipeHolder<KSFFFryingRecipe>> TYPE =
            RecipeType.createRecipeHolderType(KaleidoscopeFishFeast.id("frying"));

    private static final ResourceLocation BG =
            KaleidoscopeFishFeast.id("textures/gui/jei/frying.png");
    private static final Component TITLE = ComponentUtils.formatList(List.of(
            Component.translatable("jei.kaleidoscope_cookery.strict_recipe"),
            Component.translatable("block." + KaleidoscopeFishFeast.MODID + ".deep_fryer")
    ), CommonComponents.SPACE);

    public static final int WIDTH = 176;
    public static final int HEIGHT = 102;
    private static final int[][] EXTRA_POS = {{33, 25}, {51, 25}, {15, 43}};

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
        return Lists.newArrayList(level.getRecipeManager().getAllRecipesFor(KSFFRecipes.FRYING_TYPE));
    }

    @Override
    public void draw(RecipeHolder<KSFFFryingRecipe> holder, IRecipeSlotsView recipeSlotsView,
                     GuiGraphics guiGraphics, double mouseX, double mouseY) {
        this.bgDraw.draw(guiGraphics);
        KSFFFryingRecipe recipe = holder.value();
        Component info = Component.translatable("jei.kaleidoscope_fish_feast.frying.info",
                recipe.oilCost(), Math.max(1, recipe.duration()) / 20);
        drawCenteredString(guiGraphics, info, WIDTH / 2, 90);
    }

    private void drawCenteredString(GuiGraphics guiGraphics, Component text, int centerX, int y) {
        Font font = Minecraft.getInstance().font;
        FormattedCharSequence sequence = text.getVisualOrderText();
        guiGraphics.drawString(font, sequence, centerX - font.width(sequence) / 2, y, 0x555555, false);
    }

    @Override
    public void setRecipe(IRecipeLayoutBuilder builder, RecipeHolder<KSFFFryingRecipe> holder, IFocusGroup focuses) {
        KSFFFryingRecipe recipe = holder.value();
        builder.addSlot(RecipeIngredientRole.INPUT, 15, 25)
                .addIngredients(recipe.ingredient())
                .setBackground(this.slotDraw, -1, -1);
        if (recipe.requiresContainer()) {
            builder.addSlot(RecipeIngredientRole.INPUT, 133, 18)
                    .addIngredients(recipe.container())
                    .setBackground(this.slotDraw, -1, -1);
        }
        builder.addSlot(RecipeIngredientRole.OUTPUT, 143, 60)
                .addItemStack(recipe.result().copy())
                .setBackground(this.slotDraw, -1, -1);

        for (int i = 0; i < Math.min(EXTRA_POS.length, recipe.extraOutputs().size()); i++) {
            KSFFFryingRecipe.ChanceOutput extra = recipe.extraOutputs().get(i);
            int percent = Math.round(extra.chance() * 100);
            IRecipeSlotBuilder slot = builder.addSlot(RecipeIngredientRole.OUTPUT, EXTRA_POS[i][0], EXTRA_POS[i][1])
                    .addItemStack(extra.stack().copy())
                    .setBackground(this.slotDraw, -1, -1);
            slot.addRichTooltipCallback((recipeSlots, tooltip) ->
                    tooltip.add(Component.translatable("jei.kaleidoscope_fish_feast.frying.chance", percent)));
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
    @Nullable
    public IDrawable getIcon() {
        return iconDraw;
    }
}
