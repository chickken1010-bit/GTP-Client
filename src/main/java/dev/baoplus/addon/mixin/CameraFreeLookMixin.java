package dev.baoplus.addon.mixin;

import dev.baoplus.addon.modules.core.FreeLook;
import net.minecraft.client.render.Camera;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/** Áp dụng góc nhìn tự do lên camera sau khi camera cập nhật theo entity. */
@Mixin(Camera.class)
public abstract class CameraFreeLookMixin {
    @Shadow protected abstract void setRotation(float yaw, float pitch);

    @Inject(method = "update", at = @At("TAIL"))
    private void baoplus$applyFreeLook(net.minecraft.world.BlockView area, net.minecraft.entity.Entity focusedEntity,
                                       boolean thirdPerson, boolean inverseView, float tickDelta, CallbackInfo ci) {
        if (FreeLook.isEnabled()) setRotation(FreeLook.getCameraYaw(), FreeLook.getCameraPitch());
    }
}
