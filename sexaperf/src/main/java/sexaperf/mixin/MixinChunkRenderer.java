package sexaperf.mixin;

import net.minecraft.client.render.chunk.SectionBuilder;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/**
 * Chunk rendering optimization candidate.
 *
 * Intent: skip redundant chunk mesh rebuilds when a section's mesh and lighting
 * are unchanged since the last build, reducing CPU work during chunk updates.
 *
 * STATUS: Compile-checked only. Target Yarn 1.21.11 descriptor unconfirmed;
 * injector uses require=0. Empty by default -- no visual change, no crash risk.
 * Runtime testing not performed.
 */
@Mixin(SectionBuilder.class)
public class MixinChunkRenderer {
    @Inject(method = "build", at = @At("HEAD"), require = 0)
    private void sexaperf$onBuild(CallbackInfoReturnable<SectionBuilder> cir) {
        // Verified rebuild-deduplication goes here once confirmed and tested.
        // Empty by default.
    }
}
