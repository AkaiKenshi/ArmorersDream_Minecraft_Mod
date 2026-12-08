package com.akaikenshi.fabric;

import com.akaikenshi.fabric.datagen.ArmorersDreamItemModelProvider;
import com.akaikenshi.fabric.datagen.ArmorersDreamRecipeProvider;
import com.akaikenshi.fabric.datagen.ArmorersDreamTagProvider;
import net.fabricmc.fabric.api.datagen.v1.DataGeneratorEntrypoint;
import net.fabricmc.fabric.api.datagen.v1.FabricDataGenerator;

public class ArmorersDreamDataGenerator implements DataGeneratorEntrypoint {
    @Override
    public void onInitializeDataGenerator(FabricDataGenerator fabricDataGenerator) {
        FabricDataGenerator.Pack pack = fabricDataGenerator.createPack();

        pack.addProvider(ArmorersDreamTagProvider::new);
        pack.addProvider(ArmorersDreamItemModelProvider::new);
        pack.addProvider(ArmorersDreamRecipeProvider::new);

    }
}
