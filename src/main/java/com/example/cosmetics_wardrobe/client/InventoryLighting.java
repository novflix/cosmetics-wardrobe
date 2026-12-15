package com.example.cosmetics_wardrobe.client;

import java.util.ArrayList;
import java.util.List;

import org.joml.Matrix3f;
import org.joml.Vector3f;

import com.example.cosmetics_wardrobe.CosmeticArmorItem;
import com.example.cosmetics_wardrobe.CosmeticsWardrobeMod;
import com.mojang.blaze3d.vertex.PoseStack;

import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.block.model.BakedQuad;
import net.minecraft.client.resources.model.BakedModel;
import net.minecraft.client.resources.model.ModelResourceLocation;
import net.minecraft.client.resources.model.SimpleBakedModel;
import net.minecraft.core.Direction;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.util.FastColor;
import net.minecraft.util.RandomSource;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.NeoForgeRenderTypes;
import net.neoforged.neoforge.client.event.ModelEvent;
import net.neoforged.neoforge.client.model.BakedModelWrapper;
import net.neoforged.neoforge.client.model.IQuadTransformer;

@EventBusSubscriber(modid = CosmeticsWardrobeMod.MODID, value = Dist.CLIENT)
public final class InventoryLighting extends BakedModelWrapper<SimpleBakedModel> {
    // The front-right light reaches the faces of the angled accessories, while
    // a weaker light from the left keeps texture visible on the shaded sides.
    private static final Vector3f KEY_LIGHT = new Vector3f(0.45F, 0.4F, 0.8F).normalize();
    private static final Vector3f FILL_LIGHT = new Vector3f(-0.46F, 0.15F, 0.88F).normalize();
    private final BakedModel inventoryModel;

    @SubscribeEvent
    public static void onModifyBakingResult(ModelEvent.ModifyBakingResult event) {
        event.getModels().replaceAll((location, model) -> {
            if (location.variant().equals(ModelResourceLocation.INVENTORY_VARIANT)
                    && location.id().getNamespace().equals(CosmeticsWardrobeMod.MODID)
                    && BuiltInRegistries.ITEM.get(location.id()) instanceof CosmeticArmorItem
                    && model instanceof SimpleBakedModel simpleModel) {
                return new InventoryLighting(simpleModel);
            }
            return model;
        });
    }

    private InventoryLighting(SimpleBakedModel model) {
        super(model);
        PoseStack guiPose = new PoseStack();
        model.getTransforms().getTransform(ItemDisplayContext.GUI).apply(false, guiPose);
        Matrix3f normalTransform = guiPose.last().normal();

        RandomSource random = RandomSource.create(42L);
        List<BakedQuad> quads = new ArrayList<>();
        for (Direction side : Direction.values()) {
            quads.addAll(model.getQuads(null, side, random));
        }
        quads.addAll(model.getQuads(null, null, random));

        List<BakedQuad> litQuads = quads.stream().map(quad -> light(quad, normalTransform)).toList();
        inventoryModel = new BakedModelWrapper<>(model) {
            @Override
            public List<BakedQuad> getQuads(BlockState state, Direction side, RandomSource random) {
                return side == null ? litQuads : List.of();
            }

            @Override
            public List<BakedModel> getRenderPasses(ItemStack stack, boolean fabulous) {
                return List.of(this);
            }

            @Override
            public List<RenderType> getRenderTypes(ItemStack stack, boolean fabulous) {
                return List.of(NeoForgeRenderTypes.ITEM_UNLIT_TRANSLUCENT.get());
            }
        };
    }

    @Override
    public BakedModel applyTransform(ItemDisplayContext context, PoseStack pose, boolean leftHand) {
        BakedModel transformed = super.applyTransform(context, pose, leftHand);
        return context == ItemDisplayContext.GUI ? inventoryModel : transformed;
    }

    private static BakedQuad light(BakedQuad quad, Matrix3f normalTransform) {
        int[] vertices = quad.getVertices().clone();
        Vector3f first = position(vertices, 0);
        Vector3f normal = position(vertices, 1).sub(first).cross(position(vertices, 2).sub(first));
        normalTransform.transform(normal).normalize();
        float shade = 0.40F
                + 0.48F * Math.max(0.0F, normal.dot(KEY_LIGHT))
                + 0.10F * Math.max(0.0F, normal.dot(FILL_LIGHT));
        int intensity = Math.round(shade * 255);
        int color = FastColor.ARGB32.color(255, intensity, intensity, intensity);
        for (int vertex = 0; vertex < 4; vertex++) {
            int index = IQuadTransformer.COLOR + vertex * IQuadTransformer.STRIDE;
            vertices[index] = FastColor.ARGB32.multiply(vertices[index], color);
        }
        return new BakedQuad(vertices, quad.getTintIndex(), quad.getDirection(), quad.getSprite(), false, quad.hasAmbientOcclusion());
    }

    private static Vector3f position(int[] vertices, int vertex) {
        int index = IQuadTransformer.POSITION + vertex * IQuadTransformer.STRIDE;
        return new Vector3f(Float.intBitsToFloat(vertices[index]), Float.intBitsToFloat(vertices[index + 1]),
                Float.intBitsToFloat(vertices[index + 2]));
    }
}
