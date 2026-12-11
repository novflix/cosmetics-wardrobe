package com.example.cosmetics_wardrobe.client;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
public final class SimpleHatModel {

    public static LayerDefinition create() {
        AccessoryMesh mesh = new AccessoryMesh();

        mesh.head.addOrReplaceChild("brim",
                CubeListBuilder.create().texOffs(0, 14).addBox(-7.0F, -9.0F, -7.0F, 14.0F, 1.0F, 14.0F),
                PartPose.ZERO);

        mesh.head.addOrReplaceChild("crown",
                CubeListBuilder.create().texOffs(0, 0).addBox(-4.0F, -15.0F, -4.0F, 8.0F, 6.0F, 8.0F),
                PartPose.ZERO);

        return mesh.toLayer(64, 64);
    }

    private SimpleHatModel() {
    }
}
