package dev.baoplus.addon.modules.core;

import dev.baoplus.addon.BaoPlusAddon;
import meteordevelopment.meteorclient.settings.DoubleSetting;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.systems.modules.Module;
import net.minecraft.client.MinecraftClient;

public final class EntityCullHint extends Module {
    private final Setting<Double> scale = settings.getDefaultGroup().add(
        new DoubleSetting.Builder().name("he-so-khoang-cach-thuc-the")
            .description("Hệ số khoảng cách render entity của vanilla; thấp hơn giúp giảm số entity xa được vẽ.")
            .defaultValue(0.7).min(0.2).max(1.0).sliderMin(0.2).sliderMax(1.0).build());

    private Double previous;

    public EntityCullHint() {
        super(BaoPlusAddon.CORE, "entity-cull-hint",
            "Giảm entity distance scaling của vanilla phía client để giảm tải render; không xóa entity khỏi thế giới.");
    }

    @Override
    public void onActivate() {
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc.options == null) return;
        previous = mc.options.getEntityDistanceScaling().getValue();
        mc.options.getEntityDistanceScaling().setValue(scale.get());
    }

    @Override
    public void onDeactivate() {
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc.options != null && previous != null) mc.options.getEntityDistanceScaling().setValue(previous);
        previous = null;
    }

    @Override public String getInfoString() { return String.format(java.util.Locale.ROOT, "%.0f%%", scale.get() * 100); }
}
