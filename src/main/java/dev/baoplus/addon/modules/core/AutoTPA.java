package dev.baoplus.addon.modules.core;

import dev.baoplus.addon.BaoPlusAddon;
import dev.baoplus.addon.mixin.ChatHudAccessor;
import meteordevelopment.meteorclient.events.world.TickEvent;
import meteordevelopment.meteorclient.settings.BoolSetting;
import meteordevelopment.meteorclient.settings.IntSetting;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.settings.StringSetting;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.hud.ChatHudLine;

import java.util.Arrays;
import java.util.Locale;
import java.util.regex.Pattern;

public final class AutoTPA extends Module {
    private static final Pattern PLAYER_NAME = Pattern.compile("[A-Za-z0-9_]{3,16}");
    private final Setting<String> whitelist = settings.getDefaultGroup().add(
        new StringSetting.Builder().name("danh-sach-cho-phep")
            .description("Tên người chơi được tự chấp nhận TPA, phân tách bằng dấu phẩy; để trống sẽ không tự accept.")
            .defaultValue("").build());
    private final Setting<Boolean> autoAccept = settings.getDefaultGroup().add(
        new BoolSetting.Builder().name("tu-chap-nhan")
            .description("Tự gửi tpaccept khi chat có yêu cầu từ tên nằm trong whitelist.")
            .defaultValue(true).build());
    private final Setting<String> sendTarget = settings.getDefaultGroup().add(
        new StringSetting.Builder().name("nguoi-nhan-tpa")
            .description("Tên người chơi để gửi /tpa khi bật tùy chọn gửi lúc kích hoạt.")
            .defaultValue("").build());
    private final Setting<Boolean> sendOnActivate = settings.getDefaultGroup().add(
        new BoolSetting.Builder().name("gui-tpa-khi-bat")
            .description("Gửi /tpa đến tên đã cấu hình ngay khi bật module.")
            .defaultValue(false).build());
    private final Setting<Integer> maxPerMinute = settings.getDefaultGroup().add(
        new IntSetting.Builder().name("gioi-han-moi-phut")
            .description("Giới hạn số lệnh TPA gửi/accept tự động mỗi phút.")
            .defaultValue(6).range(1, 30).sliderRange(1, 15).build());

    private int lastSeenTick, commands;
    private long windowStart;

    public AutoTPA() {
        super(BaoPlusAddon.CORE, "auto-tpa",
            "Tự chấp nhận yêu cầu TPA từ whitelist và tùy chọn gửi TPA khi bật; không accept người ngoài danh sách.");
    }

    @Override
    public void onActivate() {
        MinecraftClient mc = MinecraftClient.getInstance();
        lastSeenTick = 0;
        if (mc.inGameHud != null) {
            for (ChatHudLine line : ((ChatHudAccessor) mc.inGameHud.getChatHud()).baoplus$getMessages())
                lastSeenTick = Math.max(lastSeenTick, line.creationTick());
        }
        commands = 0;
        windowStart = System.currentTimeMillis();
        if (sendOnActivate.get()) sendTpa(sendTarget.get());
    }

    @EventHandler
    private void onTick(TickEvent.Post event) {
        if (!autoAccept.get()) return;
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc.inGameHud == null || mc.getNetworkHandler() == null) return;
        long now = System.currentTimeMillis();
        if (now - windowStart >= 60_000L) { windowStart = now; commands = 0; }
        if (commands >= maxPerMinute.get()) return;
        int maxSeenTick = lastSeenTick;
        for (ChatHudLine line : ((ChatHudAccessor) mc.inGameHud.getChatHud()).baoplus$getMessages()) {
            if (line.creationTick() <= lastSeenTick) continue;
            maxSeenTick = Math.max(maxSeenTick, line.creationTick());
            String message = line.content().getString();
            String lower = message.toLowerCase(Locale.ROOT);
            if (lower.contains("requested to teleport to you") || lower.contains("wants to teleport to you")
                || lower.contains("has requested to teleport")) {
                for (String entry : whitelist.get().split(",")) {
                    String name = entry.trim();
                    if (PLAYER_NAME.matcher(name).matches() && message.toLowerCase(Locale.ROOT).contains(name.toLowerCase(Locale.ROOT))) {
                        mc.getNetworkHandler().sendChatCommand("tpaccept " + name);
                        commands++;
                        break;
                    }
                }
            }
        }
        lastSeenTick = maxSeenTick;
    }

    private void sendTpa(String name) {
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc.getNetworkHandler() == null || commands >= maxPerMinute.get()
            || !PLAYER_NAME.matcher(name.trim()).matches()) return;
        mc.getNetworkHandler().sendChatCommand("tpa " + name.trim());
        commands++;
    }

    @Override public String getInfoString() { return commands + "/" + maxPerMinute.get(); }
}
