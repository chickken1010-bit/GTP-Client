package dev.baoplus.addon.modules.core;

import dev.baoplus.addon.BaoPlusAddon;
import meteordevelopment.meteorclient.events.world.TickEvent;
import meteordevelopment.meteorclient.settings.IntSetting;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.client.MinecraftClient;
import net.minecraft.util.hit.BlockHitResult;

public final class AutoTool extends Module {
    private final Setting<Integer> delay = settings.getDefaultGroup().add(
        new IntSetting.Builder().name("tre-doi-tick")
            .description("Số tick chờ tối thiểu giữa hai lần chọn công cụ.")
            .defaultValue(2).range(0, 20).sliderRange(0, 10).build());
    private final Setting<Integer> maxPerMinute = settings.getDefaultGroup().add(
        new IntSetting.Builder().name("gioi-han-moi-phut")
            .description("Giới hạn số lần tự đổi công cụ trong một phút.")
            .defaultValue(30).range(1, 120).sliderRange(1, 60).build());

    private int ticks, switches;
    private long windowStart;
    private int lastSlot = -1;

    public AutoTool() {
        super(BaoPlusAddon.CORE, "auto-tool",
            "Tự chọn công cụ có mining speed cao nhất trong hotbar cho block đang nhắm; có delay và giới hạn đổi/phút.");
    }

    @EventHandler
    private void onTick(TickEvent.Post event) {
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc.player == null || mc.world == null || !(mc.crosshairTarget instanceof BlockHitResult hit)) return;
        if (ticks > 0) { ticks--; return; }
        long now = System.currentTimeMillis();
        if (now - windowStart >= 60_000L) { windowStart = now; switches = 0; }
        if (switches >= maxPerMinute.get()) return;
        var state = mc.world.getBlockState(hit.getBlockPos());
        float bestSpeed = 1.0F;
        int bestSlot = mc.player.getInventory().selectedSlot;
        for (int i = 0; i < 9; i++) {
            var stack = mc.player.getInventory().getStack(i);
            float speed = stack.getMiningSpeedMultiplier(state);
            if (speed > bestSpeed) { bestSpeed = speed; bestSlot = i; }
        }
        if (bestSlot != mc.player.getInventory().selectedSlot) {
            mc.player.getInventory().selectedSlot = bestSlot;
            switches++;
            ticks = delay.get();
            lastSlot = bestSlot;
        }
    }

    @Override public String getInfoString() { return switches + "/" + maxPerMinute.get(); }
}
