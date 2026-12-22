package dev.baoplus.addon.modules.core;

import dev.baoplus.addon.BaoPlusAddon;
import meteordevelopment.meteorclient.events.world.TickEvent;
import meteordevelopment.meteorclient.settings.BoolSetting;
import meteordevelopment.meteorclient.settings.IntSetting;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.orbit.EventHandler;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayConnectionEvents;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.TitleScreen;
import net.minecraft.client.gui.screen.multiplayer.ConnectScreen;
import net.minecraft.client.gui.screen.multiplayer.MultiplayerScreen;
import net.minecraft.client.network.ServerAddress;
import net.minecraft.client.network.ServerInfo;

/** Tự kết nối lại máy chủ nhiều người chơi gần nhất sau khi kết nối bị ngắt. */
public final class AutoReconnect extends Module {
    private final Setting<Integer> delaySeconds = settings.getDefaultGroup().add(
        new IntSetting.Builder().name("do-tre-giay")
            .description("Thời gian chờ trước khi thử kết nối lại máy chủ.")
            .defaultValue(5).range(1, 120).sliderRange(1, 30).build());
    private final Setting<Integer> maxAttempts = settings.getDefaultGroup().add(
        new IntSetting.Builder().name("so-lan-thu-toi-da")
            .description("Số lần thử tối đa; đặt 0 để tiếp tục thử cho tới khi kết nối được.")
            .defaultValue(5).range(0, 50).sliderRange(0, 20).build());
    private final Setting<Boolean> showStatus = settings.getDefaultGroup().add(
        new BoolSetting.Builder().name("hien-trang-thai")
            .description("Hiển thị số lần thử kết nối lại trong thông tin module.")
            .defaultValue(true).build());

    private ServerInfo lastServer;
    private int ticksRemaining;
    private int attempts;
    private boolean reconnectPending;

    public AutoReconnect() {
        super(BaoPlusAddon.CORE, "auto-reconnect",
            "Tự kết nối lại máy chủ nhiều người chơi gần nhất sau khi mất kết nối, theo thời gian chờ và giới hạn số lần thử.");
        ClientPlayConnectionEvents.DISCONNECT.register((handler, client) -> {
            if (!isActive() || client == null || client.isInSingleplayer()) return;
            ServerInfo current = client.getCurrentServerEntry();
            if (current != null) lastServer = current;
            if (lastServer == null) return;
            reconnectPending = true;
            ticksRemaining = delaySeconds.get() * 20;
        });
    }

    @Override
    public void onActivate() {
        attempts = 0;
        reconnectPending = false;
        ticksRemaining = 0;
        ServerInfo current = MinecraftClient.getInstance().getCurrentServerEntry();
        if (current != null) lastServer = current;
    }

    @Override
    public void onDeactivate() {
        reconnectPending = false;
        ticksRemaining = 0;
    }

    @EventHandler
    private void onTick(TickEvent.Post event) {
        if (!reconnectPending || lastServer == null) return;
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc == null || mc.player != null) return;
        if (ticksRemaining > 0) {
            ticksRemaining--;
            return;
        }
        int limit = maxAttempts.get();
        if (limit != 0 && attempts >= limit) {
            reconnectPending = false;
            return;
        }
        reconnectPending = false;
        attempts++;
        mc.execute(() -> {
            if (!isActive() || mc.player != null || lastServer == null) return;
            ConnectScreen.connect(new MultiplayerScreen(new TitleScreen()), mc,
                ServerAddress.parse(lastServer.address), lastServer, false, null);
        });
    }

    @Override
    public String getInfoString() {
        if (!showStatus.get()) return null;
        return reconnectPending ? "thử " + attempts + " | " + Math.max(0, ticksRemaining / 20) + "s" : "sẵn sàng";
    }
}
