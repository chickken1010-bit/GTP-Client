package dev.baoplus.addon.mixin;

import dev.baoplus.addon.modules.core.TimerControl;
import net.minecraft.client.render.RenderTickCounter;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/** Thay tickTime khi bắt đầu tính tick render phía client. */
@Mixin(RenderTickCounter.Dynamic.class)
public abstract class RenderTickCounterMixin {
    @Shadow @Final @Mutable private float tickTime;

    @Inject(method = "beginRenderTick(JZ)I", at = @At("HEAD"))
    private void baoplus$adjustTickTime(long timeMillis, boolean tick, CallbackInfoReturnable<Integer> cir) {
        tickTime = TimerControl.isEnabled() ? 50.0F / TimerControl.getFactor() : 50.0F;
    }
}
