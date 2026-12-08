package com.akaikenshi.items;

import com.akaikenshi.ArmorersDreamMod;
import com.akaikenshi.items.equipment.ArmorersDreamArmor;
import com.akaikenshi.tabs.ArmorerDreamsTab;
import dev.architectury.registry.registries.DeferredRegister;
import dev.architectury.registry.registries.RegistrySupplier;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.ArmorMaterial;
import net.minecraft.world.item.Item;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Supplier;
import java.util.function.UnaryOperator;

public class ArmorersDreamItems {

    public static final List<ArmorSet> ARMOR_SETS = new ArrayList<>();

    public static final DeferredRegister<Item> ITEMS = DeferredRegister.create(ArmorersDreamMod.MOD_ID, Registries.ITEM);
    public static final RegistrySupplier<Item> IRON_ARMOR_PLATING = registerItem("iron_armor_plating", () -> new Item(baseProperties()));
    public static final RegistrySupplier<Item> GOLD_ARMOR_PLATING = registerItem("gold_armor_plating", () -> new Item(baseProperties()));
    public static final RegistrySupplier<Item> CUT_DIAMOND = registerItem("cut_diamond", () -> new Item(baseProperties()));

    //knight armor
    public static final ArmorSet IRON_KNIGHT_ARMOR = registerArmorSet("iron", "knight", List.of(ArmorItem.Type.CHESTPLATE, ArmorItem.Type.LEGGINGS), ArmorersDreamArmor.IRON_KNIGHT_ARMOR, 15);
    public static final ArmorSet GOLDEN_KNIGHT_ARMOR = registerArmorSet("golden", "knight", List.of(ArmorItem.Type.CHESTPLATE, ArmorItem.Type.LEGGINGS), ArmorersDreamArmor.GOLDEN_KNIGHT_ARMOR, 7);
    public static final ArmorSet DIAMOND_KNIGHT_ARMOR = registerArmorSet("diamond", "knight", List.of(ArmorItem.Type.CHESTPLATE, ArmorItem.Type.LEGGINGS), ArmorersDreamArmor.DIAMOND_KNIGHT_ARMOR, 33);
    public static final ArmorSet NETHERITE_KNIGHT_ARMOR = registerArmorSet("netherite", "knight", List.of(ArmorItem.Type.CHESTPLATE, ArmorItem.Type.LEGGINGS), ArmorersDreamArmor.NETHERITE_KNIGHT_ARMOR, 37, Item.Properties::fireResistant);

    //archer armor
    public static final ArmorSet IRON_ARCHER_ARMOR = registerArmorSet("iron", "archer", List.of(ArmorItem.Type.CHESTPLATE, ArmorItem.Type.LEGGINGS), ArmorersDreamArmor.IRON_ARCHER_ARMOR, 15);
    public static final ArmorSet GOLDEN_ARCHER_ARMOR = registerArmorSet("golden", "archer", List.of(ArmorItem.Type.CHESTPLATE, ArmorItem.Type.LEGGINGS), ArmorersDreamArmor.GOLDEN_ARCHER_ARMOR, 7);
    public static final ArmorSet DIAMOND_ARCHER_ARMOR = registerArmorSet("diamond", "archer", List.of(ArmorItem.Type.CHESTPLATE, ArmorItem.Type.LEGGINGS), ArmorersDreamArmor.DIAMOND_ARCHER_ARMOR, 33);
    public static final ArmorSet NETHERITE_ARCHER_ARMOR = registerArmorSet("netherite", "archer", List.of(ArmorItem.Type.CHESTPLATE, ArmorItem.Type.LEGGINGS), ArmorersDreamArmor.NETHERITE_ARCHER_ARMOR, 37, Item.Properties::fireResistant);

