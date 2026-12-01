package com.akaikenshi.neoforge.client;

import com.akaikenshi.ArmorersDreamMod;
import com.akaikenshi.client.ArmorersDreamClient;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;

@EventBusSubscriber(modid = ArmorersDreamMod.MOD_ID, value = Dist.CLIENT)
public class ArmorersDreamNeoForgeClient {
    @SubscribeEvent
    public static void onClientSetup(FMLClientSetupEvent event){
        ArmorersDreamClient.init();
    }
}
