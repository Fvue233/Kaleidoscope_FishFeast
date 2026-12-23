package com.chinaex123.kaleidoscope_fish_feast.compat.jei.category;

import com.chinaex123.kaleidoscope_fish_feast.KaleidoscopeFishFeast;
import com.chinaex123.kaleidoscope_fish_feast.crafting.recipe.KSFFFryingRecipe;
import com.chinaex123.kaleidoscope_fish_feast.init.KSFFItems;
import com.chinaex123.kaleidoscope_fish_feast.init.KSFFRecipes;
import com.google.common.collect.Lists;
import mezz.jei.api.gui.builder.IRecipeLayoutBuilder;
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
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.util.FormattedCharSequence;
import net.minecraft.world.item.crafting.RecipeHolder;
import org.jetbrains.annotations.Nullable;

import java.util.List;

public class KSFFFryingRecipeCategory implements IRecipeCategory<RecipeHolder<KSFFFryingRecipe>> {

    public static final RecipeType<RecipeHolder<KSFFFryingRecipe>> TYPE =
            RecipeType.createRecipeHolderType(KaleidoscopeFishFeast.id("frying"));

    private static final MutableComponent TITLE = Component.translatable("jei.kaleidoscope_fish_feast.frying.title");

    public static final int WIDTH = 176;
    public static final int HEIGHT = 78;
    private static final int MAX_EXTRA_SLOTS = 3;

    private final IDrawable bgDraw;
    private final IDrawable slotDraw;
    private final IDrawable iconDraw;

    public KSFFFryingRecipeCategory(IGuiHelper guiHelper) {
        this.bgDraw = guiHelper.createBlankDrawable(WIDTH, HEIGHT);
        this.slotDraw = guiHelper.getSlotDrawable();
        this.iconDraw = guiHelper.createDrawableItemLike(KSFFItems.DEEP_FRYER.get());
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
        guiGraphics.fill(0, 0, WIDTH, HEIGHT, 0x40000000);
        this.bgDraw.draw(guiGraphics);
        KSFFFryingRecipe recipe = holder.value();
        Font font = Minecraft.getInstance().font;
        Component info = Component.translatable("jei.kaleidoscope_fish_feast.frying.info",
                recipe.oilCost(), Math.max(1, recipe.duration()) / 20);
        drawCenteredString(guiGraphics, info, WIDTH / 2, 70);
        if (recipe.requiresContainer()) {
            guiGraphics.drawString(font, Component.translatable("jei.kaleidoscope_fish_feast.frying.container"),
                    8, 62, 0x555555, false);
        }
        for (int i = 0; i < Math.min(MAX_EXTRA_SLOTS, recipe.extraOutputs().size()); i++) {
            KSFFFryingRecipe.ChanceOutput extra = recipe.extraOutputs().get(i);
            String percent = String.format("%d%%", Math.round(extra.chance() * 100));
            guiGraphics.drawString(font, percent, 110 + i * 20 + 2, 64, 0x555555, false);
        }
    }

    private void drawCenteredString(GuiGraphics guiGraphics, Component text, int x, int y) {
        Font font = Minecraft.getInstance().font;
        FormattedCharSequence sequence = text.getVisualOrderText();
        guiGraphics.drawString(font, sequence, x - font.width(sequence) / 2, y, 0x555555, false);
    }

    @Override
    public void setRecipe(IRecipeLayoutBuilder builder, RecipeHolder<KSFFFryingRecipe> holder, IFocusGroup focuses) {
        KSFFFryingRecipe recipe = holder.value();
        builder.addSlot(RecipeIngredientRole.INPUT, 41, 27)
                .addIngredients(recipe.ingredient())
                .setBackground(slotDraw, -1, -1);
        builder.addSlot(RecipeIngredientRole.OUTPUT, 131, 23)
                .addItemStack(recipe.result().copy())
                .setBackground(slotDraw, -1, -1);
        if (recipe.requiresContainer()) {
            builder.addSlot(RecipeIngredientRole.INPUT, 11, 27)
                    .addIngredients(recipe.container())
                    .setBackground(slotDraw, -1, -1);
        }
        for (int i = 0; i < Math.min(MAX_EXTRA_SLOTS, recipe.extraOutputs().size()); i++) {
            builder.addSlot(RecipeIngredientRole.OUTPUT, 110 + i * 20, 46)
                    .addItemStack(recipe.extraOutputs().get(i).stack().copy())
                    .setBackground(slotDraw, -1, -1);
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
