package com.example.cosmetics_wardrobe.client;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

public final class ChefsHatModel {

    public static LayerDefinition create() {
        AccessoryMesh mesh = new AccessoryMesh();

        PartDefinition hat = mesh.head.addOrReplaceChild("chefs_hat",
                CubeListBuilder.create().texOffs(0, 21).addBox(-5.0F, -11.0F, -5.0F, 10.0F, 5.0F, 10.0F, CubeDeformation.NONE),
                PartPose.offsetAndRotation(0.0F, 1.0F, 0.0F, 0.0F, (float) (Math.PI / 2.0), 0.0F));

        hat.addOrReplaceChild("cube_r1",
                CubeListBuilder.create().texOffs(0, 0).addBox(-8.0F, -7.0F, -6.0F, 14.0F, 7.0F, 14.0F, CubeDeformation.NONE),
                PartPose.offsetAndRotation(1.0F, -10.0F, -1.0F, 0.0F, 0.0F, -0.1745F));

        return mesh.toLayer(64, 64);
    }

    private ChefsHatModel() {
    }
}
