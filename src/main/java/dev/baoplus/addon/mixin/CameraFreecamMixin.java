package dev.baoplus.addon.mixin;

import dev.baoplus.addon.modules.core.Freecam;
import net.minecraft.client.render.Camera;
import net.minecraft.entity.Entity;
import net.minecraft.world.BlockView;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/** Ghi đè vị trí camera bằng tọa độ freecam sau khi camera vanilla cập nhật. */
@Mixin(Camera.class)
public abstract class CameraFreecamMixin {
    @Shadow protected abstract void setPos(double x, double y, double z);
    @Shadow protected abstract void setRotation(float yaw, float pitch);

    @Inject(method = "update", at = @At("TAIL"))
    private void baoplus$applyFreecam(BlockView area, Entity focusedEntity, boolean thirdPerson,
                                      boolean inverseView, float tickDelta, CallbackInfo ci) {
        if (!Freecam.isEnabled()) return;
        setPos(Freecam.getX(), Freecam.getY(), Freecam.getZ());
        setRotation(Freecam.getYaw(), Freecam.getPitch());
    }
}
