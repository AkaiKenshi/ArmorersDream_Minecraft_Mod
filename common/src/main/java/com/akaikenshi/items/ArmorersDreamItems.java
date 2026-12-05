package com.akaikenshi.items;

import com.akaikenshi.ArmorersDreamMod;
import com.akaikenshi.items.equipment.ArmorersDreamArmor;
import com.akaikenshi.tabs.ArmorerDreamsTab;
import dev.architectury.registry.registries.DeferredRegister;
import dev.architectury.registry.registries.RegistrySupplier;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.component.DyedItemColor;

import java.util.function.Supplier;

public class ArmorersDreamItems {
    private static final DeferredRegister<Item> ITEMS = DeferredRegister.create(ArmorersDreamMod.MOD_ID, Registries.ITEM);

    public static RegistrySupplier<Item> IRON_ARMOR_PLATING;
    public static RegistrySupplier<Item> IRON_KNIGHT_ARMOR_HELMET;
    public static RegistrySupplier<Item> IRON_KNIGHT_ARMOR_CHESTPLATE;
    public static RegistrySupplier<Item> IRON_KNIGHT_ARMOR_LEGGINGS;
    public static RegistrySupplier<Item> IRON_KNIGHT_ARMOR_BOOTS;
    public static RegistrySupplier<Item> GOLDEN_KNIGHT_ARMOR_HELMET;
    public static RegistrySupplier<Item> GOLDEN_KNIGHT_ARMOR_CHESTPLATE;
    public static RegistrySupplier<Item> GOLDEN_KNIGHT_ARMOR_LEGGINGS;
    public static RegistrySupplier<Item> GOLDEN_KNIGHT_ARMOR_BOOTS;
    public static RegistrySupplier<Item> DIAMOND_KNIGHT_ARMOR_HELMET;
    public static RegistrySupplier<Item> DIAMOND_KNIGHT_ARMOR_CHESTPLATE;
    public static RegistrySupplier<Item> DIAMOND_KNIGHT_ARMOR_LEGGINGS;
    public static RegistrySupplier<Item> DIAMOND_KNIGHT_ARMOR_BOOTS;
    public static RegistrySupplier<Item> NETHERITE_KNIGHT_ARMOR_HELMET;
    public static RegistrySupplier<Item> NETHERITE_KNIGHT_ARMOR_CHESTPLATE;
    public static RegistrySupplier<Item> NETHERITE_KNIGHT_ARMOR_LEGGINGS;
    public static RegistrySupplier<Item> NETHERITE_KNIGHT_ARMOR_BOOTS;

