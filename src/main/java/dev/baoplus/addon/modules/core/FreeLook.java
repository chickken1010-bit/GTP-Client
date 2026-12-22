package dev.baoplus.addon.modules.core;

import dev.baoplus.addon.BaoPlusAddon;
import meteordevelopment.meteorclient.systems.modules.Module;
import net.minecraft.client.MinecraftClient;

/** Giữ hướng nhìn nhân vật và điều khiển hướng camera độc lập khi bật. */
public final class FreeLook extends Module {
    private static volatile boolean enabled;
    private static volatile float cameraYaw;
    private static volatile float cameraPitch;

    public FreeLook() {
        super(BaoPlusAddon.CORE, "free-look",
            "Tách hướng camera khỏi hướng thân nhân vật ở client; thao tác nhìn không tự gửi hướng xoay nhân vật cho máy chủ.");
    }

    @Override
    public void onActivate() {
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc.player != null) {
            cameraYaw = mc.player.getYaw();
            cameraPitch = mc.player.getPitch();
        }
        enabled = true;
    }

    @Override public void onDeactivate() { enabled = false; }

    public static boolean isEnabled() { return enabled; }
    public static float getCameraYaw() { return cameraYaw; }
    public static float getCameraPitch() { return cameraPitch; }

    public static void applyMouseDelta(double deltaX, double deltaY) {
        cameraYaw += (float) (deltaX * 0.15);
        cameraPitch = Math.max(-90.0F, Math.min(90.0F, cameraPitch - (float) (deltaY * 0.15)));
    }

    @Override public String getInfoString() { return "độc lập"; }
}
