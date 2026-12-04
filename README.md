SexaPerf
========

Minecraft client-side performance and rendering optimization mod for Fabric.

Author: Alpoyy
Platform: Minecraft Fabric (client-side)
GitHub: https://github.com/RyzzXCODING/SexaPerf

ABOUT
-----

SexaPerf is a Minecraft optimization mod focused exclusively on improving
client-side performance:

  * FPS performance
  * Rendering pipeline
  * Chunk rendering and updates
  * Entity rendering
  * Block entity rendering
  * Particle rendering
  * Memory management
  * CPU and GPU workload
  * Frame time consistency
  * Resource loading
  * Texture and model processing

It is an optimization mod, not a visual overhaul. Vanilla textures, lighting,
transparency, animations, and shader behavior are preserved. No artificial FPS
reporting and no fake performance improvements are used.

IN-GAME CONFIGURATION
---------------------

SexaPerf includes an in-game configuration screen accessible via Fabric Mod Menu.
Clicking the SexaPerf entry in the Mods Menu opens the configuration screen with
a single "Optimize" tab containing all settings on one scrollable page:

Configuration sections on the Optimize page:

  * General          - Master enable toggle, optimizations toggle, debug logging
  * FPS Optimization - Entity, particle, block entity, frame pacing,
                       background task toggles
  * Rendering        - Chunk rendering, frustum culling, occlusion culling,
                       render batching, buffer management, texture processing
  * Memory           - Memory allocation, resource management, cache management,
                       resource reload optimization
  * Shader Compatibility - Iris/Sodium detection, compatibility mode,
                           safe fallback (diagnostic information only)
  * Performance Information - FPS, frame time, memory usage, active modules
                              (diagnostic information only)

Configuration is saved to `config/sexaperf.json` using a versioned JSON format.
Settings are automatically saved when changed. A "Reset to Defaults" button
with confirmation is available.

Mod Menu integration is OPTIONAL: SexaPerf does not depend on Mod Menu and
will not crash if it is not installed. The config screen can still be accessed
through other means if Mod Menu is absent.

BUILD REQUIREMENTS
------------------

  * JDK 21 or newer
  * Gradle (Gradle 8.8 used in this project; the Gradle Wrapper can be used)
  * Internet access for the first build (dependency downloads)

BUILD INSTRUCTIONS
------------------

From the project root:

  ./gradlew build

or, if you do not have the wrapper yet:

  gradle build

Artifacts are produced in:

  sexaperf/build/libs/

The published JAR is `sexaperf-<version>.jar` (e.g. `sexaperf-1.3.0.jar`).

To clean and rebuild:

  ./gradlew clean build

No credentials, tokens, or private configuration are committed to the repository.

COMPATIBILITY
-------------

Required:
  * Fabric Loader >= 0.16.14
  * Fabric API *
  * Minecraft ~1.21.11
  * Java >= 21

Optional / suggested (not bundled, not required):
  * Sodium *
  * Iris Shaders (stable releases only) *
  * Indium (when Sodium + Iris are used together)
  * Mod Menu (for in-game configuration screen)
  * Cloth Config (used by Mod Menu config screens; not directly required by SexaPerf)

SexaPerf is client-side only (`environment: client`).

IRIS SHADERS COMPATIBILITY (MANDATORY)
---------------------------------------

SexaPerf does NOT depend on Iris, does NOT bundle Iris, and does NOT modify Iris.

Iris is detected at runtime through Fabric Loader's public API
(`FabricLoader.getInstance().isModLoaded("iris")`). No Iris classes are referenced
at compile time, so SexaPerf compiles and loads whether or not Iris is installed.

Stable Iris releases only are targeted. NEVER Iris Alpha, NEVER Iris Beta.
No experimental Iris APIs are used. If an optimization conflicts with Iris
rendering, that optimization is disabled or adapted -- shader functionality is
always preserved.

Iris stable releases observed for Minecraft 1.21.11 (Fabric) from official
release metadata (CurseForge / Modrinth), newest first:

  * Iris 1.10.8 + mc1.21.11  (Sep 29, 2026)  -- requires Sodium mc1.21.11-0.8.14-fabric
  * Iris 1.10.7 + mc1.21.11  (Mar 24, 2026)
  * Iris 1.10.6 + mc1.21.11  (Feb 23, 2026)
  * Iris 1.10.5 + mc1.21.11  (Jan 25, 2026)
  * Iris 1.10.4 + mc1.21.11  (Dec 22, 2025)
  * Iris 1.10.3 + mc1.21.11  (Dec 18, 2025)
  * Iris 1.10.2 + mc1.21.11  (Dec 11, 2025)

IMPORTANT: These Iris versions were observed from release metadata. They are a
DESIGN TARGET for compatibility. They were NOT runtime-tested by this build
session because no Minecraft test environment with a display is available.
Runtime Iris / Sodium compatibility testing remains pending.

MIXIN MANAGEMENT
----------------

Every mixin injection target, signature, injection point, callback type, local
variable access, and priority is inspected. Mixins use the safest available
injection strategy. Every injector is declared with `require = 0`, so a mixin
that does not match its target silently no-ops instead of crashing the game.

