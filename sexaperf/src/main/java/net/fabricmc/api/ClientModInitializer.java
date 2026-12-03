package net.fabricmc.api;

/**
 * Compile-time shim for the Fabric API client initializer interface.
 *
 * See ModInitializer.java for why this shim exists and why it is excluded from
 * the shipped JAR. At runtime the real fabric-api ClientModInitializer is used.
 */
public interface ClientModInitializer extends ModInitializer {
    void onInitializeClient();
}
