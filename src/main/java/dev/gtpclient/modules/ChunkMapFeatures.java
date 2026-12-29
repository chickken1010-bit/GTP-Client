package dev.gtpclient.modules;

import net.minecraft.client.MinecraftClient;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.Heightmap;
import net.minecraft.world.World;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * Session-local chunk intelligence. Reads only chunks already loaded by the client.
 * It does not infer server-side claims, world seeds, or true chunk generation age.
 */
public final class ChunkMapFeatures {
    public static final String[] MODULES = {
        "WorldOverlay", "ChunkHeatmap", "ChunkAgeMap", "ChunkEntityHeatmap",
        "ChunkBlockHeatmap", "ChunkClaimOverlay", "RegionFileOverlay",
        "WorldSeedNotes", "BiomeOverlay", "HeightmapOverlay"
    };
    private static final Map<Long, ChunkInfo> CHUNKS = new LinkedHashMap<>();
    private static World lastWorld;
    private static int lastScanTick = Integer.MIN_VALUE;

    public static final class ChunkInfo {
        public final int x, z, firstSeenTick;
        public int lastSeenTick, entityCount, surfaceSamples, averageSurfaceY;
        public float biomeTemperature;
        private ChunkInfo(int x, int z, int tick) {
            this.x = x; this.z = z; this.firstSeenTick = tick; this.lastSeenTick = tick;
        }
    }

    private ChunkMapFeatures() {}

    public static void tick(MinecraftClient mc) {
        if (mc.player == null || mc.world == null) {
            CHUNKS.clear(); lastWorld = null; lastScanTick = Integer.MIN_VALUE; return;
        }
        if (lastWorld != mc.world) {
            CHUNKS.clear(); lastWorld = mc.world; lastScanTick = Integer.MIN_VALUE;
        }
        boolean active = false;
        for (String name : MODULES) if (ModuleManager.on(name)) { active = true; break; }
        if (!active) return;
        int interval = 20, radius = 4, cap = 256;
        for (String name : MODULES) {
            if (!ModuleManager.on(name)) continue;
            interval = Math.min(interval, ModuleManager.settingValue(name, "scanInterval", Integer.class, 20));
            radius = Math.max(radius, ModuleManager.settingValue(name, "radius", Integer.class, 4));
            cap = Math.max(cap, ModuleManager.settingValue(name, "maxChunks", Integer.class, 256));
        }
        if (mc.player.age - lastScanTick < interval) return;
        lastScanTick = mc.player.age;
        int centerX = mc.player.getBlockX() >> 4, centerZ = mc.player.getBlockZ() >> 4;
        int scanned = 0;
        for (int dx = -radius; dx <= radius && scanned < cap; dx++) {
            for (int dz = -radius; dz <= radius && scanned < cap; dz++) {
                int cx = centerX + dx, cz = centerZ + dz;
                if (!mc.world.getChunkManager().isChunkLoaded(cx, cz)) continue;
                scanned++;
                long key = key(cx, cz);
                ChunkInfo info = CHUNKS.computeIfAbsent(key, ignored -> new ChunkInfo(cx, cz, mc.player.age));
                info.lastSeenTick = mc.player.age;
                sampleSurface(mc.world, info);
                var biomePos = new BlockPos(cx * 16 + 8, mc.player.getBlockY(), cz * 16 + 8);
                info.biomeTemperature = mc.world.getBiome(biomePos).value().getTemperature();
            }
        }
        for (ChunkInfo info : CHUNKS.values()) info.entityCount = 0;
        for (var entity : mc.world.getEntities()) {
            long key = key(entity.getBlockX() >> 4, entity.getBlockZ() >> 4);
            ChunkInfo info = CHUNKS.get(key);
            if (info != null) info.entityCount++;
        }
        while (CHUNKS.size() > cap) {
            Long oldest = CHUNKS.entrySet().stream()
                .min((a, b) -> Integer.compare(a.getValue().lastSeenTick, b.getValue().lastSeenTick))
                .map(Map.Entry::getKey).orElse(null);
            if (oldest == null) break;
            CHUNKS.remove(oldest);
        }
    }

    private static void sampleSurface(World world, ChunkInfo info) {
        int total = 0, samples = 0;
        for (int sx : new int[]{3, 11}) for (int sz : new int[]{3, 11}) {
            int x = info.x * 16 + sx, z = info.z * 16 + sz;
            int y = world.getTopY(Heightmap.Type.WORLD_SURFACE, x, z);
            if (y >= world.getBottomY() && y < world.getTopY()) { total += y; samples++; }
        }
        info.surfaceSamples = samples;
        info.averageSurfaceY = samples == 0 ? world.getBottomY() : total / samples;
    }

    public static List<ChunkInfo> visibleChunks(MinecraftClient mc, String module) {
        if (mc.player == null) return List.of();
        int radius = ModuleManager.settingValue(module, "radius", Integer.class, 4);
        int cx = mc.player.getBlockX() >> 4, cz = mc.player.getBlockZ() >> 4;
        List<ChunkInfo> result = new ArrayList<>();
        for (ChunkInfo info : CHUNKS.values()) {
            if (Math.abs(info.x - cx) <= radius && Math.abs(info.z - cz) <= radius
                && mc.world.getChunkManager().isChunkLoaded(info.x, info.z)) result.add(info);
        }
        return Collections.unmodifiableList(result);
    }

    public static List<int[]> claimedChunks(String raw) {
        List<int[]> result = new ArrayList<>();
        if (raw == null || raw.isBlank()) return result;
        for (String entry : raw.split(";")) {
            String[] pair = entry.trim().split(",", -1);
            if (pair.length != 2) continue;
            try { result.add(new int[]{Integer.parseInt(pair[0].trim()), Integer.parseInt(pair[1].trim())}); }
            catch (NumberFormatException ignored) {}
            if (result.size() >= 256) break;
        }
        return result;
    }

    public static int renderHud(net.minecraft.client.gui.DrawContext draw, MinecraftClient mc, int x, int y) {
        if (ModuleManager.on("WorldSeedNotes") && ModuleManager.settingValue("WorldSeedNotes", "showLabels", Boolean.class, true)) {
            String note = ModuleManager.settingValue("WorldSeedNotes", "notes", String.class, "");
            if (!note.isBlank()) {
                draw.drawTextWithShadow(mc.textRenderer, net.minecraft.text.Text.literal("World notes: " + note.replace('\n', ' ')), x, y, 0xFFFFD080);
                y += 11;
            }
        }
        for (String module : MODULES) {
            if (!ModuleManager.on(module) || module.equals("WorldSeedNotes")\n                || !ModuleManager.settingValue(module, "showLabels", Boolean.class, true)) continue;
            int count = visibleChunks(mc, module).size();
            draw.drawTextWithShadow(mc.textRenderer, net.minecraft.text.Text.literal(module + ": " + count + " loaded chunks"), x, y, 0xFFB9D9FF);
            y += 11;
        }
        return y;
    }

    public static long key(int x, int z) { return ((long) x << 32) ^ (z & 0xffffffffL); }
}
