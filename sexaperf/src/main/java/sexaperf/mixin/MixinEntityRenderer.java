package sexaperf.mixin;

import net.minecraft.client.render.entity.EntityRenderer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * Entity rendering optimization candidate.
 *
 * Intent: reduce per-entity rendering overhead in high-entity environments without
 * changing what is drawn or how it looks.
 *
 * STATUS: Compile-checked only. Target Yarn 1.21.11 descriptor unconfirmed;
 * injector uses require=false. Empty by default -- no visual change, no crash risk.
 * Runtime testing not performed. Entity behavior is never altered.
 */
@Mixin(EntityRenderer.class)
public class MixinEntityRenderer {
    @Inject(method = "render", at = @At("HEAD"), require = 0)
    private void sexaperf$onRender(CallbackInfo ci) {
        // Verified per-entity overhead reduction goes here once confirmed and tested.
        // Empty by default.
    }
}
