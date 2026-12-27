package dev.gtpclient.mixin;

import dev.gtpclient.modules.AutoTotem;
import net.minecraft.client.network.ClientPlayNetworkHandler;
import net.minecraft.network.packet.s2c.play.InventoryS2CPacket;
import net.minecraft.network.packet.s2c.play.ScreenHandlerSlotUpdateS2CPacket;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ClientPlayNetworkHandler.class)
public abstract class ClientPlayNetworkHandlerInventoryMixin {
    @Inject(method = "onScreenHandlerSlotUpdate", at = @At("TAIL"))
    private void baoplus$onScreenHandlerSlotUpdate(ScreenHandlerSlotUpdateS2CPacket packet, CallbackInfo ci) {
        AutoTotem.onServerSlotUpdate(packet.getSyncId(), packet.getSlot(), packet.getStack());
    }

    @Inject(method = "onInventory", at = @At("TAIL"))
    private void baoplus$onInventory(InventoryS2CPacket packet, CallbackInfo ci) {
        AutoTotem.onServerInventoryUpdate(packet.getSyncId(), packet.getContents());
    }
}
