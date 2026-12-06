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

import java.util.function.Supplier;
import java.util.function.UnaryOperator;

public class ArmorersDreamItems {
    public static final DeferredRegister<Item> ITEMS = DeferredRegister.create(ArmorersDreamMod.MOD_ID, Registries.ITEM);
    public static final RegistrySupplier<Item> IRON_ARMOR_PLATING =  registerItem("iron_armor_plating", () -> new Item(baseProperties()));
    public static final RegistrySupplier<Item> GOLD_ARMOR_PLATING = registerItem("gold_armor_plating", () -> new Item(baseProperties()));
    public static final RegistrySupplier<Item> CUT_DIAMOND = registerItem("cut_diamond", () -> new Item(baseProperties()));

    public static final ArmorSet IRON_KNIGHT_ARMOR = registerArmorSet("iron_knight_armor", ArmorersDreamArmor.IRON_KNIGHT_ARMOR, 15);
    public static final  ArmorSet GOLDEN_KNIGHT_ARMOR = registerArmorSet("golden_knight_armor", ArmorersDreamArmor.GOLDEN_KNIGHT_ARMOR, 7);
    public static final ArmorSet DIAMOND_KNIGHT_ARMOR = registerArmorSet("diamond_knight_armor", ArmorersDreamArmor.DIAMOND_KNIGHT_ARMOR, 33);
    public static final ArmorSet NETHERITE_KNIGHT_ARMOR = registerArmorSet("netherite_knight_armor", ArmorersDreamArmor.NETHERITE_KNIGHT_ARMOR, 37);

    public static void initItems() {
        ITEMS.register();
    }

    private static ArmorSet registerArmorSet(String baseName, RegistrySupplier<ArmorMaterial> material, int durabilityFactor) {
        return registerArmorSet(baseName, material, durabilityFactor, UnaryOperator.identity());
    }

    private static ArmorSet registerArmorSet(String baseName, RegistrySupplier<ArmorMaterial> material, int durabilityFactor, UnaryOperator<Item.Properties> extraProperties) {
        return new ArmorSet(
                registerArmor(baseName + "_helmet", material, ArmorItem.Type.HELMET, durabilityFactor, extraProperties),
                registerArmor(baseName + "_chestplate", material, ArmorItem.Type.CHESTPLATE, durabilityFactor, extraProperties),
                registerArmor(baseName + "_leggings",material, ArmorItem.Type.LEGGINGS, durabilityFactor, extraProperties),
                registerArmor(baseName + "_boots", material, ArmorItem.Type.BOOTS, durabilityFactor, extraProperties));
    }

    private static RegistrySupplier<Item> registerArmor(String name, RegistrySupplier<ArmorMaterial> armorMaterial, ArmorItem.Type armorType, int durabilityFactor, UnaryOperator<Item.Properties> extraProperties) {
        return registerItem(name, () -> new ArmorItem(armorMaterial, armorType, extraProperties.apply(baseProperties().durability(armorType.getDurability(durabilityFactor)))));
    }

    private static RegistrySupplier<Item> registerArmor(String name, RegistrySupplier<ArmorMaterial> armorMaterial, ArmorItem.Type armorType, int durabilityFactor) {
        return registerArmor(name, armorMaterial, armorType, durabilityFactor, UnaryOperator.identity());
    }

    private static RegistrySupplier<Item> registerItem(String name, Supplier<Item> item) {
        return ITEMS.register(ResourceLocation.fromNamespaceAndPath(ArmorersDreamMod.MOD_ID, name), item);
    }

    private static Item.Properties baseProperties() {
        return new Item.Properties().arch$tab(ArmorerDreamsTab.ARMORERS_DREAM_TABS);
    }
    public record ArmorSet(
            RegistrySupplier<Item> helmet,
            RegistrySupplier<Item> chestplate,
            RegistrySupplier<Item> leggings,
            RegistrySupplier<Item> boots
    ) {}

}
