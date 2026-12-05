package com.akaikenshi.fabric.datagen;

import com.akaikenshi.items.ArmorersDreamItems;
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
        getOrCreateTagBuilder(ItemTags.HEAD_ARMOR)
                .add(ArmorersDreamItems.IRON_KNIGHT_ARMOR_HELMET.get())
                .add(ArmorersDreamItems.GOLDEN_KNIGHT_ARMOR_HELMET.get())
                .add(ArmorersDreamItems.DIAMOND_KNIGHT_ARMOR_HELMET.get())
                .add(ArmorersDreamItems.NETHERITE_KNIGHT_ARMOR_HELMET.get());

        getOrCreateTagBuilder(ItemTags.CHEST_ARMOR)
                .add(ArmorersDreamItems.IRON_KNIGHT_ARMOR_CHESTPLATE.get())
                .add(ArmorersDreamItems.GOLDEN_KNIGHT_ARMOR_CHESTPLATE.get())
                .add(ArmorersDreamItems.DIAMOND_KNIGHT_ARMOR_CHESTPLATE.get())
                .add(ArmorersDreamItems.NETHERITE_KNIGHT_ARMOR_CHESTPLATE.get());

        getOrCreateTagBuilder(ItemTags.LEG_ARMOR)
                .add(ArmorersDreamItems.IRON_KNIGHT_ARMOR_LEGGINGS.get())
                .add(ArmorersDreamItems.GOLDEN_KNIGHT_ARMOR_LEGGINGS.get())
                .add(ArmorersDreamItems.DIAMOND_KNIGHT_ARMOR_LEGGINGS.get())
                .add(ArmorersDreamItems.NETHERITE_KNIGHT_ARMOR_LEGGINGS.get());

        getOrCreateTagBuilder(ItemTags.FOOT_ARMOR)
                .add(ArmorersDreamItems.IRON_KNIGHT_ARMOR_BOOTS.get())
                .add(ArmorersDreamItems.GOLDEN_KNIGHT_ARMOR_BOOTS.get())
                .add(ArmorersDreamItems.DIAMOND_KNIGHT_ARMOR_BOOTS.get())
                .add(ArmorersDreamItems.NETHERITE_KNIGHT_ARMOR_BOOTS.get());

        getOrCreateTagBuilder(ItemTags.HEAD_ARMOR_ENCHANTABLE)
                .add(ArmorersDreamItems.IRON_KNIGHT_ARMOR_HELMET.get())
                .add(ArmorersDreamItems.GOLDEN_KNIGHT_ARMOR_HELMET.get())
                .add(ArmorersDreamItems.DIAMOND_KNIGHT_ARMOR_HELMET.get())
                .add(ArmorersDreamItems.NETHERITE_KNIGHT_ARMOR_HELMET.get());

        getOrCreateTagBuilder(ItemTags.CHEST_ARMOR_ENCHANTABLE)
                .add(ArmorersDreamItems.IRON_KNIGHT_ARMOR_CHESTPLATE.get())
                .add(ArmorersDreamItems.GOLDEN_KNIGHT_ARMOR_CHESTPLATE.get())
                .add(ArmorersDreamItems.DIAMOND_KNIGHT_ARMOR_CHESTPLATE.get())
                .add(ArmorersDreamItems.NETHERITE_KNIGHT_ARMOR_CHESTPLATE.get());

        getOrCreateTagBuilder(ItemTags.LEG_ARMOR_ENCHANTABLE)
                .add(ArmorersDreamItems.IRON_KNIGHT_ARMOR_LEGGINGS.get())
                .add(ArmorersDreamItems.GOLDEN_KNIGHT_ARMOR_LEGGINGS.get())
                .add(ArmorersDreamItems.DIAMOND_KNIGHT_ARMOR_LEGGINGS.get())
                .add(ArmorersDreamItems.NETHERITE_KNIGHT_ARMOR_LEGGINGS.get());

        getOrCreateTagBuilder(ItemTags.FOOT_ARMOR_ENCHANTABLE)
                .add(ArmorersDreamItems.IRON_KNIGHT_ARMOR_BOOTS.get())
                .add(ArmorersDreamItems.GOLDEN_KNIGHT_ARMOR_BOOTS.get())
                .add(ArmorersDreamItems.DIAMOND_KNIGHT_ARMOR_BOOTS.get())
                .add(ArmorersDreamItems.NETHERITE_KNIGHT_ARMOR_BOOTS.get());

        getOrCreateTagBuilder(ItemTags.ARMOR_ENCHANTABLE)
                .add(ArmorersDreamItems.IRON_KNIGHT_ARMOR_HELMET.get())
                .add(ArmorersDreamItems.IRON_KNIGHT_ARMOR_CHESTPLATE.get())
                .add(ArmorersDreamItems.IRON_KNIGHT_ARMOR_LEGGINGS.get())
                .add(ArmorersDreamItems.IRON_KNIGHT_ARMOR_BOOTS.get())
                .add(ArmorersDreamItems.GOLDEN_KNIGHT_ARMOR_HELMET.get())
                .add(ArmorersDreamItems.GOLDEN_KNIGHT_ARMOR_CHESTPLATE.get())
                .add(ArmorersDreamItems.GOLDEN_KNIGHT_ARMOR_LEGGINGS.get())
                .add(ArmorersDreamItems.GOLDEN_KNIGHT_ARMOR_BOOTS.get())
                .add(ArmorersDreamItems.DIAMOND_KNIGHT_ARMOR_HELMET.get())
                .add(ArmorersDreamItems.DIAMOND_KNIGHT_ARMOR_CHESTPLATE.get())
                .add(ArmorersDreamItems.DIAMOND_KNIGHT_ARMOR_LEGGINGS.get())
                .add(ArmorersDreamItems.DIAMOND_KNIGHT_ARMOR_BOOTS.get())
                .add(ArmorersDreamItems.NETHERITE_KNIGHT_ARMOR_HELMET.get())
                .add(ArmorersDreamItems.NETHERITE_KNIGHT_ARMOR_CHESTPLATE.get())
                .add(ArmorersDreamItems.NETHERITE_KNIGHT_ARMOR_LEGGINGS.get())
                .add(ArmorersDreamItems.NETHERITE_KNIGHT_ARMOR_BOOTS.get());

        getOrCreateTagBuilder(ItemTags.DURABILITY_ENCHANTABLE)
                .add(ArmorersDreamItems.IRON_KNIGHT_ARMOR_HELMET.get())
                .add(ArmorersDreamItems.IRON_KNIGHT_ARMOR_CHESTPLATE.get())
                .add(ArmorersDreamItems.IRON_KNIGHT_ARMOR_LEGGINGS.get())
                .add(ArmorersDreamItems.IRON_KNIGHT_ARMOR_BOOTS.get())
                .add(ArmorersDreamItems.GOLDEN_KNIGHT_ARMOR_HELMET.get())
                .add(ArmorersDreamItems.GOLDEN_KNIGHT_ARMOR_CHESTPLATE.get())
                .add(ArmorersDreamItems.GOLDEN_KNIGHT_ARMOR_LEGGINGS.get())
                .add(ArmorersDreamItems.GOLDEN_KNIGHT_ARMOR_BOOTS.get())
                .add(ArmorersDreamItems.DIAMOND_KNIGHT_ARMOR_HELMET.get())
                .add(ArmorersDreamItems.DIAMOND_KNIGHT_ARMOR_CHESTPLATE.get())
                .add(ArmorersDreamItems.DIAMOND_KNIGHT_ARMOR_LEGGINGS.get())
                .add(ArmorersDreamItems.DIAMOND_KNIGHT_ARMOR_BOOTS.get())
                .add(ArmorersDreamItems.NETHERITE_KNIGHT_ARMOR_HELMET.get())
                .add(ArmorersDreamItems.NETHERITE_KNIGHT_ARMOR_CHESTPLATE.get())
                .add(ArmorersDreamItems.NETHERITE_KNIGHT_ARMOR_LEGGINGS.get())
                .add(ArmorersDreamItems.NETHERITE_KNIGHT_ARMOR_BOOTS.get());

        getOrCreateTagBuilder(ItemTags.EQUIPPABLE_ENCHANTABLE)
                .add(ArmorersDreamItems.IRON_KNIGHT_ARMOR_HELMET.get())
                .add(ArmorersDreamItems.IRON_KNIGHT_ARMOR_CHESTPLATE.get())
                .add(ArmorersDreamItems.IRON_KNIGHT_ARMOR_LEGGINGS.get())
                .add(ArmorersDreamItems.IRON_KNIGHT_ARMOR_BOOTS.get())
                .add(ArmorersDreamItems.GOLDEN_KNIGHT_ARMOR_HELMET.get())
                .add(ArmorersDreamItems.GOLDEN_KNIGHT_ARMOR_CHESTPLATE.get())
                .add(ArmorersDreamItems.GOLDEN_KNIGHT_ARMOR_LEGGINGS.get())
                .add(ArmorersDreamItems.GOLDEN_KNIGHT_ARMOR_BOOTS.get())
                .add(ArmorersDreamItems.DIAMOND_KNIGHT_ARMOR_HELMET.get())
                .add(ArmorersDreamItems.DIAMOND_KNIGHT_ARMOR_CHESTPLATE.get())
                .add(ArmorersDreamItems.DIAMOND_KNIGHT_ARMOR_LEGGINGS.get())
                .add(ArmorersDreamItems.DIAMOND_KNIGHT_ARMOR_BOOTS.get())
                .add(ArmorersDreamItems.NETHERITE_KNIGHT_ARMOR_HELMET.get())
                .add(ArmorersDreamItems.NETHERITE_KNIGHT_ARMOR_CHESTPLATE.get())
                .add(ArmorersDreamItems.NETHERITE_KNIGHT_ARMOR_LEGGINGS.get())
                .add(ArmorersDreamItems.NETHERITE_KNIGHT_ARMOR_BOOTS.get());

        getOrCreateTagBuilder(ItemTags.VANISHING_ENCHANTABLE)
                .add(ArmorersDreamItems.IRON_KNIGHT_ARMOR_HELMET.get())
                .add(ArmorersDreamItems.IRON_KNIGHT_ARMOR_CHESTPLATE.get())
                .add(ArmorersDreamItems.IRON_KNIGHT_ARMOR_LEGGINGS.get())
                .add(ArmorersDreamItems.IRON_KNIGHT_ARMOR_BOOTS.get())
                .add(ArmorersDreamItems.GOLDEN_KNIGHT_ARMOR_HELMET.get())
                .add(ArmorersDreamItems.GOLDEN_KNIGHT_ARMOR_CHESTPLATE.get())
                .add(ArmorersDreamItems.GOLDEN_KNIGHT_ARMOR_LEGGINGS.get())
                .add(ArmorersDreamItems.GOLDEN_KNIGHT_ARMOR_BOOTS.get())
                .add(ArmorersDreamItems.DIAMOND_KNIGHT_ARMOR_HELMET.get())
                .add(ArmorersDreamItems.DIAMOND_KNIGHT_ARMOR_CHESTPLATE.get())
                .add(ArmorersDreamItems.DIAMOND_KNIGHT_ARMOR_LEGGINGS.get())
                .add(ArmorersDreamItems.DIAMOND_KNIGHT_ARMOR_BOOTS.get())
                .add(ArmorersDreamItems.NETHERITE_KNIGHT_ARMOR_HELMET.get())
                .add(ArmorersDreamItems.NETHERITE_KNIGHT_ARMOR_CHESTPLATE.get())
                .add(ArmorersDreamItems.NETHERITE_KNIGHT_ARMOR_LEGGINGS.get())
                .add(ArmorersDreamItems.NETHERITE_KNIGHT_ARMOR_BOOTS.get());

        getOrCreateTagBuilder(ItemTags.DYEABLE)
                .add(ArmorersDreamItems.IRON_KNIGHT_ARMOR_CHESTPLATE.get())
                .add(ArmorersDreamItems.IRON_KNIGHT_ARMOR_LEGGINGS.get())
                .add(ArmorersDreamItems.GOLDEN_KNIGHT_ARMOR_CHESTPLATE.get())
                .add(ArmorersDreamItems.GOLDEN_KNIGHT_ARMOR_LEGGINGS.get())
                .add(ArmorersDreamItems.DIAMOND_KNIGHT_ARMOR_CHESTPLATE.get())
                .add(ArmorersDreamItems.DIAMOND_KNIGHT_ARMOR_LEGGINGS.get())
                .add(ArmorersDreamItems.NETHERITE_KNIGHT_ARMOR_CHESTPLATE.get())
                .add(ArmorersDreamItems.NETHERITE_KNIGHT_ARMOR_LEGGINGS.get());

    }
 }
