package dev.gtpclient.mixin;

import dev.gtpclient.modules.ItemStackAggregator;
import net.minecraft.client.render.entity.ItemEntityRenderer;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.ItemEntity;
import net.minecraft.client.render.VertexConsumerProvider;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ItemEntityRenderer.class)
public abstract class ItemEntityRendererMixin {
    @Inject(
        method = "render(Lnet/minecraft/entity/ItemEntity;FFLnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/VertexConsumerProvider;I)V",
        at = @At("HEAD"),
        cancellable = true
    )
    private void gtp$skipDuplicateItemModels(ItemEntity entity, float yaw, float tickDelta,
                                              MatrixStack matrices, VertexConsumerProvider consumers,
                                              int light, CallbackInfo ci) {
        if (!ItemStackAggregator.shouldRender(entity)) ci.cancel();
    }
}
