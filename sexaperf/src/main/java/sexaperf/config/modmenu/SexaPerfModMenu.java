package sexaperf.config.modmenu;

import com.terraformersmc.modmenu.api.ConfigScreenFactory;
import com.terraformersmc.modmenu.api.ModMenuApi;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.text.Text;
import sexaperf.config.screen.SexaPerfConfigScreen;
import sexaperf.config.ConfigManager;
import sexaperf.SexaPerfClient;
import net.fabricmc.loader.api.FabricLoader;

/**
 * SexaPerf Mod Menu integration.
 *
 * Implements the ModMenuApi shim to add a configuration button for SexaPerf in the Minecraft
 * Mods Menu. Clicking the button opens the SexaPerf configuration screen.
 *
 * <p>This integration is OPTIONAL: SexaPerf does not depend on Mod Menu. The entrypoint only
 * registers this API implementation when Fabric Loader reports Mod Menu as loaded, so the game
 * will not crash if Mod Menu is not installed.
 */
public class SexaPerfModMenu implements ModMenuApi {

    @Override
    public ConfigScreenFactory<?> getModConfigScreenFactory() {
        return parent -> new SexaPerfConfigScreen(parent);
    }

    @Override
    public Text getModName() {
        return Text.literal("SexaPerf");
    }

    /**
     * Checks whether Mod Menu integration should be active.
     * Returns true only if the "modmenu" mod is loaded.
     */
    public static boolean isModMenuLoaded() {
        return FabricLoader.getInstance().isModLoaded("modmenu");
    }
}
