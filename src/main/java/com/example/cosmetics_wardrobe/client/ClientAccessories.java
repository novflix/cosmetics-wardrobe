package com.example.cosmetics_wardrobe.client;

import java.util.function.Supplier;

import com.example.cosmetics_wardrobe.ModAccessories;
import com.example.cosmetics_wardrobe.CosmeticsWardrobeMod;

import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.ItemStack;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.extensions.common.IClientItemExtensions;
import net.neoforged.neoforge.client.extensions.common.RegisterClientExtensionsEvent;
import net.neoforged.neoforge.registries.DeferredItem;

@EventBusSubscriber(modid = CosmeticsWardrobeMod.MODID, value = Dist.CLIENT)
public final class ClientAccessories {

    @SubscribeEvent
    public static void onRegisterExtensions(RegisterClientExtensionsEvent event) {
        addModel(event, ModAccessories.BLUE_HEADPHONES, BlueHeadphonesModel::create);
        addModel(event, ModAccessories.WIZARDS_HAT, WizardsHatModel::create);
        addModel(event, ModAccessories.SIMPLE_CLOWN_MASK, SimpleClownMaskModel::create);
        addModel(event, ModAccessories.CREEPER_MASK, CreeperMaskModel::create);
        addModel(event, ModAccessories.BOX, BoxModel::create);
        addModel(event, ModAccessories.RANAS_HAT, RanasHatModel::create);
        addModel(event, ModAccessories.WARM_HAT, WarmHatModel::create);
        addModel(event, ModAccessories.WARM_HAT_2, WarmHat2Model::create);
        addModel(event, ModAccessories.CHEFS_HAT, ChefsHatModel::create);
        addModel(event, ModAccessories.VIKING_HELMET, VikingHelmetModel::create);
        addModel(event, ModAccessories.MINERS_HELMET, MinersHelmetModel::create);
        addModel(event, ModAccessories.PILOTS_HELMET, PilotsHelmetModel::create);
        addModel(event, ModAccessories.JUDGES_WIG, JudgesWigModel::create);
        addModel(event, ModAccessories.TOP_HAT, TopHatModel::create);
        addModel(event, ModAccessories.STRAW_HAT, StrawHatModel::create);
        addModel(event, ModAccessories.CANDLE_HAT, CandleHatModel::create);
        addModel(event, ModAccessories.DEVIL_HORNS, DevilHornsModel::create);
        addModel(event, ModAccessories.SIMPLE_COWBOY_HAT, SimpleCowboyHatModel::create);

    }

    private static void addModel(RegisterClientExtensionsEvent event, DeferredItem<ArmorItem> item, Supplier<LayerDefinition> modelLayer) {
        event.registerItem(new IClientItemExtensions() {
            private HumanoidModel<?> cachedModel;

            @Override
            public HumanoidModel<?> getHumanoidArmorModel(LivingEntity entity, ItemStack stack, EquipmentSlot slot, HumanoidModel<?> original) {
                if (cachedModel == null) {
                    cachedModel = new HumanoidModel<>(modelLayer.get().bakeRoot());
                }
                return cachedModel;
            }
        }, item.get());
    }

    private ClientAccessories() {
    }
}
