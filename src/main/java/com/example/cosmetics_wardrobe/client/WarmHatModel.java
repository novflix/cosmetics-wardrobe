package com.example.cosmetics_wardrobe.client;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

public final class WarmHatModel {

    public static LayerDefinition create() {
        AccessoryMesh mesh = new AccessoryMesh();

        PartDefinition hat = mesh.head.addOrReplaceChild("warm_hat",
                CubeListBuilder.create()
                        .texOffs(16, 38).addBox(4.0F, -9.0F, -2.0F, 1.0F, 8.0F, 6.0F, CubeDeformation.NONE)
                        .texOffs(30, 38).addBox(-5.0F, -9.0F, -2.0F, 1.0F, 8.0F, 6.0F, CubeDeformation.NONE)
                        .texOffs(28, 29).addBox(-5.0F, -9.0F, 4.0F, 10.0F, 8.0F, 1.0F, CubeDeformation.NONE)
                        .texOffs(0, 21).addBox(-5.0F, -12.0F, -6.0F, 10.0F, 3.0F, 5.0F, CubeDeformation.NONE)
                        .texOffs(0, 29).addBox(-5.0F, -9.0F, -6.0F, 10.0F, 3.0F, 4.0F, CubeDeformation.NONE)
                        .texOffs(0, 14).addBox(-5.0F, -10.0F, -1.0F, 10.0F, 1.0F, 6.0F, CubeDeformation.NONE),
                PartPose.offset(0.0F, 1.0F, 0.0F));

        hat.addOrReplaceChild("cube_r1",
                CubeListBuilder.create().texOffs(0, 36).addBox(-2.0F, -1.0F, -3.0F, 2.0F, 7.0F, 6.0F, CubeDeformation.NONE),
                PartPose.offsetAndRotation(-4.0F, -5.9F, -1.8F, 0.0F, 0.0F, 0.2618F));

        hat.addOrReplaceChild("cube_r2",
                CubeListBuilder.create().texOffs(32, 14).addBox(0.0F, -1.0F, -3.0F, 2.0F, 7.0F, 6.0F, CubeDeformation.NONE),
                PartPose.offsetAndRotation(4.0F, -5.9F, -1.8F, 0.0F, 0.0F, -0.2618F));

        return mesh.toLayer(64, 64);
    }

    private WarmHatModel() {
    }
}
