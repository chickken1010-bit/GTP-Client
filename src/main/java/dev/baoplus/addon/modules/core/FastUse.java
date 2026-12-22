package dev.baoplus.addon.modules.core;

import dev.baoplus.addon.BaoPlusAddon;
import meteordevelopment.meteorclient.settings.IntSetting;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.systems.modules.Module;

/** Giảm cooldown lặp sử dụng item phía client qua mixin MinecraftClient. */
public final class FastUse extends Module {
    private static volatile boolean enabled;
    private static volatile int cooldown = 0;

    private final Setting<Integer> useCooldown = settings.getDefaultGroup().add(
        new IntSetting.Builder().name("cooldown-su-dung")
            .description("Cooldown client tối đa giữa các lần dùng item; server vẫn có thể giới hạn.")
            .defaultValue(1).range(0, 3).sliderRange(0, 2).build());

    public FastUse() {
        super(BaoPlusAddon.CORE, "fast-use",
            "Giảm cooldown lặp sử dụng item phía client; không bỏ cooldown do item hoặc server áp đặt.");
    }

    @Override public void onActivate() { cooldown = useCooldown.get(); enabled = true; }
    @Override public void onDeactivate() { enabled = false; cooldown = 0; }
    public static boolean isEnabled() { return enabled; }
    public static int getCooldown() { return cooldown; }
    @Override public String getInfoString() { return cooldown + " tick"; }
}
