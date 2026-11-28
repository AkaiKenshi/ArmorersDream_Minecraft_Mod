package com.akaikenshi.items;

import com.akaikenshi.ArmorersDreamMod;
import com.akaikenshi.tabs.ArmorerDreamsTab;
import dev.architectury.registry.registries.DeferredRegister;
import dev.architectury.registry.registries.RegistrySupplier;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;

import java.util.function.Supplier;

public class ArmorersDreamItems {
    private static final DeferredRegister<Item> ITEMS = DeferredRegister.create(ArmorersDreamMod.MOD_ID, Registries.ITEM);

    public static RegistrySupplier<Item> IRON_ARMOR_PLATING;

    public static void initItems() {
        IRON_ARMOR_PLATING = registerItem("iron_armor_plating", () -> new Item(baseProperties().arch$tab(ArmorerDreamsTab.ARMORERS_DREAM_TABS)));

        ITEMS.register();
    }

    public static RegistrySupplier<Item> registerItem(String name, Supplier<Item> item) {
        return ITEMS.register(ResourceLocation.fromNamespaceAndPath(ArmorersDreamMod.MOD_ID, name), item);
    }

    public static Item.Properties baseProperties() {
        return new Item.Properties();
    }

}
