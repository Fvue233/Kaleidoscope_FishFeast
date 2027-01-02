package com.chinaex123.kaleidoscope_fish_feast.client.render;

import com.chinaex123.kaleidoscope_fish_feast.client.model.KSFFHarpoonProjectileModel;
import com.chinaex123.kaleidoscope_fish_feast.entity.KSFFHarpoonEntity;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.math.Axis;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.ItemRenderer;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;

public class KSFFHarpoonRenderer extends EntityRenderer<KSFFHarpoonEntity> {

    private final KSFFHarpoonProjectileModel model;

    public KSFFHarpoonRenderer(EntityRendererProvider.Context context) {
        super(context);
        this.model = new KSFFHarpoonProjectileModel(context.bakeLayer(KSFFHarpoonProjectileModel.LAYER_LOCATION));
    }

    @Override
    public void render(KSFFHarpoonEntity entity, float entityYaw, float partialTicks, PoseStack poseStack,
                       MultiBufferSource buffer, int packedLight) {
        poseStack.pushPose();
        poseStack.mulPose(Axis.YP.rotationDegrees(Mth.lerp(partialTicks, entity.yRotO, entity.getYRot()) - 90.0F));
        poseStack.mulPose(Axis.ZP.rotationDegrees(Mth.lerp(partialTicks, entity.xRotO, entity.getXRot()) + 180.0F));
        VertexConsumer consumer = ItemRenderer.getFoilBufferDirect(
                buffer, this.model.renderType(this.getTextureLocation(entity)), false, entity.isFoil());
        this.model.renderToBuffer(poseStack, consumer, packedLight, OverlayTexture.NO_OVERLAY, 1.0F, 1.0F, 1.0F, 1.0F);
        poseStack.popPose();
        super.render(entity, entityYaw, partialTicks, poseStack, buffer, packedLight);
    }

    @Override
    public ResourceLocation getTextureLocation(KSFFHarpoonEntity entity) {
        return entity.kind().texture();
    }
}
