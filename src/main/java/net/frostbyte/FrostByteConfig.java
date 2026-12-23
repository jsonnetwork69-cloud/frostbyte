package net.frostbyte.config;

import net.fabricmc.loader.api.FabricLoader;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Properties;

/**
 * FrostByte settings. Written to config/frostbyte.properties on first launch.
 * Every toggle is client-side, no behaviour change, purely visual culling.
 */
public final class FrostByteConfig {
	public static boolean entityCulling = true;

	private static final Path PATH = FabricLoader.getInstance().getConfigDir().resolve("frostbyte.properties");

	private FrostByteConfig() {
	}

	public static void load() {
		Properties props = new Properties();

		if (Files.exists(PATH)) {
			try (var in = Files.newInputStream(PATH)) {
				props.load(in);
			} catch (IOException ignored) {
				// keep defaults, a broken config should never stop the game
			}
		}

		entityCulling = Boolean.parseBoolean(props.getProperty("entityCulling", "true"));
		save(props);
	}

	private static void save(Properties props) {
		props.setProperty("entityCulling", Boolean.toString(entityCulling));

		try {
			Files.createDirectories(PATH.getParent());
			try (var out = Files.newOutputStream(PATH)) {
				props.store(out, "FrostByte client optimisation toggles");
			}
		} catch (IOException ignored) {
		}
	}
}
