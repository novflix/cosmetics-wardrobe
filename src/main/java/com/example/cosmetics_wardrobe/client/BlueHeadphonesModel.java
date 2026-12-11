package com.example.cosmetics_wardrobe.client;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;

public final class BlueHeadphonesModel {

    private static final float Y_SHIFT = -25.0F;

    private static final float ROTATION_Y = (float) Math.PI / 2.0F;

    public static LayerDefinition create() {
        AccessoryMesh mesh = new AccessoryMesh();

        mesh.head.addOrReplaceChild("bone",
                CubeListBuilder.create()
                        .texOffs(0, 0).addBox(-1.5F, 16.0F, -5.0F, 3.0F, 2.0F, 10.0F)
                        .texOffs(0, 12).addBox(-2.0F, 20.0F, -6.0F, 4.0F, 4.0F, 2.0F)
                        .texOffs(12, 12).addBox(-2.0F, 20.0F, 4.0F, 4.0F, 4.0F, 2.0F)
                        .texOffs(16, 18).addBox(-1.0F, 19.0F, 4.0F, 2.0F, 1.0F, 1.0F)
                        .texOffs(0, 20).addBox(-1.0F, 19.0F, -5.0F, 2.0F, 1.0F, 1.0F)
                        .texOffs(0, 18).addBox(-1.5F, 18.0F, 4.0F, 3.0F, 1.0F, 1.0F)
                        .texOffs(8, 18).addBox(-1.5F, 18.0F, -5.0F, 3.0F, 1.0F, 1.0F),
                PartPose.offsetAndRotation(0.0F, Y_SHIFT, 0.0F, 0.0F, ROTATION_Y, 0.0F));

        return mesh.toLayer(32, 32);
    }

    private BlueHeadphonesModel() {
    }
}
