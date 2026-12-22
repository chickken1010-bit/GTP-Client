package dev.baoplus.addon.modules.core;

import dev.baoplus.addon.BaoPlusAddon;
import meteordevelopment.meteorclient.events.world.TickEvent;
import meteordevelopment.meteorclient.settings.DoubleSetting;
import meteordevelopment.meteorclient.settings.IntSetting;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.client.MinecraftClient;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;

public final class SafeWalk extends Module {
    private final Setting<Double> movementFactor = settings.getDefaultGroup().add(
        new DoubleSetting.Builder().name("he-so-giam")
            .description("Hệ số vận tốc ngang còn lại khi bước tiếp theo không có block đỡ.")
            .defaultValue(0.0).min(0.0).max(0.5).sliderMin(0.0).sliderMax(0.25).build());
    private final Setting<IntSetting> unused = null;

    public SafeWalk() {
        super(BaoPlusAddon.CORE, "safe-walk",
            "Giảm vận tốc ngang khi bước tiếp theo không có block đỡ để tránh rơi mép; chỉ xử lý phía client.");
    }

    @EventHandler
    private void onTick(TickEvent.Post event) {
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc.player == null || mc.world == null || !mc.player.isOnGround() || mc.player.isSneaking()) return;
        Vec3d velocity = mc.player.getVelocity();
        if (Math.abs(velocity.x) + Math.abs(velocity.z) < 0.02) return;
        BlockPos nextSupport = BlockPos.ofFloored(mc.player.getX() + velocity.x * 1.5,
            mc.player.getY() - 0.1, mc.player.getZ() + velocity.z * 1.5);
        if (mc.world.getBlockState(nextSupport).isAir()) {
            double factor = movementFactor.get();
            mc.player.setVelocity(velocity.x * factor, velocity.y, velocity.z * factor);
        }
    }

    @Override public String getInfoString() { return String.format(java.util.Locale.ROOT, "%.0f%%", movementFactor.get() * 100); }
}
