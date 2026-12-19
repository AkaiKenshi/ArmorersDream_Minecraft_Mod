package com.akaikenshi.fabric.client;

import com.akaikenshi.client.ArmorersDreamClient;
import net.fabricmc.api.ClientModInitializer;

public final class ArmorersDreamModFabricClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        ArmorersDreamClient.init();
        ArmorersDreamClient.registerArmorSetsModel();
    }
}
