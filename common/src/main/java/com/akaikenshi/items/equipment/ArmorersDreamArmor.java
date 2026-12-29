package com.akaikenshi.items.equipment;

import com.akaikenshi.ArmorersDreamMod;
import com.akaikenshi.items.ArmorersDreamItems;
import dev.architectury.registry.registries.DeferredRegister;
import dev.architectury.registry.registries.RegistrySupplier;
import net.minecraft.Util;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.item.*;
import net.minecraft.world.item.ArmorItem.Type;
import net.minecraft.world.item.crafting.Ingredient;

import java.util.*;
import java.util.function.Supplier;
import java.util.function.UnaryOperator;

import static java.util.Collections.unmodifiableMap;

public class ArmorersDreamArmor {

    //region variable declarations
    private static final DeferredRegister<ArmorMaterial> ARMOR_MATERIALS =
            DeferredRegister.create(ArmorersDreamMod.MOD_ID, Registries.ARMOR_MATERIAL);

    //TODO change this code to accept JSON
    public final static List<Tier> TIERS = getDefaultTiers();
/*

    public static final List<Style> STYLES =
            List.of(
                    new Style("knight",
                            Map.of(
                                    "iron", new Stats(2, 6, 5, 2, 0),
                                    "golden", new Stats(2, 5, 3, 1, 0),
                                    "diamond", new Stats(3, 8, 5, 2, 0),
                                    "netherite", new Stats(3, 8, 6, 3, 0)),
                            new Stats(2, 6, 5, 2, 0),
                            List.of(Type.CHESTPLATE, Type.LEGGINGS),
                            new CraftingPattern(List.of("PIP", "I I"), List.of("P P", "III", "WWW"), List.of("PIP", "I I", "W W"), List.of("P P", "I I"),
                                    Map.of('I', new TemplateIngredient(0), 'P', new TemplateIngredient(1), 'W', new FinalIngredient(() -> Ingredient.of(ItemTags.WOOL))))),
                    new Style("paladin",
                            Map.of(
                                    "iron", new Stats(
                                            new PieceStat(2, List.of(new ExtraStat(ResourceLocation.fromNamespaceAndPath("spell_power", "healing"), 0.1, AttributeModifier.Operation.ADD_MULTIPLIED_BASE)), null),
                                            new PieceStat(6, List.of(new ExtraStat(ResourceLocation.fromNamespaceAndPath("spell_power", "healing"), 0.1, AttributeModifier.Operation.ADD_MULTIPLIED_BASE)), null),
                                            new PieceStat(5, List.of(new ExtraStat(ResourceLocation.fromNamespaceAndPath("spell_power", "healing"), 0.1, AttributeModifier.Operation.ADD_MULTIPLIED_BASE)), null),
                                            new PieceStat(2, List.of(new ExtraStat(ResourceLocation.fromNamespaceAndPath("spell_power", "healing"), 0.1, AttributeModifier.Operation.ADD_MULTIPLIED_BASE)), null),
                                            new PieceStat(0, List.of(new ExtraStat(ResourceLocation.fromNamespaceAndPath("spell_power", "healing"), 0.1, AttributeModifier.Operation.ADD_MULTIPLIED_BASE)), null)),
                                    // Derived (not in sheet): 0.7x Tier 1 iron bonus
                                    "golden", new Stats(
                                            new PieceStat(2, List.of(new ExtraStat(ResourceLocation.fromNamespaceAndPath("spell_power", "healing"), 0.07, AttributeModifier.Operation.ADD_MULTIPLIED_BASE)), null),
                                            new PieceStat(5, List.of(new ExtraStat(ResourceLocation.fromNamespaceAndPath("spell_power", "healing"), 0.07, AttributeModifier.Operation.ADD_MULTIPLIED_BASE)), null),
                                            new PieceStat(3, List.of(new ExtraStat(ResourceLocation.fromNamespaceAndPath("spell_power", "healing"), 0.07, AttributeModifier.Operation.ADD_MULTIPLIED_BASE)), null),
                                            new PieceStat(1, List.of(new ExtraStat(ResourceLocation.fromNamespaceAndPath("spell_power", "healing"), 0.07, AttributeModifier.Operation.ADD_MULTIPLIED_BASE)), null),
                                            new PieceStat(0, List.of(new ExtraStat(ResourceLocation.fromNamespaceAndPath("spell_power", "healing"), 0.07, AttributeModifier.Operation.ADD_MULTIPLIED_BASE)), null)),
                                    "diamond", new Stats(
                                            new PieceStat(3, List.of(new ExtraStat(ResourceLocation.fromNamespaceAndPath("spell_power", "healing"), 0.15, AttributeModifier.Operation.ADD_MULTIPLIED_BASE)), null),
                                            new PieceStat(8, List.of(new ExtraStat(ResourceLocation.fromNamespaceAndPath("spell_power", "healing"), 0.15, AttributeModifier.Operation.ADD_MULTIPLIED_BASE)), null),
                                            new PieceStat(6, List.of(new ExtraStat(ResourceLocation.fromNamespaceAndPath("spell_power", "healing"), 0.15, AttributeModifier.Operation.ADD_MULTIPLIED_BASE)), null),
                                            new PieceStat(3, List.of(new ExtraStat(ResourceLocation.fromNamespaceAndPath("spell_power", "healing"), 0.15, AttributeModifier.Operation.ADD_MULTIPLIED_BASE)), null),
                                            new PieceStat(0, List.of(new ExtraStat(ResourceLocation.fromNamespaceAndPath("spell_power", "healing"), 0.15, AttributeModifier.Operation.ADD_MULTIPLIED_BASE)), null)),
                                    "netherite", new Stats(
                                            new PieceStat(3, List.of(new ExtraStat(ResourceLocation.fromNamespaceAndPath("spell_power", "healing"), 0.2, AttributeModifier.Operation.ADD_MULTIPLIED_BASE)), null),
                                            new PieceStat(8, List.of(new ExtraStat(ResourceLocation.fromNamespaceAndPath("spell_power", "healing"), 0.2, AttributeModifier.Operation.ADD_MULTIPLIED_BASE)), null),
                                            new PieceStat(6, List.of(new ExtraStat(ResourceLocation.fromNamespaceAndPath("spell_power", "healing"), 0.2, AttributeModifier.Operation.ADD_MULTIPLIED_BASE)), null),
                                            new PieceStat(3, List.of(new ExtraStat(ResourceLocation.fromNamespaceAndPath("spell_power", "healing"), 0.2, AttributeModifier.Operation.ADD_MULTIPLIED_BASE)), null),
                                            new PieceStat(0, List.of(new ExtraStat(ResourceLocation.fromNamespaceAndPath("spell_power", "healing"), 0.2, AttributeModifier.Operation.ADD_MULTIPLIED_BASE)), null))),
                            new Stats(2, 6, 5, 2, 0),
                            List.of(Type.CHESTPLATE, Type.LEGGINGS),
                            new CraftingPattern(List.of("PIP", "P P"), List.of("P P", "PIP", "WWW"), List.of("PIP", "P P", "W W"), List.of("P P", "P P"),
                                    Map.of('I', new TemplateIngredient(0), 'P', new TemplateIngredient(1), 'W', new FinalIngredient(() -> Ingredient.of(ItemTags.WOOL))))),
                    new Style("archer",
                            Map.of(
                                    "iron", new Stats(2, 5, 4, 1, 0),
                                    "golden", new Stats(1, 4, 3, 1, 0),
                                    "diamond", new Stats(2, 6, 5, 2, 0),
                                    "netherite", new Stats(2, 6, 5, 2, 0)),
                            new Stats(2, 5, 4, 1, 0),
                            List.of(Type.CHESTPLATE, Type.LEGGINGS),
                            new CraftingPattern(List.of("IPI", "I I"), List.of("P P", "IPI", "WWW"), List.of("IPI", "I I", "W W"), List.of("I I", "P P"),
                                    Map.of('I', new TemplateIngredient(0), 'P', new TemplateIngredient(1), 'W', new FinalIngredient(() -> Ingredient.of(ItemTags.WOOL))))),
                    new Style("mage",
                            Map.of(
                                    "iron", new Stats(
                                            new PieceStat(1, List.of(
                                                    new ExtraStat(ResourceLocation.fromNamespaceAndPath("spell_power", "arcane"), 0.2, AttributeModifier.Operation.ADD_MULTIPLIED_BASE),
                                                    new ExtraStat(ResourceLocation.fromNamespaceAndPath("spell_power", "fire"), 0.2, AttributeModifier.Operation.ADD_MULTIPLIED_BASE),
                                                    new ExtraStat(ResourceLocation.fromNamespaceAndPath("spell_power", "frost"), 0.2, AttributeModifier.Operation.ADD_MULTIPLIED_BASE)), null),
                                            new PieceStat(3, List.of(
                                                    new ExtraStat(ResourceLocation.fromNamespaceAndPath("spell_power", "arcane"), 0.2, AttributeModifier.Operation.ADD_MULTIPLIED_BASE),
                                                    new ExtraStat(ResourceLocation.fromNamespaceAndPath("spell_power", "fire"), 0.2, AttributeModifier.Operation.ADD_MULTIPLIED_BASE),
                                                    new ExtraStat(ResourceLocation.fromNamespaceAndPath("spell_power", "frost"), 0.2, AttributeModifier.Operation.ADD_MULTIPLIED_BASE)), null),
                                            new PieceStat(2, List.of(
                                                    new ExtraStat(ResourceLocation.fromNamespaceAndPath("spell_power", "arcane"), 0.2, AttributeModifier.Operation.ADD_MULTIPLIED_BASE),
                                                    new ExtraStat(ResourceLocation.fromNamespaceAndPath("spell_power", "fire"), 0.2, AttributeModifier.Operation.ADD_MULTIPLIED_BASE),
                                                    new ExtraStat(ResourceLocation.fromNamespaceAndPath("spell_power", "frost"), 0.2, AttributeModifier.Operation.ADD_MULTIPLIED_BASE)), null),
                                            new PieceStat(1, List.of(
                                                    new ExtraStat(ResourceLocation.fromNamespaceAndPath("spell_power", "arcane"), 0.2, AttributeModifier.Operation.ADD_MULTIPLIED_BASE),
                                                    new ExtraStat(ResourceLocation.fromNamespaceAndPath("spell_power", "fire"), 0.2, AttributeModifier.Operation.ADD_MULTIPLIED_BASE),
                                                    new ExtraStat(ResourceLocation.fromNamespaceAndPath("spell_power", "frost"), 0.2, AttributeModifier.Operation.ADD_MULTIPLIED_BASE)), null),
                                            new PieceStat(0, List.of(
                                                    new ExtraStat(ResourceLocation.fromNamespaceAndPath("spell_power", "arcane"), 0.2, AttributeModifier.Operation.ADD_MULTIPLIED_BASE),
                                                    new ExtraStat(ResourceLocation.fromNamespaceAndPath("spell_power", "fire"), 0.2, AttributeModifier.Operation.ADD_MULTIPLIED_BASE),
                                                    new ExtraStat(ResourceLocation.fromNamespaceAndPath("spell_power", "frost"), 0.2, AttributeModifier.Operation.ADD_MULTIPLIED_BASE)), null)),
                                    // Derived (not in sheet): 0.7x Tier 1 iron bonus
                                    "golden", new Stats(
                                            new PieceStat(1, List.of(
                                                    new ExtraStat(ResourceLocation.fromNamespaceAndPath("spell_power", "arcane"), 0.14, AttributeModifier.Operation.ADD_MULTIPLIED_BASE),
                                                    new ExtraStat(ResourceLocation.fromNamespaceAndPath("spell_power", "fire"), 0.14, AttributeModifier.Operation.ADD_MULTIPLIED_BASE),
                                                    new ExtraStat(ResourceLocation.fromNamespaceAndPath("spell_power", "frost"), 0.14, AttributeModifier.Operation.ADD_MULTIPLIED_BASE)), null),
                                            new PieceStat(2, List.of(
                                                    new ExtraStat(ResourceLocation.fromNamespaceAndPath("spell_power", "arcane"), 0.14, AttributeModifier.Operation.ADD_MULTIPLIED_BASE),
                                                    new ExtraStat(ResourceLocation.fromNamespaceAndPath("spell_power", "fire"), 0.14, AttributeModifier.Operation.ADD_MULTIPLIED_BASE),
                                                    new ExtraStat(ResourceLocation.fromNamespaceAndPath("spell_power", "frost"), 0.14, AttributeModifier.Operation.ADD_MULTIPLIED_BASE)), null),
                                            new PieceStat(1, List.of(
                                                    new ExtraStat(ResourceLocation.fromNamespaceAndPath("spell_power", "arcane"), 0.14, AttributeModifier.Operation.ADD_MULTIPLIED_BASE),
                                                    new ExtraStat(ResourceLocation.fromNamespaceAndPath("spell_power", "fire"), 0.14, AttributeModifier.Operation.ADD_MULTIPLIED_BASE),
                                                    new ExtraStat(ResourceLocation.fromNamespaceAndPath("spell_power", "frost"), 0.14, AttributeModifier.Operation.ADD_MULTIPLIED_BASE)), null),
                                            new PieceStat(1, List.of(
                                                    new ExtraStat(ResourceLocation.fromNamespaceAndPath("spell_power", "arcane"), 0.14, AttributeModifier.Operation.ADD_MULTIPLIED_BASE),
                                                    new ExtraStat(ResourceLocation.fromNamespaceAndPath("spell_power", "fire"), 0.14, AttributeModifier.Operation.ADD_MULTIPLIED_BASE),
                                                    new ExtraStat(ResourceLocation.fromNamespaceAndPath("spell_power", "frost"), 0.14, AttributeModifier.Operation.ADD_MULTIPLIED_BASE)), null),
                                            new PieceStat(0, List.of(
                                                    new ExtraStat(ResourceLocation.fromNamespaceAndPath("spell_power", "arcane"), 0.14, AttributeModifier.Operation.ADD_MULTIPLIED_BASE),
                                                    new ExtraStat(ResourceLocation.fromNamespaceAndPath("spell_power", "fire"), 0.14, AttributeModifier.Operation.ADD_MULTIPLIED_BASE),
                                                    new ExtraStat(ResourceLocation.fromNamespaceAndPath("spell_power", "frost"), 0.14, AttributeModifier.Operation.ADD_MULTIPLIED_BASE)), null)),
                                    "diamond", new Stats(
                                            new PieceStat(1, List.of(
                                                    new ExtraStat(ResourceLocation.fromNamespaceAndPath("spell_power", "arcane"), 0.25, AttributeModifier.Operation.ADD_MULTIPLIED_BASE),
                                                    new ExtraStat(ResourceLocation.fromNamespaceAndPath("spell_power", "fire"), 0.25, AttributeModifier.Operation.ADD_MULTIPLIED_BASE),
                                                    new ExtraStat(ResourceLocation.fromNamespaceAndPath("spell_power", "frost"), 0.25, AttributeModifier.Operation.ADD_MULTIPLIED_BASE)), null),
                                            new PieceStat(3, List.of(
                                                    new ExtraStat(ResourceLocation.fromNamespaceAndPath("spell_power", "arcane"), 0.25, AttributeModifier.Operation.ADD_MULTIPLIED_BASE),
                                                    new ExtraStat(ResourceLocation.fromNamespaceAndPath("spell_power", "fire"), 0.25, AttributeModifier.Operation.ADD_MULTIPLIED_BASE),
                                                    new ExtraStat(ResourceLocation.fromNamespaceAndPath("spell_power", "frost"), 0.25, AttributeModifier.Operation.ADD_MULTIPLIED_BASE)), null),
                                            new PieceStat(2, List.of(
                                                    new ExtraStat(ResourceLocation.fromNamespaceAndPath("spell_power", "arcane"), 0.25, AttributeModifier.Operation.ADD_MULTIPLIED_BASE),
                                                    new ExtraStat(ResourceLocation.fromNamespaceAndPath("spell_power", "fire"), 0.25, AttributeModifier.Operation.ADD_MULTIPLIED_BASE),
                                                    new ExtraStat(ResourceLocation.fromNamespaceAndPath("spell_power", "frost"), 0.25, AttributeModifier.Operation.ADD_MULTIPLIED_BASE)), null),
                                            new PieceStat(1, List.of(
                                                    new ExtraStat(ResourceLocation.fromNamespaceAndPath("spell_power", "arcane"), 0.25, AttributeModifier.Operation.ADD_MULTIPLIED_BASE),
                                                    new ExtraStat(ResourceLocation.fromNamespaceAndPath("spell_power", "fire"), 0.25, AttributeModifier.Operation.ADD_MULTIPLIED_BASE),
                                                    new ExtraStat(ResourceLocation.fromNamespaceAndPath("spell_power", "frost"), 0.25, AttributeModifier.Operation.ADD_MULTIPLIED_BASE)), null),
                                            new PieceStat(0, List.of(
                                                    new ExtraStat(ResourceLocation.fromNamespaceAndPath("spell_power", "arcane"), 0.25, AttributeModifier.Operation.ADD_MULTIPLIED_BASE),
                                                    new ExtraStat(ResourceLocation.fromNamespaceAndPath("spell_power", "fire"), 0.25, AttributeModifier.Operation.ADD_MULTIPLIED_BASE),
                                                    new ExtraStat(ResourceLocation.fromNamespaceAndPath("spell_power", "frost"), 0.25, AttributeModifier.Operation.ADD_MULTIPLIED_BASE)), null)),
                                    "netherite", new Stats(
                                            new PieceStat(1, List.of(
                                                    new ExtraStat(ResourceLocation.fromNamespaceAndPath("spell_power", "arcane"), 0.3, AttributeModifier.Operation.ADD_MULTIPLIED_BASE),
                                                    new ExtraStat(ResourceLocation.fromNamespaceAndPath("spell_power", "fire"), 0.3, AttributeModifier.Operation.ADD_MULTIPLIED_BASE),
                                                    new ExtraStat(ResourceLocation.fromNamespaceAndPath("spell_power", "frost"), 0.3, AttributeModifier.Operation.ADD_MULTIPLIED_BASE)), null),
                                            new PieceStat(3, List.of(
                                                    new ExtraStat(ResourceLocation.fromNamespaceAndPath("spell_power", "arcane"), 0.3, AttributeModifier.Operation.ADD_MULTIPLIED_BASE),
                                                    new ExtraStat(ResourceLocation.fromNamespaceAndPath("spell_power", "fire"), 0.3, AttributeModifier.Operation.ADD_MULTIPLIED_BASE),
                                                    new ExtraStat(ResourceLocation.fromNamespaceAndPath("spell_power", "frost"), 0.3, AttributeModifier.Operation.ADD_MULTIPLIED_BASE)), null),
                                            new PieceStat(2, List.of(
                                                    new ExtraStat(ResourceLocation.fromNamespaceAndPath("spell_power", "arcane"), 0.3, AttributeModifier.Operation.ADD_MULTIPLIED_BASE),
                                                    new ExtraStat(ResourceLocation.fromNamespaceAndPath("spell_power", "fire"), 0.3, AttributeModifier.Operation.ADD_MULTIPLIED_BASE),
                                                    new ExtraStat(ResourceLocation.fromNamespaceAndPath("spell_power", "frost"), 0.3, AttributeModifier.Operation.ADD_MULTIPLIED_BASE)), null),
                                            new PieceStat(1, List.of(
                                                    new ExtraStat(ResourceLocation.fromNamespaceAndPath("spell_power", "arcane"), 0.3, AttributeModifier.Operation.ADD_MULTIPLIED_BASE),
                                                    new ExtraStat(ResourceLocation.fromNamespaceAndPath("spell_power", "fire"), 0.3, AttributeModifier.Operation.ADD_MULTIPLIED_BASE),
                                                    new ExtraStat(ResourceLocation.fromNamespaceAndPath("spell_power", "frost"), 0.3, AttributeModifier.Operation.ADD_MULTIPLIED_BASE)), null),
                                            new PieceStat(0, List.of(
                                                    new ExtraStat(ResourceLocation.fromNamespaceAndPath("spell_power", "arcane"), 0.3, AttributeModifier.Operation.ADD_MULTIPLIED_BASE),
                                                    new ExtraStat(ResourceLocation.fromNamespaceAndPath("spell_power", "fire"), 0.3, AttributeModifier.Operation.ADD_MULTIPLIED_BASE),
                                                    new ExtraStat(ResourceLocation.fromNamespaceAndPath("spell_power", "frost"), 0.3, AttributeModifier.Operation.ADD_MULTIPLIED_BASE)), null))),
                            new Stats(1, 3, 2, 1, 0),
                            List.of(Type.CHESTPLATE, Type.LEGGINGS, Type.HELMET),
                            new CraftingPattern(List.of("WPW", "I I"), List.of("P P", "IWI", "WWW"), List.of("WPW", "I I", "W W"), List.of("W W", "I I"),
                                    Map.of('I', new TemplateIngredient(0), 'P', new TemplateIngredient(1), 'W', new FinalIngredient(() -> Ingredient.of(ItemTags.WOOL)))))
            );

 */
    //TODO change this code to accept JSON
    public static final List<Style> STYLES =
            List.of(
                    new Style("knight",
                            Map.of(
                                    "iron", new Stats(2, 6, 5, 2, 0),
                                    "golden", new Stats(2, 5, 3, 1, 0),
                                    "diamond", new Stats(3, 8, 5, 2, 0),
                                    "netherite", new Stats(3, 8, 6, 3, 0)),
                            new Stats(2, 6, 5, 2, 0),
                            List.of(Type.CHESTPLATE, Type.LEGGINGS),
                            new CraftingPattern(List.of("PIP", "I I"), List.of("P P", "III", "WWW"), List.of("PIP", "I I", "W W"), List.of("P P", "I I"),
                                    Map.of('I', new TemplateIngredient(0),'P',new TemplateIngredient(1),'W',new FinalIngredient(()-> Ingredient.of(ItemTags.WOOL))))),
                    new Style("paladin",
                            Map.of(
                                    "iron", new Stats(2, 6, 5, 2, 0),
                                    "golden", new Stats(2, 5, 3, 1, 0),
                                    "diamond", new Stats(3, 8, 6, 3, 0),
                                    "netherite", new Stats(3, 8, 6, 3, 0)),
                            new Stats(2, 6, 5, 2, 0),
                            List.of(Type.CHESTPLATE, Type.LEGGINGS),
                            new CraftingPattern(List.of("PIP", "P P"), List.of("P P", "PIP", "WWW"), List.of("PIP", "P P", "W W"), List.of("P P", "P P"),
                                    Map.of('I', new TemplateIngredient(0),'P',new TemplateIngredient(1),'W',new FinalIngredient(()-> Ingredient.of(ItemTags.WOOL))))),
                    new Style("archer",
                            Map.of(
                                    "iron", new Stats(2, 5, 4, 1, 0),
                                    "golden", new Stats(1, 4, 3, 1, 0),
                                    "diamond", new Stats(2, 6, 5, 2, 0),
                                    "netherite", new Stats(2, 6, 5, 2, 0)),
                            new Stats(2, 5, 4, 1, 0),
                            List.of(Type.CHESTPLATE, Type.LEGGINGS),
                            new CraftingPattern(List.of("IPI", "I I"), List.of("P P", "IPI", "WWW"), List.of("IPI", "I I", "W W"), List.of("I I", "P P"),
                                    Map.of('I', new TemplateIngredient(0),'P',new TemplateIngredient(1),'W',new FinalIngredient(()-> Ingredient.of(ItemTags.WOOL))))),
                    new Style("mage",
                            Map.of(
                                    "iron", new Stats(1, 3, 2, 1, 0),
                                    "golden", new Stats(1, 2, 1, 1, 0),
                                    "diamond", new Stats(1, 3, 2, 1, 0),
                                    "netherite", new Stats(1, 3, 2, 1, 0)),
                            new Stats(1, 3, 2, 1, 0),
                            List.of(Type.CHESTPLATE, Type.LEGGINGS, Type.HELMET),
                            new CraftingPattern(List.of("WPW", "I I"), List.of("P P", "IWI", "WWW"), List.of("WPW", "I I", "W W"), List.of("W W", "I I"),
                                    Map.of('I', new TemplateIngredient(0),'P',new TemplateIngredient(1),'W',new FinalIngredient(()-> Ingredient.of(ItemTags.WOOL)))))
            );

