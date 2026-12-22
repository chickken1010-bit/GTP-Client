package dev.baoplus.addon.modules.core;

import dev.baoplus.addon.BaoPlusAddon;
import meteordevelopment.meteorclient.events.world.TickEvent;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.client.MinecraftClient;

/** Đếm thời gian module được bật trong phiên chơi hiện tại. */
public final class SessionStats extends Module {
    private long ticks;

    public SessionStats() {
        super(BaoPlusAddon.CORE, "session-stats",
            "Đếm thời gian hoạt động của module trong phiên chơi hiện tại; bộ đếm đặt lại khi tắt module.");
    }

    @Override
    public void onActivate() {
        ticks = 0;
    }

    @EventHandler
    private void onTick(TickEvent.Post event) {
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc.player != null && mc.world != null) ticks++;
    }

    @Override
    public String getInfoString() {
        long seconds = ticks / 20;
        return String.format("%02d:%02d:%02d", seconds / 3600, (seconds / 60) % 60, seconds % 60);
    }
}
