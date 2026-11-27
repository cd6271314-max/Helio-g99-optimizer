package com.heliog99.optimizer;

import net.fabricmc.api.ClientModInitializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class HelioG99OptimizerMod implements ClientModInitializer {
    public static final String MOD_ID = "heliog99optimizer";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    @Override
    public void onInitializeClient() {
        LOGGER.info("[HelioG99Optimizer] Mod de optimizacion para Mali-G57 cargado correctamente.");
    }
}
