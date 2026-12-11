package com.example.cosmetics_wardrobe.client;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

public final class RanasHatModel {

    public static LayerDefinition create() {
        AccessoryMesh mesh = new AccessoryMesh();

        PartDefinition hat = mesh.head.addOrReplaceChild("ranas_hat",
                CubeListBuilder.create(),
                PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, (float) Math.PI, 0.0F));

        hat.addOrReplaceChild("cube_r1",
                CubeListBuilder.create().texOffs(14, 24).addBox(0.0F, -5.0F, -1.0F, 5.0F, 5.0F, 2.0F, CubeDeformation.NONE),
                PartPose.offsetAndRotation(1.0F, -11.0F, 0.0F, 0.1222F, 0.0F, 0.1745F));

        hat.addOrReplaceChild("cube_r2",
                CubeListBuilder.create().texOffs(0, 24).addBox(-5.0F, -5.0F, -1.0F, 5.0F, 5.0F, 2.0F, CubeDeformation.NONE),
                PartPose.offsetAndRotation(-1.0F, -11.0F, 0.0F, 0.1222F, 0.0F, -0.1745F));

        hat.addOrReplaceChild("cube_r3",
                CubeListBuilder.create().texOffs(0, 12).addBox(-5.0F, -3.0F, -4.0F, 9.0F, 3.0F, 9.0F, CubeDeformation.NONE),
                PartPose.offsetAndRotation(0.5F, -8.0F, -0.8F, 0.1222F, 0.0F, 0.0F));

        hat.addOrReplaceChild("cube_r4",
                CubeListBuilder.create().texOffs(0, 0).addBox(-5.0F, -2.0F, -5.0F, 10.0F, 2.0F, 10.0F, CubeDeformation.NONE),
                PartPose.offsetAndRotation(0.0F, -6.0F, 0.0F, 0.1222F, 0.0F, 0.0F));

        return mesh.toLayer(64, 64);
    }

    private RanasHatModel() {
    }
}
