package dev.baoplus.addon.modules.core;

import dev.baoplus.addon.BaoPlusAddon;
import meteordevelopment.meteorclient.events.world.TickEvent;
import meteordevelopment.meteorclient.settings.BoolSetting;
import meteordevelopment.meteorclient.settings.IntSetting;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.block.Blocks;
import net.minecraft.client.MinecraftClient;
import net.minecraft.util.math.BlockPos;

public final class SlimeBounce extends Module {
    private final Setting<Integer> delay = settings.getDefaultGroup().add(
        new IntSetting.Builder().name("tre-nhay-tick")
            .description("Số tick chờ tối thiểu giữa các lần nhảy trên slime block.")
            .defaultValue(4).range(1, 30).sliderRange(1, 15).build());
    private final Setting<Integer> maxPerMinute = settings.getDefaultGroup().add(
        new IntSetting.Builder().name("gioi-han-moi-phut")
            .description("Giới hạn số lần tự nhảy trong một phút.")
            .defaultValue(20).range(1, 60).sliderRange(1, 30).build());
    private final Setting<Boolean> requireMovement = settings.getDefaultGroup().add(
        new BoolSetting.Builder().name("yeu-cau-di-chuyen")
            .description("Chỉ nhảy khi đang có input di chuyển.")
            .defaultValue(false).build());

    private int ticks, jumps;
    private long windowStart;

    public SlimeBounce() {
        super(BaoPlusAddon.CORE, "slime-bounce",
            "Tự nhảy khi tiếp đất trên slime block để hỗ trợ chuỗi bật; có delay và giới hạn số lần mỗi phút.");
    }

    @EventHandler
    private void onTick(TickEvent.Post event) {
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc.player == null || mc.world == null || mc.options == null || !mc.player.isOnGround()) return;
        if (ticks > 0) { ticks--; return; }
        long now = System.currentTimeMillis();
        if (now - windowStart >= 60_000L) { windowStart = now; jumps = 0; }
        if (jumps >= maxPerMinute.get()) return;
        BlockPos below = mc.player.getBlockPos().down();
        if (!mc.world.getBlockState(below).isOf(Blocks.SLIME_BLOCK)) return;
        if (requireMovement.get() && !(mc.options.forwardKey.isPressed() || mc.options.backKey.isPressed()
            || mc.options.leftKey.isPressed() || mc.options.rightKey.isPressed())) return;
        if (mc.player.isSneaking()) return;
        mc.player.jump();
        jumps++;
        ticks = delay.get();
    }

    @Override public String getInfoString() { return jumps + "/" + maxPerMinute.get(); }
}
