package dev.baoplus.addon.modules.core;

import dev.baoplus.addon.BaoPlusAddon;
import meteordevelopment.meteorclient.systems.modules.Module;

/** Tắt sương mù đồ họa phía client thông qua mixin của BackgroundRenderer. */
public final class NoFog extends Module {
    private static volatile boolean enabled;

    public NoFog() {
        super(BaoPlusAddon.CORE, "no-fog",
            "Giảm sương mù render phía client; không tăng tầm tải chunk hoặc bỏ giới hạn tầm nhìn máy chủ.");
    }

    @Override public void onActivate() { enabled = true; }
    @Override public void onDeactivate() { enabled = false; }
    public static boolean isEnabled() { return enabled; }
    @Override public String getInfoString() { return "client"; }
}
