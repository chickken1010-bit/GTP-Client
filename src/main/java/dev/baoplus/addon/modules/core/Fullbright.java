package dev.baoplus.addon.modules.core;

import dev.baoplus.addon.BaoPlusAddon;
import meteordevelopment.meteorclient.settings.DoubleSetting;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.systems.modules.Module;
import net.minecraft.client.MinecraftClient;

/** Tăng gamma phía client và khôi phục giá trị ban đầu khi tắt module. */
public final class Fullbright extends Module {
    private final Setting<Double> gamma = settings.getDefaultGroup().add(
        new DoubleSetting.Builder().name("muc-gamma")
            .description("Mức gamma hiển thị phía client; không làm sáng thế giới của người chơi khác.")
            .defaultValue(15.0).min(1.0).max(16.0).sliderMin(1.0).sliderMax(16.0).build());
    private double previousGamma = Double.NaN;

    public Fullbright() {
        super(BaoPlusAddon.CORE, "fullbright",
            "Tăng gamma phía client để nhìn rõ hơn trong bóng tối; không thay đổi ánh sáng máy chủ.");
    }

    @Override
    public void onActivate() {
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc != null && mc.options != null) {
            previousGamma = mc.options.getGamma().getValue();
            mc.options.getGamma().setValue(gamma.get());
        }
    }

    @Override
    public void onDeactivate() {
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc != null && mc.options != null && Double.isFinite(previousGamma)) {
            mc.options.getGamma().setValue(previousGamma);
        }
        previousGamma = Double.NaN;
    }

    @Override public String getInfoString() { return String.format(java.util.Locale.ROOT, "%.1fx", gamma.get()); }
}
