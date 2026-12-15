package com.example.cosmetics_wardrobe.client;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;

public final class CandleHatModel {

    public static LayerDefinition create() {
        AccessoryMesh mesh = new AccessoryMesh();
        mesh.head.addOrReplaceChild("candle_hat",
                CubeListBuilder.create()
                        .texOffs(0, 0).addBox(-4.5F, -8.5F, -4.5F, 9.0F, 3.0F, 9.0F, CubeDeformation.NONE)
                        .texOffs(16, 12).addBox(-1.5F, -12.5F, -1.5F, 3.0F, 4.0F, 3.0F, CubeDeformation.NONE)
                        .texOffs(0, 12).addBox(-2.0F, -13.0F, -2.0F, 4.0F, 3.0F, 4.0F, CubeDeformation.NONE)
                        .texOffs(0, 19).addBox(-1.5F, -18.0F, 0.0F, 3.0F, 5.0F, 0.0F, CubeDeformation.NONE),
                PartPose.offset(0.0F, -0.5F, 0.0F));
        return mesh.toLayer(64, 64);
    }

    private CandleHatModel() {
    }
}
