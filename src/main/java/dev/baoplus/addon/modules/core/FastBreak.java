package dev.baoplus.addon.modules.core;

import dev.baoplus.addon.BaoPlusAddon;
import meteordevelopment.meteorclient.settings.IntSetting;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.systems.modules.Module;

/** Giảm cooldown block breaking phía client, không thay tốc độ đào do server tính. */
public final class FastBreak extends Module {
    private static volatile boolean enabled;
    private static volatile int cooldown = 0;

    private final Setting<Integer> breakCooldown = settings.getDefaultGroup().add(
        new IntSetting.Builder().name("cooldown-dao")
            .description("Cooldown đào phía client; giới hạn thấp để tránh spam request.")
            .defaultValue(1).range(0, 3).sliderRange(0, 2).build());

    public FastBreak() {
        super(BaoPlusAddon.CORE, "fast-break",
            "Giảm cooldown đào block phía client; tiến độ và thời gian phá block vẫn do server quyết định.");
    }

    @Override public void onActivate() { cooldown = breakCooldown.get(); enabled = true; }
    @Override public void onDeactivate() { enabled = false; cooldown = 0; }
    public static boolean isEnabled() { return enabled; }
    public static int getCooldown() { return cooldown; }
    @Override public String getInfoString() { return cooldown + " tick"; }
}
