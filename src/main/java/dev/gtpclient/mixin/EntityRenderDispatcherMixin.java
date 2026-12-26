package dev.gtpclient.mixin;

import dev.gtpclient.modules.ModuleManager;
import dev.gtpclient.modules.PerformanceSettings;
import net.minecraft.client.render.entity.EntityRenderDispatcher;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.client.MinecraftClient;
import com.mojang.blaze3d.systems.RenderSystem;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import java.util.ArrayDeque;
import java.util.Deque;

@Mixin(EntityRenderDispatcher.class)
public abstract class EntityRenderDispatcherMixin {
    @Unique private static final ThreadLocal<Deque<Boolean>> gtp$stack = ThreadLocal.withInitial(ArrayDeque::new);
    @Unique private static final ThreadLocal<Integer> gtp$depth = ThreadLocal.withInitial(() -> 0);

    @Inject(method = "render(Lnet/minecraft/entity/Entity;DDDFFLnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/VertexConsumerProvider;I)V", at = @At("HEAD"))
    private void gtp$beginThroughWallRender(Entity entity, double x, double y, double z, float yaw, float tickDelta,
                                             MatrixStack matrices, VertexConsumerProvider consumers, int light, CallbackInfo ci) {
        MinecraftClient client = MinecraftClient.getInstance();
        boolean through = client.player != null
            && entity instanceof PlayerEntity
            && (entity != client.player || ModuleManager.settingValue("PlayerESP", "showSelf", Boolean.class, false))
            && ModuleManager.on("PlayerESP")
            && ModuleManager.settingValue("PlayerESP", "throughWalls", Boolean.class, PerformanceSettings.throughWallPlayers)
            && entity.squaredDistanceTo(client.player) <= Math.pow(ModuleManager.settingValue("PlayerESP", "renderRange", Integer.class, 64), 2);
        Deque<Boolean> stack = gtp$stack.get();
        stack.push(through);
        if (through) {
            int depth = gtp$depth.get();
            if (depth == 0) RenderSystem.disableDepthTest();
            gtp$depth.set(depth + 1);
        }
    }

    @Inject(method = "render(Lnet/minecraft/entity/Entity;DDDFFLnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/VertexConsumerProvider;I)V", at = @At("RETURN"))
    private void gtp$endThroughWallRender(Entity entity, double x, double y, double z, float yaw, float tickDelta,
                                           MatrixStack matrices, VertexConsumerProvider consumers, int light, CallbackInfo ci) {
        Deque<Boolean> stack = gtp$stack.get();
        if (stack.isEmpty()) return;
        boolean through = stack.pop();
        if (through) {
            int depth = Math.max(0, gtp$depth.get() - 1);
            gtp$depth.set(depth);
            if (depth == 0) RenderSystem.enableDepthTest();
        }
    }
}
