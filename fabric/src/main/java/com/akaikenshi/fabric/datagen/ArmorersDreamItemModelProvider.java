package com.akaikenshi.fabric.datagen;

import com.akaikenshi.ArmorersDreamMod;
import com.akaikenshi.items.ArmorersDreamItems;
import dev.architectury.registry.registries.RegistrySupplier;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricModelProvider;
import net.minecraft.data.models.BlockModelGenerators;
import net.minecraft.data.models.ItemModelGenerators;
import net.minecraft.data.models.model.ModelLocationUtils;
import net.minecraft.data.models.model.ModelTemplates;
import net.minecraft.data.models.model.TextureMapping;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;

public class ArmorersDreamItemModelProvider extends FabricModelProvider {
    public ArmorersDreamItemModelProvider(FabricDataOutput output) {
        super(output);
    }

    @Override
    public void generateBlockStateModels(BlockModelGenerators blockStateModelGenerator) {

    }

    @Override
    public void generateItemModels(ItemModelGenerators itemModelGenerator) {
        itemModelGenerator.generateFlatItem(ArmorersDreamItems.IRON_ARMOR_PLATING.get(), ModelTemplates.FLAT_ITEM);
        itemModelGenerator.generateFlatItem(ArmorersDreamItems.GOLD_ARMOR_PLATING.get(), ModelTemplates.FLAT_ITEM);
        itemModelGenerator.generateFlatItem(ArmorersDreamItems.CUT_DIAMOND.get(), ModelTemplates.FLAT_ITEM);

        itemModelGenerator.generateFlatItem(ArmorersDreamItems.IRON_KNIGHT_ARMOR.helmet().get(), ModelTemplates.FLAT_ITEM);
        generateTwoLayerItem(ArmorersDreamItems.IRON_KNIGHT_ARMOR.chestplate(), "item/knight_armor_tunic_chestplate", "item/iron_knight_armor_chestplate", itemModelGenerator);
        generateTwoLayerItem(ArmorersDreamItems.IRON_KNIGHT_ARMOR.leggings(), "item/knight_armor_tunic_leggings", "item/iron_knight_armor_leggings", itemModelGenerator);
        itemModelGenerator.generateFlatItem(ArmorersDreamItems.IRON_KNIGHT_ARMOR.boots().get(), ModelTemplates.FLAT_ITEM);

        itemModelGenerator.generateFlatItem(ArmorersDreamItems.GOLDEN_KNIGHT_ARMOR.helmet().get(), ModelTemplates.FLAT_ITEM);
        generateTwoLayerItem(ArmorersDreamItems.GOLDEN_KNIGHT_ARMOR.chestplate(), "item/knight_armor_tunic_chestplate", "item/golden_knight_armor_chestplate", itemModelGenerator);
        generateTwoLayerItem(ArmorersDreamItems.GOLDEN_KNIGHT_ARMOR.leggings(), "item/knight_armor_tunic_leggings", "item/golden_knight_armor_leggings", itemModelGenerator);
        itemModelGenerator.generateFlatItem(ArmorersDreamItems.GOLDEN_KNIGHT_ARMOR.boots().get(), ModelTemplates.FLAT_ITEM);

        itemModelGenerator.generateFlatItem(ArmorersDreamItems.DIAMOND_KNIGHT_ARMOR.helmet().get(), ModelTemplates.FLAT_ITEM);
        generateTwoLayerItem(ArmorersDreamItems.DIAMOND_KNIGHT_ARMOR.chestplate(), "item/knight_armor_tunic_chestplate", "item/diamond_knight_armor_chestplate", itemModelGenerator);
        generateTwoLayerItem(ArmorersDreamItems.DIAMOND_KNIGHT_ARMOR.leggings(), "item/knight_armor_tunic_leggings", "item/diamond_knight_armor_leggings", itemModelGenerator);
        itemModelGenerator.generateFlatItem(ArmorersDreamItems.DIAMOND_KNIGHT_ARMOR.boots().get(), ModelTemplates.FLAT_ITEM);

        itemModelGenerator.generateFlatItem(ArmorersDreamItems.NETHERITE_KNIGHT_ARMOR.helmet().get(), ModelTemplates.FLAT_ITEM);
        generateTwoLayerItem(ArmorersDreamItems.NETHERITE_KNIGHT_ARMOR.chestplate(), "item/knight_armor_tunic_chestplate", "item/netherite_knight_armor_chestplate", itemModelGenerator);
        generateTwoLayerItem(ArmorersDreamItems.NETHERITE_KNIGHT_ARMOR.leggings(), "item/knight_armor_tunic_leggings", "item/netherite_knight_armor_leggings", itemModelGenerator);
        itemModelGenerator.generateFlatItem(ArmorersDreamItems.NETHERITE_KNIGHT_ARMOR.boots().get(), ModelTemplates.FLAT_ITEM);

    }

    private static void generateTwoLayerItem(RegistrySupplier<Item> ironKnightArmorChestplate, String path, String path1, ItemModelGenerators itemModelGenerator) {
        ModelTemplates.TWO_LAYERED_ITEM.create(ModelLocationUtils.getModelLocation(ironKnightArmorChestplate.get()), TextureMapping.layered(ResourceLocation.fromNamespaceAndPath(ArmorersDreamMod.MOD_ID, path), ResourceLocation.fromNamespaceAndPath("armorers_dream", path1)), itemModelGenerator.output);
    }
}
