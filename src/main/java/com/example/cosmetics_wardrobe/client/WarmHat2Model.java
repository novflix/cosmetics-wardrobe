package com.example.cosmetics_wardrobe.client;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

public final class WarmHat2Model {

    public static LayerDefinition create() {
        AccessoryMesh mesh = new AccessoryMesh();

        PartDefinition hat = mesh.head.addOrReplaceChild("warm_hat_2",
                CubeListBuilder.create()
                        .texOffs(0, 0).addBox(-5.0F, -3.0F, -5.0F, 10.0F, 3.0F, 10.0F, CubeDeformation.NONE)
                        .texOffs(0, 13).addBox(-4.0F, -7.0F, -4.0F, 8.0F, 4.0F, 8.0F, CubeDeformation.NONE),
                PartPose.offsetAndRotation(0.0F, -5.0F, 0.0F, 0.0F, (float) Math.PI, 0.0F));

        hat.addOrReplaceChild("cube_r1",
                CubeListBuilder.create().texOffs(0, 25).addBox(-1.5F, -1.5F, -1.5F, 3.0F, 3.0F, 3.0F, CubeDeformation.NONE),
                PartPose.offsetAndRotation(0.0F, -7.5F, 0.0F, 0.3491F, 0.0F, 0.0F));

        return mesh.toLayer(64, 64);
    }

    private WarmHat2Model() {
    }
}

