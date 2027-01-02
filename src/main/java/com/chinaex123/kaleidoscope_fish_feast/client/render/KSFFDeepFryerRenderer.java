package com.chinaex123.kaleidoscope_fish_feast.client.render;

import com.chinaex123.kaleidoscope_fish_feast.KaleidoscopeFishFeast;
import com.chinaex123.kaleidoscope_fish_feast.blockentity.DeepFryerBlockEntity;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderer;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.inventory.InventoryMenu;
import org.joml.Matrix4f;

public class KSFFDeepFryerRenderer implements BlockEntityRenderer<DeepFryerBlockEntity> {

    private static final ResourceLocation OIL_SPRITE = KaleidoscopeFishFeast.id("block/oil_still");
    private static final RenderType OIL_RENDER_TYPE = RenderType.entityTranslucent(InventoryMenu.BLOCK_ATLAS);

    private static final float MIN = 3.0F / 16.0F;
    private static final float MAX = 13.0F / 16.0F;
    private static final float BOTTOM = 2.02F / 16.0F;
    private static final float TOP = 6.98F / 16.0F;

    public KSFFDeepFryerRenderer(BlockEntityRendererProvider.Context context) {
    }

    @Override
    public void render(DeepFryerBlockEntity be, float partialTick, PoseStack poseStack,
                       MultiBufferSource buffer, int packedLight, int packedOverlay) {
        int oil = be.getOil();
        if (oil <= 0 || be.getLevel() == null) {
            return;
        }
        TextureAtlasSprite sprite = Minecraft.getInstance()
                .getTextureAtlas(InventoryMenu.BLOCK_ATLAS).apply(OIL_SPRITE);
        float y = BOTTOM + (TOP - BOTTOM) * (Math.min(oil, DeepFryerBlockEntity.MAX_OIL)
                / (float) DeepFryerBlockEntity.MAX_OIL);
        float u0 = sprite.getU0();
        float u1 = sprite.getU1();
        float v0 = sprite.getV0();
        float v1 = sprite.getV1();

        VertexConsumer vc = buffer.getBuffer(OIL_RENDER_TYPE);
        Matrix4f matrix = poseStack.last().pose();

        // 油面（朝上，逆时针）
        vertex(vc, matrix, MIN, y, MIN, u0, v0, 0.0F, 1.0F, 0.0F, packedLight);
        vertex(vc, matrix, MIN, y, MAX, u0, v1, 0.0F, 1.0F, 0.0F, packedLight);
        vertex(vc, matrix, MAX, y, MAX, u1, v1, 0.0F, 1.0F, 0.0F, packedLight);
        vertex(vc, matrix, MAX, y, MIN, u1, v0, 0.0F, 1.0F, 0.0F, packedLight);

        // 四个内侧面（-z / +z / -x / +x，均朝外逆时针）
        vertex(vc, matrix, MIN, BOTTOM, MIN, u0, v0, 0.0F, 0.0F, -1.0F, packedLight);
        vertex(vc, matrix, MIN, y, MIN, u0, v1, 0.0F, 0.0F, -1.0F, packedLight);
        vertex(vc, matrix, MAX, y, MIN, u1, v1, 0.0F, 0.0F, -1.0F, packedLight);
        vertex(vc, matrix, MAX, BOTTOM, MIN, u1, v0, 0.0F, 0.0F, -1.0F, packedLight);

        vertex(vc, matrix, MAX, BOTTOM, MAX, u0, v0, 0.0F, 0.0F, 1.0F, packedLight);
        vertex(vc, matrix, MAX, y, MAX, u0, v1, 0.0F, 0.0F, 1.0F, packedLight);
        vertex(vc, matrix, MIN, y, MAX, u1, v1, 0.0F, 0.0F, 1.0F, packedLight);
        vertex(vc, matrix, MIN, BOTTOM, MAX, u1, v0, 0.0F, 0.0F, 1.0F, packedLight);

        vertex(vc, matrix, MIN, BOTTOM, MAX, u0, v0, -1.0F, 0.0F, 0.0F, packedLight);
        vertex(vc, matrix, MIN, y, MAX, u0, v1, -1.0F, 0.0F, 0.0F, packedLight);
        vertex(vc, matrix, MIN, y, MIN, u1, v1, -1.0F, 0.0F, 0.0F, packedLight);
        vertex(vc, matrix, MIN, BOTTOM, MIN, u1, v0, -1.0F, 0.0F, 0.0F, packedLight);

        vertex(vc, matrix, MAX, BOTTOM, MIN, u0, v0, 1.0F, 0.0F, 0.0F, packedLight);
        vertex(vc, matrix, MAX, y, MIN, u0, v1, 1.0F, 0.0F, 0.0F, packedLight);
        vertex(vc, matrix, MAX, y, MAX, u1, v1, 1.0F, 0.0F, 0.0F, packedLight);
        vertex(vc, matrix, MAX, BOTTOM, MAX, u1, v0, 1.0F, 0.0F, 0.0F, packedLight);
    }

    private static void vertex(VertexConsumer vc, Matrix4f matrix,
                               float x, float y, float z, float u, float v,
                               float nx, float ny, float nz, int packedLight) {
        vc.vertex(matrix, x, y, z)
                .color(255, 255, 255, 255)
                .uv(u, v)
                .overlayCoords(OverlayTexture.NO_OVERLAY)
                .uv2(packedLight)
                .normal(nx, ny, nz)
                .endVertex();
    }
}
