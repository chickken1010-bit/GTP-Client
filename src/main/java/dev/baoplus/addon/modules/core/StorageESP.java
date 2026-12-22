package dev.baoplus.addon.modules.core;

import dev.baoplus.addon.BaoPlusAddon;
import meteordevelopment.meteorclient.events.world.TickEvent;
import meteordevelopment.meteorclient.settings.IntSetting;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.orbit.EventHandler;
import net.fabricmc.fabric.api.client.rendering.v1.WorldRenderContext;
import net.fabricmc.fabric.api.client.rendering.v1.WorldRenderEvents;
import net.minecraft.block.Blocks;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.WorldRenderer;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.util.math.Vec3d;

import java.util.HashSet;
import java.util.Set;

/** Đánh dấu các block lưu trữ đã được quét trong vùng chunk client đang tải. */
public final class StorageESP extends Module {
    private final Setting<Integer> radius = settings.getDefaultGroup().add(
        new IntSetting.Builder().name("ban-kinh-chunk")
            .description("Bán kính chunk quanh người chơi để tìm block lưu trữ.")
            .defaultValue(3).range(1, 8).sliderRange(1, 6).build());
    private final Setting<Integer> scanInterval = settings.getDefaultGroup().add(
        new IntSetting.Builder().name("chu-ky-quet-tick")
            .description("Số tick giữa hai chunk được quét; mỗi lượt chỉ xử lý một chunk để hạn chế giật.")
            .defaultValue(10).range(1, 100).sliderRange(1, 40).build());

    private final Set<BlockPos> positions = new HashSet<>();
    private int ticks, cursor, centerX = Integer.MIN_VALUE, centerZ = Integer.MIN_VALUE;

    public StorageESP() {
        super(BaoPlusAddon.CORE, "storage-esp",
            "Vẽ viền quanh rương, barrel, hopper và shulker đã phát hiện trong chunk client tải; không xuyên anti-xray.");
        WorldRenderEvents.AFTER_ENTITIES.register(this::render);
    }

    @Override public void onActivate() { reset(); }
    @Override public void onDeactivate() { reset(); }

    private void reset() {
        positions.clear(); ticks = 0; cursor = 0; centerX = Integer.MIN_VALUE; centerZ = Integer.MIN_VALUE;
    }

    @EventHandler
    private void onTick(TickEvent.Post event) {
        if (++ticks < scanInterval.get()) return;
        ticks = 0;
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc.player == null || mc.world == null) { positions.clear(); return; }
        int cx = mc.player.getBlockX() >> 4, cz = mc.player.getBlockZ() >> 4, r = radius.get();
        if (Math.abs(cx - centerX) > 2 || Math.abs(cz - centerZ) > 2) {
            positions.clear(); cursor = 0; centerX = cx; centerZ = cz;
        }
        positions.removeIf(pos -> Math.abs((pos.getX() >> 4) - cx) > r || Math.abs((pos.getZ() >> 4) - cz) > r);
        int d = r * 2 + 1, total = d * d;
        for (int tries = 0; tries < total; tries++) {
            int i = cursor++ % total, x = cx + i % d - r, z = cz + i / d - r;
            if (!mc.world.getChunkManager().isChunkLoaded(x, z)) continue;
            scanChunk(mc, x, z);
            break;
        }
    }

    private void scanChunk(MinecraftClient mc, int cx, int cz) {
        for (int x = cx << 4; x < (cx << 4) + 16; x++)
            for (int z = cz << 4; z < (cz << 4) + 16; z++)
                for (int y = mc.world.getBottomY(); y < mc.world.getTopY(); y++) {
                    BlockPos pos = new BlockPos(x, y, z);
                    var b = mc.world.getBlockState(pos).getBlock();
                    if (b == Blocks.CHEST || b == Blocks.TRAPPED_CHEST || b == Blocks.BARREL
                        || b == Blocks.HOPPER || b == Blocks.ENDER_CHEST || b == Blocks.SHULKER_BOX) positions.add(pos.toImmutable());
                }
    }

    private void render(WorldRenderContext context) {
        if (!isActive() || context.matrixStack() == null || context.consumers() == null || context.world() == null) return;
        Vec3d camera = context.camera().getPos();
        VertexConsumer lines = context.consumers().getBuffer(RenderLayer.getLines());
        var matrices = context.matrixStack();
        matrices.push();
        matrices.translate(-camera.x, -camera.y, -camera.z);
        for (BlockPos pos : positions) {
            WorldRenderer.drawBox(matrices, lines, pos.getX(), pos.getY(), pos.getZ(),
                pos.getX() + 1.0, pos.getY() + 1.0, pos.getZ() + 1.0, 0.15f, 0.9f, 1.0f, 1.0f);
        }
        matrices.pop();
    }

    @Override public String getInfoString() { return positions.size() + " block lưu trữ"; }
}
