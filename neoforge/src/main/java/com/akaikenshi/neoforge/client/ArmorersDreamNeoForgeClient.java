package com.akaikenshi.neoforge.client;

import com.akaikenshi.ArmorersDreamMod;
import com.akaikenshi.client.ArmorersDreamClient;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;

@Mod(value = ArmorersDreamMod.MOD_ID, dist = Dist.CLIENT)
public class ArmorersDreamNeoForgeClient {

    public ArmorersDreamNeoForgeClient(IEventBus modBus) {
        ArmorersDreamClient.registerDyedColorItem();

        modBus.addListener(ArmorersDreamNeoForgeClient::onClientSetup);
    }

    private static void onClientSetup(FMLClientSetupEvent event) {
        event.enqueueWork(ArmorersDreamClient::registerArmorRenderers);
    }
}
