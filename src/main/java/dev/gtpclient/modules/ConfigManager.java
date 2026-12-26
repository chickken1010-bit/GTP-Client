package dev.gtpclient.modules;

import net.minecraft.client.MinecraftClient;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Properties;

public final class ConfigManager {
    private ConfigManager() {}

    private static Path file() {
        return MinecraftClient.getInstance().runDirectory.toPath()
            .resolve("config").resolve("gtpclient-matrix.properties");
    }

    public static void load() {
        try {
            Path path = file();
            if (!Files.exists(path)) return;
            Properties p = new Properties();
            try (var in = Files.newInputStream(path)) { p.load(in); }

            for (var module : ModuleManager.all()) {
                module.enabled = Boolean.parseBoolean(
                    p.getProperty("module." + module.name, Boolean.toString(module.enabled))
                );
            }

            AutoTotem.delayTicks = integer(p, "autototem.delay", 20, 1, 40);
            BaseFinder.radius = integer(p, "basefinder.radius", 5, 1, 12);
            BaseFinder.minQuartz = integer(p, "basefinder.quartz", 18, 4, 128);
            BaseFinder.minStorage = integer(p, "basefinder.storage", 3, 1, 20);
            ModuleManager.timerRate = integer(p, "timer.rate", 30, 15, 60);
            SimpleFeatures.clickDelayTicks = integer(p, "autoclicker.delay", 2, 1, 20);
            SimpleFeatures.auraRange = integer(p, "killaura.range", 4, 2, 6);
            SimpleFeatures.auraDelay = integer(p, "killaura.delay", 10, 1, 30);
            PlayerFeatures.hungerThreshold = integer(p, "autoeat.hunger", 16, 1, 20);

            PerformanceSettings.hideParticles = bool(p, "performance.hideParticles", true);
            PerformanceSettings.throughWallPlayers = false;
            PerformanceSettings.throughWallStorage = false;
            PerformanceSettings.itemRange = integer(p, "performance.itemRange", 20, 4, 48);
            PerformanceSettings.itemClusterRadius = integer(p, "performance.itemClusterRadius", 4, 1, 12);
            PerformanceSettings.targetFps = integer(p, "performance.targetFps", 45, 20, 120);
            PerformanceSettings.minViewDistance = integer(p, "performance.minViewDistance", 4, 2, 16);
            PerformanceSettings.maxViewDistance = integer(p, "performance.maxViewDistance", 12, 4, 32);

            WorldFeatures.holeRadius = integer(p, "world.holeRadius", 8, 2, 16);
            ModuleSettings.aimRange = integer(p, "aim.range", 5, 2, 12);
            ModuleSettings.aimStrength = integer(p, "aim.strength", 12, 1, 50);
            ModuleSettings.triggerRange = integer(p, "trigger.range", 4, 2, 8);
            ModuleSettings.speedBoost = integer(p, "speed.boost", 25, 5, 80);
            ModuleSettings.elytraBoost = integer(p, "elytra.boost", 35, 5, 100);
            ModuleSettings.zoomDivisor = integer(p, "zoom.divisor", 3, 2, 8);
            ModuleSettings.autoShieldRange = integer(p, "shield.range", 4, 2, 10);
            ModuleSettings.espRange = integer(p, "esp.range", 64, 8, 128);
            ModuleSettings.chunkBorderRadius = integer(p, "chunk.radius", 1, 0, 4);
            ModuleSettings.durabilityPercent = integer(p, "durability.percent", 20, 5, 60);
        } catch (Exception error) {
            System.err.println("[GTP Matrix Safe] Could not load config: " + error.getMessage());
        }
    }

    public static void save() {
        try {
            Path path = file();
            Files.createDirectories(path.getParent());
            Properties p = new Properties();

            for (var module : ModuleManager.all()) {
                boolean enabled = ModuleManager.isMatrixSafeModule(module.name) && module.enabled;
                p.setProperty("module." + module.name, Boolean.toString(enabled));
            }

            p.setProperty("autototem.delay", Integer.toString(AutoTotem.delayTicks));
            p.setProperty("basefinder.radius", Integer.toString(BaseFinder.radius));
            p.setProperty("basefinder.quartz", Integer.toString(BaseFinder.minQuartz));
            p.setProperty("basefinder.storage", Integer.toString(BaseFinder.minStorage));
            p.setProperty("timer.rate", Integer.toString(ModuleManager.timerRate));
            p.setProperty("autoclicker.delay", Integer.toString(SimpleFeatures.clickDelayTicks));
            p.setProperty("killaura.range", Integer.toString(SimpleFeatures.auraRange));
            p.setProperty("killaura.delay", Integer.toString(SimpleFeatures.auraDelay));
            p.setProperty("autoeat.hunger", Integer.toString(PlayerFeatures.hungerThreshold));

            p.setProperty("performance.hideParticles", Boolean.toString(PerformanceSettings.hideParticles));
            p.setProperty("performance.throughWallPlayers", "false");
            p.setProperty("performance.throughWallStorage", "false");
            p.setProperty("performance.itemRange", Integer.toString(PerformanceSettings.itemRange));
            p.setProperty("performance.itemClusterRadius", Integer.toString(PerformanceSettings.itemClusterRadius));
            p.setProperty("performance.targetFps", Integer.toString(PerformanceSettings.targetFps));
            p.setProperty("performance.minViewDistance", Integer.toString(PerformanceSettings.minViewDistance));
            p.setProperty("performance.maxViewDistance", Integer.toString(PerformanceSettings.maxViewDistance));

            p.setProperty("world.holeRadius", Integer.toString(WorldFeatures.holeRadius));
            p.setProperty("aim.range", Integer.toString(ModuleSettings.aimRange));
            p.setProperty("aim.strength", Integer.toString(ModuleSettings.aimStrength));
            p.setProperty("trigger.range", Integer.toString(ModuleSettings.triggerRange));
            p.setProperty("speed.boost", Integer.toString(ModuleSettings.speedBoost));
            p.setProperty("elytra.boost", Integer.toString(ModuleSettings.elytraBoost));
            p.setProperty("zoom.divisor", Integer.toString(ModuleSettings.zoomDivisor));
            p.setProperty("shield.range", Integer.toString(ModuleSettings.autoShieldRange));
            p.setProperty("esp.range", Integer.toString(ModuleSettings.espRange));
            p.setProperty("chunk.radius", Integer.toString(ModuleSettings.chunkBorderRadius));
            p.setProperty("durability.percent", Integer.toString(ModuleSettings.durabilityPercent));

            try (var out = Files.newOutputStream(path)) {
                p.store(out, "GTP Client Matrix Safe settings");
            }
        } catch (Exception error) {
            System.err.println("[GTP Matrix Safe] Could not save config: " + error.getMessage());
        }
    }

    private static boolean bool(Properties p, String key, boolean fallback) {
        return Boolean.parseBoolean(p.getProperty(key, Boolean.toString(fallback)));
    }

    private static int integer(Properties p, String key, int fallback, int min, int max) {
        try {
            return Math.max(min, Math.min(max, Integer.parseInt(
                p.getProperty(key, Integer.toString(fallback))
            )));
        } catch (Exception ignored) {
            return fallback;
        }
    }
}
