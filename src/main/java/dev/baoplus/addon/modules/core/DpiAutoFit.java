package dev.baoplus.addon.modules.core;

import dev.baoplus.addon.BaoPlusAddon;
import dev.baoplus.addon.util.ScaleGuard;
import meteordevelopment.meteorclient.settings.BoolSetting;
import meteordevelopment.meteorclient.settings.DoubleSetting;
import meteordevelopment.meteorclient.settings.IntSetting;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.systems.modules.Module;
import net.minecraft.client.MinecraftClient;

/** Tự đo mật độ hiển thị và cung cấp cấu hình DPI cho HUD BaoPlus. */
public final class DpiAutoFit extends Module {
    private final Setting<Double> guiScaleClamp = settings.getDefaultGroup().add(
        new DoubleSetting.Builder().name("gioi-han-ty-le")
            .description("Hệ số tỷ lệ tối đa/an toàn cho HUD BaoPlus; luôn được kẹp trong khoảng 0.75x–2.0x.")
            .defaultValue(1.0).min(0.75).max(2.0).sliderMin(0.75).sliderMax(2.0).build());
    private final Setting<Double> dpiOffset = settings.getDefaultGroup().add(
        new DoubleSetting.Builder().name("bu-dpi")
            .description("Bù mật độ điểm ảnh thủ công khi chữ trên ZalithLauncher quá to hoặc quá nhỏ.")
            .defaultValue(1.0).min(0.75).max(2.0).sliderMin(0.75).sliderMax(2.0).build());
    private final Setting<Integer> touchPadding = settings.getDefaultGroup().add(
        new IntSetting.Builder().name("dem-cam-ung")
            .description("Khoảng đệm logic quanh thành phần HUD để tránh chạm nhầm trên màn hình cảm ứng.")
            .defaultValue(4).range(0, 24).sliderRange(0, 16).build());
    private final Setting<Boolean> sharpText = settings.getDefaultGroup().add(
        new BoolSetting.Builder().name("can-pixel-chu")
            .description("Bật làm tròn tọa độ HUD theo pixel logic để hạn chế chữ/viền bị nhòe.")
            .defaultValue(true).build());
    private final Setting<Boolean> showInArrayList = settings.getDefaultGroup().add(
        new BoolSetting.Builder().name("hien-trong-arraylist")
            .description("Hiển thị thông tin tỷ lệ đang dùng trong danh sách module của Meteor.")
            .defaultValue(true).build());

    public DpiAutoFit() {
        super(BaoPlusAddon.CORE, "dpi-auto-fit",
            "Tự đo scale cửa sổ và framebuffer, bù DPI cho HUD ZalithLauncher. Không ép thay đổi GUI scale gốc của Minecraft.");
    }

    public double getHudScale() {
        return ScaleGuard.clamp(guiScaleClamp.get() * dpiOffset.get());
    }

    public double snap(double coordinate) {
        return sharpText.get() ? ScaleGuard.snapToPixel(coordinate, getHudScale()) : coordinate;
    }

    public int getTouchPadding() {
        return touchPadding.get();
    }

    @Override
    public String getInfoString() {
        if (!showInArrayList.get()) return null;
        MinecraftClient mc = MinecraftClient.getInstance();
        ScaleGuard.Metrics metrics = ScaleGuard.measure(mc, dpiOffset.get());
        return String.format(java.util.Locale.ROOT, "%.2fx | GUI %d", 
            ScaleGuard.clamp(metrics.safeScale() * guiScaleClamp.get()), metrics.guiScale());
    }
}
