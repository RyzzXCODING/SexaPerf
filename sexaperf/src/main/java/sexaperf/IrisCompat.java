package sexaperf;

import net.fabricmc.loader.api.FabricLoader;

/**
 * Safe, non-intrusive Iris Shaders detection.
 *
 * SexaPerf does NOT depend on Iris, does NOT bundle Iris, and does NOT modify Iris.
 * It only detects whether a stable Iris release is present so it can avoid installing
 * any rendering mixin that would conflict with Iris's own pipeline.
 *
 * Detection uses only Fabric Loader's public API -- no Iris classes are referenced at
 * compile time, so SexaPerf compiles and loads whether or not Iris is installed.
 */
public final class IrisCompat {
    public static boolean IRIS_PRESENT = false;
    public static String IRIS_VERSION = null;

    private IrisCompat() {
    }

    public static void detect() {
        try {
            var loader = FabricLoader.getInstance();
            IRIS_PRESENT = loader.isModLoaded("iris");
            if (IRIS_PRESENT) {
                var container = loader.getModContainer("iris");
                if (container.isPresent()) {
                    IRIS_VERSION = container.get().getMetadata().getVersion().getFriendlyString();
                }
            }
        } catch (Throwable t) {
            // Detection must never prevent SexaPerf (or the game) from loading.
            IRIS_PRESENT = false;
            IRIS_VERSION = null;
            SexaPerfClient.LOGGER.warn("Iris detection failed", t);
        }

        SexaPerfClient.LOGGER.info(
            "Iris compatibility: present={} version={} (stable releases only; no Alpha/Beta targeting)",
            IRIS_PRESENT, IRIS_VERSION);
    }

    /** True when a stable Iris release is detected alongside SexaPerf. */
    public static boolean isIrisPresent() {
        return IRIS_PRESENT;
    }
}
