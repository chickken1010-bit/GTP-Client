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
import net.minecraft.util.math.Vec3d;

import java.util.HashSet;
import java.util.Set;

/** Tìm và vẽ các hố 1x1 cao 2 block có sàn/tường bằng obsidian hoặc bedrock. */
public final class HoleESP extends Module {
    private final Setting<Integer> radius = settings.getDefaultGroup().add(
        new IntSetting.Builder().name("ban-kinh")
            .description("Bán kính tìm hố quanh người chơi, tính bằng block.")
            .defaultValue(8).range(2, 24).sliderRange(2, 16).build());
    private final Setting<Integer> interval = settings.getDefaultGroup().add(
        new IntSetting.Builder().name("chu-ky-quet-tick")
            .description("Số tick giữa hai lần quét hố.")
            .defaultValue(10).range(2, 40).sliderRange(2, 20).build());

    private final Set<BlockPos> holes = new HashSet<>();
    private int ticks;

    public HoleESP() {
        super(BaoPlusAddon.CORE, "hole-esp",
            "Đánh dấu hố 1x1 cao 2 block được bao quanh bởi obsidian/bedrock; không đánh giá độ an toàn trước mọi loại sát thương.");
        WorldRenderEvents.AFTER_ENTITIES.register(this::render);
    }

    @Override public void onActivate() { holes.clear(); ticks = 0; }
    @Override public void onDeactivate() { holes.clear(); }

    @EventHandler
    private void onTick(TickEvent.Post event) {
        if (++ticks < interval.get()) return;
        ticks = 0;
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc.player == null || mc.world == null) { holes.clear(); return; }
        holes.clear();
        BlockPos center = mc.player.getBlockPos();
        int r = radius.get(), y = center.getY();
        for (int x = center.getX() - r; x <= center.getX() + r; x++) {
            for (int z = center.getZ() - r; z <= center.getZ() + r; z++) {
                BlockPos floor = new BlockPos(x, y - 1, z);
                if (!isHard(mc, floor) || !mc.world.getBlockState(new BlockPos(x, y, z)).isAir()
                    || !mc.world.getBlockState(new BlockPos(x, y + 1, z)).isAir()) continue;
                if (isHard(mc, floor.north()) && isHard(mc, floor.south())
                    && isHard(mc, floor.east()) && isHard(mc, floor.west())) holes.add(new BlockPos(x, y, z).toImmutable());
            }
        }
    }

    private static boolean isHard(MinecraftClient mc, BlockPos pos) {
        var block = mc.world.getBlockState(pos).getBlock();
        return block == Blocks.OBSIDIAN || block == Blocks.BEDROCK;
    }

    private void render(WorldRenderContext context) {
        if (!isActive() || context.matrixStack() == null || context.consumers() == null || context.world() == null) return;
        Vec3d camera = context.camera().getPos();
        VertexConsumer lines = context.consumers().getBuffer(RenderLayer.getLines());
        var matrices = context.matrixStack();
        matrices.push();
        matrices.translate(-camera.x, -camera.y, -camera.z);
        for (BlockPos pos : holes) {
            WorldRenderer.drawBox(matrices, lines, pos.getX(), pos.getY(), pos.getZ(),
                pos.getX() + 1.0, pos.getY() + 2.0, pos.getZ() + 1.0, 0.25f, 1.0f, 0.25f, 1.0f);
        }
        matrices.pop();
    }

    @Override public String getInfoString() { return holes.size() + " hố"; }
}
