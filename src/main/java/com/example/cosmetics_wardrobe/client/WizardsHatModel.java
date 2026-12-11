package com.example.cosmetics_wardrobe.client;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

public final class WizardsHatModel {

    public static LayerDefinition create() {
        AccessoryMesh mesh = new AccessoryMesh();

        PartDefinition hat = mesh.head.addOrReplaceChild("wizards_hat",
                CubeListBuilder.create()
                        .texOffs(36, 0).addBox(-4.0F, -7.0F, -4.0F, 8.0F, 4.0F, 8.0F, CubeDeformation.NONE)
                        .texOffs(0, 30).addBox(-4.5F, -6.0F, -4.4F, 9.0F, 2.0F, 9.0F, CubeDeformation.NONE)
                        .texOffs(36, 29).addBox(1.0F, -6.5F, 4.0F, 1.0F, 3.0F, 1.0F, CubeDeformation.NONE)
                        .texOffs(36, 39).addBox(-1.0F, -4.5F, 4.0F, 2.0F, 1.0F, 1.0F, CubeDeformation.NONE)
                        .texOffs(36, 33).addBox(-2.0F, -6.5F, 4.0F, 1.0F, 3.0F, 1.0F, CubeDeformation.NONE)
                        .texOffs(36, 37).addBox(-1.0F, -6.5F, 4.0F, 2.0F, 1.0F, 1.0F, CubeDeformation.NONE),
                PartPose.offsetAndRotation(0.0F, -4.0F, 0.0F, 0.0F, (float) Math.PI, 0.0F));

        hat.addOrReplaceChild("cube_r1",
                CubeListBuilder.create().texOffs(36, 22).addBox(-1.0F, -6.0F, -2.0F, 4.0F, 3.0F, 4.0F, CubeDeformation.NONE),
                PartPose.offsetAndRotation(0.0F, -6.0F, 0.0F, 0.0F, 0.0F, -0.5236F));

        hat.addOrReplaceChild("cube_r2",
                CubeListBuilder.create().texOffs(36, 12).addBox(-3.0F, -3.0F, -3.0F, 6.0F, 4.0F, 6.0F, CubeDeformation.NONE),
                PartPose.offsetAndRotation(0.0F, -7.0F, 0.0F, 0.0F, 0.0F, -0.2618F));

        hat.addOrReplaceChild("cube_r3",
                CubeListBuilder.create().texOffs(0, 15).addBox(-6.0F, 0.0F, -6.0F, 6.0F, 3.0F, 12.0F, CubeDeformation.NONE),
                PartPose.offsetAndRotation(0.0F, -4.0F, 0.0F, 0.0F, 0.0F, -0.0873F));

        hat.addOrReplaceChild("cube_r4",
                CubeListBuilder.create().texOffs(0, 0).addBox(0.0F, 0.0F, -6.0F, 6.0F, 3.0F, 12.0F, CubeDeformation.NONE),
                PartPose.offsetAndRotation(0.0F, -4.0F, 0.0F, 0.0F, 0.0F, 0.0873F));

        return mesh.toLayer(128, 128);
    }

    private WizardsHatModel() {
    }
}