    public static final Map<String, List<CustomTieredIngredient>> CUSTOM_INGREDIENTS = Map.of(
            "metal", List.of(
                    new CustomTieredIngredient("plate", "%s_armor_plating")),
            "gem", List.of(
                    new CustomTieredIngredient("cut_gem", "cut_%s"))
    );

    public static final Map<Tier, List<Supplier<Ingredient>>> ARMOR_INGREDIENTS = registerArmorIngredients();
    public static final Map<String, RegistrySupplier<ArmorMaterial>> MATERIALS = Collections.unmodifiableMap(getDefaultMaterials());
    public static final Map<String, ArmorSet> ARMOR_SETS = Collections.unmodifiableMap(buildArmorSets());

    //endregion

    //region methods
    public static void initArmors() {
        ARMOR_MATERIALS.register();
    }

    private static Map<String, ArmorSet> buildArmorSets() {
        Map<String, ArmorSet> armorSets = new LinkedHashMap<>();
        for (Style style : STYLES) {
            for (Tier tier : TIERS) {
                var id = tier.id + "_" + style.id;
                var stats = style.tieredStats.get(tier.id());
                if (stats == null) stats = Stats.getScaledStats(style.fallbackStats, tier.tierScaler);
                armorSets.put(id,
                        registerArmorSet(tier, style,
                                style.dyeablePieces,
                                MATERIALS.get(id),
                                stats));
            }
        }
        return armorSets;
    }

