package com.example.cosmetics_wardrobe;

import net.minecraft.world.item.ArmorItem;

public enum BodyPart {

    HEAD(ArmorItem.Type.HELMET),

    BODY(ArmorItem.Type.CHESTPLATE),

    LEGS(ArmorItem.Type.LEGGINGS),

    FEET(ArmorItem.Type.BOOTS);

    public final ArmorItem.Type type;

    BodyPart(ArmorItem.Type type) {
        this.type = type;
    }
}
