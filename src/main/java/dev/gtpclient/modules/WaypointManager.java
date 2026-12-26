package dev.gtpclient.modules;

import net.minecraft.client.MinecraftClient;
import net.minecraft.util.math.BlockPos;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.AtomicMoveNotSupportedException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.ArrayList;
import java.util.Base64;
import java.util.List;

public final class WaypointManager {
    public record Waypoint(String name, int x, int y, int z, String dimension) {}

    private static final int MAX_WAYPOINTS = 512;
    private static final String HEADER = "BPC-WAYPOINTS\t2";
    private static final List<Waypoint> WAYPOINTS = new ArrayList<>();

    private WaypointManager() {}

    public static void load() {
        WAYPOINTS.clear();
        Path target = file();
        Path source = target;
        if (!Files.exists(source)) {
            Path config = MinecraftClient.getInstance().runDirectory.toPath().resolve("config");
            Path[] legacyFiles = {
                config.resolve("baoplusclient-waypoints.tsv"),
                config.resolve("gtpclient-waypoints.tsv")
            };
            for (Path candidate : legacyFiles) {
                if (Files.exists(candidate)) {
                    source = candidate;
                    break;
                }
            }
        }
        if (!Files.exists(source)) return;

        boolean needsMigration = !source.equals(target);
        try {
            List<String> lines = Files.readAllLines(source, StandardCharsets.UTF_8);
            boolean versioned = !lines.isEmpty() && HEADER.equals(lines.get(0));
            needsMigration |= !versioned;
            int start = versioned ? 1 : 0;

            for (int i = start; i < lines.size() && WAYPOINTS.size() < MAX_WAYPOINTS; i++) {
                String[] parts = lines.get(i).split("\\t", 5);
                if (parts.length != 5) continue;
                try {
                    String name = decode(parts[0]);
                    int x = Integer.parseInt(parts[1]);
                    int y = Integer.parseInt(parts[2]);
                    int z = Integer.parseInt(parts[3]);
                    String dimension = versioned ? decode(parts[4]) : parts[4];
                    if (!validName(name) || !validDimension(dimension)) continue;
                    WAYPOINTS.removeIf(w -> w.name().equalsIgnoreCase(name)
                        && w.dimension().equals(dimension));
                    WAYPOINTS.add(new Waypoint(name, x, y, z, dimension));
                } catch (RuntimeException ignored) {
                    // Skip only the malformed row; keep valid waypoints from the same file.
                }
            }
        } catch (IOException ignored) {
            WAYPOINTS.clear();
            return;
        }

        if (needsMigration) save();
    }

    public static boolean addCurrent(MinecraftClient mc, String name) {
        if (mc == null || mc.player == null || mc.world == null || name == null) return false;
        String clean = normalizeName(name);
        if (!validName(clean)) return false;

        String dimension = mc.world.getRegistryKey().getValue().toString();
        if (!validDimension(dimension)) return false;
        List<Waypoint> previous = new ArrayList<>(WAYPOINTS);
        WAYPOINTS.removeIf(w -> w.name().equalsIgnoreCase(clean) && w.dimension().equals(dimension));
        if (WAYPOINTS.size() >= MAX_WAYPOINTS) {
            WAYPOINTS.clear();
            WAYPOINTS.addAll(previous);
            return false;
        }

        BlockPos pos = mc.player.getBlockPos();
        WAYPOINTS.add(new Waypoint(clean, pos.getX(), pos.getY(), pos.getZ(), dimension));
        if (save()) return true;
        WAYPOINTS.clear();
        WAYPOINTS.addAll(previous);
        return false;
    }

    public static boolean remove(String name) {
        if (name == null || name.isBlank()) return false;
        List<Waypoint> previous = new ArrayList<>(WAYPOINTS);
        boolean removed = WAYPOINTS.removeIf(w -> w.name().equalsIgnoreCase(name.trim()));
        if (!removed) return false;
        if (save()) return true;
        WAYPOINTS.clear();
        WAYPOINTS.addAll(previous);
        return false;
    }

    public static List<Waypoint> all() {
        return List.copyOf(WAYPOINTS);
    }

    private static String normalizeName(String raw) {
        return raw.trim().replaceAll("[\\p{Cntrl}]", "")
            .replaceAll("[^\\p{L}\\p{N} _-]", "_")
            .replaceAll("\\s+", " ");
    }

    private static boolean validName(String name) {
        return name != null && !name.isBlank() && name.length() <= 32
            && name.indexOf('\t') < 0 && name.indexOf('\n') < 0 && name.indexOf('\r') < 0;
    }

    private static boolean validDimension(String dimension) {
        return dimension != null && dimension.matches("[a-z0-9_.-]+:[a-z0-9_./-]+");
    }

    private static String encode(String value) {
        return Base64.getUrlEncoder().withoutPadding()
            .encodeToString(value.getBytes(StandardCharsets.UTF_8));
    }

    private static String decode(String value) {
        return new String(Base64.getUrlDecoder().decode(value), StandardCharsets.UTF_8);
    }

    private static Path file() {
        return MinecraftClient.getInstance().runDirectory.toPath()
            .resolve("config").resolve("baoplusclient").resolve("waypoints.tsv");
    }

    private static boolean save() {
        Path path = file();
        Path temporary = path.resolveSibling(path.getFileName() + ".tmp");
        try {
            Files.createDirectories(path.getParent());
            List<String> lines = new ArrayList<>();
            lines.add(HEADER);
            for (Waypoint waypoint : WAYPOINTS) {
                lines.add(encode(waypoint.name()) + "\t" + waypoint.x() + "\t" + waypoint.y()
                    + "\t" + waypoint.z() + "\t" + encode(waypoint.dimension()));
            }
            Files.write(temporary, lines, StandardCharsets.UTF_8);
            try {
                Files.move(temporary, path, StandardCopyOption.ATOMIC_MOVE, StandardCopyOption.REPLACE_EXISTING);
            } catch (AtomicMoveNotSupportedException ignored) {
                Files.move(temporary, path, StandardCopyOption.REPLACE_EXISTING);
            }
            return true;
        } catch (IOException error) {
            try { Files.deleteIfExists(temporary); } catch (IOException ignored) {}
            return false;
        }
    }
}