    private static Map<String, RegistrySupplier<ArmorMaterial>> getDefaultMaterials() {
        Map<String, RegistrySupplier<ArmorMaterial>> tempMaterials = new LinkedHashMap<>();

        for (Style style : STYLES)
            for (Tier tier : TIERS) {
                String id = tier.id + "_" + style.id;
                if (tempMaterials.containsKey(id)) {
                    throw new IllegalStateException("Duplicate armor material id: " + id);
                }
                Stats tierStats = style.tieredStats.get(tier.id);
                if (tierStats == null)
                    tierStats = Stats.getScaledStats(style.fallbackStats, tier.tierScaler);
                tempMaterials.put(id,
                        registerArmorMaterial(
                                id, tierStats, tier.enchantability,
                                tier.equipSound, tier.repairIngredient,
                                id + "_armor",
                                tier.toughness, tier.knockbackResistance));
            }
        return tempMaterials;
    }

    private static ArmorSet registerArmorSet(Tier tier, Style style, List<Type> dyeableSlots, RegistrySupplier<ArmorMaterial> material, Stats stats) {
        return new ArmorSet(
                style,
                tier,
                dyeableSlots,
                registerArmorPiece(tier.id + "_" + style.id + "_helmet", material, Type.HELMET, tier, stats.helmet),
                registerArmorPiece(tier.id + "_" + style.id + "_chestplate", material, Type.CHESTPLATE, tier, stats.chestplate),
                registerArmorPiece(tier.id + "_" + style.id + "_leggings", material, Type.LEGGINGS, tier, stats.leggings),
                registerArmorPiece(tier.id + "_" + style.id + "_boots", material, Type.BOOTS, tier, stats.boots)
        );
    }

