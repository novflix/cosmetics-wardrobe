package com.example.cosmetics_wardrobe.client;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

public final class JudgesWigModel {

    public static LayerDefinition create() {
        AccessoryMesh mesh = new AccessoryMesh();

        PartDefinition hat = mesh.head.addOrReplaceChild("judges_wig",
                CubeListBuilder.create()
                        .texOffs(0, 13).addBox(-4.5F, -13.0F, -4.5F, 9.0F, 4.0F, 9.0F, CubeDeformation.NONE)
                        .texOffs(36, 13).addBox(-5.0F, -11.0F, -7.0F, 10.0F, 3.0F, 3.0F, CubeDeformation.NONE)
                        .texOffs(36, 19).addBox(-5.0F, -11.0F, 4.0F, 10.0F, 3.0F, 3.0F, CubeDeformation.NONE)
                        .texOffs(22, 26).addBox(-5.0F, -7.0F, -8.0F, 10.0F, 3.0F, 4.0F, CubeDeformation.NONE)
                        .texOffs(22, 33).addBox(-5.0F, -7.0F, 4.0F, 10.0F, 3.0F, 4.0F, CubeDeformation.NONE)
                        .texOffs(26, 46).addBox(-4.5F, -8.0F, -6.0F, 9.0F, 1.0F, 2.0F, CubeDeformation.NONE)
                        .texOffs(48, 0).addBox(-4.5F, -8.0F, 4.0F, 9.0F, 1.0F, 2.0F, CubeDeformation.NONE)
                        .texOffs(0, 26).addBox(-0.6F, -14.2F, -8.5F, 1.0F, 7.0F, 10.0F, CubeDeformation.NONE),
                PartPose.offsetAndRotation(0.0F, 3.0F, 0.0F, 0.0F, (float) (Math.PI / 2.0), 0.0F));

        hat.addOrReplaceChild("cube_r1",
                CubeListBuilder.create().texOffs(48, 6).addBox(-1.0F, -4.0F, -1.0F, 2.0F, 4.0F, 2.0F, CubeDeformation.NONE),
                PartPose.offsetAndRotation(-0.2F, -3.5F, -8.45F, 0.0F, -0.7854F, 0.0F));

        hat.addOrReplaceChild("cube_r2",
                CubeListBuilder.create().texOffs(0, 0).addBox(-6.0F, -1.0F, -6.0F, 12.0F, 1.0F, 12.0F, CubeDeformation.NONE),
                PartPose.offsetAndRotation(0.0F, -13.0F, 0.0F, 0.0F, -0.7854F, 0.0F));

        return mesh.toLayer(128, 128);
    }

    private JudgesWigModel() {
    }
}
