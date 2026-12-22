package dev.baoplus.addon.mixin;

import dev.baoplus.addon.modules.core.FastBreak;
import net.minecraft.client.network.ClientPlayerInteractionManager;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/** Giảm blockBreakingCooldown phía client khi FastBreak được bật. */
@Mixin(ClientPlayerInteractionManager.class)
public abstract class ClientPlayerInteractionManagerFastBreakMixin {
    @Shadow @Final @Mutable private int blockBreakingCooldown;

    @Inject(method = "updateBlockBreakingProgress", at = @At("HEAD"))
    private void baoplus$reduceBreakCooldown(net.minecraft.util.math.BlockPos pos,
                                             net.minecraft.util.math.Direction direction,
                                             CallbackInfoReturnable<Boolean> cir) {
        if (FastBreak.isEnabled()) blockBreakingCooldown = Math.min(blockBreakingCooldown, FastBreak.getCooldown());
    }
}
