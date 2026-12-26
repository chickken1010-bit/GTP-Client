package dev.gtpclient.mixin;

import dev.gtpclient.modules.ModuleManager;
import dev.gtpclient.modules.PerformanceSettings;
import net.minecraft.client.particle.Particle;
import net.minecraft.client.particle.ParticleManager;
import net.minecraft.particle.ParticleEffect;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(ParticleManager.class)
public abstract class ParticleManagerMixin {
    @Inject(
        method = "createParticle(Lnet/minecraft/particle/ParticleEffect;DDDDDD)Lnet/minecraft/client/particle/Particle;",
        at = @At("HEAD"),
        cancellable = true
    )
    private <T extends ParticleEffect> void gtp$suppressParticles(T parameters,
            double x, double y, double z, double velocityX, double velocityY, double velocityZ,
            CallbackInfoReturnable<Particle> cir) {
        if (ModuleManager.on("NoRender") && PerformanceSettings.hideParticles) cir.setReturnValue(null);
    }
}
