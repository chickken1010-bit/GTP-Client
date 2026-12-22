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

public final class AutoMine extends Module {
    private final Setting<Integer> delay = settings.getDefaultGroup().add(
        new IntSetting.Builder().name("tre-tick")
            .description("Số tick giữa các lần cập nhật phá block.")
            .defaultValue(1).range(1, 10).sliderRange(1, 5).build());
    private final Setting<Integer> maxPerMinute = settings.getDefaultGroup().add(
        new IntSetting.Builder().name("gioi-han-block-moi-phut")
            .description("Giới hạn số block mới bắt đầu đào trong một phút.")
            .defaultValue(60).range(1, 300).sliderRange(1, 120).build());

    private BlockPos lastPos;
    private int ticks, blocks;
    private long windowStart;

    public AutoMine() {
        super(BaoPlusAddon.CORE, "auto-mine",
            "Liên tục cập nhật phá block đang được crosshair nhắm tới; có delay và giới hạn số block bắt đầu đào/phút.");
    }

    @EventHandler
    private void onTick(TickEvent.Post event) {
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc.player == null || mc.world == null || mc.interactionManager == null || mc.player.isUsingItem()) return;
        if (ticks > 0) { ticks--; return; }
        long now = System.currentTimeMillis();
        if (now - windowStart >= 60_000L) { windowStart = now; blocks = 0; }
        if (!(mc.crosshairTarget instanceof BlockHitResult hit)) { lastPos = null; return; }
        BlockPos pos = hit.getBlockPos();
        if (mc.world.getBlockState(pos).isAir()) { lastPos = null; return; }
        if (lastPos == null || !lastPos.equals(pos)) {
            if (blocks >= maxPerMinute.get()) return;
            mc.interactionManager.attackBlock(pos, hit.getSide());
            lastPos = pos.toImmutable();
            blocks++;
        } else {
            mc.interactionManager.updateBlockBreakingProgress(pos, hit.getSide());
        }
        mc.player.swingHand(net.minecraft.util.Hand.MAIN_HAND);
        ticks = delay.get();
    }

    @Override public void onDeactivate() { lastPos = null; ticks = 0; }
    @Override public String getInfoString() { return blocks + "/" + maxPerMinute.get(); }
}
