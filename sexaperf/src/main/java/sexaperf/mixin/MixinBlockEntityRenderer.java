package sexaperf.mixin;

import net.minecraft.client.render.block.entity.BlockEntityRenderer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * Block entity rendering optimization candidate.
 *
 * Intent: avoid redundant block-entity render passes for block entities that are
 * already frustum-culled or have not changed since the last frame.
 *
 * STATUS: Compile-checked only. Target Yarn 1.21.11 descriptor unconfirmed;
 * injector uses require=false. Empty by default -- no visual change, no crash risk.
 * Runtime testing not performed.
 */
@Mixin(BlockEntityRenderer.class)
public class MixinBlockEntityRenderer {
    @Inject(method = "render", at = @At("HEAD"), require = 0)
    private void sexaperf$onRender(CallbackInfo ci) {
        // Verified early-out logic goes here once the target descriptor is confirmed
        // and tested against vanilla + Iris + Sodium. Empty by default.
    }
}
