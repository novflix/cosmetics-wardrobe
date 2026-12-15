package com.example.cosmetics_wardrobe.client;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

public final class SimpleCowboyHatModel {

    public static LayerDefinition create() {
        AccessoryMesh mesh = new AccessoryMesh();
        PartDefinition hat = mesh.head.addOrReplaceChild("simple_cowboy_hat",
                CubeListBuilder.create()
                        .texOffs(0, 0).addBox(-6.0F, -2.0F, -8.0F, 12.0F, 0.0F, 16.0F, CubeDeformation.NONE)
                        .texOffs(34, 27).addBox(-4.0F, -7.0F, -4.0F, 8.0F, 5.0F, 8.0F, CubeDeformation.NONE)
                        .texOffs(34, 16).addBox(-4.5F, -4.0F, -4.5F, 9.0F, 2.0F, 9.0F, CubeDeformation.NONE),
                PartPose.offset(0.0F, -6.0F, 0.0F));

        hat.addOrReplaceChild("left_brim", CubeListBuilder.create().texOffs(0, 30)
                        .addBox(-3.0F, 0.0F, -7.0F, 3.0F, 0.0F, 14.0F, CubeDeformation.NONE),
                PartPose.offsetAndRotation(-6.0F, -2.0F, 0.0F, 0.0F, 0.0F, 0.3491F));
        hat.addOrReplaceChild("right_brim", CubeListBuilder.create().texOffs(0, 16)
                        .addBox(0.0F, 0.0F, -7.0F, 3.0F, 0.0F, 14.0F, CubeDeformation.NONE),
                PartPose.offsetAndRotation(6.0F, -2.0F, 0.0F, 0.0F, 0.0F, -0.3491F));

        return mesh.toLayer(128, 128);
    }

    private SimpleCowboyHatModel() {
    }
}
