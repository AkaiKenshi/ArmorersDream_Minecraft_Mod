package com.akaikenshi.fabric.datagen;

import com.akaikenshi.ArmorersDreamMod;
import com.akaikenshi.items.ArmorersDreamItems;
import com.akaikenshi.items.equipment.ArmorersDreamArmor;
import dev.architectury.registry.registries.RegistrySupplier;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricModelProvider;
import net.minecraft.data.models.BlockModelGenerators;
import net.minecraft.data.models.ItemModelGenerators;
import net.minecraft.data.models.model.ModelLocationUtils;
import net.minecraft.data.models.model.ModelTemplates;
import net.minecraft.data.models.model.TextureMapping;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ArmorItem;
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

        for (var armorSet : ArmorersDreamArmor.ARMOR_SETS){
            for (var armorPiece : armorSet.getAllArmorPieces()) {
                if (armorSet.dyeableSlots().contains(((ArmorItem) armorPiece.get()).getType()))
                    generateTwoLayerItem(armorPiece, ((ArmorItem) armorPiece.get()).getType().getName(), armorSet , itemModelGenerator);
                else
                    itemModelGenerator.generateFlatItem(armorPiece.get(), ModelTemplates.FLAT_ITEM);
            }
        }

        itemModelGenerator.generateFlatItem(ArmorersDreamItems.IRON_ARMOR_PLATING.get(), ModelTemplates.FLAT_ITEM);
        itemModelGenerator.generateFlatItem(ArmorersDreamItems.GOLD_ARMOR_PLATING.get(), ModelTemplates.FLAT_ITEM);
        itemModelGenerator.generateFlatItem(ArmorersDreamItems.CUT_DIAMOND.get(), ModelTemplates.FLAT_ITEM);
    }

    private static void generateTwoLayerItem(RegistrySupplier<Item> item, String piece, ArmorersDreamArmor.ArmorSet armorSet, ItemModelGenerators itemModelGenerator) {
        ModelTemplates.TWO_LAYERED_ITEM.create(
                ModelLocationUtils.getModelLocation(item.get()),
                TextureMapping.layered(
                        ResourceLocation.fromNamespaceAndPath(ArmorersDreamMod.MOD_ID, "item/" + armorSet.style().id + "_tunic_" + piece),
                        ResourceLocation.fromNamespaceAndPath(ArmorersDreamMod.MOD_ID, "item/" + armorSet.tier().id + "_" + armorSet.style().id + "_" + piece)),
                itemModelGenerator.output);
    }
}
