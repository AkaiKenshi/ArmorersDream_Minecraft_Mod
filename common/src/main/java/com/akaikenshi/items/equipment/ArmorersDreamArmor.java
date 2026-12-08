package com.akaikenshi.items.equipment;

import com.akaikenshi.ArmorersDreamMod;
import dev.architectury.registry.registries.DeferredRegister;
import dev.architectury.registry.registries.RegistrySupplier;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.ArmorMaterial;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;

import java.util.EnumMap;

import net.minecraft.Util;

import java.util.List;
import java.util.function.Supplier;

public class ArmorersDreamArmor {
    private static final DeferredRegister<ArmorMaterial> ARMOR_MATERIALS = DeferredRegister.create(ArmorersDreamMod.MOD_ID, Registries.ARMOR_MATERIAL);

    //Knight Armor
    // temporary stats will change in the future
    public static final RegistrySupplier<ArmorMaterial> IRON_KNIGHT_ARMOR = registerArmorMaterial("iron_knight", 2, 5, 6, 2, 5, 9, SoundEvents.ARMOR_EQUIP_IRON, () -> Ingredient.of(Items.IRON_INGOT), "iron_knight_armor", 0.0F, 0.0F);
    public static final RegistrySupplier<ArmorMaterial> GOLDEN_KNIGHT_ARMOR = registerArmorMaterial("golden_knight", 1, 3, 5, 2, 7, 25, SoundEvents.ARMOR_EQUIP_GOLD, () -> Ingredient.of(Items.GOLD_INGOT), "gold_knight_armor", 0.0F, 0.0F);
    public static final RegistrySupplier<ArmorMaterial> DIAMOND_KNIGHT_ARMOR = registerArmorMaterial("diamond_knight", 3, 6, 8, 3, 11, 10, SoundEvents.ARMOR_EQUIP_DIAMOND, () -> Ingredient.of(Items.DIAMOND), "diamond_knight_armor", 2.0F, 0.0F);
    public static final RegistrySupplier<ArmorMaterial> NETHERITE_KNIGHT_ARMOR = registerArmorMaterial("netherite_knight", 3, 6, 8, 3, 11, 15, SoundEvents.ARMOR_EQUIP_NETHERITE, () -> Ingredient.of(Items.NETHERITE_INGOT), "netherite_knight_armor", 3.0F, 0.1F);

    // Archer Armor
    // temporary stats will change in the future
    public static final RegistrySupplier<ArmorMaterial> IRON_ARCHER_ARMOR = registerArmorMaterial("iron_archer", 2, 5, 6, 2, 5, 9, SoundEvents.ARMOR_EQUIP_IRON, () -> Ingredient.of(Items.IRON_INGOT), "iron_archer_armor", 0.0F, 0.0F);
    public static final RegistrySupplier<ArmorMaterial> GOLDEN_ARCHER_ARMOR = registerArmorMaterial("golden_archer", 1, 3, 5, 2, 7, 25, SoundEvents.ARMOR_EQUIP_GOLD, () -> Ingredient.of(Items.GOLD_INGOT), "gold_archer_armor", 0.0F, 0.0F);
    public static final RegistrySupplier<ArmorMaterial> DIAMOND_ARCHER_ARMOR = registerArmorMaterial("diamond_archer", 3, 6, 8, 3, 11, 10, SoundEvents.ARMOR_EQUIP_DIAMOND, () -> Ingredient.of(Items.DIAMOND), "diamond_archer_armor", 2.0F, 0.0F);
    public static final RegistrySupplier<ArmorMaterial> NETHERITE_ARCHER_ARMOR = registerArmorMaterial("netherite_archer", 3, 6, 8, 3, 11, 15, SoundEvents.ARMOR_EQUIP_NETHERITE, () -> Ingredient.of(Items.NETHERITE_INGOT), "netherite_archer_armor", 3.0F, 0.1F);

    // Paladin Armor
    // temporary stats will change in the future
    public static final RegistrySupplier<ArmorMaterial> IRON_PALADIN_ARMOR = registerArmorMaterial("iron_paladin", 2, 5, 6, 2, 5, 9, SoundEvents.ARMOR_EQUIP_IRON, () -> Ingredient.of(Items.IRON_INGOT), "iron_paladin_armor", 0.0F, 0.0F);
    public static final RegistrySupplier<ArmorMaterial> GOLDEN_PALADIN_ARMOR = registerArmorMaterial("golden_paladin", 1, 3, 5, 2, 7, 25, SoundEvents.ARMOR_EQUIP_GOLD, () -> Ingredient.of(Items.GOLD_INGOT), "gold_paladin_armor", 0.0F, 0.0F);
    public static final RegistrySupplier<ArmorMaterial> DIAMOND_PALADIN_ARMOR = registerArmorMaterial("diamond_paladin", 3, 6, 8, 3, 11, 10, SoundEvents.ARMOR_EQUIP_DIAMOND, () -> Ingredient.of(Items.DIAMOND), "diamond_paladin_armor", 2.0F, 0.0F);
    public static final RegistrySupplier<ArmorMaterial> NETHERITE_PALADIN_ARMOR = registerArmorMaterial("netherite_paladin", 3, 6, 8, 3, 11, 15, SoundEvents.ARMOR_EQUIP_NETHERITE, () -> Ingredient.of(Items.NETHERITE_INGOT), "netherite_paladin_armor", 3.0F, 0.1F);

    public static void initArmorersDream() {
        ARMOR_MATERIALS.register();
    }

    private static RegistrySupplier<ArmorMaterial> registerArmorMaterial(String idPath, int bootsDefence, int leggingsDefence, int chestplateDefence, int helmetDefence, int bodyDefence, int enchantmentValue, Holder<SoundEvent> equipSound, Supplier<Ingredient> repairIngredient, String texturePath, float toughness, float knockbackResistance) {
        return ARMOR_MATERIALS.register(ResourceLocation.fromNamespaceAndPath(ArmorersDreamMod.MOD_ID, idPath), () -> new ArmorMaterial(Util.make(new EnumMap<>(ArmorItem.Type.class), map -> {
            map.put(ArmorItem.Type.BOOTS, bootsDefence);
            map.put(ArmorItem.Type.LEGGINGS, leggingsDefence);
            map.put(ArmorItem.Type.CHESTPLATE, chestplateDefence);
            map.put(ArmorItem.Type.HELMET, helmetDefence);
            map.put(ArmorItem.Type.BODY, bodyDefence);
        }), enchantmentValue, equipSound, repairIngredient, List.of(new ArmorMaterial.Layer(ResourceLocation.fromNamespaceAndPath(ArmorersDreamMod.MOD_ID, texturePath))), toughness, knockbackResistance));
    }

}
