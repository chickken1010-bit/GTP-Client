package dev.baoplus.addon.modules.core;

import dev.baoplus.addon.BaoPlusAddon;
import meteordevelopment.meteorclient.events.world.TickEvent;
import meteordevelopment.meteorclient.settings.DoubleSetting;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.client.MinecraftClient;
import net.minecraft.util.math.BlockPos;

public final class EagleBridge extends Module {
    private final Setting<Double> edgeDistance = settings.getDefaultGroup().add(
        new DoubleSetting.Builder().name("khoang-cach-mep")
            .description("Khoảng cách dự đoán phía trước để kiểm tra block đỡ.")
            .defaultValue(0.65).min(0.2).max(1.5).sliderMin(0.2).sliderMax(1.0).build());

    private boolean forcedSneak;

    public EagleBridge() {
        super(BaoPlusAddon.CORE, "eagle-bridge",
            "Tự giữ sneak khi sắp bước qua mép block để hỗ trợ bridge; không tự đặt block.");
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
            double forwardX = -Math.sin(yaw), forwardZ = Math.cos(yaw);
            double sideX = Math.cos(yaw), sideZ = Math.sin(yaw);
            double dx = (mc.options.forwardKey.isPressed() ? forwardX : 0)
                + (mc.options.backKey.isPressed() ? -forwardX : 0)
                + (mc.options.rightKey.isPressed() ? sideX : 0)
                + (mc.options.leftKey.isPressed() ? -sideX : 0);
            double dz = (mc.options.forwardKey.isPressed() ? forwardZ : 0)
                + (mc.options.backKey.isPressed() ? -forwardZ : 0)
                + (mc.options.rightKey.isPressed() ? sideZ : 0)
                + (mc.options.leftKey.isPressed() ? -sideZ : 0);
            double length = Math.sqrt(dx * dx + dz * dz);
            if (length > 0.001) {
                dx = dx / length * edgeDistance.get();
                dz = dz / length * edgeDistance.get();
                BlockPos below = BlockPos.ofFloored(mc.player.getX() + dx, mc.player.getY() - 0.1, mc.player.getZ() + dz);
                edge = mc.world.getBlockState(below).isAir();
            }
        }
        if (edge && !forcedSneak && !mc.options.sneakKey.isPressed()) {
            mc.options.sneakKey.setPressed(true);
            forcedSneak = true;
        } else if (!edge && forcedSneak) {
            mc.options.sneakKey.setPressed(false);
            forcedSneak = false;
        }
    }

    @Override public void onDeactivate() {
        if (forcedSneak) MinecraftClient.getInstance().options.sneakKey.setPressed(false);
        forcedSneak = false;
    }

    @Override public String getInfoString() { return edgeDistance.get() + " block"; }
}
