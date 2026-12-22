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
import net.minecraft.util.math.BlockPos;

import java.util.concurrent.ThreadLocalRandom;

public final class Parkour extends Module {
    private final Setting<Double> edgeDistance = settings.getDefaultGroup().add(
        new DoubleSetting.Builder().name("khoang-cach-mep")
            .description("Khoảng cách dự đoán để phát hiện mép block phía trước.")
            .defaultValue(0.65).min(0.2).max(1.5).sliderMin(0.2).sliderMax(1.0).build());
    private final Setting<Integer> minDelay = settings.getDefaultGroup().add(
        new IntSetting.Builder().name("tre-toi-thieu")
            .description("Số tick tối thiểu giữa hai lần nhảy.")
            .defaultValue(6).range(1, 40).sliderRange(1, 20).build());
    private final Setting<Integer> maxDelay = settings.getDefaultGroup().add(
        new IntSetting.Builder().name("tre-toi-da")
            .description("Số tick tối đa giữa hai lần nhảy khi bật randomize.")
            .defaultValue(10).range(1, 60).sliderRange(1, 30).build());
    private final Setting<Boolean> randomize = settings.getDefaultGroup().add(
        new BoolSetting.Builder().name("ngau-nhien-hoa")
            .description("Ngẫu nhiên hóa delay trong khoảng min/max.")
            .defaultValue(true).build());
    private final Setting<Integer> maxPerMinute = settings.getDefaultGroup().add(
        new IntSetting.Builder().name("gioi-han-moi-phut")
            .description("Giới hạn số lần nhảy tự động trong một phút.")
            .defaultValue(20).range(1, 60).sliderRange(1, 30).build());

    private int cooldown, jumps;
    private long windowStart;

    public Parkour() {
        super(BaoPlusAddon.CORE, "parkour",
            "Tự nhảy khi sắp tới mép block và đang di chuyển; có delay, randomize và giới hạn số lần nhảy.");
    }

    @EventHandler
    private void onTick(TickEvent.Post event) {
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc.player == null || mc.world == null || mc.options == null) return;
        if (cooldown > 0) cooldown--;
        long now = System.currentTimeMillis();
        if (now - windowStart >= 60_000L) { windowStart = now; jumps = 0; }
        if (!mc.player.isOnGround() || cooldown > 0 || jumps >= maxPerMinute.get()) return;
        boolean moving = mc.options.forwardKey.isPressed() || mc.options.backKey.isPressed()
            || mc.options.leftKey.isPressed() || mc.options.rightKey.isPressed();
        if (!moving) return;
        double yaw = Math.toRadians(mc.player.getYaw());
        double dx = -Math.sin(yaw) * edgeDistance.get(), dz = Math.cos(yaw) * edgeDistance.get();
        if (!mc.options.forwardKey.isPressed()) { dx = 0; dz = 0; }
        BlockPos ahead = BlockPos.ofFloored(mc.player.getX() + dx, mc.player.getY() - 0.1, mc.player.getZ() + dz);
        if (!mc.world.getBlockState(ahead).isAir()) return;
        mc.player.jump();
        jumps++;
        int min = minDelay.get(), max = Math.max(min, maxDelay.get());
        cooldown = randomize.get() && max > min ? ThreadLocalRandom.current().nextInt(min, max + 1) : min;
    }

    @Override public String getInfoString() { return jumps + "/" + maxPerMinute.get(); }
}