    private static RegistrySupplier<Item> registerArmorPiece(String name, RegistrySupplier<ArmorMaterial> material, Type armorType, Tier tier, PieceStat pieceStat) {
        return ArmorersDreamItems.registerItem(name, () -> new ArmorersDreamArmorItem(
                material,
                armorType,
                tier.properties.apply(ArmorersDreamItems.baseProperties().durability(armorType.getDurability(tier.durabilityFactor))),
                pieceStat

        ));
    }

    private static RegistrySupplier<ArmorMaterial> registerArmorMaterial(
            String idPath, Stats stats,
            int enchantability, Holder<SoundEvent> equipSound, Supplier<Ingredient> repairIngredient,
            String texturePath, float toughness, float knockbackResistance
    ) {
        return ARMOR_MATERIALS.register(
                ResourceLocation.fromNamespaceAndPath(ArmorersDreamMod.MOD_ID, idPath),
                () -> new ArmorMaterial(
                        stats.getStatDefence(),
                        enchantability,
                        equipSound,
                        repairIngredient,
                        List.of(new ArmorMaterial.Layer(ResourceLocation.fromNamespaceAndPath(ArmorersDreamMod.MOD_ID, texturePath))),
                        toughness,
                        knockbackResistance
                ));
    }


    //TODO change temporary code when I make it in to JSON
    private static List<Tier> getDefaultTiers() {
        Tier iron = new Tier("iron", 1.0f, 15, SoundEvents.ARMOR_EQUIP_IRON, () -> Ingredient.of(Items.IRON_INGOT), "metal", 0.0f, 0.0f, 9, () -> Items.IRON_INGOT, new CraftingRecipe(), Map.of());
        Tier golden = new Tier("golden", 0.7f, 7, SoundEvents.ARMOR_EQUIP_GOLD, () -> Ingredient.of(Items.GOLD_INGOT), "metal", 0.0f, 0.0f, 25, () -> Items.GOLD_INGOT, new CraftingRecipe(), Map.of());
        Tier diamond = new Tier("diamond", 1.3f, 33, SoundEvents.ARMOR_EQUIP_DIAMOND, () -> Ingredient.of(Items.DIAMOND), "gem", 2.0f, 0.0f, 10, () -> Items.DIAMOND, new CraftingRecipe(), Map.of());
        Tier netherite = new Tier("netherite", 1.4f, 37, SoundEvents.ARMOR_EQUIP_NETHERITE, () -> Ingredient.of(Items.NETHERITE_INGOT), "metal", 3.0f, 0.1f, 15, () -> Items.NETHERITE_INGOT,
                new SmithingRecipe(diamond, () -> Ingredient.of(Items.NETHERITE_INGOT), () -> Ingredient.of(Items.NETHERITE_UPGRADE_SMITHING_TEMPLATE)), Map.of(), Item.Properties::fireResistant);

        return List.of(iron, golden, diamond, netherite);
    }

