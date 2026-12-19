package com.akaikenshi;

import com.akaikenshi.items.ArmorersDreamDynamicDatagen;
import com.akaikenshi.items.ArmorersDreamItems;
import com.akaikenshi.items.equipment.ArmorersDreamArmor;
import com.akaikenshi.tabs.ArmorersDreamsTab;
import net.mehvahdjukaar.moonlight.api.platform.RegHelper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class ArmorersDreamMod {
    public static final String MOD_ID = "armorers_dream";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    public static void init() {
        LOGGER.info("Initializing Armorers Dream Mod");
        ArmorersDreamsTab.initTabs();
        RegHelper.registerDynamicResourceProvider(new ArmorersDreamDynamicDatagen());
        ArmorersDreamArmor.initArmors();
        ArmorersDreamItems.initItems();
    }
}
