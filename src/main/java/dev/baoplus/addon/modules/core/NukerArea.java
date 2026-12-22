package dev.baoplus.addon.modules.core;

import dev.baoplus.addon.BaoPlusAddon;
import meteordevelopment.meteorclient.events.world.TickEvent;
import meteordevelopment.meteorclient.settings.IntSetting;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.client.MinecraftClient;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;

public final class NukerArea extends Module {
    private final Setting<Integer> radius = settings.getDefaultGroup().add(
        new IntSetting.Builder().name("ban-kinh")
            .description("Bán kính cụm block quanh block đang nhắm.")
            .defaultValue(1).range(1, 4).sliderRange(1, 3).build());
    private final Setting<Integer> delay = settings.getDefaultGroup().add(
        new IntSetting.Builder().name("tre-tick")
            .description("Số tick giữa các lần cập nhật đào block.")
            .defaultValue(2).range(1, 20).sliderRange(1, 10).build());
    private final Setting<Integer> maxPerMinute = settings.getDefaultGroup().add(
        new IntSetting.Builder().name("gioi-han-moi-phut")
            .description("Giới hạn số block mới bắt đầu đào mỗi phút.")
            .defaultValue(30).range(1, 180).sliderRange(1, 90).build());

    private int ticks, blocks;
    private long windowStart;
    private BlockPos current;

    public NukerArea() {
        super(BaoPlusAddon.CORE, "nuker-area",
            "Đào tuần tự block trong vùng quanh mục tiêu; có giới hạn block/phút và không bỏ qua thời gian đào do server áp đặt.");
    }

    @EventHandler
    private void onTick(TickEvent.Post event) {
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc.player == null || mc.world == null || mc.interactionManager == null
            || !(mc.crosshairTarget instanceof BlockHitResult hit)) return;
        if (ticks > 0) { ticks--; return; }
        long now = System.currentTimeMillis();
        if (now - windowStart >= 60_000L) { windowStart = now; blocks = 0; }
        if (current == null || mc.world.getBlockState(current).isAir()) {
            if (blocks >= maxPerMinute.get()) return;
            current = findNext(mc, hit.getBlockPos());
            if (current == null) return;
            mc.interactionManager.attackBlock(current, Direction.UP);
            blocks++;
        } else {
            mc.interactionManager.updateBlockBreakingProgress(current, Direction.UP);
        }
        mc.player.swingHand(net.minecraft.util.Hand.MAIN_HAND);
        ticks = delay.get();
    }

    private BlockPos findNext(MinecraftClient mc, BlockPos center) {
        int r = radius.get();
        BlockPos best = null;
        double bestDistance = Double.MAX_VALUE;
        for (int x = -r; x <= r; x++) for (int y = -r; y <= r; y++) for (int z = -r; z <= r; z++) {
            BlockPos pos = center.add(x, y, z);
            if (mc.world.getBlockState(pos).isAir() || mc.world.getBlockState(pos).getHardness(mc.world, pos) < 0) continue;
            double d = pos.getSquaredDistance(center);
            if (d < bestDistance) { bestDistance = d; best = pos.toImmutable(); }
        }
        return best;
    }

    @Override public void onDeactivate() { current = null; ticks = 0; }
    @Override public String getInfoString() { return blocks + "/" + maxPerMinute.get(); }
}
