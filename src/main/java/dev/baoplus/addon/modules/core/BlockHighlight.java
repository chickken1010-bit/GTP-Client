package dev.baoplus.addon.modules.core;

import dev.baoplus.addon.BaoPlusAddon;
import meteordevelopment.meteorclient.settings.IntSetting;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.systems.modules.Module;
import net.fabricmc.fabric.api.client.rendering.v1.WorldRenderContext;
import net.fabricmc.fabric.api.client.rendering.v1.WorldRenderEvents;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.WorldRenderer;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.Vec3d;

/** Vẽ khung rõ hơn quanh block mà crosshair đang trỏ tới. */
public final class BlockHighlight extends Module {
    private final Setting<Integer> range = settings.getDefaultGroup().add(
        new IntSetting.Builder().name("tam-nhin")
            .description("Khoảng cách tối đa cho phép hiển thị khung block mục tiêu.")
            .defaultValue(8).range(1, 32).sliderRange(1, 16).build());

    public BlockHighlight() {
        super(BaoPlusAddon.CORE, "block-highlight",
            "Vẽ viền quanh block được crosshair nhắm tới trong tầm cho phép; không thay đổi khả năng đào/đặt block.");
        WorldRenderEvents.AFTER_ENTITIES.register(this::render);
    }

    private void render(WorldRenderContext context) {
        if (!isActive() || context.matrixStack() == null || context.consumers() == null || context.world() == null) return;
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc.player == null || !(mc.crosshairTarget instanceof BlockHitResult hit)) return;
        Vec3d camera = context.camera().getPos();
        if (mc.player.squaredDistanceTo(hit.getBlockPos().toCenterPos()) > (double) range.get() * range.get()) return;
        var state = context.world().getBlockState(hit.getBlockPos());
        var shape = state.getOutlineShape(context.world(), hit.getBlockPos());
        if (shape.isEmpty()) return;
        VertexConsumer lines = context.consumers().getBuffer(RenderLayer.getLines());
        var matrices = context.matrixStack();
        matrices.push();
        matrices.translate(-camera.x, -camera.y, -camera.z);
        var box = shape.getBoundingBox().offset(hit.getBlockPos()).expand(0.002);
        WorldRenderer.drawBox(matrices, lines, box, 1.0f, 0.9f, 0.2f, 1.0f);
        matrices.pop();
    }

    @Override public String getInfoString() { return range.get() + " block"; }
}
