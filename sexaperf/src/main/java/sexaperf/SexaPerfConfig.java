package sexaperf;

/**
 * Read-only, behavior-preserving configuration defaults for SexaPerf.
 *
 * All values default to "off / vanilla-equivalent" so that the mod changes nothing
 * unless an optimization has been verified safe. Nothing here alters textures,
 * lighting, transparency, or shader behavior.
 */
public final class SexaPerfConfig {
    // Whether the particle-load limiter (see MixinParticleManager) is active.
    // Disabled by default until it is verified against a live client.
    public static boolean PARTICLE_LOAD_LIMITER_ENABLED = false;

    // Soft upper bound on active particles before low-priority spawns are skipped.
    // Only takes effect when PARTICLE_LOAD_LIMITER_ENABLED is true.
    public static int PARTICLE_MAX_ACTIVE = 4000;

    // Whether chunk mesh rebuild deduplication is active (see MixinChunkRenderer).
    public static boolean CHUNK_REBUILD_DEDUP_ENABLED = false;

    private SexaPerfConfig() {
    }

    public static void load() {
        // No external config file is read in this release. Values stay at their
        // safe defaults. Add a TOML/JSON config here once a config screen is verified.
        LOGGER_CONFIGURED = true;
    }

    static boolean LOGGER_CONFIGURED = false;
}
