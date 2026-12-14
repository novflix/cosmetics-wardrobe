package com.example.cosmetics_wardrobe.client;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;

public final class StrawHatModel {

    public static LayerDefinition create() {
        AccessoryMesh mesh = new AccessoryMesh();

        mesh.head.addOrReplaceChild("straw_hat",
                CubeListBuilder.create()
                        .texOffs(0, 0).addBox(-8.0F, -2.0F, -8.0F, 16.0F, 2.0F, 16.0F, CubeDeformation.NONE)
                        .texOffs(0, 31).addBox(-5.0F, -7.0F, -5.0F, 10.0F, 5.0F, 10.0F, CubeDeformation.NONE)
                        .texOffs(0, 18).addBox(-5.5F, -4.0F, -5.5F, 11.0F, 2.0F, 11.0F, CubeDeformation.NONE),
                PartPose.offset(0.0F, -5.0F, 0.0F));

        return mesh.toLayer(64, 64);
    }

    private StrawHatModel() {
    }
}
