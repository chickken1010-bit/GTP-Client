package dev.baoplus.addon.modules.core;

import dev.baoplus.addon.BaoPlusAddon;
import meteordevelopment.meteorclient.settings.BoolSetting;
import meteordevelopment.meteorclient.settings.IntSetting;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.systems.modules.Module;
import net.minecraft.client.MinecraftClient;

/** Tính vùng an toàn và kích thước vùng chạm cho bố cục HUD trên màn hình cảm ứng. */
public final class TouchHudLayout extends Module {
    private final Setting<Integer> safeMargin = settings.getDefaultGroup().add(
        new IntSetting.Builder().name("le-an-toan")
            .description("Khoảng cách tối thiểu từ mép màn hình tới nội dung HUD, tính bằng pixel logic.")
            .defaultValue(8).range(0, 64).sliderRange(0, 32).build());
    private final Setting<Integer> touchTarget = settings.getDefaultGroup().add(
        new IntSetting.Builder().name("kich-thuoc-vung-cham")
            .description("Kích thước tối thiểu đề xuất cho vùng tương tác cảm ứng, tính bằng pixel logic.")
            .defaultValue(40).range(24, 96).sliderRange(24, 64).build());
    private final Setting<Integer> bottomOffset = settings.getDefaultGroup().add(
        new IntSetting.Builder().name("lech-day")
            .description("Khoảng nâng nội dung HUD lên khỏi cạnh dưới màn hình.")
            .defaultValue(12).range(0, 96).sliderRange(0, 48).build());
    private final Setting<Boolean> keepInsideScreen = settings.getDefaultGroup().add(
        new BoolSetting.Builder().name("giu-trong-man-hinh")
            .description("Giới hạn tọa độ HUD trong vùng an toàn để tránh bị cắt khỏi màn hình.")
            .defaultValue(true).build());

    public TouchHudLayout() {
        super(BaoPlusAddon.CORE, "touch-hud-layout",
            "Tính lề an toàn, vùng chạm tối thiểu và giới hạn tọa độ HUD cho màn hình cảm ứng; cung cấp hàm bố cục để module HUD khác sử dụng.");
    }

    public int getSafeMargin() {
        return safeMargin.get();
    }

    public int getTouchTargetSize() {
        return touchTarget.get();
    }

    public int getBottomOffset() {
        return bottomOffset.get();
    }

    public int getSafeLeft() {
        return safeMargin.get();
    }

    public int getSafeTop() {
        return safeMargin.get();
    }

    public int getSafeRight() {
        MinecraftClient mc = MinecraftClient.getInstance();
        return mc == null || mc.getWindow() == null ? safeMargin.get()
            : Math.max(safeMargin.get(), mc.getWindow().getScaledWidth() - safeMargin.get());
    }

    public int getSafeBottom() {
        MinecraftClient mc = MinecraftClient.getInstance();
        return mc == null || mc.getWindow() == null ? safeMargin.get() + bottomOffset.get()
            : Math.max(safeMargin.get(), mc.getWindow().getScaledHeight() - safeMargin.get() - bottomOffset.get());
    }

    public int clampX(int x, int elementWidth) {
        if (!keepInsideScreen.get()) return x;
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc == null || mc.getWindow() == null) return Math.max(safeMargin.get(), x);
        int min = safeMargin.get();
        int max = Math.max(min, mc.getWindow().getScaledWidth() - safeMargin.get() - Math.max(0, elementWidth));
        return Math.max(min, Math.min(max, x));
    }

    public int clampY(int y, int elementHeight) {
        if (!keepInsideScreen.get()) return y;
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc == null || mc.getWindow() == null) return Math.max(safeMargin.get(), y);
        int min = safeMargin.get();
        int max = Math.max(min, mc.getWindow().getScaledHeight() - safeMargin.get() - bottomOffset.get()
            - Math.max(0, elementHeight));
        return Math.max(min, Math.min(max, y));
    }

    @Override
    public String getInfoString() {
        return touchTarget.get() + "px | lề " + safeMargin.get();
    }
}
