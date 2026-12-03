package com.terraformersmc.modmenu.api;

import net.minecraft.client.gui.screen.Screen;

/**
 * Shim for the Fabric Mod Menu API.
 *
 * This shim exists only so SexaPerf compiles without requiring Mod Menu as a compile-time
 * dependency. It is EXCLUDED from the shipped JAR. At runtime, if the real Mod Menu mod is
 * installed, Fabric Loader remaps its classes and this shim is not loaded. If Mod Menu is
 * not installed, SexaPerf simply does not register a config screen factory.
 */
public interface ModMenuApi {

    /**
     * Returns the config screen factory for this mod, or null if none.
     */
    ConfigScreenFactory<?> getModConfigScreenFactory();

    /**
     * Returns the display name of the mod.
     */
    net.minecraft.text.Text getModName();
}
