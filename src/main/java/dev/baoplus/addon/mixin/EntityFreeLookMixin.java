package dev.baoplus.addon.mixin;

import dev.baoplus.addon.modules.core.FreeLook;
import dev.baoplus.addon.modules.core.Freecam;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.entity.Entity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/** Chuyển delta chuột sang góc camera thay vì thay đổi yaw/pitch nhân vật. */
@Mixin(Entity.class)
public abstract class EntityFreeLookMixin {
    @Inject(method = "changeLookDirection(DD)V", at = @At("HEAD"), cancellable = true)
    private void baoplus$redirectLook(double cursorDeltaX, double cursorDeltaY, CallbackInfo ci) {
        if ((Object) this instanceof ClientPlayerEntity && Freecam.isEnabled()) {
            Freecam.applyMouseDelta(cursorDeltaX, cursorDeltaY);
            ci.cancel();
            return;
        }
        if ((Object) this instanceof ClientPlayerEntity && FreeLook.isEnabled()) {
            FreeLook.applyMouseDelta(cursorDeltaX, cursorDeltaY);
            ci.cancel();
        }
    }
}
