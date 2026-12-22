package dev.baoplus.addon.util;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.util.Window;

/**
 * Bộ đo tỷ lệ giao diện dành cho màn hình có DPI bất thường như ZalithLauncher.
 * Không thay đổi kích thước framebuffer của Minecraft; chỉ cung cấp hệ số an toàn
 * để các HUD của BaoPlus dùng thống nhất.
 */
public final class ScaleGuard {
    public static final double MIN_SCALE = 0.75;
    public static final double MAX_SCALE = 2.0;

    private ScaleGuard() {}

    /** Kẹp một hệ số tỷ lệ vào khoảng an toàn, đồng thời xử lý NaN/vô cực. */
    public static double clamp(double value) {
        if (!Double.isFinite(value)) return 1.0;
        return Math.max(MIN_SCALE, Math.min(MAX_SCALE, value));
    }

    /** Đo scale GUI, scale cửa sổ và tỷ lệ framebuffer thực tế. */
    public static Metrics measure(MinecraftClient client, double dpiOffset) {
        if (client == null || client.getWindow() == null) {
            return new Metrics(1.0, 1, 1.0, 1.0, 1.0);
        }

        Window window = client.getWindow();
        double windowScale = window.getScaleFactor();
        int guiScale = client.options == null ? 0 : client.options.getGuiScale().getValue();
        double framebufferX = window.getWidth() > 0
            ? (double) window.getFramebufferWidth() / window.getWidth() : windowScale;
        double framebufferY = window.getHeight() > 0
            ? (double) window.getFramebufferHeight() / window.getHeight() : windowScale;
        double framebufferScale = (framebufferX + framebufferY) * 0.5;
        double effective = clamp(windowScale * dpiOffset);

        return new Metrics(effective, guiScale, windowScale, framebufferScale,
            windowScale == 0.0 ? 1.0 : framebufferScale / windowScale);
    }

    /** Làm tròn tọa độ theo pixel logic để hạn chế đường viền bị nhòe. */
    public static double snapToPixel(double coordinate, double scale) {
        double safe = clamp(scale);
        return Math.round(coordinate * safe) / safe;
    }

    public record Metrics(double safeScale, int guiScale, double windowScale,
                          double framebufferScale, double framebufferRatio) {}
}
