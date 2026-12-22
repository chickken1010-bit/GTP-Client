package dev.baoplus.addon.modules.core;

import dev.baoplus.addon.BaoPlusAddon;
import meteordevelopment.meteorclient.settings.DoubleSetting;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.meteorclient.events.world.TickEvent;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.vehicle.BoatEntity;
import net.minecraft.util.math.Vec3d;

public final class BoatFly extends Module {
    private final Setting<Double> horizontalSpeed = settings.getDefaultGroup().add(
        new DoubleSetting.Builder().name("toc-do-ngang")
            .description("Tốc độ di chuyển ngang của thuyền khi bật.")
            .defaultValue(0.35).min(0.05).max(2.0).sliderMin(0.05).sliderMax(1.0).build());
    private final Setting<Double> verticalSpeed = settings.getDefaultGroup().add(
        new DoubleSetting.Builder().name("toc-do-doc")
            .description("Tốc độ bay lên/xuống khi nhấn jump/sneak.")
            .defaultValue(0.25).min(0.05).max(1.5).sliderMin(0.05).sliderMax(0.8).build());

    private BoatEntity activeBoat;
    private boolean previousNoGravity;

    public BoatFly() {
        super(BaoPlusAddon.CORE, "boat-fly",
            "Hỗ trợ điều khiển thuyền theo phím di chuyển và jump/sneak; server có thể ghi đè vị trí hoặc vận tốc.");
    }

    @EventHandler
    private void onTick(TickEvent.Post event) {
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc.player == null || mc.options == null) return;
        if (!(mc.player.getVehicle() instanceof BoatEntity boat)) {
            restoreBoat();
            return;
        }
        if (activeBoat != boat) {
            restoreBoat();
            activeBoat = boat;
            previousNoGravity = boat.hasNoGravity();
        }
        boat.setNoGravity(true);
        double forward = (mc.options.forwardKey.isPressed() ? 1 : 0) - (mc.options.backKey.isPressed() ? 1 : 0);
        double strafe = (mc.options.rightKey.isPressed() ? 1 : 0) - (mc.options.leftKey.isPressed() ? 1 : 0);
        double length = Math.sqrt(forward * forward + strafe * strafe);
        if (length > 0) { forward /= length; strafe /= length; }
        double yaw = Math.toRadians(mc.player.getYaw());
        double x = (-Math.sin(yaw) * forward + Math.cos(yaw) * strafe) * horizontalSpeed.get();
        double z = (Math.cos(yaw) * forward + Math.sin(yaw) * strafe) * horizontalSpeed.get();
        double y = ((mc.options.jumpKey.isPressed() ? 1 : 0) - (mc.options.sneakKey.isPressed() ? 1 : 0)) * verticalSpeed.get();
        boat.setVelocity(new Vec3d(x, y, z));
    }

    private void restoreBoat() {
        if (activeBoat != null && !activeBoat.isRemoved()) activeBoat.setNoGravity(previousNoGravity);
        activeBoat = null;
    }

    @Override public void onDeactivate() { restoreBoat(); }
    @Override public String getInfoString() { return String.format(java.util.Locale.ROOT, "%.2f", horizontalSpeed.get()); }
}
