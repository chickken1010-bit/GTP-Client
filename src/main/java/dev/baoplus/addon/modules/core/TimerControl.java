package dev.baoplus.addon.modules.core;

import dev.baoplus.addon.BaoPlusAddon;
import meteordevelopment.meteorclient.settings.DoubleSetting;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.systems.modules.Module;

/** Điều chỉnh tickTime phía client qua mixin RenderTickCounter.Dynamic. */
public final class TimerControl extends Module {
    private static volatile boolean enabled;
    private static volatile float factor = 1.0F;

    private final Setting<Double> speed = settings.getDefaultGroup().add(
        new DoubleSetting.Builder().name("he-so-tick")
            .description("Hệ số tick client; 1.0 là mặc định, giới hạn thử nghiệm 0.8–1.2.")
            .defaultValue(1.0).min(0.8).max(1.2).sliderMin(0.8).sliderMax(1.2).build());

    public TimerControl() {
        super(BaoPlusAddon.CORE, "timer-control",
            "Điều chỉnh nhịp tick client trong giới hạn nhỏ; server vẫn quyết định tick và có thể phát hiện lệch nhịp.");
    }

    @Override public void onActivate() { factor = speed.get().floatValue(); enabled = true; }
    @Override public void onDeactivate() { enabled = false; factor = 1.0F; }
    public static boolean isEnabled() { return enabled; }
    public static float getFactor() { return factor; }
    @Override public String getInfoString() { return String.format(java.util.Locale.ROOT, "%.2fx", factor); }
}
