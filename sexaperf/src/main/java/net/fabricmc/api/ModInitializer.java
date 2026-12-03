package net.fabricmc.api;

/**
 * Compile-time shim for the Fabric API initializer interface.
 *
 * SexaPerf does NOT bundle Fabric API. This shim exists only so the mod compiles
 * without resolving fabric-api from a Maven repository. It is EXCLUDED from the
 * shipped JAR (see build.gradle.kts); at runtime the real Fabric API class loaded
 * from the fabric-api mod is used instead. fabric-api is declared as a dependency
 * in fabric.mod.json and must be installed alongside SexaPerf.
 */
public interface ModInitializer {
    void onInitialize();
}
