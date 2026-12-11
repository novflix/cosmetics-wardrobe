package com.example.cosmetics_wardrobe.client;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;

public final class GreenCapModel {

    public static LayerDefinition create() {
        AccessoryMesh mesh = new AccessoryMesh();

        mesh.head.addOrReplaceChild("green_cap",
                CubeListBuilder.create()
                        .texOffs(0, 0).addBox(-4.5F, -10.0F, -4.6F, 9.0F, 4.0F, 9.0F, CubeDeformation.NONE)
                        .texOffs(0, 13).addBox(4.5F, -7.0F, -4.0F, 5.0F, 1.0F, 8.0F, CubeDeformation.NONE)
                        .texOffs(0, 22).addBox(-1.5F, -11.0F, -1.6F, 3.0F, 1.0F, 3.0F, CubeDeformation.NONE),
                PartPose.offsetAndRotation(0.0F, 0.0F, 0.0F, 0.0F, (float) (Math.PI / 2.0), 0.0F));

        return mesh.toLayer(64, 64);
    }

    private GreenCapModel() {
    }
}
