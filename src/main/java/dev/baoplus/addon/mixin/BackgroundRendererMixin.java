package dev.baoplus.addon.mixin;

import com.mojang.blaze3d.systems.RenderSystem;
import dev.baoplus.addon.modules.core.NoFog;
import net.minecraft.client.render.BackgroundRenderer;
import net.minecraft.client.render.Camera;
import net.minecraft.client.render.FogShape;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/** Bỏ thiết lập fog shader khi module NoFog đang bật. */
@Mixin(BackgroundRenderer.class)
public abstract class BackgroundRendererMixin {
    @Inject(
        method = "applyFog(Lnet/minecraft/client/render/Camera;Lnet/minecraft/client/render/BackgroundRenderer$FogType;FZF)V",
        at = @At("HEAD"),
        cancellable = true
    )
    private static void baoplus$disableFog(Camera camera, BackgroundRenderer.FogType fogType,
                                          float viewDistance, boolean thickFog, float tickDelta,
                                          CallbackInfo ci) {
        if (!NoFog.isEnabled()) return;
        RenderSystem.setShaderFogStart(0.0F);
        RenderSystem.setShaderFogEnd(1.0E9F);
        RenderSystem.setShaderFogShape(FogShape.SPHERE);
        ci.cancel();
    }
}