    public static void initItems() {
        IRON_ARMOR_PLATING = registerItem("iron_armor_plating", () -> new Item(baseProperties().arch$tab(ArmorerDreamsTab.ARMORERS_DREAM_TABS)));

        IRON_KNIGHT_ARMOR_HELMET = registerItem("iron_knight_armor_helmet", () -> new ArmorItem(
                ArmorersDreamArmor.IRON_KNIGHT_ARMOR,
                ArmorItem.Type.HELMET,
                baseProperties()
                        .durability(ArmorItem.Type.HELMET.getDurability(15))
                        .component(DataComponents.DYED_COLOR, new DyedItemColor(0xFFFFFF, false))
                        .arch$tab(ArmorerDreamsTab.ARMORERS_DREAM_TABS)
        ));
        IRON_KNIGHT_ARMOR_CHESTPLATE = registerItem("iron_knight_armor_chestplate", () -> new ArmorItem(
                ArmorersDreamArmor.IRON_KNIGHT_ARMOR,
                ArmorItem.Type.CHESTPLATE,
                baseProperties()
                        .durability(ArmorItem.Type.CHESTPLATE.getDurability(15))
                        .component(DataComponents.DYED_COLOR, new DyedItemColor(0xFFFFFF, false))
                        .arch$tab(ArmorerDreamsTab.ARMORERS_DREAM_TABS)
        ));
        IRON_KNIGHT_ARMOR_LEGGINGS = registerItem("iron_knight_armor_leggings", () -> new ArmorItem(
                ArmorersDreamArmor.IRON_KNIGHT_ARMOR,
                ArmorItem.Type.LEGGINGS,
                baseProperties()
                        .durability(ArmorItem.Type.LEGGINGS.getDurability(15))
                        .component(DataComponents.DYED_COLOR, new DyedItemColor(0xFFFFFF, false))
                        .arch$tab(ArmorerDreamsTab.ARMORERS_DREAM_TABS)
        ));
        IRON_KNIGHT_ARMOR_BOOTS = registerItem("iron_knight_armor_boots", () -> new ArmorItem(
                ArmorersDreamArmor.IRON_KNIGHT_ARMOR,
                ArmorItem.Type.BOOTS,
                baseProperties()
                        .durability(ArmorItem.Type.BOOTS.getDurability(15))
                        .component(DataComponents.DYED_COLOR, new DyedItemColor(0xFFFFFF, false))
                        .arch$tab(ArmorerDreamsTab.ARMORERS_DREAM_TABS)
        ));

        GOLDEN_KNIGHT_ARMOR_HELMET = registerItem("golden_knight_armor_helmet", () -> new ArmorItem(
                ArmorersDreamArmor.GOLDEN_KNIGHT_ARMOR,
                ArmorItem.Type.HELMET,
                baseProperties()
                        .durability(ArmorItem.Type.HELMET.getDurability(7))
                        .component(DataComponents.DYED_COLOR, new DyedItemColor(0xFFFFFF, false))
                        .arch$tab(ArmorerDreamsTab.ARMORERS_DREAM_TABS)
        ));
        GOLDEN_KNIGHT_ARMOR_CHESTPLATE = registerItem("golden_knight_armor_chestplate", () -> new ArmorItem(
                ArmorersDreamArmor.GOLDEN_KNIGHT_ARMOR,
                ArmorItem.Type.CHESTPLATE,
                baseProperties()
                        .durability(ArmorItem.Type.CHESTPLATE.getDurability(7))
                        .component(DataComponents.DYED_COLOR, new DyedItemColor(0xFFFFFF, false))
                        .arch$tab(ArmorerDreamsTab.ARMORERS_DREAM_TABS)
        ));
        GOLDEN_KNIGHT_ARMOR_LEGGINGS = registerItem("golden_knight_armor_leggings", () -> new ArmorItem(
                ArmorersDreamArmor.GOLDEN_KNIGHT_ARMOR,
                ArmorItem.Type.LEGGINGS,
                baseProperties()
                        .durability(ArmorItem.Type.LEGGINGS.getDurability(7))
                        .component(DataComponents.DYED_COLOR, new DyedItemColor(0xFFFFFF, false))
                        .arch$tab(ArmorerDreamsTab.ARMORERS_DREAM_TABS)
        ));
        GOLDEN_KNIGHT_ARMOR_BOOTS = registerItem("golden_knight_armor_boots", () -> new ArmorItem(
                ArmorersDreamArmor.GOLDEN_KNIGHT_ARMOR,
                ArmorItem.Type.BOOTS,
                baseProperties()
                        .durability(ArmorItem.Type.BOOTS.getDurability(7))
                        .component(DataComponents.DYED_COLOR, new DyedItemColor(0xFFFFFF, false))
                        .arch$tab(ArmorerDreamsTab.ARMORERS_DREAM_TABS)
        ));

        DIAMOND_KNIGHT_ARMOR_HELMET = registerItem("diamond_knight_armor_helmet", () -> new ArmorItem(
                ArmorersDreamArmor.DIAMOND_KNIGHT_ARMOR,
                ArmorItem.Type.HELMET,
                baseProperties()
                        .durability(ArmorItem.Type.HELMET.getDurability(33))
                        .component(DataComponents.DYED_COLOR, new DyedItemColor(0xFFFFFF, false))
                        .arch$tab(ArmorerDreamsTab.ARMORERS_DREAM_TABS)
        ));
        DIAMOND_KNIGHT_ARMOR_CHESTPLATE = registerItem("diamond_knight_armor_chestplate", () -> new ArmorItem(
                ArmorersDreamArmor.DIAMOND_KNIGHT_ARMOR,
                ArmorItem.Type.CHESTPLATE,
                baseProperties()
                        .durability(ArmorItem.Type.CHESTPLATE.getDurability(33))
                        .component(DataComponents.DYED_COLOR, new DyedItemColor(0xFFFFFF, false))
                        .arch$tab(ArmorerDreamsTab.ARMORERS_DREAM_TABS)
        ));
        DIAMOND_KNIGHT_ARMOR_LEGGINGS = registerItem("diamond_knight_armor_leggings", () -> new ArmorItem(
                ArmorersDreamArmor.DIAMOND_KNIGHT_ARMOR,
                ArmorItem.Type.LEGGINGS,
                baseProperties()
                        .durability(ArmorItem.Type.LEGGINGS.getDurability(33))
                        .component(DataComponents.DYED_COLOR, new DyedItemColor(0xFFFFFF, false))
                        .arch$tab(ArmorerDreamsTab.ARMORERS_DREAM_TABS)
        ));
        DIAMOND_KNIGHT_ARMOR_BOOTS = registerItem("diamond_knight_armor_boots", () -> new ArmorItem(
                ArmorersDreamArmor.DIAMOND_KNIGHT_ARMOR,
                ArmorItem.Type.BOOTS,
                baseProperties()
                        .durability(ArmorItem.Type.BOOTS.getDurability(33))
                        .component(DataComponents.DYED_COLOR, new DyedItemColor(0xFFFFFF, false))
                        .arch$tab(ArmorerDreamsTab.ARMORERS_DREAM_TABS)
        ));

        NETHERITE_KNIGHT_ARMOR_HELMET = registerItem("netherite_knight_armor_helmet", () -> new ArmorItem(
                ArmorersDreamArmor.NETHERITE_KNIGHT_ARMOR,
                ArmorItem.Type.HELMET,
                baseProperties()
                        .durability(ArmorItem.Type.HELMET.getDurability(37))
                        .fireResistant()
                        .component(DataComponents.DYED_COLOR, new DyedItemColor(0xFFFFFF, false))
                        .arch$tab(ArmorerDreamsTab.ARMORERS_DREAM_TABS)
        ));
        NETHERITE_KNIGHT_ARMOR_CHESTPLATE = registerItem("netherite_knight_armor_chestplate", () -> new ArmorItem(
                ArmorersDreamArmor.NETHERITE_KNIGHT_ARMOR,
                ArmorItem.Type.CHESTPLATE,
                baseProperties()
                        .durability(ArmorItem.Type.CHESTPLATE.getDurability(37))
                        .fireResistant()
                        .component(DataComponents.DYED_COLOR, new DyedItemColor(0xFFFFFF, false))
                        .arch$tab(ArmorerDreamsTab.ARMORERS_DREAM_TABS)
        ));
        NETHERITE_KNIGHT_ARMOR_LEGGINGS = registerItem("netherite_knight_armor_leggings", () -> new ArmorItem(
                ArmorersDreamArmor.NETHERITE_KNIGHT_ARMOR,
                ArmorItem.Type.LEGGINGS,
                baseProperties()
                        .durability(ArmorItem.Type.LEGGINGS.getDurability(37))
                        .fireResistant()
                        .component(DataComponents.DYED_COLOR, new DyedItemColor(0xFFFFFF, false))
                        .arch$tab(ArmorerDreamsTab.ARMORERS_DREAM_TABS)
        ));
        NETHERITE_KNIGHT_ARMOR_BOOTS = registerItem("netherite_knight_armor_boots", () -> new ArmorItem(
                ArmorersDreamArmor.NETHERITE_KNIGHT_ARMOR,
                ArmorItem.Type.BOOTS,
                baseProperties()
                        .durability(ArmorItem.Type.BOOTS.getDurability(37))
                        .fireResistant()
                        .component(DataComponents.DYED_COLOR, new DyedItemColor(0xFFFFFF, false))
                        .arch$tab(ArmorerDreamsTab.ARMORERS_DREAM_TABS)
        ));

        ITEMS.register();
    }

    public static RegistrySupplier<Item> registerItem(String name, Supplier<Item> item) {
        return ITEMS.register(ResourceLocation.fromNamespaceAndPath(ArmorersDreamMod.MOD_ID, name), item);
    }

    public static Item.Properties baseProperties() {
        return new Item.Properties();
    }

}
