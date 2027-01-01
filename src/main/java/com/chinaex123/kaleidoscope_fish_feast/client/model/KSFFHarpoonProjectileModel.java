package com.chinaex123.kaleidoscope_fish_feast.client.model;

import com.chinaex123.kaleidoscope_fish_feast.KaleidoscopeFishFeast;
import com.chinaex123.kaleidoscope_fish_feast.entity.KSFFHarpoonEntity;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.client.renderer.RenderType;

public class KSFFHarpoonProjectileModel extends EntityModel<KSFFHarpoonEntity> {

    public static final ModelLayerLocation LAYER_LOCATION =
            new ModelLayerLocation(KaleidoscopeFishFeast.id("harpoon_projectile"), "main");

    public static final float MODEL_SCALE = 31.0F / 70.0F;

    private final ModelPart projectile;

    public KSFFHarpoonProjectileModel(ModelPart root) {
        super(RenderType::entityCutoutNoCull);
        this.projectile = root.getChild("projectile");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartPose origin = PartPose.offset(0.0F, 0.0F, 0.0F);
        PartDefinition projectile = mesh.getRoot().addOrReplaceChild(
                "projectile", CubeListBuilder.create(), origin);


        projectile.addOrReplaceChild(
                "shaft",
                CubeListBuilder.create()
                        .texOffs(0, 10).addBox(24.0F, -1.5F, -1.5F, 28.0F, 3.0F, 3.0F, CubeDeformation.NONE)
                        .texOffs(0, 17).addBox(5.0F, -1.5F, -1.5F, 19.0F, 3.0F, 3.0F, CubeDeformation.NONE)
                        .texOffs(34, 24).addBox(52.0F, -0.5F, -1.5F, 1.0F, 1.0F, 3.0F, CubeDeformation.NONE),
                origin);

        projectile.addOrReplaceChild(
                "collar",
                CubeListBuilder.create()
                        .texOffs(0, 0).addBox(0.0F, -2.5F, -2.0F, 4.0F, 5.0F, 4.0F, CubeDeformation.NONE)
                        .texOffs(32, 0).addBox(4.0F, -1.5F, -2.0F, 1.0F, 3.0F, 4.0F, CubeDeformation.NONE)
                        .texOffs(43, 0).addBox(-1.0F, -1.5F, -2.0F, 1.0F, 3.0F, 4.0F, CubeDeformation.NONE),
                origin);

        projectile.addOrReplaceChild(
                "blade",
                CubeListBuilder.create()
                        .texOffs(17, 0).addBox(-13.0F, -2.5F, -1.0F, 5.0F, 5.0F, 2.0F, CubeDeformation.NONE)
                        .texOffs(0, 24).addBox(-8.0F, -1.5F, -1.5F, 7.0F, 3.0F, 3.0F, CubeDeformation.NONE)
                        .texOffs(45, 17).addBox(-9.0F, -7.5F, -1.0F, 6.0F, 3.0F, 2.0F, CubeDeformation.NONE)
                        .texOffs(45, 23).addBox(-9.0F, 4.5F, -1.0F, 6.0F, 3.0F, 2.0F, CubeDeformation.NONE)
                        .texOffs(21, 24).addBox(-5.0F, -4.5F, -1.0F, 4.0F, 3.0F, 2.0F, CubeDeformation.NONE)
                        .texOffs(34, 29).addBox(-5.0F, 1.5F, -1.0F, 4.0F, 3.0F, 2.0F, CubeDeformation.NONE)
                        .texOffs(54, 0).addBox(-14.0F, -1.5F, -1.0F, 1.0F, 3.0F, 2.0F, CubeDeformation.NONE)
                        .texOffs(47, 29).addBox(-16.0F, -1.5F, -0.5F, 2.0F, 3.0F, 1.0F, CubeDeformation.NONE)
                        .texOffs(54, 29).addBox(-1.0F, -3.5F, -1.0F, 1.0F, 2.0F, 2.0F, CubeDeformation.NONE)
                        .texOffs(21, 30).addBox(-1.0F, 1.5F, -1.0F, 1.0F, 2.0F, 2.0F, CubeDeformation.NONE)
                        .texOffs(0, 31).addBox(-8.0F, -2.5F, -1.0F, 3.0F, 1.0F, 2.0F, CubeDeformation.NONE)
                        .texOffs(47, 34).addBox(-8.0F, 1.5F, -1.0F, 3.0F, 1.0F, 2.0F, CubeDeformation.NONE)
                        .texOffs(54, 6).addBox(-12.0F, -6.5F, -0.5F, 3.0F, 2.0F, 1.0F, CubeDeformation.NONE)
                        .texOffs(11, 31).addBox(-12.0F, 4.5F, -0.5F, 3.0F, 2.0F, 1.0F, CubeDeformation.NONE)
                        .texOffs(0, 35).addBox(-3.0F, -5.5F, -1.0F, 2.0F, 1.0F, 2.0F, CubeDeformation.NONE)
                        .texOffs(9, 35).addBox(-3.0F, 4.5F, -1.0F, 2.0F, 1.0F, 2.0F, CubeDeformation.NONE)
                        .texOffs(18, 35).addBox(-3.0F, -6.5F, -1.0F, 1.0F, 1.0F, 2.0F, CubeDeformation.NONE)
                        .texOffs(25, 35).addBox(-6.0F, -4.5F, -1.0F, 1.0F, 1.0F, 2.0F, CubeDeformation.NONE)
                        .texOffs(32, 35).addBox(-6.0F, 3.5F, -1.0F, 1.0F, 1.0F, 2.0F, CubeDeformation.NONE)
                        .texOffs(39, 35).addBox(-3.0F, 5.5F, -1.0F, 1.0F, 1.0F, 2.0F, CubeDeformation.NONE)
                        .texOffs(28, 30).addBox(-10.0F, -7.5F, -0.5F, 1.0F, 1.0F, 1.0F, CubeDeformation.NONE)
                        .texOffs(58, 34).addBox(-17.0F, -0.5F, -0.5F, 1.0F, 1.0F, 1.0F, CubeDeformation.NONE)
                        .texOffs(58, 37).addBox(-10.0F, 6.5F, -0.5F, 1.0F, 1.0F, 1.0F, CubeDeformation.NONE),
                origin);

        return LayerDefinition.create(mesh, 64, 64);
    }

    @Override
    public void setupAnim(KSFFHarpoonEntity entity, float limbSwing, float limbSwingAmount,
                          float ageInTicks, float netHeadYaw, float headPitch) {
    }

    @Override
    public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer,
                               int packedLight, int packedOverlay, int color) {
        poseStack.pushPose();
        try {
            poseStack.scale(MODEL_SCALE, MODEL_SCALE, MODEL_SCALE);
            this.projectile.render(poseStack, vertexConsumer, packedLight, packedOverlay, color);
        } finally {
            poseStack.popPose();
        }
    }
}
