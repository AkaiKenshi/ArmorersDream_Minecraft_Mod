package com.akaikenshi.items.equipment;

import com.akaikenshi.ArmorersDreamMod;
import com.akaikenshi.items.ArmorersDreamItems;
import dev.architectury.registry.registries.DeferredRegister;
import dev.architectury.registry.registries.RegistrySupplier;
import net.minecraft.Util;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.ArmorItem.Type;
import net.minecraft.world.item.ArmorMaterial;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.ItemLike;

import java.util.*;
import java.util.function.Supplier;
import java.util.function.UnaryOperator;

public class ArmorersDreamArmor {
    private static final DeferredRegister<ArmorMaterial> ARMOR_MATERIALS =
            DeferredRegister.create(ArmorersDreamMod.MOD_ID, Registries.ARMOR_MATERIAL);

    private static final Map<MaterialKey, RegistrySupplier<ArmorMaterial>> MUTABLE_MATERIALS = new HashMap<>();
    public static final Map<MaterialKey, RegistrySupplier<ArmorMaterial>> MATERIALS = Collections.unmodifiableMap(MUTABLE_MATERIALS);

    private static final List<ArmorSet> MUTABLE_ARMOR_SETS = new ArrayList<>();
    public static final List<ArmorSet> ARMOR_SETS = Collections.unmodifiableList(MUTABLE_ARMOR_SETS);

    static {
        Map<MaterialKey, ArmorStats> stats = createDefaultStats();
        registerArmorMaterialSet(Style.KNIGHT, stats);
        registerArmorMaterialSet(Style.ARCHER, stats);
        registerArmorMaterialSet(Style.PALADIN, stats);
    }

    public static final TieredArmorSet KNIGHT_ARMOR = registerTieredArmorSet(Style.KNIGHT, List.of(Type.CHESTPLATE, Type.LEGGINGS));
    public static final TieredArmorSet ARCHER_ARMOR = registerTieredArmorSet(Style.ARCHER, List.of(Type.CHESTPLATE, Type.LEGGINGS));
    public static final TieredArmorSet PALADIN_ARMOR = registerTieredArmorSet(Style.PALADIN, List.of(Type.CHESTPLATE, Type.LEGGINGS));

    public static void initArmors() {
        ARMOR_MATERIALS.register();
    }

    private static Map<MaterialKey, ArmorStats> createDefaultStats() {
        Map<MaterialKey, ArmorStats> stats = new HashMap<>();

        //temp stats
        stats.put(new MaterialKey(Tier.IRON, Style.KNIGHT), new ArmorStats(2, 5, 6, 2, 5));
        stats.put(new MaterialKey(Tier.GOLDEN, Style.KNIGHT), new ArmorStats(1, 3, 5, 2, 7));
        stats.put(new MaterialKey(Tier.DIAMOND, Style.KNIGHT), new ArmorStats(3, 6, 8, 3, 11));
        stats.put(new MaterialKey(Tier.NETHERITE, Style.KNIGHT), new ArmorStats(3, 6, 8, 3, 11));

        //temp stats
        stats.put(new MaterialKey(Tier.IRON, Style.ARCHER), new ArmorStats(2, 5, 6, 2, 5));
        stats.put(new MaterialKey(Tier.GOLDEN, Style.ARCHER), new ArmorStats(1, 3, 5, 2, 7));
        stats.put(new MaterialKey(Tier.DIAMOND, Style.ARCHER), new ArmorStats(3, 6, 8, 3, 11));
        stats.put(new MaterialKey(Tier.NETHERITE, Style.ARCHER), new ArmorStats(3, 6, 8, 3, 11));

        //temp stats
        stats.put(new MaterialKey(Tier.IRON, Style.PALADIN), new ArmorStats(2, 5, 6, 2, 5));
        stats.put(new MaterialKey(Tier.GOLDEN, Style.PALADIN), new ArmorStats(1, 3, 5, 2, 7));
        stats.put(new MaterialKey(Tier.DIAMOND, Style.PALADIN), new ArmorStats(3, 6, 8, 3, 11));
        stats.put(new MaterialKey(Tier.NETHERITE, Style.PALADIN), new ArmorStats(3, 6, 8, 3, 11));

        return stats;
    }

