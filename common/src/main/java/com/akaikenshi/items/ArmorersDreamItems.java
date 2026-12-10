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
import java.util.Collections;
import java.util.List;
import java.util.function.Supplier;
import java.util.function.UnaryOperator;

public class ArmorersDreamItems {
    private static final List<ArmorSet> MUTABLE_ARMOR_SETS = new ArrayList<>();
    public static final List<ArmorSet> ARMOR_SETS = Collections.unmodifiableList(MUTABLE_ARMOR_SETS);

    public static final DeferredRegister<Item> ITEMS = DeferredRegister.create(ArmorersDreamMod.MOD_ID, Registries.ITEM);
    public static final RegistrySupplier<Item> IRON_ARMOR_PLATING = registerItem("iron_armor_plating", () -> new Item(baseProperties()));
    public static final RegistrySupplier<Item> GOLD_ARMOR_PLATING = registerItem("gold_armor_plating", () -> new Item(baseProperties()));
    public static final RegistrySupplier<Item> CUT_DIAMOND = registerItem("cut_diamond", () -> new Item(baseProperties()));

    //knight armor
    public static final ArmorSet IRON_KNIGHT_ARMOR = registerArmorSet(Tier.IRON, Style.KNIGHT, List.of(ArmorItem.Type.CHESTPLATE, ArmorItem.Type.LEGGINGS), ArmorersDreamArmor.IRON_KNIGHT_ARMOR);
    public static final ArmorSet GOLDEN_KNIGHT_ARMOR = registerArmorSet(Tier.GOLDEN, Style.KNIGHT, List.of(ArmorItem.Type.CHESTPLATE, ArmorItem.Type.LEGGINGS), ArmorersDreamArmor.GOLDEN_KNIGHT_ARMOR);
    public static final ArmorSet DIAMOND_KNIGHT_ARMOR = registerArmorSet(Tier.DIAMOND, Style.KNIGHT, List.of(ArmorItem.Type.CHESTPLATE, ArmorItem.Type.LEGGINGS), ArmorersDreamArmor.DIAMOND_KNIGHT_ARMOR);
    public static final ArmorSet NETHERITE_KNIGHT_ARMOR = registerArmorSet(Tier.NETHERITE, Style.KNIGHT, List.of(ArmorItem.Type.CHESTPLATE, ArmorItem.Type.LEGGINGS), ArmorersDreamArmor.NETHERITE_KNIGHT_ARMOR);

    //archer armor
    public static final ArmorSet IRON_ARCHER_ARMOR = registerArmorSet(Tier.IRON, Style.ARCHER, List.of(ArmorItem.Type.CHESTPLATE, ArmorItem.Type.LEGGINGS), ArmorersDreamArmor.IRON_ARCHER_ARMOR);
    public static final ArmorSet GOLDEN_ARCHER_ARMOR = registerArmorSet(Tier.GOLDEN, Style.ARCHER, List.of(ArmorItem.Type.CHESTPLATE, ArmorItem.Type.LEGGINGS), ArmorersDreamArmor.GOLDEN_ARCHER_ARMOR);
    public static final ArmorSet DIAMOND_ARCHER_ARMOR = registerArmorSet(Tier.DIAMOND, Style.ARCHER, List.of(ArmorItem.Type.CHESTPLATE, ArmorItem.Type.LEGGINGS), ArmorersDreamArmor.DIAMOND_ARCHER_ARMOR);
    public static final ArmorSet NETHERITE_ARCHER_ARMOR = registerArmorSet(Tier.NETHERITE, Style.ARCHER, List.of(ArmorItem.Type.CHESTPLATE, ArmorItem.Type.LEGGINGS), ArmorersDreamArmor.NETHERITE_ARCHER_ARMOR);

