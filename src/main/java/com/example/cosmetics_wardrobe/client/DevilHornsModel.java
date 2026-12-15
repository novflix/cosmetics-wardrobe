package com.example.cosmetics_wardrobe.client;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeDeformation;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

public final class DevilHornsModel {

    public static LayerDefinition create() {
        AccessoryMesh mesh = new AccessoryMesh();
        PartDefinition horns = mesh.head.addOrReplaceChild("devil_horns", CubeListBuilder.create(),
                PartPose.offsetAndRotation(0.0F, -0.5F, 0.0F, 0.0F, (float) (Math.PI / 2.0), 0.0F));

        horns.addOrReplaceChild("right_base", CubeListBuilder.create().texOffs(0, 9)
                        .addBox(-2.0F, -2.0F, 0.0F, 4.0F, 4.0F, 5.0F, CubeDeformation.NONE),
                PartPose.offsetAndRotation(0.0F, -6.0F, 3.0F, 0.5236F, 0.0F, 0.0F));
        horns.addOrReplaceChild("left_base", CubeListBuilder.create().texOffs(0, 0)
                        .addBox(-2.0F, -2.0F, -5.0F, 4.0F, 4.0F, 5.0F, CubeDeformation.NONE),
                PartPose.offsetAndRotation(0.0F, -6.0F, -3.0F, -0.5236F, 0.0F, 0.0F));
        horns.addOrReplaceChild("right_tip", CubeListBuilder.create().texOffs(18, 0)
                        .addBox(-1.0F, -6.0F, -1.0F, 2.0F, 6.0F, 2.0F, CubeDeformation.NONE),
                PartPose.offsetAndRotation(0.0F, -7.0F, 7.0F, -0.3491F, 0.0F, 0.0F));
        horns.addOrReplaceChild("left_tip", CubeListBuilder.create().texOffs(0, 18)
                        .addBox(-1.0F, -6.0F, -1.0F, 2.0F, 6.0F, 2.0F, CubeDeformation.NONE),
                PartPose.offsetAndRotation(0.0F, -7.0F, -7.0F, 0.3491F, 0.0F, 0.0F));

        addFin(horns, "right_lower_fin", 18, 8, -1.0F, 2.0F, -4.0F, 5.5F, 0.5236F);
        addFin(horns, "left_lower_fin", 8, 18, -1.0F, 2.0F, -4.0F, -5.5F, -0.5236F);
        addFin(horns, "right_base_fin", 14, 18, 0.0F, 1.0F, -6.0F, 6.5F, 0.5236F);
        addFin(horns, "left_base_fin", 12, 18, 0.0F, 1.0F, -6.0F, -6.5F, -0.5236F);
        addFin(horns, "right_upper_fin", 18, 11, -1.0F, 2.0F, -9.0F, 9.5F, 1.2217F);
        addFin(horns, "left_upper_fin", 10, 18, -1.0F, 2.0F, -9.0F, -9.5F, -1.2217F);
        addFin(horns, "right_tip_fin", 16, 18, 0.0F, 1.0F, -11.0F, 9.5F, 1.2217F);
        addFin(horns, "left_tip_fin", 18, 14, 0.0F, 1.0F, -11.0F, -9.5F, -1.2217F);

        return mesh.toLayer(32, 32);
    }

    private static void addFin(PartDefinition horns, String name, int u, int v,
            float minY, float height, float y, float z, float pitch) {
        horns.addOrReplaceChild(name, CubeListBuilder.create().texOffs(u, v)
                        .addBox(0.0F, minY, -0.5F, 0.0F, height, 1.0F, CubeDeformation.NONE),
                PartPose.offsetAndRotation(0.0F, y, z, pitch, 0.0F, 0.0F));
    }

    private DevilHornsModel() {
    }
}
