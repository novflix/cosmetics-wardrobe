package com.example.cosmetics_wardrobe.client;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;

public final class CreeperMaskModel {

    public static LayerDefinition create() {
        AccessoryMesh mesh = new AccessoryMesh();

        mesh.head.addOrReplaceChild("creeper_mask",
                CubeListBuilder.create()

                        .texOffs(0, 0).addBox(-4.5F, -9.5F, -5.0F, 9.0F, 9.0F, 1.0F, CubeDeformation.NONE)

                        .texOffs(0, 10).addBox(-4.0F, -7.0F, -4.0F, 8.0F, 3.0F, 8.0F, CubeDeformation.NONE),

                PartPose.offset(0.0F, 2.0F, 0.0F));

        return mesh.toLayer(64, 64);
    }

    private CreeperMaskModel() {
    }
}
