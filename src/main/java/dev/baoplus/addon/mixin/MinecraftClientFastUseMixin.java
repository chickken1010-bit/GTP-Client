package dev.baoplus.addon.mixin;

import dev.baoplus.addon.modules.core.FastUse;
import net.minecraft.client.MinecraftClient;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/** Giới hạn itemUseCooldown khi FastUse được bật. */
@Mixin(MinecraftClient.class)
public abstract class MinecraftClientFastUseMixin {
    @Shadow @Final @Mutable private int itemUseCooldown;

    @Inject(method = "tick", at = @At("HEAD"))
    private void baoplus$reduceItemCooldown(CallbackInfo ci) {
        if (FastUse.isEnabled()) itemUseCooldown = Math.min(itemUseCooldown, FastUse.getCooldown());
    }
}
