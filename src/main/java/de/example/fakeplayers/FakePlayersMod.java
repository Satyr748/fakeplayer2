package de.example.fakeplayers;

import net.fabricmc.api.ModInitializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class FakePlayersMod implements ModInitializer {
    public static final String MOD_ID = "fakeplayers";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    @Override
    public void onInitialize() {
        LOGGER.info("FakePlayers addon initialized. Passive 200-player implementation is not yet included.");
    }
}
