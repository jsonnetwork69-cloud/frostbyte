package net.frostbyte;

import net.fabricmc.api.ClientModInitializer;
import net.frostbyte.config.FrostByteConfig;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * FrostByte — client-side optimiser.
 * Culling mixins do the real work; this entrypoint only loads the toggles.
 */
public class FrostByteClient implements ClientModInitializer {
	public static final String MOD_ID = "frostbyte";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitializeClient() {
		FrostByteConfig.load();
		LOGGER.info("FrostByte armed. entityCulling={}", FrostByteConfig.entityCulling);
	}
}
