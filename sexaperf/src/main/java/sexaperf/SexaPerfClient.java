package sexaperf;

import net.fabricmc.api.ClientModInitializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import sexaperf.config.ConfigManager;
import sexaperf.config.modmenu.SexaPerfModMenu;
import sexaperf.IrisCompat;

/**
 * SexaPerf client-side entry point.
 *
 * SexaPerf is a client-only performance and rendering optimization mod. It intentionally
 * stays out of the rendering hot path where it cannot be verified, and defers to Iris /
 * Sodium / vanilla behavior whenever shader compatibility is involved.
 *
 * NOTE: Runtime performance measurements (FPS, frame times, Iris/Sodium co-testing) were
 * NOT performed in this session -- no Minecraft test environment with a display is
 * available here. All changes below are compile-checked structural optimizations only.
 * See README.md for the tested-vs-untested breakdown.
 */
public class SexaPerfClient implements ClientModInitializer {
    public static final String MOD_ID = "sexaperf";
    public static final String MOD_NAME = "SexaPerf";
    public static final String VERSION = "1.1.0";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    @Override
    public void onInitialize() {
        // Fabric lifecycle hook (server/common side). SexaPerf is client-only,
        // so nothing is required here.
    }

    @Override
    public void onInitializeClient() {
        // Initialize configuration (loads config/sexaperf.json)
        ConfigManager.init();

        // Detect Iris at runtime
        IrisCompat.detect();

        // Register Mod Menu integration ONLY if Mod Menu is installed.
        // This is optional -- SexaPerf does not depend on Mod Menu and will not
        // crash if it is absent.
        if (SexaPerfModMenu.isModMenuLoaded()) {
            try {
                com.terraformersmc.modmenu.api.ModMenuApiRegistry.register(SexaPerfClient.MOD_ID, new SexaPerfModMenu());
                LOGGER.info("SexaPerf Mod Menu integration registered");
            } catch (Throwable t) {
                LOGGER.warn("Failed to register SexaPerf Mod Menu integration", t);
            }
        } else {
            LOGGER.info("Mod Menu not installed -- SexaPerf runs without Mod Menu integration");
        }

        LOGGER.info("{} v{} initialized on Fabric Loader (client environment)", MOD_NAME, VERSION);

        // Reserved hook: future frame-pacing / chunk-update throttling helpers can be
        // registered here against ClientTickEvents.END_TICK once they are verified.
    }
}