    private static Map<Tier, List<Supplier<Ingredient>>> registerArmorIngredients() {
        Map<Tier, List<Supplier<Ingredient>>> armorMaterials = new HashMap<>();

        for (Tier tier : TIERS) {
            if (tier.armorRecipe().getRecipeType() == RecipeType.SMITH) continue;
            var customIngredients = CUSTOM_INGREDIENTS.get(tier.ingredientType);
            if (customIngredients == null) {
                throw new IllegalStateException("Missing ingredient type: " + tier.ingredientType);
            }
            List<Supplier<Ingredient>> tieredIngredients = new ArrayList<>();
            tieredIngredients.add(tier.repairIngredient);
            for (var customIngredient : customIngredients) {
                String ingId = customIngredient.tierIngredientId.formatted(tier.id);
                RegistrySupplier<Item> item = ArmorersDreamItems.registerItem(ingId, () -> new Item(ArmorersDreamItems.baseProperties()));
                tieredIngredients.add(() -> Ingredient.of(item.get()));
            }
            armorMaterials.put(tier, List.copyOf(tieredIngredients));
        }

        return Map.copyOf(armorMaterials);
    }
    //endregion

    //region records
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

    public record Tier(
            String id,
            float tierScaler,
            int durabilityFactor,
            Holder<SoundEvent> equipSound,
            Supplier<Ingredient> repairIngredient,
            String ingredientType,
            float toughness,
            float knockbackResistance,
            int enchantability,
            Supplier<Item> paletteItem,
            ArmorRecipe armorRecipe,
            Map<Integer, SetBonus> fullSetBonus,
            UnaryOperator<Item.Properties> properties
    ) {
        public Tier(String id, float tierScaler, int durabilityFactor, Holder<SoundEvent> equipSound, Supplier<Ingredient> repairIngredient, String ingredientType, float toughness, float knockbackResistance, int enchantability, Supplier<Item> paletteItem, ArmorRecipe armorRecipe, Map<Integer, SetBonus> setBonus) {
            this(id, tierScaler, durabilityFactor, equipSound, repairIngredient, ingredientType, toughness, knockbackResistance, enchantability, paletteItem, armorRecipe, setBonus, UnaryOperator.identity());
        }
    }

