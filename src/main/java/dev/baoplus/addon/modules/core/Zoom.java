package dev.baoplus.addon.modules.core;

import dev.baoplus.addon.BaoPlusAddon;
import meteordevelopment.meteorclient.settings.IntSetting;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.systems.modules.Module;
import net.minecraft.client.MinecraftClient;

/** Thu nhỏ FOV phía client khi bật module và khôi phục khi tắt. */
public final class Zoom extends Module {
    private final Setting<Integer> zoomFov = settings.getDefaultGroup().add(
        new IntSetting.Builder().name("fov-zoom")
            .description("FOV khi zoom; giá trị càng thấp thì hình ảnh càng phóng to.")
            .defaultValue(30).range(10, 90).sliderRange(10, 70).build());
    private int previousFov = -1;

    public Zoom() {
        super(BaoPlusAddon.CORE, "zoom",
            "Thu hẹp FOV hiển thị phía client; khôi phục FOV ban đầu khi tắt module.");
    }

    @Override
    public void onActivate() {
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc.options != null) {
            previousFov = mc.options.getFov().getValue();
            mc.options.getFov().setValue(zoomFov.get());
        }
    }

    @Override
    public void onDeactivate() {
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc.options != null && previousFov >= 0) mc.options.getFov().setValue(previousFov);
        previousFov = -1;
    }

    @Override public String getInfoString() { return "FOV " + zoomFov.get(); }
}
