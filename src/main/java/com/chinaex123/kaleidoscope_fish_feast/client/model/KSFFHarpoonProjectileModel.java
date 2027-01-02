package com.chinaex123.kaleidoscope_fish_feast.client.model;

import com.chinaex123.kaleidoscope_fish_feast.KaleidoscopeFishFeast;
import com.chinaex123.kaleidoscope_fish_feast.entity.KSFFHarpoonEntity;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.util.Mth;

public class KSFFHarpoonProjectileModel extends EntityModel<KSFFHarpoonEntity> {

    public static final ModelLayerLocation LAYER_LOCATION =
            new ModelLayerLocation(KaleidoscopeFishFeast.id("harpoon_projectile"), "main");

    private static final float ORIGIN_Y = 19.0F;
    private static final float TIP_Y = 27.83F + 0.56F * Mth.SQRT_OF_TWO;
    private static final float MODEL_SCALE = 31.0F / (TIP_Y + 10.62F);
    public static final float SCALED_TIP_X = (ORIGIN_Y - TIP_Y) * MODEL_SCALE;

    private static final Cuboid[] CUBOIDS = {
            new Cuboid("fork_root", 17, 0, 5, 5, 2, 6.785F, 15.795F, 7.085F, 9.215F, 17.825F),
            new Cuboid("center_base", 17, 0, 5, 5, 2, 6.93F, 17.3F, 7.22F, 9.07F, 19.78F),
            new Cuboid("center_tooth", 0, 24, 7, 3, 3, 7.13F, 19.63F, 7.295F, 8.87F, 26.93F),
            new Cuboid("center_crown", 54, 0, 1, 3, 2, 7.23F, 26.78F, 7.365F, 8.77F, 27.52F),
            new Cuboid("center_point", 47, 29, 2, 3, 1, 7.44F, 27.27F, 7.42F, 8.56F, 28.39F, 8F, 27.83F, 45F),
            new Cuboid("left_swept_arm", 21, 24, 4, 3, 2, 4.42F, 15.29F, 7.25F, 6.2F, 21.07F, 5.31F, 18.18F, 45F),
            new Cuboid("left_elbow", 0, 31, 3, 1, 2, 2.505F, 18.59F, 7.325F, 4.035F, 22.05F, 3.27F, 20.32F, 22.5F),
            new Cuboid("left_tooth", 45, 17, 6, 3, 2, 2.055F, 21.28F, 7.385F, 3.405F, 24.36F),
            new Cuboid("left_point", 54, 6, 3, 2, 1, 2.25F, 23.71F, 7.425F, 3.21F, 24.67F, 2.73F, 24.19F, -45F),
            new Cuboid("right_swept_arm", 34, 29, 4, 3, 2, 9.8F, 15.29F, 7.25F, 11.58F, 21.07F, 10.69F, 18.18F, -45F),
            new Cuboid("right_elbow", 47, 34, 3, 1, 2, 11.965F, 18.59F, 7.325F, 13.495F, 22.05F, 12.73F, 20.32F, -22.5F),
            new Cuboid("right_tooth", 45, 23, 6, 3, 2, 12.595F, 21.28F, 7.385F, 13.945F, 24.36F),
            new Cuboid("right_point", 11, 31, 3, 2, 1, 12.79F, 23.71F, 7.425F, 13.75F, 24.67F, 13.27F, 24.19F, 45F),
            new Cuboid("mount_lower_ring", 32, 0, 1, 3, 4, 7.08F, 12.58F, 7.08F, 8.92F, 13.14F),
            new Cuboid("mount_casing", 0, 0, 4, 5, 4, 6.89F, 13.08F, 7.02F, 9.11F, 15.7F),
            new Cuboid("mount_upper_rim", 43, 0, 1, 3, 4, 6.755F, 15.41F, 6.98F, 9.245F, 15.97F),
            new Cuboid("shaft", 0, 17, 19, 3, 3, 7.34F, -9.78F, 7.34F, 8.66F, 13.54F),
            new Cuboid("grip_lower_band", 32, 0, 1, 3, 4, 7.125F, 3.955F, 7.125F, 8.875F, 4.505F),
            new Cuboid("wrapped_grip", 0, 10, 28, 3, 3, 7.22F, 4.41F, 7.22F, 8.78F, 10.11F),
            new Cuboid("grip_upper_band", 43, 0, 1, 3, 4, 7.125F, 10.075F, 7.125F, 8.875F, 10.625F),
            new Cuboid("pommel_socket", 0, 0, 4, 5, 4, 7.14F, -10.27F, 7.14F, 8.86F, -8.71F),
            new Cuboid("pommel_rim", 43, 0, 1, 3, 4, 7.04F, -9.215F, 7.04F, 8.96F, -8.745F),
            new Cuboid("pommel_base", 32, 0, 1, 3, 4, 7.25F, -10.62F, 7.25F, 8.75F, -10.14F)
    };

    private final ModelPart projectile;

    public KSFFHarpoonProjectileModel(ModelPart root) {
        super(RenderType::entityCutoutNoCull);
        this.projectile = root.getChild("projectile");
        for (Cuboid cuboid : CUBOIDS) {
            ModelPart part = this.projectile.getChild(cuboid.name());
            part.xScale = cuboid.xScale();
            part.yScale = cuboid.yScale();
            part.zScale = cuboid.zScale();
        }
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition projectile = mesh.getRoot().addOrReplaceChild(
                "projectile", CubeListBuilder.create(), PartPose.ZERO);
        for (Cuboid cuboid : CUBOIDS) {
            cuboid.addTo(projectile);
        }
        return LayerDefinition.create(mesh, 64, 64);
    }

    @Override
    public void setupAnim(KSFFHarpoonEntity entity, float limbSwing, float limbSwingAmount,
                          float ageInTicks, float netHeadYaw, float headPitch) {
    }

    @Override
    public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer,
                               int packedLight, int packedOverlay, float red, float green, float blue, float alpha) {
        poseStack.pushPose();
        try {
            poseStack.scale(MODEL_SCALE, MODEL_SCALE, MODEL_SCALE);
            this.projectile.render(poseStack, vertexConsumer, packedLight, packedOverlay, red, green, blue, alpha);
        } finally {
            poseStack.popPose();
        }
    }

    private record Cuboid(String name, int u, int v, int uvLength, int uvWidth, int uvDepth,
                          float minX, float minY, float minZ, float maxX, float maxY,
                          float pivotX, float pivotY, float rotation) {

        private Cuboid(String name, int u, int v, int uvLength, int uvWidth, int uvDepth,
                       float minX, float minY, float minZ, float maxX, float maxY) {
            this(name, u, v, uvLength, uvWidth, uvDepth, minX, minY, minZ, maxX, maxY, 8F, ORIGIN_Y, 0F);
        }

        private float xScale() {
            return (this.maxY - this.minY) / this.uvLength;
        }

        private float yScale() {
            return (this.maxX - this.minX) / this.uvWidth;
        }

        private float zScale() {
            return (16F - 2F * this.minZ) / this.uvDepth;
        }

        private void addTo(PartDefinition parent) {
            parent.addOrReplaceChild(this.name, CubeListBuilder.create().texOffs(this.u, this.v).addBox(
                            (this.pivotY - this.maxY) / this.xScale(),
                            (this.minX - this.pivotX) / this.yScale(),
                            -this.uvDepth / 2F, this.uvLength, this.uvWidth, this.uvDepth),
                    PartPose.offsetAndRotation(ORIGIN_Y - this.pivotY, this.pivotX - 8F, 0F,
                            0F, 0F, this.rotation * Mth.DEG_TO_RAD));
        }
    }
}
