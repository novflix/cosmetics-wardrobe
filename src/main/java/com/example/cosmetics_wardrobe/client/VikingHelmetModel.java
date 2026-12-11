package com.example.cosmetics_wardrobe.client;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

public final class VikingHelmetModel {

    public static LayerDefinition create() {
        AccessoryMesh mesh = new AccessoryMesh();

        PartDefinition hat = mesh.head.addOrReplaceChild("viking_helmet",
                CubeListBuilder.create(),
                PartPose.offsetAndRotation(0.0F, 0.5F, 0.0F, 0.0F, (float) (Math.PI / 2.0), 0.0F));

        hat.addOrReplaceChild("cube_r1",
                CubeListBuilder.create().texOffs(22, 25).addBox(-1.0F, -7.0F, -1.0F, 2.0F, 7.0F, 2.0F, CubeDeformation.NONE),
                PartPose.offsetAndRotation(0.0F, -7.7F, 6.1F, 0.1309F, 0.0F, 0.0F));

        hat.addOrReplaceChild("cube_r2",
                CubeListBuilder.create().texOffs(30, 25).addBox(-1.0F, -5.0F, -1.0F, 2.0F, 5.0F, 2.0F, CubeDeformation.NONE),
                PartPose.offsetAndRotation(0.0F, -9.9F, -5.0F, -0.3927F, 0.0F, 0.0F));

        hat.addOrReplaceChild("cube_r3",
                CubeListBuilder.create().texOffs(0, 25).addBox(-4.5F, -5.0F, -1.0F, 9.0F, 5.0F, 2.0F, CubeDeformation.NONE),
                PartPose.offsetAndRotation(0.0F, -8.5F, 0.4F, -0.1745F, 0.0F, 0.0F));

        hat.addOrReplaceChild("cube_r4",
                CubeListBuilder.create().texOffs(0, 13).addBox(-4.0F, -4.0F, -4.0F, 8.0F, 4.0F, 8.0F, CubeDeformation.NONE),
                PartPose.offsetAndRotation(0.0F, -9.0F, 0.5F, -0.1745F, 0.0F, 0.0F));

        hat.addOrReplaceChild("cube_r5",
                CubeListBuilder.create().texOffs(0, 0).addBox(-5.0F, -3.0F, -5.0F, 10.0F, 3.0F, 10.0F, CubeDeformation.NONE),
                PartPose.offsetAndRotation(0.0F, -6.0F, 0.0F, -0.1745F, 0.0F, 0.0F));

        return mesh.toLayer(64, 64);
    }

    private VikingHelmetModel() {
    }
}
