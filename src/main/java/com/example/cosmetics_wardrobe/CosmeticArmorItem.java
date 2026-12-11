package com.example.cosmetics_wardrobe;

import net.minecraft.core.Holder;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.ArmorMaterial;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.ItemAttributeModifiers;

public class CosmeticArmorItem extends ArmorItem {

    public CosmeticArmorItem(Holder<ArmorMaterial> material, Type type, Properties properties) {
        super(material, type, properties.attributes(ItemAttributeModifiers.EMPTY));
    }

    @Override
    public ItemAttributeModifiers getDefaultAttributeModifiers(ItemStack stack) {
        return ItemAttributeModifiers.EMPTY;
    }
}