    public record Style(
            String id,
            Map<String, Stats> tieredStats,
            Stats fallbackStats,
            List<Type> dyeablePieces,
            CraftingPattern pattern
    ) {
    }

    public record Effect(
            Holder<MobEffect> effect,
            int duration,
            int amplifier,
            boolean ambient,
            boolean visible,
            boolean showIcon
    ) {
        public Effect {
            Objects.requireNonNull(effect, "effect");
            if (duration < -1) {
                throw new IllegalArgumentException("duration must be >= -1, got " + duration);
            }
            if (amplifier < 0) {
                throw new IllegalArgumentException("amplifier must be >= 0, got " + amplifier);
            }
        }

        @SuppressWarnings("unused")
        public Effect(Holder<MobEffect> effect, int duration, int amplifier) {
            this(effect, duration, amplifier, false, false, true);
        }

        public MobEffectInstance getInstance() {
            return new MobEffectInstance(effect, duration, amplifier, ambient, visible, showIcon);
        }
    }

    public record ExtraStat(
            ResourceLocation id,
            double value,
            AttributeModifier.Operation operation
    ) {

        public ExtraStat {
            Objects.requireNonNull(id, "id");
            Objects.requireNonNull(operation, "operation");
        }
        public Optional<Holder<Attribute>> loadAttributeFromId(){
            if (id == null)
                return Optional.empty();
            ResourceKey<Attribute> key = ResourceKey.create(Registries.ATTRIBUTE, id);
            return BuiltInRegistries.ATTRIBUTE.getHolder(key).map(ref -> ref);
        }
    }

