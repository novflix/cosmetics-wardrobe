package com.example.cosmetics_wardrobe.client;

import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

public final class AccessoryMesh {

    public final PartDefinition head;
    public final PartDefinition body;
    public final PartDefinition rightArm;
    public final PartDefinition leftArm;
    public final PartDefinition rightLeg;
    public final PartDefinition leftLeg;

    private final MeshDefinition mesh = new MeshDefinition();

    public AccessoryMesh() {
        PartDefinition root = mesh.getRoot();
        head = root.addOrReplaceChild("head", CubeListBuilder.create(), PartPose.ZERO);

        root.addOrReplaceChild("hat", CubeListBuilder.create(), PartPose.ZERO);
        body = root.addOrReplaceChild("body", CubeListBuilder.create(), PartPose.ZERO);
        rightArm = root.addOrReplaceChild("right_arm", CubeListBuilder.create(), PartPose.offset(-5.0F, 2.0F, 0.0F));
        leftArm = root.addOrReplaceChild("left_arm", CubeListBuilder.create(), PartPose.offset(5.0F, 2.0F, 0.0F));
        rightLeg = root.addOrReplaceChild("right_leg", CubeListBuilder.create(), PartPose.offset(-1.9F, 12.0F, 0.0F));
        leftLeg = root.addOrReplaceChild("left_leg", CubeListBuilder.create(), PartPose.offset(1.9F, 12.0F, 0.0F));
    }

    public LayerDefinition toLayer(int textureWidth, int textureHeight) {
        return LayerDefinition.create(mesh, textureWidth, textureHeight);
    }
}
