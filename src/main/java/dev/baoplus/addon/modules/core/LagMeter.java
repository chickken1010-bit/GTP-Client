package dev.baoplus.addon.modules.core;

import dev.baoplus.addon.BaoPlusAddon;
import meteordevelopment.meteorclient.settings.IntSetting;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.systems.modules.Module;
import net.minecraft.client.MinecraftClient;

public final class LagMeter extends Module {
    private final Setting<Integer> warningFps = settings.getDefaultGroup().add(
        new IntSetting.Builder().name("warning-fps").description("FPS threshold shown as a warning in module info.")
            .defaultValue(30).range(5, 240).sliderRange(5, 120).build()
    );

    public LagMeter() {
        super(BaoPlusAddon.CORE, "lag-meter", "Displays live client FPS and approximate Java heap usage in the Meteor module list.");
    }

    @Override
    public String getInfoString() {
        MinecraftClient mc = MinecraftClient.getInstance();
        long usedMb = (Runtime.getRuntime().totalMemory() - Runtime.getRuntime().freeMemory()) / (1024L * 1024L);
        int fps = mc.getCurrentFps();
        return (fps < warningFps.get() ? "§c" : "§a") + fps + " FPS §7| " + usedMb + " MB";
    }
}
