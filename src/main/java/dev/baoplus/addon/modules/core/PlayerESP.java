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
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.math.Vec3d;

/** Vẽ khung quanh người chơi khác đang được client tải trong phạm vi cấu hình. */
public final class PlayerESP extends Module {
    private final Setting<Integer> range = settings.getDefaultGroup().add(
        new IntSetting.Builder().name("tam-nhin")
            .description("Khoảng cách tối đa để vẽ khung người chơi, tính bằng block.")
            .defaultValue(64).range(8, 256).sliderRange(8, 128).build());

    public PlayerESP() {
        super(BaoPlusAddon.CORE, "player-esp",
            "Vẽ khung quanh người chơi khác đang được client tải; không tìm thấy người chơi ngoài tầm tải hoặc qua tường/chunk chưa tải.");
        WorldRenderEvents.AFTER_ENTITIES.register(this::render);
    }

    private void render(WorldRenderContext context) {
        if (!isActive() || context.matrixStack() == null || context.consumers() == null || context.world() == null) return;
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc.player == null) return;
        Vec3d camera = context.camera().getPos();
        VertexConsumer lines = context.consumers().getBuffer(RenderLayer.getLines());
        var matrices = context.matrixStack();
        matrices.push();
        matrices.translate(-camera.x, -camera.y, -camera.z);
        double maxDistance = (double) range.get() * range.get();
        for (PlayerEntity player : context.world().getPlayers()) {
            if (player == mc.player || player.isRemoved() || player.squaredDistanceTo(camera) > maxDistance) continue;
            var box = player.getBoundingBox().expand(0.04);
            WorldRenderer.drawBox(matrices, lines, box, 0.2f, 0.85f, 1.0f, 1.0f);
        }
        matrices.pop();
    }

    @Override public String getInfoString() { return range.get() + " block"; }
}
