package com.chinaex123.kaleidoscope_fish_feast.client.render;

import com.chinaex123.kaleidoscope_fish_feast.KaleidoscopeFishFeast;
import com.chinaex123.kaleidoscope_fish_feast.client.model.KSFFHarpoonProjectileModel;
import com.chinaex123.kaleidoscope_fish_feast.item.HarpoonItem;
import com.chinaex123.kaleidoscope_fish_feast.item.HarpoonKind;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.math.Axis;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.BlockEntityWithoutLevelRenderer;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.ItemRenderer;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;

public class KSFFHarpoonItemRenderer extends BlockEntityWithoutLevelRenderer {

    private static final float FLAT_Z = 8.5F / 16.0F;
    private static final float HELD_MODEL_SCALE = 0.82F;

    private final KSFFHarpoonProjectileModel model;

    public KSFFHarpoonItemRenderer() {
        super(Minecraft.getInstance().getBlockEntityRenderDispatcher(), Minecraft.getInstance().getEntityModels());
        this.model = new KSFFHarpoonProjectileModel(
                Minecraft.getInstance().getEntityModels().bakeLayer(KSFFHarpoonProjectileModel.LAYER_LOCATION));
    }

    @Override
    public void renderByItem(ItemStack stack, ItemDisplayContext displayContext, PoseStack poseStack,
                             MultiBufferSource buffer, int packedLight, int packedOverlay) {
        if (displayContext == ItemDisplayContext.GUI || displayContext == ItemDisplayContext.GROUND
                || displayContext == ItemDisplayContext.FIXED || displayContext == ItemDisplayContext.NONE) {
            this.renderFlatItem(stack, poseStack, buffer, packedLight, packedOverlay);
        } else {
            this.renderTridentModel(stack, poseStack, buffer, packedLight, packedOverlay);
        }
    }

    private HarpoonKind KSFF$kind(ItemStack stack) {
        return stack.getItem() instanceof HarpoonItem item ? item.kind() : HarpoonKind.HARPOON;
    }

    private void renderFlatItem(ItemStack stack, PoseStack poseStack, MultiBufferSource buffer,
                                int packedLight, int packedOverlay) {
        ResourceLocation texture = KaleidoscopeFishFeast.id(
                "textures/item/" + this.KSFF$kind(stack).textureName() + ".png");
        VertexConsumer consumer = ItemRenderer.getFoilBufferDirect(
                buffer, RenderType.entityCutoutNoCull(texture), true, stack.hasFoil());
        PoseStack.Pose pose = poseStack.last();
        this.KSFF$vertex(consumer, pose, 0.0F, 0.0F, 0.0F, 1.0F, packedLight, packedOverlay);
        this.KSFF$vertex(consumer, pose, 0.0F, 1.0F, 0.0F, 0.0F, packedLight, packedOverlay);
        this.KSFF$vertex(consumer, pose, 1.0F, 1.0F, 1.0F, 0.0F, packedLight, packedOverlay);
        this.KSFF$vertex(consumer, pose, 1.0F, 0.0F, 1.0F, 1.0F, packedLight, packedOverlay);
    }

    private void KSFF$vertex(VertexConsumer consumer, PoseStack.Pose pose, float x, float y, float u, float v,
                             int packedLight, int packedOverlay) {
        consumer.vertex(pose.pose(), x, y, FLAT_Z)
                .color(255, 255, 255, 255)
                .uv(u, v)
                .overlayCoords(packedOverlay)
                .uv2(packedLight)
                .normal(pose.normal(), 0.0F, 0.0F, 1.0F)
                .endVertex();
    }

    private void renderTridentModel(ItemStack stack, PoseStack poseStack, MultiBufferSource buffer,
                                    int packedLight, int packedOverlay) {
        ResourceLocation texture = this.KSFF$kind(stack).texture();
        VertexConsumer consumer = ItemRenderer.getFoilBufferDirect(
                buffer, this.model.renderType(texture), false, stack.hasFoil());
        poseStack.pushPose();
        try {
            poseStack.scale(1.0F, -1.0F, -1.0F);
            float handOffsetY = (-4.0F - KSFFHarpoonProjectileModel.SCALED_TIP_X * HELD_MODEL_SCALE) / 16.0F;
            poseStack.translate(0.0F, handOffsetY, 0.0F);
            poseStack.scale(HELD_MODEL_SCALE, HELD_MODEL_SCALE, HELD_MODEL_SCALE);
            poseStack.mulPose(Axis.ZP.rotationDegrees(90.0F));
            this.model.renderToBuffer(poseStack, consumer, packedLight, packedOverlay, 1.0F, 1.0F, 1.0F, 1.0F);
        } finally {
            poseStack.popPose();
        }
    }
}
