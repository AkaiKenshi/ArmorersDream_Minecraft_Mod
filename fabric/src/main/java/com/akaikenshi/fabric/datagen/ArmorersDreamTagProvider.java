package com.akaikenshi.fabric.datagen;

import com.akaikenshi.items.equipment.ArmorersDreamArmor;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.tags.ItemTags;
import java.util.concurrent.CompletableFuture;

public class ArmorersDreamTagProvider extends FabricTagProvider.ItemTagProvider {
    public ArmorersDreamTagProvider(FabricDataOutput output, CompletableFuture<HolderLookup.Provider> completableFuture) {
        super(output, completableFuture);
    }

    @Override
    protected void addTags(HolderLookup.Provider provider) {
        for (var armorSet : ArmorersDreamArmor.ARMOR_SETS){
            tagArmor(armorSet);
        }
    }

    private void tagArmor(ArmorersDreamArmor.ArmorSet armorSet) {
        getOrCreateTagBuilder(ItemTags.HEAD_ARMOR).add(armorSet.helmet().get());
        getOrCreateTagBuilder(ItemTags.CHEST_ARMOR).add(armorSet.chestplate().get());
        getOrCreateTagBuilder(ItemTags.LEG_ARMOR).add(armorSet.leggings().get());
        getOrCreateTagBuilder(ItemTags.FOOT_ARMOR).add(armorSet.boots().get());
        for (var piece : armorSet.getAllArmorPieces()){
            getOrCreateTagBuilder(ItemTags.ARMOR_ENCHANTABLE).add(piece.get());
            getOrCreateTagBuilder(ItemTags.DURABILITY_ENCHANTABLE).add(piece.get());
            getOrCreateTagBuilder(ItemTags.EQUIPPABLE_ENCHANTABLE).add(piece.get());
            getOrCreateTagBuilder(ItemTags.VANISHING_ENCHANTABLE).add(piece.get());
            getOrCreateTagBuilder(ItemTags.TRIMMABLE_ARMOR).add(piece.get());
        }

        for (var piece: armorSet.getAllDyeableArmorPieces()){
            getOrCreateTagBuilder(ItemTags.DYEABLE).add(piece.get());
        }
    }
 }
