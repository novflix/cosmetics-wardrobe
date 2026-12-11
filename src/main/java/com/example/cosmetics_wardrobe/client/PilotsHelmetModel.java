package com.example.cosmetics_wardrobe.client;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

public final class PilotsHelmetModel {

    public static LayerDefinition create() {
        AccessoryMesh mesh = new AccessoryMesh();

        PartDefinition hat = mesh.head.addOrReplaceChild("pilots_helmet",
                CubeListBuilder.create()
                        .texOffs(40, 13).addBox(-4.0F, -11.0F, -5.0F, 9.0F, 11.0F, 1.0F, CubeDeformation.NONE)
                        .texOffs(22, 41).addBox(-4.0F, -11.0F, 4.0F, 9.0F, 11.0F, 1.0F, CubeDeformation.NONE)
                        .texOffs(0, 26).addBox(-5.0F, -11.0F, -5.0F, 1.0F, 8.0F, 10.0F, CubeDeformation.NONE)
                        .texOffs(0, 13).addBox(-5.0F, -14.0F, -5.0F, 10.0F, 3.0F, 10.0F, CubeDeformation.NONE)
                        .texOffs(22, 26).addBox(5.0F, -14.0F, -5.0F, 2.0F, 5.0F, 10.0F, CubeDeformation.NONE)
                        .texOffs(46, 25).addBox(-2.0F, -10.0F, -7.0F, 5.0F, 5.0F, 2.0F, CubeDeformation.NONE)
                        .texOffs(46, 32).addBox(-2.0F, -10.0F, 5.0F, 5.0F, 5.0F, 2.0F, CubeDeformation.NONE)
                        .texOffs(0, 0).addBox(-5.5F, -12.0F, -5.5F, 13.0F, 2.0F, 11.0F, CubeDeformation.NONE),
                PartPose.offsetAndRotation(0.0F, 3.0F, 0.0F, 0.0F, (float) (Math.PI / 2.0), 0.0F));

        hat.addOrReplaceChild("cube_r1",
                CubeListBuilder.create().texOffs(0, 44).addBox(-1.0F, -4.0F, -2.0F, 3.0F, 4.0F, 4.0F, CubeDeformation.NONE),
                PartPose.offsetAndRotation(7.0F, -9.5F, 3.0F, 0.0F, -0.3491F, 0.0F));

        hat.addOrReplaceChild("cube_r2",
                CubeListBuilder.create().texOffs(42, 41).addBox(-1.0F, -4.0F, -2.0F, 3.0F, 4.0F, 4.0F, CubeDeformation.NONE),
                PartPose.offsetAndRotation(7.0F, -9.5F, -3.0F, 0.0F, 0.3491F, 0.0F));

        return mesh.toLayer(64, 64);
    }

    private PilotsHelmetModel() {
    }
}
