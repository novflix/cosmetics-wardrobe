package com.example.cosmetics_wardrobe;

import static com.example.cosmetics_wardrobe.CosmeticsWardrobeMod.MODID;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import net.minecraft.core.Holder;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.ArmorMaterial;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.component.ItemAttributeModifiers;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public final class ModAccessories {

    private static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(MODID);
    private static final DeferredRegister<ArmorMaterial> MATERIALS = DeferredRegister.create(Registries.ARMOR_MATERIAL, MODID);
    private static final DeferredRegister<CreativeModeTab> TABS = DeferredRegister.create(Registries.CREATIVE_MODE_TAB, MODID);

    private static final List<DeferredItem<ArmorItem>> ALL = new ArrayList<>();

    public static final DeferredHolder<CreativeModeTab, CreativeModeTab> TAB = TABS.register("accessories", () -> CreativeModeTab.builder()
            .title(Component.translatable("itemGroup." + MODID))
            .icon(() -> new ItemStack(ALL.get(0).get()))
            .displayItems((parameters, output) -> {
                for (DeferredItem<ArmorItem> item : ALL) {
                    output.accept(item.get());
                }
            })
            .build());

    public static final DeferredItem<ArmorItem> BLUE_HEADPHONES = accessory("blue_headphones", BodyPart.HEAD);

    public static final DeferredItem<ArmorItem> WIZARDS_HAT = accessory("wizards_hat", BodyPart.HEAD);

    public static final DeferredItem<ArmorItem> SIMPLE_CLOWN_MASK = accessory("simple_clown_mask", BodyPart.HEAD);

    public static final DeferredItem<ArmorItem> CREEPER_MASK = accessory("creeper_mask", BodyPart.HEAD);

    public static final DeferredItem<ArmorItem> BOX = accessory("box", BodyPart.HEAD);

    public static final DeferredItem<ArmorItem> RANAS_HAT = accessory("ranas_hat", BodyPart.HEAD);

    public static final DeferredItem<ArmorItem> WARM_HAT = accessory("warm_hat", BodyPart.HEAD);

    public static final DeferredItem<ArmorItem> WARM_HAT_2 = accessory("warm_hat_2", BodyPart.HEAD);

    public static final DeferredItem<ArmorItem> CHEFS_HAT = accessory("chefs_hat", BodyPart.HEAD);

    public static final DeferredItem<ArmorItem> VIKING_HELMET = accessory("viking_helmet", BodyPart.HEAD);

    public static final DeferredItem<ArmorItem> MINERS_HELMET = accessory("miners_helmet", BodyPart.HEAD);

    public static final DeferredItem<ArmorItem> PILOTS_HELMET = accessory("pilots_helmet", BodyPart.HEAD);

    public static final DeferredItem<ArmorItem> JUDGES_WIG = accessory("judges_wig", BodyPart.HEAD);

    public static final DeferredItem<ArmorItem> TOP_HAT = accessory("top_hat", BodyPart.HEAD);

    public static final DeferredItem<ArmorItem> STRAW_HAT = accessory("straw_hat", BodyPart.HEAD);

    public static final DeferredItem<ArmorItem> CANDLE_HAT = accessory("candle_hat", BodyPart.HEAD);

    public static final DeferredItem<ArmorItem> DEVIL_HORNS = accessory("devil_horns", BodyPart.HEAD);

    public static final DeferredItem<ArmorItem> SIMPLE_COWBOY_HAT = accessory("simple_cowboy_hat", BodyPart.HEAD);

    public static DeferredItem<ArmorItem> accessory(String id, BodyPart bodyPart) {

        Holder<ArmorMaterial> material = MATERIALS.register(id, () -> new ArmorMaterial(
                Map.of(
                        ArmorItem.Type.HELMET, 0,
                        ArmorItem.Type.CHESTPLATE, 0,
                        ArmorItem.Type.LEGGINGS, 0,
                        ArmorItem.Type.BOOTS, 0),
                0,
                SoundEvents.ARMOR_EQUIP_LEATHER,
                () -> Ingredient.EMPTY,
                List.of(new ArmorMaterial.Layer(ResourceLocation.fromNamespaceAndPath(MODID, id))),
                0.0F,
                0.0F));

        DeferredItem<ArmorItem> item = ITEMS.registerItem(
                id,
                properties -> new CosmeticArmorItem(material, bodyPart.type, properties),
                new Item.Properties().stacksTo(1).attributes(ItemAttributeModifiers.EMPTY));

        ALL.add(item);
        return item;
    }

    public static void register(IEventBus modEventBus) {
        ITEMS.register(modEventBus);
        MATERIALS.register(modEventBus);
        TABS.register(modEventBus);
    }

    private ModAccessories() {
    }
}
