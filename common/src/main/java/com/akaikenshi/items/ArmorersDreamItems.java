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