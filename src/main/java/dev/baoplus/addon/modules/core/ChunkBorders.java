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

/** Vẽ đường biên các chunk đã tải quanh vị trí người chơi. */
public final class ChunkBorders extends Module {
    private final Setting<Integer> radius = settings.getDefaultGroup().add(
        new IntSetting.Builder().name("ban-kinh-chunk")
            .description("Số chunk tính từ chunk hiện tại cần vẽ đường biên.")
            .defaultValue(2).range(0, 8).sliderRange(0, 6).build());

    public ChunkBorders() {
        super(BaoPlusAddon.CORE, "chunk-borders",
            "Vẽ đường biên ngang/dọc của chunk đã tải quanh người chơi để hỗ trợ định hướng.");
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
        int cx = mc.player.getBlockX() >> 4, cz = mc.player.getBlockZ() >> 4;
        int r = radius.get();
        for (int x = cx - r; x <= cx + r; x++) {
            for (int z = cz - r; z <= cz + r; z++) {
                if (!context.world().getChunkManager().isChunkLoaded(x, z)) continue;
                double minX = x * 16.0, minZ = z * 16.0;
                WorldRenderer.drawBox(matrices, lines, minX, context.world().getBottomY(), minZ,
                    minX + 16.0, context.world().getTopY(), minZ + 16.0, 0.2f, 0.8f, 1.0f, 0.45f);
            }
        }
        matrices.pop();
    }

    @Override public String getInfoString() { return "±" + radius.get() + " chunk"; }
}