    public record PieceStat(
            int defence,
            List<ExtraStat> extraStats,
            List<Effect> effects
    ) {
        public PieceStat(int defence) {
            this(defence, null, null);
        }

        public PieceStat {
            extraStats = extraStats == null ? List.of() : List.copyOf(extraStats);
            effects = effects == null ? List.of() : List.copyOf(effects);
        }
    }

    public record Stats(
            PieceStat helmet,
            PieceStat chestplate,
            PieceStat leggings,
            PieceStat boots,
            PieceStat body
    ) {
        public Stats(int helmet, int chestplate, int leggings, int boots, int body) {
            this(
                    new PieceStat(helmet),
                    new PieceStat(chestplate),
                    new PieceStat(leggings),
                    new PieceStat(boots),
                    new PieceStat(body));
        }

        public Stats {
            Objects.requireNonNull(helmet, "helmet");
            Objects.requireNonNull(chestplate, "chestplate");
            Objects.requireNonNull(leggings, "leggings");
            Objects.requireNonNull(boots, "boots");
            Objects.requireNonNull(body, "body");
        }

        public Map<Type, Integer> getStatDefence() {
            EnumMap<Type, Integer> map = Util.make(new EnumMap<>(Type.class), m -> {
                m.put(Type.HELMET, helmet.defence);
                m.put(Type.CHESTPLATE, chestplate.defence);
                m.put(Type.LEGGINGS, leggings.defence);
                m.put(Type.BOOTS, boots.defence);
                m.put(Type.BODY, body.defence);
            });
            return unmodifiableMap(map);
        }

        public static Stats getScaledStats(Stats stats, double tierScalar) {
            return new Stats(
                    new PieceStat((int) Math.floor(stats.helmet.defence * tierScalar), stats.helmet.extraStats, stats.helmet.effects),
                    new PieceStat((int) Math.floor(stats.chestplate.defence * tierScalar), stats.chestplate.extraStats, stats.chestplate.effects),
                    new PieceStat((int) Math.floor(stats.leggings.defence * tierScalar), stats.leggings.extraStats, stats.leggings.effects),
                    new PieceStat((int) Math.floor(stats.boots.defence * tierScalar), stats.boots.extraStats, stats.boots.effects),
                    new PieceStat((int) Math.floor(stats.body.defence * tierScalar), stats.body.extraStats, stats.body.effects)
            );
        }
    }

