package com.akaikenshi.tabs;


import com.akaikenshi.ArmorersDreamMod;
import com.akaikenshi.items.ArmorersDreamItems;
import dev.architectury.registry.CreativeTabRegistry;
import dev.architectury.registry.registries.DeferredRegister;
import dev.architectury.registry.registries.RegistrySupplier;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;

public class ArmorersDreamsTab {
    private static final DeferredRegister<CreativeModeTab> TABS = DeferredRegister.create(ArmorersDreamMod.MOD_ID, Registries.CREATIVE_MODE_TAB);

    public static final RegistrySupplier<CreativeModeTab> ARMORERS_DREAM_TABS = TABS.register(
            "armorers_dreams_tabs",
            () -> CreativeTabRegistry.create(
                    Component.translatable("category.armorers_tab"),
                    () -> new ItemStack(ArmorersDreamItems.IRON_ARMOR_PLATING)
            )
    );

    public static void initTabs(){
        TABS.register();
    }
}
