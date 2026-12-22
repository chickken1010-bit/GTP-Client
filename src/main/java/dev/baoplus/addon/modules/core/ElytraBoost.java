package dev.baoplus.addon.modules.core;

import dev.baoplus.addon.BaoPlusAddon;
import meteordevelopment.meteorclient.settings.DoubleSetting;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.meteorclient.events.world.TickEvent;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.client.MinecraftClient;
import net.minecraft.util.math.Vec3d;

public final class ElytraBoost extends Module {
    private final Setting<Double> acceleration = settings.getDefaultGroup().add(
        new DoubleSetting.Builder().name("gia-toc")
            .description("Gia tốc ngang bổ sung theo hướng nhìn khi đang bay elytra.")
            .defaultValue(0.04).min(0.005).max(0.2).sliderMin(0.005).sliderMax(0.1).build());
    private final Setting<Double> maxSpeed = settings.getDefaultGroup().add(
        new DoubleSetting.Builder().name("toc-do-ngang-toi-da")
            .description("Giới hạn vận tốc ngang phía client sau khi tăng tốc.")
            .defaultValue(2.0).min(0.5).max(4.0).sliderMin(0.5).sliderMax(3.0).build());

    public ElytraBoost() {
        super(BaoPlusAddon.CORE, "elytra-boost",
            "Bổ sung gia tốc ngang phía client khi bay elytra; server có thể ghi đè hoặc phát hiện chuyển động bất thường.");
    }

    @EventHandler
    private void onTick(TickEvent.Post event) {
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc.player == null || !mc.player.isFallFlying()) return;
        Vec3d velocity = mc.player.getVelocity();
        Vec3d look = mc.player.getRotationVec(1.0F);
        double x = velocity.x + look.x * acceleration.get();
        double z = velocity.z + look.z * acceleration.get();
        double horizontal = Math.sqrt(x * x + z * z);
        double cap = maxSpeed.get();
        if (horizontal > cap) { x = x / horizontal * cap; z = z / horizontal * cap; }
        mc.player.setVelocity(x, velocity.y, z);
    }

    @Override public String getInfoString() { return String.format(java.util.Locale.ROOT, "+%.3f", acceleration.get()); }
}
