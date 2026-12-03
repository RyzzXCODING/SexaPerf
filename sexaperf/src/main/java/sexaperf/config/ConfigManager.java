package sexaperf.config;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonParseException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.IOException;
import java.nio.file.*;

/**
 * Manages loading, saving, and reloading of SexaPerf configuration.
 *
 * Configuration is stored at {@code config/sexaperf.json} using a simple versioned JSON
 * format with Gson for serialization.
 *
 * <p>Thread-safe: all read/write operations are synchronized. Config is loaded once at
 * initialization and saved automatically on change or when leaving the config screen.
 * Missing or corrupted config files are handled safely by reverting to defaults.
 */
public class ConfigManager {

    private static final Logger LOGGER = LoggerFactory.getLogger("sexaperf");
    private static final Path CONFIG_DIR = Path.of("config");
    private static final Path CONFIG_FILE = CONFIG_DIR.resolve("sexaperf.json");
    private static final int CONFIG_VERSION = 1;

    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();

    private static SexaPerfConfigData config = new SexaPerfConfigData();
    private static boolean loaded = false;

    private ConfigManager() {
    }

    /**
     * Initializes the configuration, loading from disk if present.
     * Call this during client initialization.
     */
    public static void init() {
        try {
            load();
            loaded = true;
            LOGGER.info("SexaPerf configuration initialized (config/sexaperf.json)");
        } catch (Throwable t) {
            // Config initialization must never crash the game.
            LOGGER.error("Failed to initialize SexaPerf configuration", t);
            config = new SexaPerfConfigData();
            loaded = false;
        }
    }

    /**
     * Returns whether the configuration is loaded and ready.
     */
    public static boolean isLoaded() {
        return loaded;
    }

    /**
     * Returns the current config data instance.
     */
    public static SexaPerfConfigData get() {
        return config;
    }

    /**
     * Loads configuration from disk. If the file is missing or corrupted, defaults are used.
     */
    public static synchronized void load() {
        try {
            if (!Files.exists(CONFIG_FILE)) {
                LOGGER.info("No existing SexaPerf config found, using defaults");
                config = new SexaPerfConfigData();
                save();
                return;
            }

            String json = Files.readString(CONFIG_FILE);
            SexaPerfConfigData loaded = GSON.fromJson(json, SexaPerfConfigData.class);

            if (loaded == null) {
                LOGGER.warn("SexaPerf config is empty, using defaults");
                config = new SexaPerfConfigData();
                return;
            }

            config = loaded;
            config.configVersion = CONFIG_VERSION;

            validateConfig();

            LOGGER.info("SexaPerf configuration loaded from config/sexaperf.json");
        } catch (JsonParseException e) {
            LOGGER.warn("SexaPerf config is corrupted, reverting to defaults", e);
            config = new SexaPerfConfigData();
        } catch (Throwable t) {
            LOGGER.error("Failed to load SexaPerf configuration", t);
            config = new SexaPerfConfigData();
        }
    }

    /**
     * Saves the current configuration to disk. Safe to call from any thread.
     */
    public static synchronized void save() {
        try {
            Files.createDirectories(CONFIG_DIR);
            String json = GSON.toJson(config);
            Files.writeString(CONFIG_FILE, json);
        } catch (Throwable t) {
            LOGGER.error("Failed to save SexaPerf configuration", t);
        }
    }

    /**
     * Reloads the configuration from disk. Reverts to defaults if the file is missing
     * or corrupted.
     */
    public static synchronized void reload() {
        load();
    }

    /**
     * Resets all configuration values to their defaults and saves.
     */
    public static synchronized void resetToDefaults() {
        config = new SexaPerfConfigData();
        save();
        LOGGER.info("SexaPerf configuration reset to defaults");
    }

    /**
     * Marks a setting as changed and triggers an auto-save.
     */
    public static void markChanged() {
        save();
    }

    /**
     * Validates configuration values, correcting any invalid ones.
     */
    private static void validateConfig() {
        boolean changed = false;

        if (config.configVersion <= 0) {
            config.configVersion = CONFIG_VERSION;
            changed = true;
        }

        if (config.irisVersion == null) {
            config.irisVersion = "Not detected";
            changed = true;
        }
        if (config.compatMode == null) {
            config.compatMode = "Vanilla";
            changed = true;
        }
        if (config.compatibilityWarnings == null) {
            config.compatibilityWarnings = "None";
            changed = true;
        }

        if (changed) {
            save();
        }
    }
}
