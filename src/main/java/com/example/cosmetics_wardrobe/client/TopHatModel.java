package com.example.cosmetics_wardrobe.client;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

public final class TopHatModel {

    public static LayerDefinition create() {
        AccessoryMesh mesh = new AccessoryMesh();

        PartDefinition hat = mesh.head.addOrReplaceChild("top_hat",
                CubeListBuilder.create()
                        .texOffs(0, 22).addBox(-3.5F, -10.5F, -3.5F, 7.0F, 2.0F, 7.0F, CubeDeformation.NONE)
                        .texOffs(0, 0).addBox(-6.0F, -8.0F, -4.0F, 12.0F, 0.0F, 8.0F, CubeDeformation.NONE)
                        .texOffs(0, 8).addBox(-3.0F, -16.0F, -3.0F, 6.0F, 8.0F, 6.0F, CubeDeformation.NONE),
                PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, (float) (Math.PI / 2.0), 0.0F));

        hat.addOrReplaceChild("cube_r1",
                CubeListBuilder.create().texOffs(24, 10).addBox(-6.0F, 0.0F, -2.0F, 12.0F, 0.0F, 2.0F, CubeDeformation.NONE),
                PartPose.offsetAndRotation(0.0F, -8.0F, -4.0F, -0.1745F, 0.0F, 0.0F));

        hat.addOrReplaceChild("cube_r2",
                CubeListBuilder.create().texOffs(24, 8).addBox(-6.0F, 0.0F, 0.0F, 12.0F, 0.0F, 2.0F, CubeDeformation.NONE),
                PartPose.offsetAndRotation(0.0F, -8.0F, 4.0F, 0.1745F, 0.0F, 0.0F));

        return mesh.toLayer(64, 64);
    }

    private TopHatModel() {
    }
}
