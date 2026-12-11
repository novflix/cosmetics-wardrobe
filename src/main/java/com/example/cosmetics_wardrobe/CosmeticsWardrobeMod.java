package com.example.cosmetics_wardrobe;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;

@Mod(CosmeticsWardrobeMod.MODID)
public class CosmeticsWardrobeMod {

    public static final String MODID = "cosmetics_wardrobe";

    public CosmeticsWardrobeMod(IEventBus modEventBus) {
        ModAccessories.register(modEventBus);
    }
}