    //paladin armor
    public static final ArmorSet IRON_PALADIN_ARMOR = registerArmorSet(Tier.IRON, Style.PALADIN, List.of(ArmorItem.Type.CHESTPLATE, ArmorItem.Type.LEGGINGS), ArmorersDreamArmor.IRON_PALADIN_ARMOR);
    public static final ArmorSet GOLDEN_PALADIN_ARMOR = registerArmorSet(Tier.GOLDEN, Style.PALADIN, List.of(ArmorItem.Type.CHESTPLATE, ArmorItem.Type.LEGGINGS), ArmorersDreamArmor.GOLDEN_PALADIN_ARMOR);
    public static final ArmorSet DIAMOND_PALADIN_ARMOR = registerArmorSet(Tier.DIAMOND, Style.PALADIN, List.of(ArmorItem.Type.CHESTPLATE, ArmorItem.Type.LEGGINGS), ArmorersDreamArmor.DIAMOND_PALADIN_ARMOR);
    public static final ArmorSet NETHERITE_PALADIN_ARMOR = registerArmorSet(Tier.NETHERITE, Style.PALADIN, List.of(ArmorItem.Type.CHESTPLATE, ArmorItem.Type.LEGGINGS), ArmorersDreamArmor.NETHERITE_PALADIN_ARMOR);

    public static void initItems() {
        ITEMS.register();
    }

    private static ArmorSet registerArmorSet(Tier tier, Style style, List<ArmorItem.Type> dyeableSlots, RegistrySupplier<ArmorMaterial> material) {
        var armorSet = new ArmorSet(
                style, tier,
                dyeableSlots,
                registerArmor(tier.id + "_" + style.id + "_helmet", material, ArmorItem.Type.HELMET, tier),
                registerArmor(tier.id + "_" + style.id + "_chestplate", material, ArmorItem.Type.CHESTPLATE, tier),
                registerArmor(tier.id + "_" + style.id + "_leggings", material, ArmorItem.Type.LEGGINGS, tier),
                registerArmor(tier.id + "_" + style.id + "_boots", material, ArmorItem.Type.BOOTS, tier));
        MUTABLE_ARMOR_SETS.add(armorSet);
        return armorSet;
    }

    private static RegistrySupplier<Item> registerArmor(String name, RegistrySupplier<ArmorMaterial> armorMaterial, ArmorItem.Type armorType,Tier tier) {
        return registerItem(name, () -> new ArmorItem(armorMaterial, armorType, tier.extraProperties.apply(baseProperties().durability(armorType.getDurability(tier.durabilityFactor)))));
    }

    private static RegistrySupplier<Item> registerItem(String name, Supplier<Item> item) {
        return ITEMS.register(ResourceLocation.fromNamespaceAndPath(ArmorersDreamMod.MOD_ID, name), item);
    }

    @SuppressWarnings("UnstableApiUsage")
    private static Item.Properties baseProperties() {
        return new Item.Properties().arch$tab(ArmorerDreamsTab.ARMORERS_DREAM_TABS);
    }

    public record ArmorSet(
            Style style, Tier tier,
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

    public enum Tier {
        IRON("iron", 15),
        GOLDEN("golden", 7),
        DIAMOND("diamond", 33),
        NETHERITE("netherite", 37, Item.Properties::fireResistant);

        public final String id;
        public final int durabilityFactor;
        public final UnaryOperator<Item.Properties> extraProperties;

        Tier(String id, int durabilityFactor) {
            this(id, durabilityFactor, UnaryOperator.identity());
        }

        Tier(String id, int durabilityFactor, UnaryOperator<Item.Properties> extraProperties) {
            this.id = id;
            this.durabilityFactor = durabilityFactor;
            this.extraProperties = extraProperties;
        }
    }

    public enum Style {
        KNIGHT("knight"),
        ARCHER("archer"),
        PALADIN("paladin"),
        MAGE("mage"),
        PRIEST("priest"),
        ASSASSIN("assassin");

        public final String id;

        Style(String id) {
            this.id = id;
        }
    }
}
