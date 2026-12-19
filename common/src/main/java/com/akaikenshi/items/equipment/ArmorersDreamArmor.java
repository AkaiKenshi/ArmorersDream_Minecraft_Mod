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
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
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

import static java.util.Collections.unmodifiableMap;

public class ArmorersDreamArmor {

    //region variable declarations
    private static final DeferredRegister<ArmorMaterial> ARMOR_MATERIALS =
            DeferredRegister.create(ArmorersDreamMod.MOD_ID, Registries.ARMOR_MATERIAL);

    //TODO change this code to accept JSON
    public  static final List<Tier> TIERS =
            List.of(new Tier("iron", 1.0f, 15,SoundEvents.ARMOR_EQUIP_IRON, () -> Ingredient.of(Items.IRON_INGOT), 0.0f, 0.0f, 9, () -> Items.IRON_INGOT, Map.of()),
                    new Tier("golden", 0.7f, 7,SoundEvents.ARMOR_EQUIP_GOLD, () -> Ingredient.of(Items.GOLD_INGOT), 0.0f, 0.0f, 25, () -> Items.GOLD_INGOT, Map.of()),
                    new Tier("diamond", 1.3f, 33,SoundEvents.ARMOR_EQUIP_DIAMOND, () -> Ingredient.of(Items.DIAMOND), 2.0f, 0.0f, 10, () -> Items.DIAMOND, Map.of()),
                    new Tier("netherite", 1.4f, 37,SoundEvents.ARMOR_EQUIP_NETHERITE, () -> Ingredient.of(Items.NETHERITE_INGOT), 3.0f, 0.1f, 15, () -> Items.NETHERITE_INGOT, Map.of(), Item.Properties::fireResistant));

    //TODO change this code to accept JSON
    public static final List<Style> STYLES =
            List.of(
                    new Style("knight",
                            Map.of(
                                    "iron", new Stats(2,6,5,2,0),
                                    "golden", new Stats(2,5,3,1,0),
                                    "diamond", new Stats(3,8,5,2,0),
                                    "netherite", new Stats(3,8,6,3,0)),
                            new Stats(2,6,5,2,0),
                            List.of(Type.CHESTPLATE, Type.LEGGINGS)),
                    new Style("paladin",
                            Map.of(
                                    "iron", new Stats(2,6,5,2,0),
                                    "diamond", new Stats(3,8,6,3,0),
                                    "netherite", new Stats(3,8,6,3,0)),
                            new Stats(2,6,5,2,0),
                            List.of(Type.CHESTPLATE, Type.LEGGINGS)),
                    new Style("archer",
                            Map.of(
                                    "iron", new Stats(2,5,4,1,0),
                                    "diamond", new Stats(2,6,5,2,0),
                                    "netherite", new Stats(2,6,5,2,0)),
                            new Stats(2,5,4,1,0),
                            List.of(Type.CHESTPLATE, Type.LEGGINGS)),
                    new Style("mage",
                            Map.of(
                                    "iron", new Stats(1,3,2,1,0),
                                    "diamond", new Stats(1,3,2,1,0),
                                    "netherite", new Stats(1,3,2,1,0)),
                            new Stats(1,3,2,1,0),
                            List.of(Type.CHESTPLATE, Type.LEGGINGS, Type.HELMET)));
    private static final Map<String,RegistrySupplier<ArmorMaterial>> MUTABLE_MATERIALS = getDefaultMaterials();
    public static final Map<String,RegistrySupplier<ArmorMaterial>> MATERIALS = Collections.unmodifiableMap(MUTABLE_MATERIALS);
    private static final Map<String,ArmorSet> MUTABLE_ARMOR_SETS = buildArmorSets();
    public static final Map<String,ArmorSet> ARMOR_SETS = Collections.unmodifiableMap(MUTABLE_ARMOR_SETS);
    //endregion

    //region methods
    public static void initArmors() {
        ARMOR_MATERIALS.register(); }

