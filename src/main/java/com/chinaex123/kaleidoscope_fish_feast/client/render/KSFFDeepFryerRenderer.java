package com.chinaex123.kaleidoscope_fish_feast.client.render;

import com.chinaex123.kaleidoscope_fish_feast.KaleidoscopeFishFeast;
import com.chinaex123.kaleidoscope_fish_feast.blockentity.DeepFryerBlockEntity;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderer;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.resources.ResourceLocation;

public class KSFFDeepFryerRenderer implements BlockEntityRenderer<DeepFryerBlockEntity> {

    private static final ResourceLocation OIL_TEXTURE = KaleidoscopeFishFeast.id("textures/block/oil_still.png");
    private static final RenderType OIL_RENDER_TYPE = RenderType.entityCutoutNoCull(OIL_TEXTURE);
    private static final int FRAME_COUNT = 40;

    private static final float MIN_X = 4.5F;
    private static final float MAX_X = 11.5F;
    private static final float MIN_Z = 4.5F;
    private static final float MAX_Z = 11.5F;
    private static final float BOTTOM_Y = 3.0F;
    private static final float TOP_Y = 7.0F;

    public KSFFDeepFryerRenderer(BlockEntityRendererProvider.Context context) {
    }

    @Override
    public void render(DeepFryerBlockEntity be, float partialTick, PoseStack poseStack,
                       MultiBufferSource buffer, int packedLight, int packedOverlay) {
        int oil = be.getOil();
        if (oil <= 0 || be.getLevel() == null) {
            return;
        }
        float surfaceY = BOTTOM_Y + (TOP_Y - BOTTOM_Y) * (Math.min(oil, DeepFryerBlockEntity.MAX_OIL)
                / (float) DeepFryerBlockEntity.MAX_OIL);
        int frame = (int) (be.getLevel().getGameTime() / 2) % FRAME_COUNT;
        float v0 = frame / (float) FRAME_COUNT;
        float v1 = (frame + 1) / (float) FRAME_COUNT;
        PoseStack.Pose pose = poseStack.last();
        VertexConsumer vc = buffer.getBuffer(OIL_RENDER_TYPE);

        // 顶面
        quad(vc, pose, MIN_X, surfaceY, MIN_Z, MAX_X, surfaceY, MIN_Z,
                MAX_X, surfaceY, MAX_Z, MIN_X, surfaceY, MAX_Z,
                0.0F, v0, 1.0F, v1, 0.0F, 1.0F, 0.0F, packedLight, packedOverlay);
        // 四个侧面
        quad(vc, pose, MIN_X, BOTTOM_Y, MIN_Z, MAX_X, BOTTOM_Y, MIN_Z,
                MAX_X, surfaceY, MIN_Z, MIN_X, surfaceY, MIN_Z,
                0.0F, v1, 1.0F, v0, 0.0F, 0.0F, -1.0F, packedLight, packedOverlay);
        quad(vc, pose, MAX_X, BOTTOM_Y, MAX_Z, MIN_X, BOTTOM_Y, MAX_Z,
                MIN_X, surfaceY, MAX_Z, MAX_X, surfaceY, MAX_Z,
                0.0F, v1, 1.0F, v0, 0.0F, 0.0F, 1.0F, packedLight, packedOverlay);
        quad(vc, pose, MIN_X, BOTTOM_Y, MAX_Z, MIN_X, BOTTOM_Y, MIN_Z,
                MIN_X, surfaceY, MIN_Z, MIN_X, surfaceY, MAX_Z,
                0.0F, v1, 1.0F, v0, -1.0F, 0.0F, 0.0F, packedLight, packedOverlay);
        quad(vc, pose, MAX_X, BOTTOM_Y, MIN_Z, MAX_X, BOTTOM_Y, MAX_Z,
                MAX_X, surfaceY, MAX_Z, MAX_X, surfaceY, MIN_Z,
                0.0F, v1, 1.0F, v0, 1.0F, 0.0F, 0.0F, packedLight, packedOverlay);
    }

    private static void quad(VertexConsumer vc, PoseStack.Pose pose,
                             float x0, float y0, float z0, float x1, float y1, float z1,
                             float x2, float y2, float z2, float x3, float y3, float z3,
                             float u0, float v0, float u1, float v1,
                             float nx, float ny, float nz, int packedLight, int packedOverlay) {
        vc.addVertex(pose, x0, y0, z0).setUv(u0, v1).setColor(255, 255, 255, 255)
                .setLight(packedLight).setOverlay(packedOverlay).setNormal(pose, nx, ny, nz);
        vc.addVertex(pose, x1, y1, z1).setUv(u1, v1).setColor(255, 255, 255, 255)
                .setLight(packedLight).setOverlay(packedOverlay).setNormal(pose, nx, ny, nz);
        vc.addVertex(pose, x2, y2, z2).setUv(u1, v0).setColor(255, 255, 255, 255)
                .setLight(packedLight).setOverlay(packedOverlay).setNormal(pose, nx, ny, nz);
        vc.addVertex(pose, x3, y3, z3).setUv(u0, v0).setColor(255, 255, 255, 255)
                .setLight(packedLight).setOverlay(packedOverlay).setNormal(pose, nx, ny, nz);
    }
}
