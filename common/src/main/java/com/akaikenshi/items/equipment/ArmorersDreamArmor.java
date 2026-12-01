package com.akaikenshi.items.equipment;

import com.akaikenshi.ArmorersDreamMod;
import dev.architectury.registry.registries.DeferredRegister;
import dev.architectury.registry.registries.RegistrySupplier;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.ArmorMaterial;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;

import java.util.EnumMap;

import net.minecraft.Util;

import java.util.List;

public class ArmorersDreamArmor {
    private static final DeferredRegister<ArmorMaterial> ARMOR_MATERIALS =
            DeferredRegister.create(ArmorersDreamMod.MOD_ID, Registries.ARMOR_MATERIAL);

    public static RegistrySupplier<ArmorMaterial> IRON_KNIGHT_ARMOR;

    public static void initArmorersDream() {
        IRON_KNIGHT_ARMOR = ARMOR_MATERIALS.register(
                ResourceLocation.fromNamespaceAndPath(ArmorersDreamMod.MOD_ID, "iron_knight"),
                () -> new ArmorMaterial(
                        Util.make(new EnumMap<>(ArmorItem.Type.class), map -> {
                            map.put(ArmorItem.Type.BOOTS, 2);
                            map.put(ArmorItem.Type.LEGGINGS, 5);
                            map.put(ArmorItem.Type.CHESTPLATE, 6);
                            map.put(ArmorItem.Type.HELMET, 2);
                            map.put(ArmorItem.Type.BODY, 5);
                        }),
                        15,
                        SoundEvents.ARMOR_EQUIP_IRON,
                        () -> Ingredient.of(Items.IRON_INGOT),
                        List.of(new ArmorMaterial.Layer(ResourceLocation.fromNamespaceAndPath(ArmorersDreamMod.MOD_ID, "iron_knight_armor"))),
                        2.0F,
                        0.0F
                )
        );

        ARMOR_MATERIALS.register();
    }

}
