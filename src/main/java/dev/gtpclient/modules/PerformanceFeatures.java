package dev.gtpclient.modules;

import net.minecraft.client.MinecraftClient;

/** Lightweight client performance helpers. No forced garbage collection is used. */
public final class PerformanceFeatures {
    private static int originalViewDistance = -1;
    private static int sampleTicks;

    private PerformanceFeatures() {}

    public static void tick(MinecraftClient client) {
        if (!ModuleManager.on("DynamicRenderDistance")) {
            restoreViewDistance(client);
            return;
        }
        if (client.options == null || client.player == null || client.world == null) return;
        int sampleInterval = ModuleManager.settingValue("DynamicRenderDistance", "sampleIntervalTicks", Integer.class, 40);\n        if (sampleTicks++ < sampleInterval) return;
        sampleTicks = 0;

        int current = client.options.getViewDistance().getValue();
        int min = Math.min(PerformanceSettings.minViewDistance, PerformanceSettings.maxViewDistance);
        int max = Math.max(PerformanceSettings.minViewDistance, PerformanceSettings.maxViewDistance);
        int fps = client.getCurrentFps();

        if (originalViewDistance < 0) originalViewDistance = current;
        if (fps > 0 && fps < targetFps - lowMargin && current > min) {
            client.options.getViewDistance().setValue(current - 1);
        } else if (fps >= targetFps + highMargin && current < Math.min(max, originalViewDistance)) {
            client.options.getViewDistance().setValue(current + 1);
        }
    }

    private static void restoreViewDistance(MinecraftClient client) {
        if (originalViewDistance >= 0 && client.options != null) {
            client.options.getViewDistance().setValue(originalViewDistance);
            originalViewDistance = -1;
        }
        sampleTicks = 0;
    }
}
