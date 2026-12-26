package com.guest.mod.client;

import com.guest.mod.Guest;
import net.minecraft.client.model.HierarchicalModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.util.Mth;

public class GuestModel extends HierarchicalModel<Guest> {
    private final ModelPart root;

    public GuestModel(ModelPart root) { this.root = root; }

    public static LayerDefinition createLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        root.addOrReplaceChild("head", CubeListBuilder.create()
                .texOffs(206, 18).addBox(-5.00F, -14.00F, -6.00F, 10.00F, 15.00F, 7.00F)
                .texOffs(240, 18).addBox(3.00F, -4.50F, -6.70F, 0.60F, 2.00F, 0.70F)
                .texOffs(244, 18).addBox(1.20F, -4.50F, -6.70F, 0.60F, 3.00F, 0.70F)
                .texOffs(248, 18).addBox(-0.60F, -4.50F, -6.70F, 0.60F, 4.00F, 0.70F)
                .texOffs(252, 18).addBox(-2.40F, -4.50F, -6.70F, 0.60F, 2.00F, 0.70F)
                .texOffs(0, 40).addBox(-3.80F, -4.50F, -6.70F, 0.60F, 3.00F, 0.70F)
                .texOffs(4, 40).addBox(4.30F, -14.00F, 1.00F, 0.70F, 7.00F, 0.60F)
                .texOffs(8, 40).addBox(2.80F, -14.00F, 1.00F, 0.70F, 12.00F, 0.60F)
                .texOffs(12, 40).addBox(-2.70F, -14.00F, 1.00F, 0.70F, 5.00F, 0.60F)
                .texOffs(16, 40).addBox(-4.70F, -14.00F, 1.00F, 0.70F, 15.00F, 0.60F)
                .texOffs(20, 40).addBox(-1.20F, -14.00F, 1.00F, 0.70F, 3.00F, 0.60F)
                .texOffs(24, 40).addBox(-5.00F, -14.60F, -5.00F, 10.00F, 0.60F, 6.60F),
                PartPose.offsetAndRotation(0F, -19F, -6F, 0, 0, 0.297F));
        root.addOrReplaceChild("arm_r", CubeListBuilder.create()
                .texOffs(150, 0).addBox(-2.00F, -2.00F, -3.00F, 3.00F, 4.00F, 4.00F)
                .texOffs(164, 0).addBox(-3.00F, 0.00F, -2.00F, 2.00F, 16.00F, 2.00F)
                .texOffs(172, 0).addBox(-4.00F, 15.00F, -2.50F, 3.00F, 3.00F, 3.50F)
                .texOffs(186, 0).addBox(-3.50F, 17.00F, -4.00F, 1.50F, 16.00F, 2.00F)
                .texOffs(194, 0).addBox(-5.00F, 32.00F, -5.00F, 4.00F, 3.00F, 3.00F)
                .texOffs(208, 0).addBox(-1.50F, 34.00F, -6.00F, 0.50F, 4.00F, 1.00F)
                .texOffs(212, 0).addBox(-2.60F, 34.00F, -6.00F, 0.50F, 3.00F, 1.00F)
                .texOffs(216, 0).addBox(-3.70F, 34.00F, -6.00F, 0.50F, 4.00F, 1.00F)
                .texOffs(220, 0).addBox(-4.80F, 34.00F, -6.00F, 0.50F, 3.00F, 1.00F),
                PartPose.offsetAndRotation(-6F, -13F, -3F, 0, 0, 0.000F));
        root.addOrReplaceChild("arm_l", CubeListBuilder.create()
                .texOffs(38, 0).addBox(-1.00F, -2.00F, -3.00F, 3.00F, 4.00F, 4.00F)
                .texOffs(52, 0).addBox(1.00F, 0.00F, -2.00F, 2.00F, 16.00F, 2.00F)
                .texOffs(60, 0).addBox(1.00F, 15.00F, -2.50F, 3.00F, 3.00F, 3.50F)
                .texOffs(74, 0).addBox(2.00F, 17.00F, -4.00F, 1.50F, 16.00F, 2.00F)
                .texOffs(82, 0).addBox(1.00F, 32.00F, -5.00F, 4.00F, 3.00F, 3.00F)
                .texOffs(96, 0).addBox(1.00F, 34.00F, -6.00F, 0.50F, 4.00F, 1.00F)
                .texOffs(100, 0).addBox(2.10F, 34.00F, -6.00F, 0.50F, 3.00F, 1.00F)
                .texOffs(104, 0).addBox(3.20F, 34.00F, -6.00F, 0.50F, 4.00F, 1.00F)
                .texOffs(108, 0).addBox(4.30F, 34.00F, -6.00F, 0.50F, 3.00F, 1.00F),
                PartPose.offsetAndRotation(6F, -13F, -3F, 0, 0, 0.000F));
        root.addOrReplaceChild("leg_r", CubeListBuilder.create()
                .texOffs(112, 0).addBox(-1.00F, 0.00F, -1.00F, 2.00F, 12.00F, 2.00F)
                .texOffs(120, 0).addBox(-1.00F, 11.00F, 1.00F, 1.50F, 13.00F, 1.50F)
                .texOffs(128, 0).addBox(-2.00F, 24.00F, -4.00F, 3.50F, 1.00F, 7.00F),
                PartPose.offsetAndRotation(-2.5F, -1F, 0F, 0, 0, 0.000F));
        root.addOrReplaceChild("leg_l", CubeListBuilder.create()
                .texOffs(0, 0).addBox(-1.00F, 0.00F, -1.00F, 2.00F, 12.00F, 2.00F)
                .texOffs(8, 0).addBox(-0.50F, 11.00F, 1.00F, 1.50F, 13.00F, 1.50F)
                .texOffs(16, 0).addBox(-1.50F, 24.00F, -4.00F, 3.50F, 1.00F, 7.00F),
                PartPose.offsetAndRotation(2.5F, -1F, 0F, 0, 0, 0.000F));
        root.addOrReplaceChild("body", CubeListBuilder.create()
                .texOffs(224, 0).addBox(-3.50F, -3.00F, -2.00F, 7.00F, 4.00F, 4.00F)
                .texOffs(246, 0).addBox(-1.00F, -8.00F, -1.00F, 2.00F, 5.00F, 2.00F)
                .texOffs(0, 18).addBox(-4.00F, -11.00F, -3.00F, 8.00F, 4.00F, 5.00F)
                .texOffs(26, 18).addBox(-6.00F, -17.00F, -6.00F, 12.00F, 6.00F, 6.00F)
                .texOffs(62, 18).addBox(0.70F, -8.30F, -3.60F, 3.80F, 0.80F, 0.60F)
                .texOffs(72, 18).addBox(-4.50F, -8.30F, -3.60F, 3.80F, 0.80F, 0.60F)
                .texOffs(82, 18).addBox(0.70F, -10.30F, -3.60F, 4.30F, 0.80F, 0.60F)
                .texOffs(94, 18).addBox(-5.00F, -10.30F, -3.60F, 4.30F, 0.80F, 0.60F)
                .texOffs(106, 18).addBox(0.70F, -12.60F, -6.60F, 4.80F, 0.80F, 0.60F)
                .texOffs(118, 18).addBox(-5.50F, -12.60F, -6.60F, 4.80F, 0.80F, 0.60F)
                .texOffs(130, 18).addBox(0.70F, -14.80F, -6.60F, 4.80F, 0.80F, 0.60F)
                .texOffs(142, 18).addBox(-5.50F, -14.80F, -6.60F, 4.80F, 0.80F, 0.60F)
                .texOffs(154, 18).addBox(-0.50F, -5.00F, 1.00F, 1.00F, 1.00F, 3.00F)
                .texOffs(162, 18).addBox(-0.50F, -8.00F, 2.00F, 1.00F, 1.00F, 4.00F)
                .texOffs(172, 18).addBox(-0.50F, -11.00F, 2.00F, 1.00F, 1.00F, 3.00F)
                .texOffs(180, 18).addBox(-0.50F, -14.00F, 0.00F, 1.00F, 1.00F, 4.00F)
                .texOffs(190, 18).addBox(-0.50F, -17.00F, 0.00F, 1.00F, 1.00F, 3.00F)
                .texOffs(198, 18).addBox(-1.00F, -20.00F, -7.00F, 2.00F, 5.00F, 2.00F),
                PartPose.offsetAndRotation(0F, 0F, 0F, 0, 0, 0.000F));
        return LayerDefinition.create(mesh, 256, 256);
    }

    @Override public ModelPart root() { return root; }

    @Override
    public void setupAnim(Guest e, float swing, float amount, float age, float yaw, float pitch) {
        root.getAllParts().forEach(ModelPart::resetPose);
        float walk = Mth.cos(swing * 0.6F) * amount;
        root.getChild("leg_r").xRot = walk;
        root.getChild("leg_l").xRot = -walk;
        // raise both arms and slam while attacking
        float hit = Mth.sin(attackTime * Mth.PI) * 2.2F;
        root.getChild("arm_r").xRot = -walk * 0.6F - hit;
        root.getChild("arm_l").xRot = walk * 0.6F - hit;
        ModelPart head = root.getChild("head");
        head.yRot = yaw * Mth.DEG_TO_RAD;
        // random head twitch
        if ((e.tickCount / 3) % 23 == 0) head.zRot += 0.5F;
    }
}