    private static void registerArmorMaterialSet(Style style, Map<MaterialKey, ArmorStats> statsMap) {
        for (Tier tier : Tier.values()) {
            var key = new MaterialKey(tier, style);
            ArmorStats stats = Objects.requireNonNull(statsMap.get(key), "Missing armor stats for " + key);
            RegistrySupplier<ArmorMaterial> material = registerArmorMaterial(
                    tier.id + "_" + style.id,
                    stats,
                    tier,
                    tier.id + "_" + style.id + "_armor"
            );
            MUTABLE_MATERIALS.put(key, material);
        }
    }

    private static RegistrySupplier<ArmorMaterial> registerArmorMaterial(String idPath, ArmorStats stats, Tier tier, String texturePath) {
        return ARMOR_MATERIALS.register(ResourceLocation.fromNamespaceAndPath(ArmorersDreamMod.MOD_ID, idPath), () -> new ArmorMaterial(
                Util.make(new EnumMap<>(Type.class), map -> {
                    map.put(Type.BOOTS, stats.boots);
                    map.put(Type.LEGGINGS, stats.leggings);
                    map.put(Type.CHESTPLATE, stats.chestplate);
                    map.put(Type.HELMET, stats.helmet);
                    map.put(Type.BODY, stats.body);
                }),
                tier.enchantability,
                tier.equipSound,
                () -> Ingredient.of(tier.mainIngredient.get()),
                List.of(new ArmorMaterial.Layer(ResourceLocation.fromNamespaceAndPath(ArmorersDreamMod.MOD_ID, texturePath))),
                tier.toughness,
                tier.knockbackResistance
        ));
    }

    private static TieredArmorSet registerTieredArmorSet(Style style, List<Type> dyeableSlots) {
        Map<Tier, ArmorSet> sets = new EnumMap<>(Tier.class);
        for (Tier tier : Tier.values()) {
            RegistrySupplier<ArmorMaterial> material = Objects.requireNonNull(
                    MATERIALS.get(new MaterialKey(tier, style)),
                    "Missing armor material for " + tier + " " + style
            );
            sets.put(tier, registerArmorSet(tier, style, dyeableSlots, material));
        }
        return new TieredArmorSet(style, sets);
    }

    private static ArmorSet registerArmorSet(Tier tier, Style style, List<Type> dyeableSlots, RegistrySupplier<ArmorMaterial> material) {
        var armorSet = new ArmorSet(
                style,
                tier,
                dyeableSlots,
                registerArmor(tier.id + "_" + style.id + "_helmet", material, Type.HELMET, tier),
                registerArmor(tier.id + "_" + style.id + "_chestplate", material, Type.CHESTPLATE, tier),
                registerArmor(tier.id + "_" + style.id + "_leggings", material, Type.LEGGINGS, tier),
                registerArmor(tier.id + "_" + style.id + "_boots", material, Type.BOOTS, tier)
        );
        MUTABLE_ARMOR_SETS.add(armorSet);
        return armorSet;
    }

    private static RegistrySupplier<Item> registerArmor(String name, RegistrySupplier<ArmorMaterial> armorMaterial, Type armorType, Tier tier) {
        return ArmorersDreamItems.registerItem(name, () -> new ArmorItem(
                armorMaterial,
                armorType,
                tier.extraProperties.apply(ArmorersDreamItems.baseProperties().durability(armorType.getDurability(tier.durabilityFactor)))
        ));
    }

    public record MaterialKey(Tier tier, Style style) {
    }

    public record ArmorStats(int helmet, int chestplate, int leggings, int boots, int body) {
    }

