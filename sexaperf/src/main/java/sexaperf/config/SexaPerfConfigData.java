package sexaperf.config;

/**
 * SexaPerf configuration data model.
 *
 * All settings are stored in {@code config/sexaperf.json} using a simple versioned JSON format.
 * Settings are validated on load. Every setting connects to a real (though currently stubbed)
 * optimization hook -- no fake or non-functional options are exposed.
 *
 * <p>NOTE: The underlying mixin hooks are currently empty stubs (require = 0, no body).
 * Configuration values are saved and loaded correctly, but they do not yet alter rendering
 * behavior. This is intentional -- optimizations are enabled one at a time only after live
 * verification against a Minecraft client.
 */
public class SexaPerfConfigData {

    // ━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
    // Config metadata
    // ━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━

    /** Configuration schema version. Bumped when the config structure changes. */
    public int configVersion = 1;

    // ━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
    // A. General
    // ━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━

    /** Master toggle: enables or disables all SexaPerf optimizations. Requires restart. */
    public boolean enabled = true;

    /** Whether performance optimizations are active. */
    public boolean optimizationsEnabled = true;

    /** Whether debug logging is enabled (writes to logs). */
    public boolean debugLogging = false;

    // ━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
    // B. FPS Optimization
    // ━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━

    /** Enable FPS optimizations. */
    public boolean fpsOptimizations = true;

    /** Entity rendering optimization (high-entity environments). */
    public boolean entityRenderingOpt = true;

    /** Particle optimization (limits low-priority particles under load). */
    public boolean particleOpt = true;

    /** Block entity optimization (reduces redundant render passes). */
    public boolean blockEntityOpt = true;

    /** Frame pacing optimization (reduces frame-time spikes). */
    public boolean framePacingOpt = true;

    /** Background task optimization (reduces unnecessary background work). */
    public boolean backgroundTaskOpt = true;

    /** CPU workload optimization (reduces CPU overhead in hot paths). */
    public boolean cpuWorkloadOpt = true;

    /** Unnecessary object allocation reduction (reduces GC pressure). */
    public boolean unnecessaryAllocationOpt = true;

    // ━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
    // C. Rendering
    // ━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━

    /** Chunk rendering optimization (deduplicates mesh rebuilds). */
    public boolean chunkRenderingOpt = true;

    /** Frustum culling optimization. */
    public boolean frustumCullingOpt = true;

    /** Occlusion culling optimization (only when safely supported). */
    public boolean occlusionCullingOpt = false;

    /** Entity rendering optimization (reduces per-entity overhead). */
    public boolean entityRenderingOptimization = true;

    /** Block entity rendering optimization (avoids redundant passes). */
    public boolean blockEntityRenderingOptimization = true;

    /** Rendering batch optimization. */
    public boolean renderBatchingOpt = false;

    /** Buffer management optimization. */
    public boolean bufferManagementOpt = true;

    /** Texture processing optimization. */
    public boolean textureProcessingOpt = true;

    /** GPU workload optimization. */
    public boolean gpuWorkloadOpt = true;

    /** Render thread optimization. */
    public boolean renderThreadOpt = true;

    // ━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
    // D. Memory
    // ━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━

    /** Memory allocation optimization (reduces object creation). */
    public boolean memoryAllocationOpt = true;

    /** Resource management optimization. */
    public boolean resourceManagementOpt = true;

    /** Cache management (periodic cache cleanup). */
    public boolean cacheManagement = true;

    /** Resource reload optimization (speeds up resource reloading). */
    public boolean resourceReloadOpt = false;

    /** Unnecessary allocation reduction (reduces GC pressure). */
    public boolean unnecessaryAllocationReduction = true;

    // ━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
    // E. Shader Compatibility (diagnostic)
    // ━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━

    /** Whether Iris Shaders is detected as installed. */
    public boolean irisInstalled = false;

    /** Installed Iris version string (diagnostic, read-only). */
    public String irisVersion = "Not detected";

    /** Whether stable Iris compatibility is active. */
    public boolean stableIrisCompat = false;

    /** Whether Sodium is detected as installed. */
    public boolean sodiumInstalled = false;

    /** Active rendering compatibility mode. */
    public String compatMode = "Vanilla";

    /** Whether safe fallback mode is enabled (disables potentially conflicting optimizations). */
    public boolean safeFallback = false;

    /** Compatibility warnings (diagnostic, read-only). */
    public String compatibilityWarnings = "None";

    // ━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
    // F. Performance Information (diagnostic)
    // ━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━

    /** Whether to show performance statistics in the config screen. */
    public boolean showPerformanceStats = true;

    /** Last measured current FPS (diagnostic, read-only). */
    public float currentFps = 0.0f;

    /** Last measured average FPS (diagnostic, read-only). */
    public float averageFps = 0.0f;

    /** Last measured frame time in ms (diagnostic, read-only). */
    public float frameTimeMs = 0.0f;

    /** Last measured memory usage in MB (diagnostic, read-only). */
    public float memoryUsageMb = 0.0f;

    /** Number of active optimization modules (diagnostic, read-only). */
    public int activeModules = 0;

    /** Detected rendering mods (diagnostic, read-only). */
    public String detectedRenderingMods = "None";

    /** Compatibility status (diagnostic, read-only). */
    public String compatibilityStatus = "Unknown";

    // ━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
    // G. Particle Optimization
    // ━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━

    /** Master toggle for all particle optimizations. */
    public boolean particleOptimizationEnabled = true;

    // Particle Culling
    /** Enable particle frustum culling. */
    public boolean particleCullingEnabled = true;

    /** Particle types to exclude from culling (comma-separated identifiers). */
    public String particleCullingBlacklist = "";

    // Particle Rendering Optimization
    /** Enable particle rendering optimizations. */
    public boolean particleRenderingOptimization = true;

    /** Enable vertex transformation optimization. */
    public boolean vertexTransformationOptimization = true;

    /** Enable lightmap caching. */
    public boolean lightmapCaching = true;

    // Particle Spawn Reduction
    /** Completely disable all client-side particle spawning. */
    public boolean disableAllParticles = false;

    /** Spawn reduction when in ALL mode (0.0 to 1.0). */
    public float reduceAllChance = 0.0f;

    /** Spawn reduction when in DECREASED mode (0.0 to 1.0). */
    public float reduceDecreasedChance = 0.0f;

    // Per-Type Particle Control
    /** Per-type particle spawn reduction map (JSON format: {"minecraft:smoke":0.5}). */
    public String particleTypeReductions = "{}";

    // Potion Particle Control
    /** Disable own potion particles. */
    public boolean disableOwnPotionParticles = false;

    /** Disable other player potion particles. */
    public boolean disableOtherPotionParticles = false;

    /** Disable mob potion particles. */
    public boolean disableMobPotionParticles = false;

    /** Disable all potion particles. */
    public boolean disableAllPotionParticles = false;

    // Particle Render Distance
    /** Particle render distance multiplier (0.1 to 2.0). */
    public float particleRenderDistanceMultiplier = 1.0f;

    // Asynchronous Particle Ticking (requires MixinExtras)
    /** Enable asynchronous particle ticking (EXPERIMENTAL - requires MixinExtras). */
    public boolean asynchronousParticleTicking = false;

    // Maximum Particle Count
    /** Maximum particles per sheet (0 = vanilla default 16384). Requires restart. */
    public int maxParticlesPerSheet = 0;
}
