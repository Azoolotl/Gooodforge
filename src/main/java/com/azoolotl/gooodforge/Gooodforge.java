package com.azoolotl.gooodforge;

import net.fabricmc.api.ModInitializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Temporary project entrypoint.
 * Replace this class with the real Gooodforge initializer when adding the mod source.
 */
public final class Gooodforge implements ModInitializer {
    public static final String MOD_ID = "gooodforge";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    @Override
    public void onInitialize() {
        LOGGER.info("Gooodforge initialized.");
    }
}
