package dev.baoplus.addon.mixin;

import dev.baoplus.addon.modules.core.Step;
import net.minecraft.entity.Entity;
import net.minecraft.client.network.ClientPlayerEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/** Trả về step height cấu hình khi module Step đang bật. */
@Mixin(Entity.class)
public abstract class StepMixin {
    @Inject(method = "getStepHeight()F", at = @At("HEAD"), cancellable = true)
    private void baoplus$stepHeight(CallbackInfoReturnable<Float> cir) {
        if ((Object) this instanceof ClientPlayerEntity && Step.isEnabled()) cir.setReturnValue(Step.getStepHeight());
    }
}