    public record SetBonus(
            List<ExtraStat> setStats,
            List<Effect> setEffects
    ) {
        public SetBonus {
            setStats = setStats == null ? List.of() : List.copyOf(setStats);
            setEffects = setEffects == null ? List.of() : List.copyOf(setEffects);
        }
    }

    public record CraftingPattern(
            List<String> helmetRecipe, List<String> chestplateRecipe,
            List<String> leggingsRecipe, List<String> bootsRecipe,
            Map<Character, CraftingIngredient> ingredients
    ) {
        public Map<Character, Supplier<Ingredient>> getTieredIngredients(Tier tier) {
            Map<Character, Supplier<Ingredient>> ingredientMap = new HashMap<>();
            for (Character c : ingredients.keySet()) {
                var ingredient = ingredients.get(c);
                switch (ingredient.getIngredientRole()) {
                    case TEMPLATE -> {
                        var tieredIngredients = ARMOR_INGREDIENTS.get(tier);
                        ingredientMap.put(c, tieredIngredients.get(((TemplateIngredient) ingredient).tierIngredient));
                    }
                    case INGREDIENT -> ingredientMap.put(c, ((FinalIngredient) ingredient).ingredient);
                }
            }
            return Map.copyOf(ingredientMap);
        }
    }

    public sealed interface ArmorRecipe permits CraftingRecipe, SmithingRecipe {
        RecipeType getRecipeType();
    }

    public record CraftingRecipe() implements ArmorRecipe {
        @Override
        public RecipeType getRecipeType() {
            return RecipeType.CRAFT;
        }
    }

    public record SmithingRecipe(Tier baseTier, Supplier<Ingredient> additionalIngredient,
                                 Supplier<Ingredient> template)
            implements ArmorRecipe {
        @Override
        public RecipeType getRecipeType() {
            return RecipeType.SMITH;
        }
    }

    public record CustomTieredIngredient(String tierIngredient, String tierIngredientId) {
    }

    public sealed interface CraftingIngredient permits FinalIngredient, TemplateIngredient {
        IngredientRole getIngredientRole();
    }

    public record FinalIngredient(Supplier<Ingredient> ingredient) implements CraftingIngredient {
        @Override
        public IngredientRole getIngredientRole() {
            return IngredientRole.INGREDIENT;
        }
    }

    public record TemplateIngredient(int tierIngredient) implements CraftingIngredient {
        @Override
        public IngredientRole getIngredientRole() {
            return IngredientRole.TEMPLATE;
        }
    }

    public enum RecipeType {CRAFT, SMITH}

    public enum IngredientRole {TEMPLATE, INGREDIENT}
    //endregion

}