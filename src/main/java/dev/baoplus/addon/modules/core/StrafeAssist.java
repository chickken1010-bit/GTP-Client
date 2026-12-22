package dev.baoplus.addon.modules.core;

import dev.baoplus.addon.BaoPlusAddon;
import meteordevelopment.meteorclient.events.world.TickEvent;
import meteordevelopment.meteorclient.settings.BoolSetting;
import meteordevelopment.meteorclient.settings.DoubleSetting;
import meteordevelopment.meteorclient.settings.IntSetting;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.client.MinecraftClient;
import net.minecraft.util.math.Vec3d;

import java.util.concurrent.ThreadLocalRandom;

public final class StrafeAssist extends Module {
    private final Setting<Double> strength = settings.getDefaultGroup().add(
        new DoubleSetting.Builder().name("do-ho-tro")
            .description("Tỷ lệ điều chỉnh vận tốc ngang về hướng input.")
            .defaultValue(0.18).min(0.01).max(0.6).sliderMin(0.01).sliderMax(0.35).build());
    private final Setting<Double> maxSpeed = settings.getDefaultGroup().add(
        new DoubleSetting.Builder().name("toc-do-toi-da")
            .description("Giới hạn vận tốc ngang sau điều chỉnh.")
            .defaultValue(0.7).min(0.1).max(1.2).sliderMin(0.1).sliderMax(0.9).build());
    private final Setting<Integer> delay = settings.getDefaultGroup().add(
        new IntSetting.Builder().name("tre-tick")
            .description("Số tick giữa các lần điều chỉnh.")
            .defaultValue(2).range(1, 20).sliderRange(1, 10).build());
    private final Setting<Integer> maxPerSecond = settings.getDefaultGroup().add(
        new IntSetting.Builder().name("gioi-han-moi-giay")
            .description("Số lần điều chỉnh tối đa mỗi giây.")
            .defaultValue(10).range(1, 20).sliderRange(1, 15).build());
    private final Setting<Boolean> randomize = settings.getDefaultGroup().add(
        new BoolSetting.Builder().name("ngau-nhien-hoa")
            .description("Thêm dao động nhỏ vào lực hỗ trợ để tránh chuyển động quá đều.")
            .defaultValue(true).build());

    private int cooldown, adjustments;
    private long windowStart;

    public StrafeAssist() {
        super(BaoPlusAddon.CORE, "strafe-assist",
            "Hỗ trợ điều hướng vận tốc ngang khi ở trên không; có delay, randomize và giới hạn số lần điều chỉnh.");
    }

    @EventHandler
    private void onTick(TickEvent.Post event) {
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc.player == null || mc.options == null || mc.player.isOnGround()) return;
        if (cooldown > 0) cooldown--;
        long now = System.currentTimeMillis();
        if (now - windowStart >= 1000L) { windowStart = now; adjustments = 0; }
        if (cooldown > 0 || adjustments >= maxPerSecond.get()) return;
        double forward = (mc.options.forwardKey.isPressed() ? 1 : 0) - (mc.options.backKey.isPressed() ? 1 : 0);
        double strafe = (mc.options.rightKey.isPressed() ? 1 : 0) - (mc.options.leftKey.isPressed() ? 1 : 0);
        double length = Math.sqrt(forward * forward + strafe * strafe);
        if (length < 0.01) return;
        forward /= length; strafe /= length;
        double yaw = Math.toRadians(mc.player.getYaw());
        double dx = -Math.sin(yaw) * forward + Math.cos(yaw) * strafe;
        double dz = Math.cos(yaw) * forward + Math.sin(yaw) * strafe;
        double factor = strength.get() * (randomize.get() ? ThreadLocalRandom.current().nextDouble(0.85, 1.15) : 1.0);
        Vec3d velocity = mc.player.getVelocity();
        double x = velocity.x + dx * factor, z = velocity.z + dz * factor;
        double speed = Math.sqrt(x * x + z * z), cap = maxSpeed.get();
        if (speed > cap) { x = x / speed * cap; z = z / speed * cap; }
        mc.player.setVelocity(x, velocity.y, z);
        adjustments++;
        cooldown = delay.get();
    }

    @Override public String getInfoString() { return adjustments + "/" + maxPerSecond.get(); }
}