    //paladin armor
    public static final ArmorSet IRON_PALADIN_ARMOR = registerArmorSet("iron", "paladin", List.of(ArmorItem.Type.CHESTPLATE, ArmorItem.Type.LEGGINGS), ArmorersDreamArmor.IRON_PALADIN_ARMOR, 15);
    public static final ArmorSet GOLDEN_PALADIN_ARMOR = registerArmorSet("golden", "paladin", List.of(ArmorItem.Type.CHESTPLATE, ArmorItem.Type.LEGGINGS), ArmorersDreamArmor.GOLDEN_PALADIN_ARMOR, 7);
    public static final ArmorSet DIAMOND_PALADIN_ARMOR = registerArmorSet("diamond", "paladin", List.of(ArmorItem.Type.CHESTPLATE, ArmorItem.Type.LEGGINGS), ArmorersDreamArmor.DIAMOND_PALADIN_ARMOR, 33);
    public static final ArmorSet NETHERITE_PALADIN_ARMOR = registerArmorSet("netherite", "paladin", List.of(ArmorItem.Type.CHESTPLATE, ArmorItem.Type.LEGGINGS), ArmorersDreamArmor.NETHERITE_PALADIN_ARMOR, 37, Item.Properties::fireResistant);

    public static void initItems() {
        ITEMS.register();
    }

    private static ArmorSet registerArmorSet(String tier, String style, List<ArmorItem.Type> dyeableSlots, RegistrySupplier<ArmorMaterial> material, int durabilityFactor) {
        return registerArmorSet(tier, style, dyeableSlots, material, durabilityFactor, UnaryOperator.identity());
    }

    private static ArmorSet registerArmorSet(String tier, String style, List<ArmorItem.Type> dyeableSlots, RegistrySupplier<ArmorMaterial> material, int durabilityFactor, UnaryOperator<Item.Properties> extraProperties) {
        var armorSet = new ArmorSet(
                style, tier, tier + "_" + style + "_armor",
                dyeableSlots,
                registerArmor(tier + "_" + style + "_helmet", material, ArmorItem.Type.HELMET, durabilityFactor, extraProperties),
                registerArmor(tier + "_" + style + "_chestplate", material, ArmorItem.Type.CHESTPLATE, durabilityFactor, extraProperties),
                registerArmor(tier + "_" + style + "_leggings", material, ArmorItem.Type.LEGGINGS, durabilityFactor, extraProperties),
                registerArmor(tier + "_" + style + "_boots", material, ArmorItem.Type.BOOTS, durabilityFactor, extraProperties));
        ARMOR_SETS.add(armorSet);
        return armorSet;
    }

    private static RegistrySupplier<Item> registerArmor(String name, RegistrySupplier<ArmorMaterial> armorMaterial, ArmorItem.Type armorType, int durabilityFactor, UnaryOperator<Item.Properties> extraProperties) {
        return registerItem(name, () -> new ArmorItem(armorMaterial, armorType, extraProperties.apply(baseProperties().durability(armorType.getDurability(durabilityFactor)))));
    }

    private static RegistrySupplier<Item> registerItem(String name, Supplier<Item> item) {
        return ITEMS.register(ResourceLocation.fromNamespaceAndPath(ArmorersDreamMod.MOD_ID, name), item);
    }

    private static Item.Properties baseProperties() {
        return new Item.Properties().arch$tab(ArmorerDreamsTab.ARMORERS_DREAM_TABS);
    }

    public record ArmorSet(
            String style, String tier, String name,
            List<ArmorItem.Type> dyeableSlots,
            RegistrySupplier<Item> helmet, RegistrySupplier<Item> chestplate,
            RegistrySupplier<Item> leggings, RegistrySupplier<Item> boots
    ) {
        public List<RegistrySupplier<Item>> getAllArmorPieces() {
            return List.of(helmet, chestplate, leggings, boots);
        }

        public List<RegistrySupplier<Item>> getAllDyeableArmorPieces() {
            var dyeablePieces = new ArrayList<RegistrySupplier<Item>>();
            for (var slot : dyeableSlots) {
                RegistrySupplier<Item> dyeablePiece = switch (slot) {
                    case HELMET -> helmet;
                    case CHESTPLATE -> chestplate;
                    case LEGGINGS -> leggings;
                    case BOOTS -> boots;
                    default -> throw new IllegalArgumentException("Unsupported slot: " + slot);
                };
                dyeablePieces.add(dyeablePiece);
            }
            return dyeablePieces;
        }
    }

}