    private static Map<String, ArmorSet> buildArmorSets() {
        Map<String,ArmorSet> armorSets = new LinkedHashMap<>();
        for(Style style: STYLES){
            for(Tier tier: TIERS) {
                var id = tier.id+"_"+style.id;
                armorSets.put(id,
                        registerArmorSet(tier, style,
                                style.dyeablePieces,
                                MATERIALS.get(id)));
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

    private static ArmorSet registerArmorSet(Tier tier, Style style, List<Type> dyeableSlots, RegistrySupplier<ArmorMaterial> material){
        return  new ArmorSet(
                style,
                tier,
                dyeableSlots,
                registerArmorPiece(tier.id + "_" + style.id + "_helmet", material, Type.HELMET, tier ),
                registerArmorPiece(tier.id + "_" + style.id + "_chestplate", material, Type.CHESTPLATE, tier ),
                registerArmorPiece(tier.id + "_" + style.id + "_leggings", material, Type.LEGGINGS, tier ),
                registerArmorPiece(tier.id + "_" + style.id + "_boots", material, Type.BOOTS, tier )
        );
    }
    private static RegistrySupplier<Item> registerArmorPiece(String name, RegistrySupplier<ArmorMaterial> material, Type armorType, Tier tier){
        return ArmorersDreamItems.registerItem(name, () -> new ArmorItem(
                material,
                armorType,
                tier.properties.apply(ArmorersDreamItems.baseProperties().durability(armorType.getDurability(tier.durabilityFactor)))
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
            float toughness,
            float knockbackResistance,
            int enchantability,
            Supplier<Item> paletteItem,
            Map<Integer, SetBonus> fullSetBonus,
            UnaryOperator<Item.Properties> properties
    ) {
        public Tier(String id, float tierScaler, int durabilityFactor,Holder<SoundEvent> equipSound,
                    Supplier<Ingredient> repairIngredient, float toughness, float knockbackResistance,
                    int enchantability, Supplier<Item> paletteItem, Map<Integer,SetBonus> setBonus) {
            this(id, tierScaler, durabilityFactor, equipSound, repairIngredient,
                    toughness, knockbackResistance, enchantability, paletteItem,setBonus ,UnaryOperator.identity());
        }
    }

    public record Style(
            String id,
            Map<String, Stats> tieredStats,
            Stats fallbackStats,
            List<Type> dyeablePieces
    ) {}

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
        public Effect(Holder<MobEffect> effect, int duration, int amplifier) {
            this(effect, duration, amplifier, false, false, true);
        }
        public static Effect getEffectFromInstance(MobEffectInstance instance){
            return new Effect(
                    instance.getEffect(),
                    instance.getDuration(),
                    instance.getAmplifier(),
                    instance.isAmbient(),
                    instance.isVisible(),
                    instance.showIcon());
        }
        public MobEffectInstance getInstance() {
            return new MobEffectInstance(effect, duration, amplifier, ambient, visible, showIcon);
        }
    }
    public record ExtraStat(
            Holder<Attribute> attribute,
            double value,
            AttributeModifier.Operation operation
    ) {
        public ExtraStat {
            Objects.requireNonNull(attribute, "attribute");
            Objects.requireNonNull(operation, "operation");
        }
    }
    public record PieceStat(
            int defence,
            List<ExtraStat> extraStats,
            List<Effect> effects
    ) {
        public PieceStat(int defence) {
            this(defence, null,null);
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
            EnumMap<Type, Integer> map =  Util.make(new EnumMap<>(Type.class), m -> {
                m.put(Type.HELMET,helmet.defence);
                m.put(Type.CHESTPLATE,chestplate.defence);
                m.put(Type.LEGGINGS, leggings.defence);
                m.put(Type.BOOTS, boots.defence);
                m.put(Type.BODY, body.defence);
            });
            return unmodifiableMap(map);
        }
        public Map<Type, PieceStat> getAllPieceStats() {
            EnumMap<Type, PieceStat> map = Util.make(new EnumMap<>(Type.class), m -> {
                m.put(Type.HELMET, helmet);
                m.put(Type.CHESTPLATE, chestplate);
                m.put(Type.LEGGINGS, leggings);
                m.put(Type.BOOTS, boots);
                m.put(Type.BODY, body);
            });
            return unmodifiableMap(map);
        }
        public static Stats getScaledStats(Stats stats, float tierScalar){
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
    ){
        public SetBonus {
            setStats = setStats == null ? List.of() : List.copyOf(setStats);
            setEffects = setEffects == null ? List.of() : List.copyOf(setEffects);
        }
    }
    //endregion

}