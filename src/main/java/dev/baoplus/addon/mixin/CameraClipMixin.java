package dev.baoplus.addon.mixin;

import dev.baoplus.addon.modules.core.CameraClip;
import net.minecraft.client.render.Camera;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/** Bỏ bước thu ngắn camera khi gặp block nếu CameraClip đang bật. */
@Mixin(Camera.class)
public abstract class CameraClipMixin {
    @Inject(method = "clipToSpace(F)F", at = @At("HEAD"), cancellable = true)
    private void baoplus$allowCameraThroughBlocks(float desiredDistance, CallbackInfoReturnable<Float> cir) {
        if (CameraClip.isEnabled()) cir.setReturnValue(desiredDistance);
    }
}
