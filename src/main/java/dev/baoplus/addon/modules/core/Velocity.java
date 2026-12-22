package dev.baoplus.addon.modules.core;

import dev.baoplus.addon.BaoPlusAddon;
import meteordevelopment.meteorclient.events.world.TickEvent;
import meteordevelopment.meteorclient.settings.DoubleSetting;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.client.MinecraftClient;
import net.minecraft.util.math.Vec3d;

/** Giảm vận tốc trong cửa sổ bị đánh ở client bằng hệ số ngang/dọc; không làm thay đổi chuyển động nhảy/rơi bình thường. */
public final class Velocity extends Module {
    private final Setting<Double> horizontal = settings.getDefaultGroup().add(
        new DoubleSetting.Builder().name("luc-ngang")
            .description("Tỷ lệ vận tốc ngang được giữ lại; 1.0 là nguyên bản, 0.0 là triệt tiêu phía client.")
            .defaultValue(0.8).min(0.0).max(1.0).sliderMin(0.0).sliderMax(1.0).build());
    private final Setting<Double> vertical = settings.getDefaultGroup().add(
        new DoubleSetting.Builder().name("luc-doc")
            .description("Tỷ lệ vận tốc dọc được giữ lại; máy chủ có thể ghi đè giá trị.")
            .defaultValue(0.9).min(0.0).max(1.0).sliderMin(0.0).sliderMax(1.0).build());

    public Velocity() {
        super(BaoPlusAddon.CORE, "velocity",
            "Giảm vận tốc khi đang trong cửa sổ hurtTime để tránh tác động nhảy/rơi bình thường; server vẫn có thể đồng bộ lại.");
    }

    @EventHandler
    private void onTick(TickEvent.Post event) {
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc.player == null || mc.player.isOnGround() || mc.player.isSpectator() || mc.player.hurtTime <= 0) return;
        Vec3d velocity = mc.player.getVelocity();
        double h = horizontal.get(), v = vertical.get();
        if (h == 1.0 && v == 1.0) return;
        mc.player.setVelocity(velocity.x * h, velocity.y * v, velocity.z * h);
    }

    @Override public String getInfoString() { return String.format(java.util.Locale.ROOT, "H %.0f%% | V %.0f%%", horizontal.get() * 100, vertical.get() * 100); }
}
