package dev.baoplus.addon.modules.core;

import dev.baoplus.addon.BaoPlusAddon;
import meteordevelopment.meteorclient.systems.modules.Module;

/** Cho phép camera góc nhìn thứ ba đi xuyên vật cản phía client. */
public final class CameraClip extends Module {
    private static volatile boolean enabled;

    public CameraClip() {
        super(BaoPlusAddon.CORE, "camera-clip",
            "Bỏ kiểm tra va chạm camera góc nhìn thứ ba phía client; không thay đổi va chạm nhân vật hoặc vị trí trên máy chủ.");
    }

    @Override public void onActivate() { enabled = true; }
    @Override public void onDeactivate() { enabled = false; }
    public static boolean isEnabled() { return enabled; }
    @Override public String getInfoString() { return "third-person"; }
}
