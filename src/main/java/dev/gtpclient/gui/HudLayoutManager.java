package dev.gtpclient.gui;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Properties;

/** Persistent group and per-element HUD layout state. Element coordinates are relative to their group. */
public final class HudLayoutManager {
    public static final class GroupState {
        public int x, y, width, height;
        public boolean visible = true;
        private GroupState(int x, int y, int width, int height) {
            this.x = x; this.y = y; this.width = width; this.height = height;
        }
    }

    public static final class ElementState {
        public final String id, group;
        public int x, y;
        public boolean visible = true;
        public double scale = 1.0;
        private ElementState(String id, String group, int x, int y) {
            this.id = id; this.group = group; this.x = x; this.y = y;
        }
    }

    @FunctionalInterface
    public interface ElementRenderer {
        int render(DrawContext draw, MinecraftClient client, int x, int y);
    }

    private static final Map<String, GroupState> GROUPS = new LinkedHashMap<>();
    private static final Map<String, ElementState> ELEMENTS = new LinkedHashMap<>();
    private static final List<String> CORE_IDS = List.of(
        "Watermark", "PotionTimer", "ChunkCoordinates", "InventoryLedger", "BlockRadar",
        "FPS", "Coordinates", "Ping", "NameTags", "ArmorHUD", "DurabilityAlert",
        "SessionStats", "PerformanceHUD", "Keystrokes", "ItemStackAggregator"
    );
    private static final List<String> TELEMETRY_IDS = List.of(
        "BiomeTracker", "WorldClock", "LightLevelHUD", "TargetInspector", "InventoryCapacity",
        "FoodStats", "WeatherHUD", "PingTrend", "ServerSession", "TotemCounter",
        "NearbyPlayerCount", "NearbyMobCount", "PortalCoordinate", "WorldBorderHUD",
        "FallDistanceHUD", "VelocityHUD", "BlockStateInspector", "ContainerInfo", "BiomeHistory",
        "SpawnMarker", "TimeSinceDamage", "DirectionHUD", "MovementModeHUD", "VehicleInfoHUD",
        "BlockFaceHUD", "ItemCooldownHUD", "EntityCountHUD", "OffhandInfoHUD", "DeathMarker",
        "FPSGraph", "ChunkEntityCount", "InventoryItemCounter", "ArmorSetHUD", "ModListHUD",
        "PerformanceAdvisor", "MemoryUsageHUD", "WaypointCompass", "BlockReachHUD",
        "ServerConnectionHUD", "BlockBreakEstimator", "ClientTickRateHUD"
    );
    private static boolean loaded;

    private HudLayoutManager() {}

    public static void load() {
        if (loaded) return;
        loaded = true;
        GROUPS.put("core", new GroupState(8, 8, 300, 220));
        GROUPS.put("telemetry", new GroupState(8, 230, 340, 560));
        int y = 0;
        for (String id : CORE_IDS) { ELEMENTS.put(id, new ElementState(id, "core", 0, y + 24)); y += 13; }
        y = 0;
        for (String id : TELEMETRY_IDS) { ELEMENTS.put(id, new ElementState(id, "telemetry", 0, y + 24)); y += 13; }
        try {
            Path file = file();
            if (!Files.exists(file)) return;
            Properties p = new Properties();
            try (var in = Files.newInputStream(file)) { p.load(in); }
            for (var entry : GROUPS.entrySet()) {
                String id = entry.getKey(); GroupState g = entry.getValue();
                g.x = num(p, id + ".x", g.x); g.y = num(p, id + ".y", g.y);
                g.width = num(p, id + ".width", g.width); g.height = num(p, id + ".height", g.height);
                g.visible = Boolean.parseBoolean(p.getProperty(id + ".visible", "true"));
            }
            for (ElementState e : ELEMENTS.values()) {
                String key = "element." + e.id + ".";
                e.x = num(p, key + "x", e.x); e.y = num(p, key + "y", e.y);
                e.visible = Boolean.parseBoolean(p.getProperty(key + "visible", "true"));
                e.scale = decimal(p, key + "scale", 1.0);
                e.x = Math.max(0, Math.min(1000, e.x)); e.y = Math.max(0, Math.min(1000, e.y));
            }
        } catch (IOException ignored) {}
    }

