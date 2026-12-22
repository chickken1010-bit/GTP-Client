package dev.baoplus.addon.mixin;

import dev.baoplus.addon.modules.core.Blink;
import net.minecraft.network.ClientConnection;
import net.minecraft.network.packet.Packet;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/** Chặn tạm packet di chuyển khi Blink đang hoạt động. */
@Mixin(ClientConnection.class)
public abstract class ClientConnectionBlinkMixin {
    @Inject(method = "send(Lnet/minecraft/network/packet/Packet;)V", at = @At("HEAD"), cancellable = true)
    private void baoplus$holdMovement(Packet<?> packet, CallbackInfo ci) {
        if (Blink.capture(packet)) ci.cancel();
    }
}
