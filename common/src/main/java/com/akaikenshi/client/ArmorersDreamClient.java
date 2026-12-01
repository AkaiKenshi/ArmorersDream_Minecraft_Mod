package com.akaikenshi.client;

import com.akaikenshi.ArmorersDreamMod;
import com.akaikenshi.items.ArmorersDreamItems;
import net.minecraft.resources.ResourceLocation;
import net.rpg_foundation.armor_api.client.ArmorRenderers;
import net.rpg_foundation.armor_api.client.GeoArmorRenderer;

public class ArmorersDreamClient {

    public static void init() {
        ArmorRenderers.register(
                GeoArmorRenderer.of(
                        ResourceLocation.fromNamespaceAndPath(ArmorersDreamMod.MOD_ID, "geo/knight_armor.geo.json"),
                        ResourceLocation.fromNamespaceAndPath(ArmorersDreamMod.MOD_ID, "textures/armor/knight_armor.png")),
                ArmorersDreamItems.IRON_KNIGHT_ARMOR_HELMET.get(),
                ArmorersDreamItems.IRON_KNIGHT_ARMOR_CHESTPLATE.get(),
                ArmorersDreamItems.IRON_KNIGHT_ARMOR_LEGGINGS.get(),
                ArmorersDreamItems.IRON_KNIGHT_ARMOR_BOOTS.get()
        );
    }

}
