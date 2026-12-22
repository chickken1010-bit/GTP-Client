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
import net.minecraft.util.math.Vec3d;

/** Vẽ khung quanh thực thể đang được ngắm bằng crosshair. */
public final class TargetESP extends Module {
    private final Setting<Integer> range = settings.getDefaultGroup().add(
        new IntSetting.Builder().name("tam-nhin")
            .description("Khoảng cách tối đa để hiển thị khung mục tiêu.")
            .defaultValue(64).range(4, 128).sliderRange(4, 96).build());

    public TargetESP() {
        super(BaoPlusAddon.CORE, "target-esp",
            "Vẽ khung quanh thực thể đang được crosshair nhắm tới trong phạm vi cấu hình.");
        WorldRenderEvents.AFTER_ENTITIES.register(this::render);
    }

    private void render(WorldRenderContext context) {
        if (!isActive() || context.matrixStack() == null || context.consumers() == null || context.world() == null) return;
        MinecraftClient mc = MinecraftClient.getInstance();
        var target = mc.targetedEntity;
        if (target == null || target.isRemoved()) return;
        Vec3d camera = context.camera().getPos();
        if (target.squaredDistanceTo(camera) > (double) range.get() * range.get()) return;
        VertexConsumer lines = context.consumers().getBuffer(RenderLayer.getLines());
        var matrices = context.matrixStack();
        matrices.push();
        matrices.translate(-camera.x, -camera.y, -camera.z);
        WorldRenderer.drawBox(matrices, lines, target.getBoundingBox().expand(0.06), 1.0f, 0.85f, 0.1f, 1.0f);
        matrices.pop();
    }

    @Override public String getInfoString() { return range.get() + " block"; }
}
