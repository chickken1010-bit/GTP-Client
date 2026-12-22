package dev.baoplus.addon.modules.core;

import dev.baoplus.addon.BaoPlusAddon;
import meteordevelopment.meteorclient.events.world.TickEvent;
import meteordevelopment.meteorclient.settings.DoubleSetting;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.client.MinecraftClient;
import net.minecraft.util.math.Vec3d;

/** Di chuyển camera tự do phía client mà không di chuyển thực thể người chơi. */
public final class Freecam extends Module {
    private final Setting<Double> speed = settings.getDefaultGroup().add(
        new DoubleSetting.Builder().name("toc-do")
            .description("Tốc độ di chuyển camera tự do theo block mỗi tick.")
            .defaultValue(0.35).min(0.05).max(2.0).sliderMin(0.05).sliderMax(1.0).build());

    private static volatile boolean enabled;
    private static volatile double x, y, z;
    private static volatile float yaw, pitch;

    public Freecam() {
        super(BaoPlusAddon.CORE, "freecam",
            "Tách vị trí camera khỏi người chơi và di chuyển tự do phía client; vị trí thật của nhân vật không thay đổi.");
    }

    @Override
    public void onActivate() {
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc.player == null) return;
        Vec3d pos = mc.player.getCameraPosVec(1.0F);
        x = pos.x; y = pos.y; z = pos.z;
        yaw = mc.player.getYaw(); pitch = mc.player.getPitch();
        enabled = true;
    }

    @Override public void onDeactivate() { enabled = false; }
    public static boolean isEnabled() { return enabled; }
    public static double getX() { return x; }
    public static double getY() { return y; }
    public static double getZ() { return z; }
    public static float getYaw() { return yaw; }
    public static float getPitch() { return pitch; }

    public static void applyMouseDelta(double dx, double dy) {
        yaw += (float) (dx * 0.15);
        pitch = Math.max(-90.0F, Math.min(90.0F, pitch - (float) (dy * 0.15)));
    }

    @EventHandler
    private void onTick(TickEvent.Post event) {
        MinecraftClient mc = MinecraftClient.getInstance();
        if (!enabled || mc.player == null) return;
        double forward = (mc.options.forwardKey.isPressed() ? 1 : 0) - (mc.options.backKey.isPressed() ? 1 : 0);
        double strafe = (mc.options.rightKey.isPressed() ? 1 : 0) - (mc.options.leftKey.isPressed() ? 1 : 0);
        double vertical = (mc.options.jumpKey.isPressed() ? 1 : 0) - (mc.options.sneakKey.isPressed() ? 1 : 0);
        double length = Math.sqrt(forward * forward + strafe * strafe);
        if (length > 0) { forward /= length; strafe /= length; }
        double radians = Math.toRadians(yaw);
        double velocity = speed.get();
        x += (-Math.sin(radians) * forward + Math.cos(radians) * strafe) * velocity;
        z += (Math.cos(radians) * forward + Math.sin(radians) * strafe) * velocity;
        y += vertical * velocity;
    }

    @Override public String getInfoString() { return String.format(java.util.Locale.ROOT, "%.2f", speed.get()); }
}
