package com.terraformersmc.modmenu.api;

import java.util.HashMap;
import java.util.Map;

/**
 * Shim for the Fabric Mod Menu API registry.
 *
 * This shim exists only so SexaPerf compiles without requiring Mod Menu as a compile-time
 * dependency. It is EXCLUDED from the shipped JAR. At runtime, if the real Mod Menu mod is
 * installed, Fabric Loader remaps its classes and this shim is not loaded.
 */
public class ModMenuApiRegistry {

    private static final Map<String, ModMenuApi> APIS = new HashMap<>();

    private ModMenuApiRegistry() {
    }

    /**
     * Registers a ModMenuApi for a mod.
     */
    public static void register(String modId, ModMenuApi api) {
        APIS.put(modId, api);
    }

    /**
     * Unregisters a ModMenuApi for a mod.
     */
    public static void unregister(String modId) {
        APIS.remove(modId);
    }

    /**
     * Gets the registered ModMenuApi for a mod, or null if none.
     */
    public static ModMenuApi get(String modId) {
        return APIS.get(modId);
    }
}
