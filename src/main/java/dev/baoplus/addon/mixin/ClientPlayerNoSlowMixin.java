package dev.baoplus.addon.mixin;

import dev.baoplus.addon.modules.core.NoSlow;
import net.minecraft.client.network.ClientPlayerEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.Constant;
import org.spongepowered.asm.mixin.injection.ModifyConstant;

/** Thay hệ số slowdown input vanilla khi NoSlow được bật. */
@Mixin(ClientPlayerEntity.class)
public abstract class ClientPlayerNoSlowMixin {
    @ModifyConstant(method = "tickMovement", constant = @Constant(floatValue = 0.2F))
    private float baoplus$modifyUseSlowdown(float original) {
        return NoSlow.isEnabled() ? NoSlow.getFactor() : original;
    }
}