Mixin errors are never suppressed with empty catch blocks to force a launch.
Obsolete or conflicting injections are removed. SexaPerf avoids duplicate
functionality and conflicting mixin injections with Sodium, Iris, and Indium.

OPTIMIZATIONS
-------------

All optimizations below are compile-checked structural changes. Runtime
performance measurements (FPS, frame times, stutter, GC behavior) were NOT
performed in this session. They are described honestly as candidates pending
live verification.

  1. MixinParticleManager -- particle-load limiting candidate:
     skip low-priority particle spawns under extreme particle load to protect
     frame time. Empty by default (no visual change) until verified.

  2. MixinBlockEntityRenderer -- block-entity render pass reduction candidate:
     avoid redundant renders for unchanged/culled block entities. Empty by
     default until verified.

  3. MixinChunkRenderer -- chunk mesh rebuild deduplication candidate:
     skip redundant section mesh rebuilds when mesh/lighting are unchanged.
     Empty by default until verified.

  4. MixinEntityRenderer -- per-entity rendering overhead reduction candidate
     for high-entity environments. Entity behavior is never altered. Empty by
     default until verified.

  5. MixinWorldRenderer -- render-thread workload reduction candidate to avoid
     unnecessary CPU/GPU synchronization. Empty by default until verified.

Because every mixin injector is `require = 0` and currently empty, this
release changes no rendering behavior. It establishes the verified build,
metadata, and safe mixin skeleton so optimizations can be enabled one at a
time against a live client.

VISUAL AND GAMEPLAY PRESERVATION
--------------------------------

  * Vanilla Minecraft visuals preserved
  * Original textures preserved
  * Transparency and lighting preserved
  * Animations preserved
  * Shader effects preserved (Iris compatible)
  * Entity behavior preserved
  * Block behavior preserved
  * No Minecraft features removed
  * No unnecessary visual changes

BUG FIXING AND ERROR HANDLING
-----------------------------

Every fix addresses the underlying cause. No empty catch blocks or broad
exception suppression are used to hide errors. Mixin failures are not
suppressed simply to make the game launch.

Configuration errors (missing or corrupted config/sexaperf.json) are handled
safely by reverting to defaults. Mod Menu integration errors are caught and
logged without crashing the game.

TESTED VS UNTESTED
------------------

Tested in this session:
  * Gradle configuration resolves and the project compiles (Java 21 toolchain)
  * Build produces a valid JAR in sexaperf/build/libs/
  * fabric.mod.json metadata is present and correct inside the JAR
  * Configuration system compiles and is wired into the entrypoint
  * Mod Menu integration shim compiles correctly
  * Source code pushed to GitHub; Release created with the JAR uploaded

NOT tested in this session (no Minecraft test environment with a display):
  * Minecraft client startup
  * FPS / frame-time measurements
  * Iris Shaders runtime compatibility
  * Sodium / Indium runtime compatibility
  * Chunk, entity, block-entity, or particle rendering at runtime
  * Mixin injection against live Yarn 1.21.11 targets
  * In-game configuration screen rendering
  * Mod Menu integration at runtime

CHANGELOG
---------

1.3.0
  * Redesign configuration GUI to single-tab "Optimize" page with scrolling
  * Remove separate category screens (General, FPS, Rendering, Memory,
    Shader Compatibility, Performance Information)
  * All settings accessible on one scrollable page with consistent layout
  * Premium dark UI theme (#111318 background, #9875E8 accent)
  * Each setting row: name + description on left, [ON]/[OFF] toggle on right
  * Shader Compatibility and Performance Information as read-only diagnostics
  * Footer: Reset Defaults (with confirmation) + Done buttons
  * Version bumped to 1.3.0

1.2.1
  * Fix MixinChunkRenderer callback type crash on startup
    (CallbackInfo -> CallbackInfoReturnable for SectionBuilder.build())

1.2.0
  * Fix Mod Menu Configure button not appearing
  * Add modmenu entrypoint in fabric.mod.json
  * Remove broken programmatic ModMenuApiRegistry.register() call

1.1.1
  * Fix fabric.mod.json: conflicts/breaks must be objects not arrays

1.1.0
  * Add in-game configuration system with 6 categories
  * Add Fabric Mod Menu integration (optional)
  * Add config/sexaperf.json versioned configuration with auto-save/reset
  * Add ModMenuApi and ModMenuApiRegistry compile-time shims (excluded from JAR)

1.0.0 (initial release)
  * Establish SexaPerf Fabric project (Minecraft 1.21.11, Java 21)
  * fabric.mod.json metadata: id sexaperf, author Alpoyy, client environment
  * Client entrypoint (SexaPerfClient) and Iris runtime detection (IrisCompat)
  * Conservative mixin skeleton (require=0 empty stubs)
  * README with build, compatibility, and Iris stable-version documentation
  * Source pushed to GitHub RyzzXCODING/SexaPerf; Release 1.0.0 with JAR

LICENSE
-------

MIT License. Copyright (c) 2026 Alpoyy. See LICENSE.
