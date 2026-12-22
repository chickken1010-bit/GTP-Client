package dev.baoplus.addon.modules.core;

import dev.baoplus.addon.BaoPlusAddon;
import meteordevelopment.meteorclient.settings.DoubleSetting;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.systems.modules.Module;

/** Nâng step height phía client thông qua mixin để bước lên block cao hơn. */
public final class Step extends Module {
    private static volatile float stepHeight = 1.0F;
    private final Setting<Double> height = settings.getDefaultGroup().add(
        new DoubleSetting.Builder().name("do-cao-buoc")
            .description("Độ cao bước tối đa phía client; server có thể từ chối chuyển động bất thường.")
            .defaultValue(1.0).min(0.6).max(2.0).sliderMin(0.6).sliderMax(1.5).build());

    public Step() {
        super(BaoPlusAddon.CORE, "step",
            "Tăng độ cao bước lên block phía client qua mixin; không bảo đảm server chấp nhận và có thể bị anti-cheat phát hiện.");
    }

    @Override public void onActivate() { stepHeight = height.get().floatValue(); isStepActive = true; }
    @Override public void onDeactivate() { isStepActive = false; stepHeight = 0.6F; }
    public static boolean isEnabled() { return isStepActive; }
    private static volatile boolean isStepActive;
    public static float getStepHeight() { return stepHeight; }
    @Override public String getInfoString() { return String.format(java.util.Locale.ROOT, "%.1f", height.get()); }
}
