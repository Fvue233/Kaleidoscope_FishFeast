package com.chinaex123.kaleidoscope_fish_feast.mixin;

import com.chinaex123.kaleidoscope_fish_feast.KaleidoscopeFishFeast;
import com.chinaex123.kaleidoscope_fish_feast.util.KSFFAnglingTableLayout;
import com.chinaex123.kaleidoscope_fish_feast.util.KSFFAnglingTableLogic;
import com.li64.tide.client.gui.menus.AnglingTableMenu;
import com.li64.tide.client.gui.screens.AnglingTableScreen;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.inventory.ItemCombinerScreen;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.player.Inventory;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(AnglingTableScreen.class)
public abstract class AnglingTableScreenMixin extends ItemCombinerScreen<AnglingTableMenu> {

    protected AnglingTableScreenMixin(AnglingTableMenu menu, Inventory inventory, Component title, ResourceLocation resource) {
        super(menu, inventory, title, resource);
    }

    @Inject(remap = false, method = "<init>", at = @At("TAIL"))
    private void KSFF$init(AnglingTableMenu menu, Inventory inventory, Component title, CallbackInfo ci) {
        this.titleLabelY = -1000;
        this.inventoryLabelY = -1000;
        this.imageWidth = 198;
        this.imageHeight = 167;
    }

    @Override
    protected void renderBg(GuiGraphics graphics, float partialTick, int mouseX, int mouseY) {
        graphics.blit(KSFFAnglingTableLayout.BACKGROUND, this.leftPos, this.topPos, 0, 0, this.imageWidth, this.imageHeight);
        if (!KSFFAnglingTableLogic.getRod(this.menu).isEmpty()) {
            graphics.blit(KSFFAnglingTableLayout.ACCESSORY_PANEL,
                    this.leftPos + KSFFAnglingTableLayout.PANEL_U, this.topPos + KSFFAnglingTableLayout.PANEL_V,
                    KSFFAnglingTableLayout.PANEL_U, KSFFAnglingTableLayout.PANEL_V,
                    KSFFAnglingTableLayout.PANEL_W, KSFFAnglingTableLayout.PANEL_H);
        }
    }

    @Override
    protected void renderFg(GuiGraphics graphics, int mouseX, int mouseY, float partialTick) {
        super.renderFg(graphics, mouseX, mouseY, partialTick);
        if (this.hoveredSlot == null || this.hoveredSlot.hasItem() || !this.hoveredSlot.isActive()) {
            return;
        }
        MutableComponent label = null;
        switch (this.hoveredSlot.index) {
            case KSFFAnglingTableLayout.ROD_SLOT ->
                    label = Component.translatable("gui." + KaleidoscopeFishFeast.MODID + ".slot.rod");
            case KSFFAnglingTableLayout.BAIT_SLOT ->
                    label = Component.translatable("gui." + KaleidoscopeFishFeast.MODID + ".slot.bait");
            case KSFFAnglingTableLayout.LINE_SLOT ->
                    label = Component.translatable("gui." + KaleidoscopeFishFeast.MODID + ".slot.line");
            case KSFFAnglingTableLayout.BOBBER_SLOT ->
                    label = Component.translatable("gui." + KaleidoscopeFishFeast.MODID + ".slot.bobber");
            case KSFFAnglingTableLayout.HOOK_SLOT ->
                    label = Component.translatable("gui." + KaleidoscopeFishFeast.MODID + ".slot.hook");
            default -> {
            }
        }
        if (label != null) {
            graphics.renderTooltip(this.font, label, mouseX, mouseY);
        }
    }
}
