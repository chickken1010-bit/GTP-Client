package dev.gtpclient.modules;

import net.minecraft.client.MinecraftClient;
import net.minecraft.util.math.BlockPos;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Base64;
import java.util.Collections;
import java.util.List;

public final class WaypointManager {
    public record Waypoint(String name, int x, int y, int z, String dimension) {}
    private static final List<Waypoint> WAYPOINTS = new ArrayList<>();

    private WaypointManager() {}

    public static void load() {
        WAYPOINTS.clear();
        Path file = file();
        if (!Files.exists(file)) {
            Path legacy = MinecraftClient.getInstance().runDirectory.toPath().resolve("config").resolve("gtpclient-waypoints.tsv");
            if (!Files.exists(legacy)) return;
            try { Files.copy(legacy, file); } catch (IOException ignored) { file = legacy; }
        }
        try {
            for (String line : Files.readAllLines(file, StandardCharsets.UTF_8)) {
                String[] p = line.split("\\t", 5);
                if (p.length != 5) continue;
                String name = new String(Base64.getUrlDecoder().decode(p[0]), StandardCharsets.UTF_8);
                WAYPOINTS.add(new Waypoint(name, Integer.parseInt(p[1]), Integer.parseInt(p[2]),
                    Integer.parseInt(p[3]), p[4]));
            }
        } catch (Exception ignored) {
            WAYPOINTS.clear();
        }
    }

    public static boolean addCurrent(MinecraftClient mc, String name) {
        if (mc.player == null || mc.world == null || name == null || name.isBlank()) return false;
        String clean = name.trim().replaceAll("[^A-Za-z0-9_-]", "_");
        if (clean.isBlank()) return false;
        WAYPOINTS.removeIf(w -> w.name().equalsIgnoreCase(clean)
            && w.dimension().equals(mc.world.getRegistryKey().getValue().toString()));
        BlockPos pos = mc.player.getBlockPos();
        WAYPOINTS.add(new Waypoint(clean, pos.getX(), pos.getY(), pos.getZ(),
            mc.world.getRegistryKey().getValue().toString()));
        save();
        return true;
    }

    public static boolean remove(String name) {
        boolean removed = WAYPOINTS.removeIf(w -> w.name().equalsIgnoreCase(name));
        if (removed) save();
        return removed;
    }

    public static List<Waypoint> all() {
        return Collections.unmodifiableList(WAYPOINTS);
    }

    private static Path file() {
        return MinecraftClient.getInstance().runDirectory.toPath().resolve("config").resolve("baoplusclient-waypoints.tsv");
    }

    private static void save() {
        try {
            Path path = file();
            Files.createDirectories(path.getParent());
            List<String> lines = new ArrayList<>();
            for (Waypoint w : WAYPOINTS) {
                String name = Base64.getUrlEncoder().withoutPadding()
                    .encodeToString(w.name().getBytes(StandardCharsets.UTF_8));
                lines.add(name + "\t" + w.x() + "\t" + w.y() + "\t" + w.z() + "\t" + w.dimension());
            }
            Files.write(path, lines, StandardCharsets.UTF_8);
        } catch (IOException ignored) {}
    }
}
