package dev.baoplus.addon.modules.core;

import dev.baoplus.addon.BaoPlusAddon;
import meteordevelopment.meteorclient.settings.BoolSetting;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.systems.modules.Module;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.option.ParticlesMode;

public final class NoRenderParticles extends Module {
    private final Setting<Boolean> minimal = settings.getDefaultGroup().add(
        new BoolSetting.Builder().name("giam-hat-toi-thieu")
            .description("Đặt particle quality về mức Minimal để giảm hiệu ứng hạt.")
            .defaultValue(true).build());

    private ParticlesMode previous;

    public NoRenderParticles() {
        super(BaoPlusAddon.CORE, "no-render-particles",
            "Giảm particle quality phía client xuống Minimal và khôi phục cài đặt cũ khi tắt; không ảnh hưởng server.");
    }

    @Override
    public void onActivate() {
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc.options == null) return;
        previous = mc.options.getParticles().getValue();
        if (minimal.get()) mc.options.getParticles().setValue(ParticlesMode.MINIMAL);
    }

    @Override
    public void onDeactivate() {
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc.options != null && previous != null) mc.options.getParticles().setValue(previous);
        previous = null;
    }

    @Override public String getInfoString() { return minimal.get() ? "minimal" : "giữ nguyên"; }
}
