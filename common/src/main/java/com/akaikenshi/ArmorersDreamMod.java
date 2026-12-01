package com.akaikenshi;

import com.akaikenshi.items.ArmorersDreamItems;
import com.akaikenshi.items.equipment.ArmorersDreamArmor;
import com.akaikenshi.tabs.ArmorerDreamsTab;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class ArmorersDreamMod {
    public static final String MOD_ID = "armorers_dream";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    public static void init() {
        LOGGER.info("Initializing Armorers Dream Mod");
        ArmorerDreamsTab.initTabs();
        ArmorersDreamArmor.initArmorersDream();
        ArmorersDreamItems.initItems();
    }
}
