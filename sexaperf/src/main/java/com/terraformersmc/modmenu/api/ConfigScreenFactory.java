package com.terraformersmc.modmenu.api;

import net.minecraft.client.gui.screen.Screen;

/**
 * Shim for the Fabric Mod Menu ConfigScreenFactory interface.
 */
@FunctionalInterface
public interface ConfigScreenFactory<S extends Screen> {

    S create(Screen parent);
}