    public record TieredArmorSet(Style style, Map<Tier, ArmorSet> armorSets) {
        public ArmorSet getTierSet(Tier tier) {
            return armorSets.get(tier);
        }
    }

    public record ArmorSet(
            Style style,
            Tier tier,
            List<Type> dyeableSlots,
            RegistrySupplier<Item> helmet,
            RegistrySupplier<Item> chestplate,
            RegistrySupplier<Item> leggings,
            RegistrySupplier<Item> boots
    ) {
        public List<RegistrySupplier<Item>> getAllArmorPieces() {
            return List.of(helmet, chestplate, leggings, boots);
        }

        public List<RegistrySupplier<Item>> getAllDyeableArmorPieces() {
            return dyeableSlots.stream().map(this::getPiece).toList();
        }

        public RegistrySupplier<Item> getPiece(Type slot) {
            return switch (slot) {
                case HELMET -> helmet;
                case CHESTPLATE -> chestplate;
                case LEGGINGS -> leggings;
                case BOOTS -> boots;
                default -> throw new IllegalArgumentException("Unsupported slot: " + slot);
            };
        }
    }

    public enum Tier {
        IRON("iron", 15, 9, SoundEvents.ARMOR_EQUIP_IRON, () -> Items.IRON_INGOT, ArmorersDreamItems.IRON_ARMOR_PLATING::get, 0.0f, 0.0f),
        GOLDEN("golden", 7, 25, SoundEvents.ARMOR_EQUIP_GOLD, () -> Items.GOLD_INGOT, ArmorersDreamItems.GOLD_ARMOR_PLATING::get, 0.0f, 0.0f),
        DIAMOND("diamond", 33, 10, SoundEvents.ARMOR_EQUIP_DIAMOND, () -> Items.DIAMOND, ArmorersDreamItems.CUT_DIAMOND::get, 2.0f, 0.0f),
        NETHERITE("netherite", 37, 15, SoundEvents.ARMOR_EQUIP_NETHERITE, () -> Items.NETHERITE_INGOT, 3.0f, 0.1f, Item.Properties::fireResistant);

        public final String id;
        public final int durabilityFactor;
        public final UnaryOperator<Item.Properties> extraProperties;
        public final int enchantability;
        public final Holder<SoundEvent> equipSound;
        public final Supplier<ItemLike> mainIngredient;
        public final Supplier<ItemLike> secondaryIngredient;
        public final float toughness;
        public final float knockbackResistance;

        Tier(String id, int durabilityFactor, int enchantability, Holder<SoundEvent> equipSound, Supplier<ItemLike> repairIngredient, float toughness, float knockbackResistance, UnaryOperator<Item.Properties> extraProperties) {
            this(id, durabilityFactor, enchantability, equipSound, repairIngredient, null, toughness, knockbackResistance, extraProperties);
        }

        Tier(String id, int durabilityFactor, int enchantability, Holder<SoundEvent> equipSound, Supplier<ItemLike> mainIngredient, Supplier<ItemLike> secondaryIngredient, float toughness, float knockbackResistance) {
            this(id, durabilityFactor, enchantability, equipSound, mainIngredient, secondaryIngredient, toughness, knockbackResistance, UnaryOperator.identity());
        }

        Tier(String id, int durabilityFactor, int enchantability, Holder<SoundEvent> equipSound, Supplier<ItemLike> mainIngredient, Supplier<ItemLike> secondaryIngredient, float toughness, float knockbackResistance, UnaryOperator<Item.Properties> extraProperties) {
            this.id = id;
            this.durabilityFactor = durabilityFactor;
            this.extraProperties = extraProperties;
            this.enchantability = enchantability;
            this.equipSound = equipSound;
            this.mainIngredient = mainIngredient;
            this.toughness = toughness;
            this.knockbackResistance = knockbackResistance;
            this.secondaryIngredient = secondaryIngredient;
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