    public static GroupState group(String id) {
        if (!loaded) load();
        return GROUPS.get(id);
    }

    public static ElementState element(String id, String group, int defaultY) {
        if (!loaded) load();
        return ELEMENTS.computeIfAbsent(id, key -> new ElementState(key, group, 0, defaultY));
    }

    public static List<ElementState> elements() {
        if (!loaded) load();
        return new ArrayList<>(ELEMENTS.values());
    }

    public static int renderElement(DrawContext draw, MinecraftClient client, String id,
                                    String groupId, int defaultY, ElementRenderer renderer) {
        GroupState group = group(groupId);
        ElementState element = element(id, groupId, defaultY - group.y);
        if (!element.visible) return defaultY + 11;
        var matrices = draw.getMatrices();
        matrices.push();
        matrices.translate(group.x + element.x, group.y + element.y, 0.0);
        matrices.scale((float) element.scale, (float) element.scale, 1.0f);
        int height;
        try { height = Math.max(1, renderer.render(draw, client, 0, 0)); }
        finally { matrices.pop(); }
        return defaultY + Math.max(11, height);
    }

    public static void clamp(GroupState group, int screenWidth, int screenHeight) {
        group.x = Math.max(0, Math.min(Math.max(0, screenWidth - group.width), group.x));
        group.y = Math.max(0, Math.min(Math.max(0, screenHeight - group.height), group.y));
    }

    public static void save() {
        try {
            Path file = file(); Files.createDirectories(file.getParent());
            Properties p = new Properties();
            for (var entry : GROUPS.entrySet()) {
                String id = entry.getKey(); GroupState g = entry.getValue();
                p.setProperty(id + ".x", Integer.toString(g.x)); p.setProperty(id + ".y", Integer.toString(g.y));
                p.setProperty(id + ".width", Integer.toString(g.width)); p.setProperty(id + ".height", Integer.toString(g.height));
                p.setProperty(id + ".visible", Boolean.toString(g.visible));
            }
            for (ElementState e : ELEMENTS.values()) {
                String key = "element." + e.id + ".";
                p.setProperty(key + "x", Integer.toString(e.x)); p.setProperty(key + "y", Integer.toString(e.y));
                p.setProperty(key + "visible", Boolean.toString(e.visible)); p.setProperty(key + "scale", Double.toString(e.scale));
            }
            Path temporary = file.resolveSibling(file.getFileName() + ".tmp");
            try {
                try (var out = Files.newOutputStream(temporary)) { p.store(out, "BảoPlusClient HUD layout and per-element positions"); }
                try {
                    Files.move(temporary, file, java.nio.file.StandardCopyOption.ATOMIC_MOVE,
                        java.nio.file.StandardCopyOption.REPLACE_EXISTING);
                } catch (java.nio.file.AtomicMoveNotSupportedException ignored) {
                    Files.move(temporary, file, java.nio.file.StandardCopyOption.REPLACE_EXISTING);
                }
            } finally {
                Files.deleteIfExists(temporary);
            }
        } catch (IOException ignored) {}
    }

    private static int num(Properties p, String key, int fallback) {
        try { return Integer.parseInt(p.getProperty(key, Integer.toString(fallback))); }
        catch (NumberFormatException ignored) { return fallback; }
    }

    private static double decimal(Properties p, String key, double fallback) {
        try { return Math.max(0.5, Math.min(2.0, Double.parseDouble(p.getProperty(key, Double.toString(fallback))))); }
        catch (NumberFormatException ignored) { return fallback; }
    }

    private static Path file() {
        return MinecraftClient.getInstance().runDirectory.toPath().resolve("config").resolve("baoplusclient-hud.properties");
    }
}
