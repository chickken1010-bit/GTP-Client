package dev.gtpclient.mixin;

import dev.gtpclient.modules.ModuleManager;
import dev.gtpclient.modules.PerformanceSettings;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.block.entity.BarrelBlockEntity;
import net.minecraft.block.entity.ChestBlockEntity;
import net.minecraft.block.entity.EnderChestBlockEntity;
import net.minecraft.block.entity.ShulkerBoxBlockEntity;
import net.minecraft.client.render.block.entity.BlockEntityRenderDispatcher;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.client.render.VertexConsumerProvider;
import com.mojang.blaze3d.systems.RenderSystem;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import java.util.ArrayDeque;
import java.util.Deque;

@Mixin(BlockEntityRenderDispatcher.class)
public abstract class BlockEntityRenderDispatcherMixin {
    @Unique private static final ThreadLocal<Deque<Boolean>> gtp$stack = ThreadLocal.withInitial(ArrayDeque::new);
    @Unique private static final ThreadLocal<Integer> gtp$depth = ThreadLocal.withInitial(() -> 0);

    @Inject(method = "render(Lnet/minecraft/block/entity/BlockEntity;FLnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/VertexConsumerProvider;)V", at = @At("HEAD"))
    private void gtp$beginStorageRender(BlockEntity blockEntity, float tickDelta, MatrixStack matrices,
                                        VertexConsumerProvider consumers, CallbackInfo ci) {
        boolean storage = (blockEntity instanceof ChestBlockEntity
            || blockEntity instanceof BarrelBlockEntity
            || blockEntity instanceof EnderChestBlockEntity
            || blockEntity instanceof ShulkerBoxBlockEntity)
            && ModuleManager.on("StorageESP")
            && ModuleManager.settingValue("StorageESP", "throughWalls", Boolean.class, PerformanceSettings.throughWallStorage);
        Deque<Boolean> stack = gtp$stack.get();
        stack.push(storage);
        if (storage) {
            int depth = gtp$depth.get();
            if (depth == 0) RenderSystem.disableDepthTest();
            gtp$depth.set(depth + 1);
        }
    }

    @Inject(method = "render(Lnet/minecraft/block/entity/BlockEntity;FLnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/VertexConsumerProvider;)V", at = @At("RETURN"))
    private void gtp$endStorageRender(BlockEntity blockEntity, float tickDelta, MatrixStack matrices,
                                      VertexConsumerProvider consumers, CallbackInfo ci) {
        Deque<Boolean> stack = gtp$stack.get();
        if (stack.isEmpty()) return;
        boolean storage = stack.pop();
        if (storage) {
            int depth = Math.max(0, gtp$depth.get() - 1);
            gtp$depth.set(depth);
            if (depth == 0) RenderSystem.enableDepthTest();
        }
    }
}
