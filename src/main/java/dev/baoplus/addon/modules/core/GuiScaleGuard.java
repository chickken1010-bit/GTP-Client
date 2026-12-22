package dev.baoplus.addon.modules.core;

import dev.baoplus.addon.BaoPlusAddon;
import meteordevelopment.meteorclient.settings.DoubleSetting;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.systems.modules.Module;
import net.minecraft.client.MinecraftClient;

public final class GuiScaleGuard extends Module {
    private final Setting<Double> compensation = settings.getDefaultGroup().add(
        new DoubleSetting.Builder()
            .name("dpi-compensation")
            .description("Manual display-density compensation used by BaoPlus HUD renderers.")
            .defaultValue(1.0)
            .min(0.75)
            .max(2.0)
            .sliderMin(0.75)
            .sliderMax(2.0)
            .build()
    );

    public GuiScaleGuard() {
        super(BaoPlusAddon.CORE, "gui-scale-guard", "Measures window scale and provides a clamped DPI factor for BaoPlus overlays.");
    }

    public double getSafeScale() {
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc.getWindow() == null) return compensation.get();
        double nativeScale = mc.getWindow().getScaleFactor();
        return Math.max(0.75, Math.min(2.0, nativeScale * compensation.get()));
    }

    @Override
    public String getInfoString() {
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc.getWindow() == null) return "N/A";
        return String.format(java.util.Locale.ROOT, "%.2fx / %dx%d", getSafeScale(),
            mc.getWindow().getFramebufferWidth(), mc.getWindow().getFramebufferHeight());
    }
}
