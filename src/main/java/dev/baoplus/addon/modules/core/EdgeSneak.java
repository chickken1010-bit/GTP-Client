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

public final class EdgeSneak extends Module {
    private final Setting<Double> distance = settings.getDefaultGroup().add(
        new DoubleSetting.Builder().name("khoang-cach-mep")
            .description("Khoảng cách dự đoán tới mép block để tự giữ sneak.")
            .defaultValue(0.6).min(0.2).max(1.5).sliderMin(0.2).sliderMax(1.0).build());
    private final Setting<Integer> minDelay = settings.getDefaultGroup().add(
        new IntSetting.Builder().name("tre-min")
            .description("Độ trễ tối thiểu trước khi kích hoạt sneak tự động.")
            .defaultValue(1).range(0, 20).sliderRange(0, 10).build());
    private final Setting<Integer> maxDelay = settings.getDefaultGroup().add(
        new IntSetting.Builder().name("tre-max")
            .description("Độ trễ tối đa khi randomize.")
            .defaultValue(3).range(0, 30).sliderRange(0, 15).build());
    private final Setting<Boolean> randomize = settings.getDefaultGroup().add(
        new BoolSetting.Builder().name("ngau-nhien-hoa")
            .description("Ngẫu nhiên hóa thời điểm bắt đầu giữ sneak.")
            .defaultValue(false).build());
    private final Setting<Integer> maxHoldTicks = settings.getDefaultGroup().add(
        new IntSetting.Builder().name("giu-toi-da-tick")
            .description("Thời gian giữ sneak tối đa để tránh kẹt trạng thái.")
            .defaultValue(20).range(2, 100).sliderRange(2, 40).build());

    private int delay, heldTicks;
    private boolean forced;

    public EdgeSneak() {
        super(BaoPlusAddon.CORE, "edge-sneak",
            "Tự giữ sneak khi sắp tới mép block và tự nhả sau giới hạn tick; không tự đặt block.");
    }

    @EventHandler
    private void onTick(TickEvent.Post event) {
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc.player == null || mc.world == null || mc.options == null) return;
        boolean moving = mc.options.forwardKey.isPressed() || mc.options.backKey.isPressed()
            || mc.options.leftKey.isPressed() || mc.options.rightKey.isPressed();
        boolean edge = false;
        if (moving && mc.player.isOnGround()) {
            double yaw = Math.toRadians(mc.player.getYaw());
            double dx = -Math.sin(yaw) * distance.get(), dz = Math.cos(yaw) * distance.get();
            if (!mc.options.forwardKey.isPressed()) { dx = 0; dz = 0; }
            BlockPos below = BlockPos.ofFloored(mc.player.getX() + dx, mc.player.getY() - 0.1, mc.player.getZ() + dz);
            edge = mc.world.getBlockState(below).isAir();
        }
        if (edge && !forced && !mc.options.sneakKey.isPressed()) {
            if (delay > 0) { delay--; return; }
            mc.options.sneakKey.setPressed(true);
            forced = true;
            heldTicks = 0;
            int min = minDelay.get(), max = Math.max(min, maxDelay.get());
            delay = randomize.get() && max > min ? ThreadLocalRandom.current().nextInt(min, max + 1) : min;
        } else if (forced) {
            heldTicks++;
            if (!edge || heldTicks >= maxHoldTicks.get()) {
                mc.options.sneakKey.setPressed(false);
                forced = false;
                heldTicks = 0;
            }
        } else if (!edge) delay = minDelay.get();
    }

    @Override public void onDeactivate() {
        if (forced) MinecraftClient.getInstance().options.sneakKey.setPressed(false);
        forced = false; heldTicks = 0; delay = 0;
    }

    @Override public String getInfoString() { return forced ? "đang giữ" : "chờ mép"; }
}
