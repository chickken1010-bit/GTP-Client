package dev.baoplus.addon.modules.core;

import dev.baoplus.addon.BaoPlusAddon;
import meteordevelopment.meteorclient.settings.BoolSetting;
import meteordevelopment.meteorclient.settings.IntSetting;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.settings.StringSetting;
import meteordevelopment.meteorclient.systems.modules.Module;
import net.minecraft.client.MinecraftClient;

import java.util.concurrent.ThreadLocalRandom;
import java.util.regex.Pattern;

public final class AutoSellMacro extends Module {
    private static final Pattern SAFE_COMMAND = Pattern.compile("[A-Za-z0-9_ ]{1,64}");
    private final Setting<String> command = settings.getDefaultGroup().add(
        new StringSetting.Builder().name("lenh-ban")
            .description("Lệnh server dùng để bán đồ, không nhập dấu / ở đầu.")
            .defaultValue("sell all").build());
    private final Setting<Boolean> sendOnActivate = settings.getDefaultGroup().add(
        new BoolSetting.Builder().name("gui-khi-bat")
            .description("Gửi lệnh bán một lần khi bật module.")
            .defaultValue(true).build());
    private final Setting<Integer> cooldown = settings.getDefaultGroup().add(
        new IntSetting.Builder().name("tre-lenh-tick")
            .description("Số tick tối thiểu giữa các lần gửi lệnh.")
            .defaultValue(100).range(20, 1200).sliderRange(20, 600).build());
    private final Setting<Integer> maxPerMinute = settings.getDefaultGroup().add(
        new IntSetting.Builder().name("gioi-han-moi-phut")
            .description("Giới hạn số lệnh macro mỗi phút.")
            .defaultValue(1).range(1, 10).sliderRange(1, 5).build());

    private int ticks, commands;
    private long windowStart;

    public AutoSellMacro() {
        super(BaoPlusAddon.CORE, "auto-sell-macro",
            "Gửi lệnh bán do người dùng cấu hình khi bật module; lệnh chỉ hoạt động nếu server hỗ trợ và có giới hạn gửi.");
    }

    @Override
    public void onActivate() {
        ticks = cooldown.get();
        commands = 0;
        windowStart = System.currentTimeMillis();
        if (sendOnActivate.get()) sendSellCommand();
    }

    private void sendSellCommand() {
        MinecraftClient mc = MinecraftClient.getInstance();
        String value = command.get().trim().replaceFirst("^/", "");
        if (mc.getNetworkHandler() == null || commands >= maxPerMinute.get()
            || !SAFE_COMMAND.matcher(value).matches()) return;
        mc.getNetworkHandler().sendChatCommand(value);
        commands++;
        ticks = cooldown.get();
    }

    @Override public String getInfoString() { return commands + "/" + maxPerMinute.get(); }
}
