package com.example.cosmetics_wardrobe.client;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;

public final class BoxModel {

    public static LayerDefinition create() {
        AccessoryMesh mesh = new AccessoryMesh();

        mesh.head.addOrReplaceChild("box",
                CubeListBuilder.create()
                        .texOffs(0, 0).addBox(-5.0F, -14.0F, -5.0F, 10.0F, 12.0F, 10.0F, CubeDeformation.NONE),
                PartPose.offsetAndRotation(0.0F, 5.0F, 0.0F, 0.0F, (float) (Math.PI / 2.0), 0.0F));

        return mesh.toLayer(64, 64);
    }

    private BoxModel() {
    }
}
