package dev.baoplus.addon.modules.core;

import dev.baoplus.addon.BaoPlusAddon;
import dev.baoplus.addon.util.ScaleGuard;
import meteordevelopment.meteorclient.settings.BoolSetting;
import meteordevelopment.meteorclient.settings.DoubleSetting;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.systems.modules.Module;
import net.minecraft.client.MinecraftClient;

/** Đo và giới hạn tỷ lệ hiển thị để HUD BaoPlus không vỡ bố cục trên ZalithLauncher. */
public final class GuiScaleGuard extends Module {
    private final Setting<Double> compensation = settings.getDefaultGroup().add(
        new DoubleSetting.Builder().name("bu-dpi")
            .description("Hệ số bù DPI thủ công cho HUD; giá trị được giới hạn trong khoảng 0.75x đến 2.0x.")
            .defaultValue(1.0).min(0.75).max(2.0).sliderMin(0.75).sliderMax(2.0).build());
    private final Setting<Boolean> showInArrayList = settings.getDefaultGroup().add(
        new BoolSetting.Builder().name("hien-trong-arraylist")
            .description("Hiển thị tỷ lệ GUI và kích thước framebuffer trong thông tin module.")
            .defaultValue(true).build());

    public GuiScaleGuard() {
        super(BaoPlusAddon.CORE, "gui-scale-guard",
            "Đo GUI scale, window scale và framebuffer; cung cấp tỷ lệ an toàn cho HUD ZalithLauncher. Không sửa GUI scale gốc của Minecraft.");
    }

    public double getSafeScale() {
        return ScaleGuard.measure(MinecraftClient.getInstance(), compensation.get()).safeScale();
    }

    @Override
    public String getInfoString() {
        if (!showInArrayList.get()) return null;
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc == null || mc.getWindow() == null) return "N/A";
        ScaleGuard.Metrics metrics = ScaleGuard.measure(mc, compensation.get());
        return String.format(java.util.Locale.ROOT, "%.2fx | GUI %d | FB %.2fx",
            metrics.safeScale(), metrics.guiScale(), metrics.framebufferScale());
    }
}
