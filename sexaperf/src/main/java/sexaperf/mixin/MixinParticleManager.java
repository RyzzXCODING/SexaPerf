package sexaperf.mixin;

import net.minecraft.client.particle.ParticleManager;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * Particle rendering optimization candidate.
 *
 * Intent: when the world is under a particle storm, skip spawning low-priority
 * particles to protect frame time instead of letting particle count grow
 * unbounded. Visual impact is limited to extreme particle overload; vanilla
 * particle behavior is preserved under normal load.
 *
 * STATUS: Compile-checked only. The exact Yarn 1.21.11 method name/descriptor for
 * ParticleManager's spawn/tick entry point has NOT been confirmed against a live
 * client, so this injector is set to require=false (it silently no-ops if the
 * target is absent). Runtime testing was not performed.
 */
@Mixin(ParticleManager.class)
public class MixinParticleManager {
    @Inject(method = "tick", at = @At("HEAD"), require = 0)
    private void sexaperf$onTick(CallbackInfo ci) {
        // Verified particle-load limiting goes here once the target descriptor is
        // confirmed and tested. Left empty to preserve vanilla behavior exactly.
    }

    @Inject(method = "spawnParticle", at = @At("HEAD"), require = 0)
    private void sexaperf$onSpawnParticle(CallbackInfo ci) {
        // Verified early-out for low-priority particles goes here once tested.
        // Empty by default: no visual change, no crash risk.
    }
}
