package dev.baoplus.addon.modules.core;

import dev.baoplus.addon.BaoPlusAddon;
import meteordevelopment.meteorclient.settings.DoubleSetting;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.systems.modules.Module;

/** Điều chỉnh hệ số slowdown khi dùng vật phẩm qua mixin ClientPlayerEntity. */
public final class NoSlow extends Module {
    private static volatile float factor = 1.0F;

    private final Setting<Double> movementFactor = settings.getDefaultGroup().add(
        new DoubleSetting.Builder().name("he-so-di-chuyen")
            .description("Hệ số chuyển động khi dùng item; 1.0 bỏ slowdown vanilla, server vẫn có thể kiểm tra.")
            .defaultValue(1.0).min(0.2).max(1.0).sliderMin(0.2).sliderMax(1.0).build());

    public NoSlow() {
        super(BaoPlusAddon.CORE, "no-slow",
            "Giảm slowdown khi dùng vật phẩm bằng cách thay hệ số input client; server có thể phát hiện hoặc ghi đè.");
    }

    @Override public void onActivate() { factor = movementFactor.get().floatValue(); isActiveFlag = true; }
    @Override public void onDeactivate() { isActiveFlag = false; factor = 0.2F; }
    public static boolean isEnabled() { return isActiveFlag; }
    private static volatile boolean isActiveFlag;
    public static float getFactor() { return factor; }
    @Override public String getInfoString() { return String.format(java.util.Locale.ROOT, "%.0f%%", factor * 100); }
}
