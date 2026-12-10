package com.akaikenshi.items;

import com.akaikenshi.ArmorersDreamMod;
import com.akaikenshi.tabs.ArmorersDreamsTab;
import dev.architectury.registry.registries.DeferredRegister;
import dev.architectury.registry.registries.RegistrySupplier;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;

import java.util.function.Supplier;

public class ArmorersDreamItems {
    public static final DeferredRegister<Item> ITEMS = DeferredRegister.create(ArmorersDreamMod.MOD_ID, Registries.ITEM);

    public static final RegistrySupplier<Item> IRON_ARMOR_PLATING = registerItem("iron_armor_plating", () -> new Item(baseProperties()));
    public static final RegistrySupplier<Item> GOLD_ARMOR_PLATING = registerItem("gold_armor_plating", () -> new Item(baseProperties()));
    public static final RegistrySupplier<Item> CUT_DIAMOND = registerItem("cut_diamond", () -> new Item(baseProperties()));

    public static void initItems() {
        ITEMS.register();
    }

    public static RegistrySupplier<Item> registerItem(String name, Supplier<Item> item) {
        return ITEMS.register(ResourceLocation.fromNamespaceAndPath(ArmorersDreamMod.MOD_ID, name), item);
    }

    @SuppressWarnings("UnstableApiUsage")
    public static Item.Properties baseProperties() {
        return new Item.Properties().arch$tab(ArmorersDreamsTab.ARMORERS_DREAM_TABS);
    }
}