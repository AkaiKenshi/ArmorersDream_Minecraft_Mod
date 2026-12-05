package com.akaikenshi.fabric.datagen;

import com.akaikenshi.ArmorersDreamMod;
import com.akaikenshi.items.ArmorersDreamItems;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricModelProvider;
import net.minecraft.data.models.BlockModelGenerators;
import net.minecraft.data.models.ItemModelGenerators;
import net.minecraft.data.models.model.ModelLocationUtils;
import net.minecraft.data.models.model.ModelTemplates;
import net.minecraft.data.models.model.TextureMapping;
import net.minecraft.resources.ResourceLocation;

public class ArmorersDreamItemModelProvider extends FabricModelProvider {
    public ArmorersDreamItemModelProvider(FabricDataOutput output) {
        super(output);
    }

    @Override
    public void generateBlockStateModels(BlockModelGenerators blockStateModelGenerator) {

    }

    @Override
    public void generateItemModels(ItemModelGenerators itemModelGenerator) {
        itemModelGenerator.generateFlatItem(
                ArmorersDreamItems.IRON_ARMOR_PLATING.get(),
                ModelTemplates.FLAT_ITEM);
        itemModelGenerator.generateFlatItem(
                ArmorersDreamItems.IRON_KNIGHT_ARMOR_HELMET.get(),
                ModelTemplates.FLAT_ITEM);
        ModelTemplates.TWO_LAYERED_ITEM.create(
                ModelLocationUtils.getModelLocation(ArmorersDreamItems.IRON_KNIGHT_ARMOR_CHESTPLATE.get()),
                TextureMapping.layered(
                        ResourceLocation.fromNamespaceAndPath(ArmorersDreamMod.MOD_ID, "item/knight_armor_tunic_chestplate"),
                        ResourceLocation.fromNamespaceAndPath("armorers_dream", "item/iron_knight_armor_chestplate")
                ),
                itemModelGenerator.output
        );
        ModelTemplates.TWO_LAYERED_ITEM.create(
                ModelLocationUtils.getModelLocation(ArmorersDreamItems.IRON_KNIGHT_ARMOR_LEGGINGS.get()),
                TextureMapping.layered(
                        ResourceLocation.fromNamespaceAndPath(ArmorersDreamMod.MOD_ID, "item/knight_armor_tunic_leggings"),
                        ResourceLocation.fromNamespaceAndPath("armorers_dream", "item/iron_knight_armor_leggings")
                ),
                itemModelGenerator.output
        );
        itemModelGenerator.generateFlatItem(
                ArmorersDreamItems.IRON_KNIGHT_ARMOR_BOOTS.get(),
                ModelTemplates.FLAT_ITEM);

        itemModelGenerator.generateFlatItem(
                ArmorersDreamItems.GOLDEN_KNIGHT_ARMOR_HELMET.get(),
                ModelTemplates.FLAT_ITEM);
        ModelTemplates.TWO_LAYERED_ITEM.create(
                ModelLocationUtils.getModelLocation(ArmorersDreamItems.GOLDEN_KNIGHT_ARMOR_CHESTPLATE.get()),
                TextureMapping.layered(
                        ResourceLocation.fromNamespaceAndPath(ArmorersDreamMod.MOD_ID, "item/knight_armor_tunic_chestplate"),
                        ResourceLocation.fromNamespaceAndPath("armorers_dream", "item/golden_knight_armor_chestplate")
                ),
                itemModelGenerator.output
        );
        ModelTemplates.TWO_LAYERED_ITEM.create(
                ModelLocationUtils.getModelLocation(ArmorersDreamItems.GOLDEN_KNIGHT_ARMOR_LEGGINGS.get()),
                TextureMapping.layered(
                        ResourceLocation.fromNamespaceAndPath(ArmorersDreamMod.MOD_ID, "item/knight_armor_tunic_leggings"),
                        ResourceLocation.fromNamespaceAndPath("armorers_dream", "item/golden_knight_armor_leggings")
                ),
                itemModelGenerator.output
        );
        itemModelGenerator.generateFlatItem(
                ArmorersDreamItems.GOLDEN_KNIGHT_ARMOR_BOOTS.get(),
                ModelTemplates.FLAT_ITEM);

        itemModelGenerator.generateFlatItem(
                ArmorersDreamItems.DIAMOND_KNIGHT_ARMOR_HELMET.get(),
                ModelTemplates.FLAT_ITEM);
        ModelTemplates.TWO_LAYERED_ITEM.create(
                ModelLocationUtils.getModelLocation(ArmorersDreamItems.DIAMOND_KNIGHT_ARMOR_CHESTPLATE.get()),
                TextureMapping.layered(
                        ResourceLocation.fromNamespaceAndPath(ArmorersDreamMod.MOD_ID, "item/knight_armor_tunic_chestplate"),
                        ResourceLocation.fromNamespaceAndPath("armorers_dream", "item/diamond_knight_armor_chestplate")
                ),
                itemModelGenerator.output
        );
        ModelTemplates.TWO_LAYERED_ITEM.create(
                ModelLocationUtils.getModelLocation(ArmorersDreamItems.DIAMOND_KNIGHT_ARMOR_LEGGINGS.get()),
                TextureMapping.layered(
                        ResourceLocation.fromNamespaceAndPath(ArmorersDreamMod.MOD_ID, "item/knight_armor_tunic_leggings"),
                        ResourceLocation.fromNamespaceAndPath("armorers_dream", "item/diamond_knight_armor_leggings")
                ),
                itemModelGenerator.output
        );
        itemModelGenerator.generateFlatItem(
                ArmorersDreamItems.DIAMOND_KNIGHT_ARMOR_BOOTS.get(),
                ModelTemplates.FLAT_ITEM);

        itemModelGenerator.generateFlatItem(
                ArmorersDreamItems.NETHERITE_KNIGHT_ARMOR_HELMET.get(),
                ModelTemplates.FLAT_ITEM);
        ModelTemplates.TWO_LAYERED_ITEM.create(
                ModelLocationUtils.getModelLocation(ArmorersDreamItems.NETHERITE_KNIGHT_ARMOR_CHESTPLATE.get()),
                TextureMapping.layered(
                        ResourceLocation.fromNamespaceAndPath(ArmorersDreamMod.MOD_ID, "item/knight_armor_tunic_chestplate"),
                        ResourceLocation.fromNamespaceAndPath("armorers_dream", "item/netherite_knight_armor_chestplate")
                ),
                itemModelGenerator.output
        );
        ModelTemplates.TWO_LAYERED_ITEM.create(
                ModelLocationUtils.getModelLocation(ArmorersDreamItems.NETHERITE_KNIGHT_ARMOR_LEGGINGS.get()),
                TextureMapping.layered(
                        ResourceLocation.fromNamespaceAndPath(ArmorersDreamMod.MOD_ID, "item/knight_armor_tunic_leggings"),
                        ResourceLocation.fromNamespaceAndPath("armorers_dream", "item/netherite_knight_armor_leggings")
                ),
                itemModelGenerator.output
        );
        itemModelGenerator.generateFlatItem(
                ArmorersDreamItems.NETHERITE_KNIGHT_ARMOR_BOOTS.get(),
                ModelTemplates.FLAT_ITEM);

    }
}
