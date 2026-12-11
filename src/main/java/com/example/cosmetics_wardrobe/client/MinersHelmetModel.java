package com.example.cosmetics_wardrobe.client;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

public final class MinersHelmetModel {

    public static LayerDefinition create() {
        AccessoryMesh mesh = new AccessoryMesh();

        PartDefinition hat = mesh.head.addOrReplaceChild("miners_helmet",
                CubeListBuilder.create()
                        .texOffs(0, 0).addBox(-5.0F, -9.0F, -5.0F, 12.0F, 1.0F, 10.0F, CubeDeformation.NONE)
                        .texOffs(0, 21).addBox(-3.5F, -13.0F, -3.5F, 7.0F, 4.0F, 7.0F, CubeDeformation.NONE)
                        .texOffs(0, 11).addBox(-4.0F, -11.4F, -4.0F, 8.0F, 2.0F, 8.0F, CubeDeformation.NONE)
                        .texOffs(28, 21).addBox(-4.5F, -13.5F, -1.5F, 9.0F, 5.0F, 3.0F, CubeDeformation.NONE)
                        .texOffs(28, 29).addBox(4.5F, -11.5F, -1.5F, 1.0F, 3.0F, 3.0F, CubeDeformation.NONE),
                PartPose.offsetAndRotation(0.0F, 1.5F, 0.0F, 0.0F, (float) (Math.PI / 2.0), 0.0F));

        return mesh.toLayer(64, 64);
    }

    private MinersHelmetModel() {
    }
}
