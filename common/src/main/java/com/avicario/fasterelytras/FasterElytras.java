package com.avicario.fasterelytras;

import com.avicario.fasterelytras.config.FlightConfig;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.nio.file.Path;

/**
 * Loader independent entry point. Every loader calls {@link #init(Path)} once, very early,
 * so that the config file ends up in the loader specific config directory.
 */
public final class FasterElytras {
    public static final String MOD_ID = "fasterelytras";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    private FasterElytras() {
    }

    public static void init(Path configDirectory) {
        FlightConfig.init(configDirectory);
        LOGGER.info("Faster Elytras initialised (config directory: {})", configDirectory);
    }
}
