package com.example.cosmetics_wardrobe.client;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

public final class SimpleClownMaskModel {

    public static LayerDefinition create() {
        AccessoryMesh mesh = new AccessoryMesh();

        PartDefinition mask = mesh.head.addOrReplaceChild("simple_clown_mask",
                CubeListBuilder.create()

                        .texOffs(0, 0).addBox(-4.5F, -9.5F, -5.0F, 9.0F, 9.0F, 1.0F, CubeDeformation.NONE)

                        .texOffs(0, 10).addBox(-4.0F, -7.0F, -4.0F, 0.0F, 3.0F, 8.0F, CubeDeformation.NONE)

                        .texOffs(16, 10).addBox(4.0F, -7.0F, -4.0F, 0.0F, 3.0F, 8.0F, CubeDeformation.NONE)

                        .texOffs(20, 0).addBox(-4.0F, -7.0F, 4.0F, 8.0F, 3.0F, 0.0F, CubeDeformation.NONE),
                PartPose.offset(0.0F, 2.0F, 0.0F));

        mask.addOrReplaceChild("cube_r1",
                CubeListBuilder.create().texOffs(20, 3).addBox(-1.5F, -1.0F, -1.7F, 3.0F, 2.0F, 2.0F, CubeDeformation.NONE),
                PartPose.offsetAndRotation(0.0F, -4.0F, -5.0F, -0.2182F, 0.0F, 0.0F));

        return mesh.toLayer(64, 64);
    }

    private SimpleClownMaskModel() {
    }
}
