package dev.gtpclient.modules;

import net.minecraft.block.Block;
import net.minecraft.block.Blocks;
import net.minecraft.client.MinecraftClient;
import net.minecraft.text.Text;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.world.World;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;

public final class BaseFinder {
    public static boolean enabled = false;
    public static int radius = 5;
    public static int minQuartz = 18;
    public static int minStorage = 3;

    private static final int MAX_FINDINGS = 1024;
    private static final int DEFAULT_MAX_TRACKED_BLOCKS = 4096;
    private static final int MAX_FIRST_SEEN_CHUNKS = 8192;
    private static final Set<Long> SCANNED = new HashSet<>();
    private static final LinkedHashSet<Long> FIRST_SEEN_CHUNKS = new LinkedHashSet<>();
    private static final Map<Long, Integer> FINDINGS = new LinkedHashMap<>();
    private static final LinkedHashSet<BlockPos> STORAGE_POSITIONS = new LinkedHashSet<>();
    private static final LinkedHashSet<BlockPos> PORTAL_POSITIONS = new LinkedHashSet<>();

    private static int centerX = Integer.MIN_VALUE;
    private static int centerZ = Integer.MIN_VALUE;
    private static int cursor;
    private static int lastScanAge = -1_000_000_000;
    private static World lastWorld;

    private static final Block[] QUARTZ = {
        Blocks.QUARTZ_BLOCK, Blocks.CHISELED_QUARTZ_BLOCK, Blocks.QUARTZ_PILLAR,
        Blocks.SMOOTH_QUARTZ, Blocks.QUARTZ_BRICKS
    };
    private static final Block[] STORAGE = {
        Blocks.CHEST, Blocks.TRAPPED_CHEST, Blocks.BARREL, Blocks.HOPPER,
        Blocks.ENDER_CHEST, Blocks.FURNACE, Blocks.BLAST_FURNACE, Blocks.SMOKER
    };

    private BaseFinder() {}

    public static Collection<Long> findings() {
        return Collections.unmodifiableSet(FINDINGS.keySet());
    }

    public static Collection<Long> firstSeenChunks() {
        return Collections.unmodifiableSet(FIRST_SEEN_CHUNKS);
    }

    public static Collection<BlockPos> storagePositions() {
        return Collections.unmodifiableSet(STORAGE_POSITIONS);
    }

    public static Collection<BlockPos> portalPositions() {
        return Collections.unmodifiableSet(PORTAL_POSITIONS);
    }

    public static void tick(MinecraftClient client) {
        if (client == null || client.player == null || client.world == null) {
            return;
        }

        boolean scanBase = enabled;
        boolean scanStash = ModuleManager.on("StashFinder");
        boolean scanQuartz = ModuleManager.on("QuartzDetector");
        boolean scanStorage = scanBase || scanStash || ModuleManager.on("StorageESP");
        boolean scanPortals = ModuleManager.on("PortalFinder");
        boolean scanNewChunks = ModuleManager.on("NewChunks");
        if (!scanBase && !scanStash && !scanQuartz && !scanStorage && !scanPortals && !scanNewChunks) {
            return;
        }

        if (client.world != lastWorld) {
            clear();
            lastWorld = client.world;
        }

        int age = client.player.age;
        if (age < lastScanAge) {
            lastScanAge = -1_000_000_000;
        }
        if (age - lastScanAge < activeScanInterval(scanBase, scanStash, scanQuartz)) {
            return;
        }
        lastScanAge = age;

        int playerChunkX = client.player.getBlockX() >> 4;
        int playerChunkZ = client.player.getBlockZ() >> 4;
        if (centerX == Integer.MIN_VALUE || centerZ == Integer.MIN_VALUE
            || Math.abs(playerChunkX - centerX) > 2 || Math.abs(playerChunkZ - centerZ) > 2) {
            centerX = playerChunkX;
            centerZ = playerChunkZ;
            SCANNED.clear();
            FINDINGS.clear();
            STORAGE_POSITIONS.clear();
            PORTAL_POSITIONS.clear();
            cursor = 0;
        }

        int scanRadius = activeRadius(scanBase, scanStash, scanQuartz, scanStorage, scanPortals, scanNewChunks);
        int diameter = scanRadius * 2 + 1;
        int total = diameter * diameter;
        for (int n = 0; n < total; n++) {
            int index = cursor++ % total;
            int chunkX = centerX + index % diameter - scanRadius;
            int chunkZ = centerZ + index / diameter - scanRadius;
            long key = ChunkPos.toLong(chunkX, chunkZ);

            if (!client.world.getChunkManager().isChunkLoaded(chunkX, chunkZ)) {
                continue;
            }
            if (scanNewChunks) {
                addBounded(FIRST_SEEN_CHUNKS, key, Math.max(256, Math.min(16384, ModuleManager.settingValue("NewChunks", "maxChunks", Integer.class, MAX_FIRST_SEEN_CHUNKS))));
            }
            if (SCANNED.contains(key)) {
                continue;
            }

            SCANNED.add(key);
            if (scanBase || scanStash || scanQuartz || scanStorage || scanPortals) {
                scanChunk(client, chunkX, chunkZ, scanBase, scanStash, scanQuartz, scanStorage, scanPortals);
            }
            break;
        }
    }

    private static int activeRadius(boolean base, boolean stash, boolean quartz, boolean storage,
                                    boolean portals, boolean newChunks) {
        int value = 1;
        if (base) value = Math.max(value, ModuleManager.settingValue("BaseFinder", "scanRadius", Integer.class, radius));
        if (stash) value = Math.max(value, ModuleManager.settingValue("StashFinder", "scanRadius", Integer.class, radius));
        if (quartz) value = Math.max(value, ModuleManager.settingValue("QuartzDetector", "scanRadius", Integer.class, radius));
        if (storage) value = Math.max(value, ModuleManager.settingValue("StorageESP", "scanRadius", Integer.class, radius));
        if (portals) value = Math.max(value, ModuleManager.settingValue("PortalFinder", "scanRadius", Integer.class, radius));
        if (newChunks) value = Math.max(value, ModuleManager.settingValue("NewChunks", "scanRadius", Integer.class, radius));
        return Math.max(1, Math.min(12, value));
    }

    private static int activeScanInterval(boolean base, boolean stash, boolean quartz) {
        int value = 40;
        if (base) value = Math.min(value, ModuleManager.settingValue("BaseFinder", "scanIntervalTicks", Integer.class, 8));
        if (stash) value = Math.min(value, ModuleManager.settingValue("StashFinder", "scanIntervalTicks", Integer.class, 8));
        if (quartz) value = Math.min(value, ModuleManager.settingValue("QuartzDetector", "scanIntervalTicks", Integer.class, 8));
        return Math.max(1, Math.min(40, value));
    }

    private static int maxTrackedBlocks(boolean base, boolean stash, boolean storage, boolean portals) {
        int value = DEFAULT_MAX_TRACKED_BLOCKS;
        if (base) value = ModuleManager.settingValue("BaseFinder", "maxTrackedBlocks", Integer.class, value);
        if (stash) value = Math.max(value, ModuleManager.settingValue("StashFinder", "maxTrackedBlocks", Integer.class, value));
        if (storage) value = Math.max(value, ModuleManager.settingValue("StorageESP", "maxTrackedBlocks", Integer.class, value));
        if (portals) value = Math.max(value, ModuleManager.settingValue("PortalFinder", "maxTrackedBlocks", Integer.class, value));
        return Math.max(256, Math.min(16384, value));
    }

    private static void scanChunk(MinecraftClient client, int chunkX, int chunkZ,
                                  boolean scanBase, boolean scanStash, boolean scanQuartz,
                                  boolean scanStorage, boolean scanPortals) {
        boolean collectQuartz = scanBase || scanQuartz;
        boolean collectStorage = scanBase || scanStash || scanStorage;
        boolean collectPortals = scanPortals;
        int maxTracked = maxTrackedBlocks(scanBase, scanStash, scanStorage, scanPortals);
        Set<BlockPos> quartzBlocks = collectQuartz ? new HashSet<>() : Collections.emptySet();
        int storageCount = 0;

        int minY = client.world.getBottomY();
        int maxY = client.world.getTopY();
        for (int x = chunkX << 4; x < (chunkX << 4) + 16; x++) {
            for (int z = chunkZ << 4; z < (chunkZ << 4) + 16; z++) {
                for (int y = minY; y < maxY; y++) {
                    Block block = client.world.getBlockState(new BlockPos(x, y, z)).getBlock();
                    if (collectQuartz && has(block, QUARTZ)) {
                        quartzBlocks.add(new BlockPos(x, y, z).toImmutable());
                    }
                    if (collectStorage && has(block, STORAGE)) {
                        storageCount++;
                        addBounded(STORAGE_POSITIONS, new BlockPos(x, y, z).toImmutable(), maxTracked);
                    }
                    if (collectPortals && (block == Blocks.NETHER_PORTAL || block == Blocks.END_PORTAL)) {
                        addBounded(PORTAL_POSITIONS, new BlockPos(x, y, z).toImmutable(), maxTracked);
                    }
                }
            }
        }

        int largestQuartzCluster = collectQuartz ? largestCluster(quartzBlocks) : 0;
        int baseQuartzThreshold = scanBase
            ? ModuleManager.settingValue("BaseFinder", "minQuartz", Integer.class, minQuartz) : minQuartz;
        int baseStorageThreshold = scanBase
            ? ModuleManager.settingValue("BaseFinder", "minStorage", Integer.class, minStorage) : minStorage;
        int stashThreshold = scanStash
            ? ModuleManager.settingValue("StashFinder", "minStorage", Integer.class, minStorage) : minStorage;
        int quartzThreshold = scanQuartz
            ? ModuleManager.settingValue("QuartzDetector", "minQuartz", Integer.class, minQuartz) : minQuartz;

        boolean baseMatch = scanBase && (largestQuartzCluster >= baseQuartzThreshold || storageCount >= baseStorageThreshold);
        boolean stashMatch = scanStash && storageCount >= stashThreshold;
        boolean quartzMatch = scanQuartz && largestQuartzCluster >= quartzThreshold;
        if (baseMatch || stashMatch || quartzMatch) {
            long key = ChunkPos.toLong(chunkX, chunkZ);
            int score = largestQuartzCluster * 2 + storageCount * 8;
            FINDINGS.put(key, score);
            while (FINDINGS.size() > MAX_FINDINGS) {
                Long oldest = FINDINGS.keySet().iterator().next();
                FINDINGS.remove(oldest);
            }
            String reason = baseMatch ? "base candidate" : stashMatch ? "storage cluster" : "quartz cluster";
            client.player.sendMessage(Text.literal("[BảoPlusClient] " + reason + " | chunk "
                + chunkX + ", " + chunkZ + " | quartz " + largestQuartzCluster
                + " | storage " + storageCount + " | score " + score), false);
        }
    }

    private static int largestCluster(Set<BlockPos> remaining) {
        int largest = 0;
        int[][] directions = {{1, 0, 0}, {-1, 0, 0}, {0, 1, 0}, {0, -1, 0}, {0, 0, 1}, {0, 0, -1}};
        ArrayDeque<BlockPos> queue = new ArrayDeque<>();
        while (!remaining.isEmpty()) {
            BlockPos start = remaining.iterator().next();
            remaining.remove(start);
            queue.add(start);
            int size = 0;
            while (!queue.isEmpty()) {
                BlockPos current = queue.removeFirst();
                size++;
                for (int[] direction : directions) {
                    BlockPos adjacent = current.add(direction[0], direction[1], direction[2]);
                    if (remaining.remove(adjacent)) queue.addLast(adjacent);
                }
            }
            largest = Math.max(largest, size);
        }
        return largest;
    }

    private static boolean has(Block block, Block[] candidates) {
        for (Block candidate : candidates) if (candidate == block) return true;
        return false;
    }

    private static <T> void addBounded(LinkedHashSet<T> values, T value, int max) {
        if (values.contains(value)) return;
        while (values.size() >= max) {
            T oldest = values.iterator().next();
            values.remove(oldest);
        }
        values.add(value);
    }

    public static void clear() {
        SCANNED.clear();
        FINDINGS.clear();
        STORAGE_POSITIONS.clear();
        PORTAL_POSITIONS.clear();
        FIRST_SEEN_CHUNKS.clear();
        centerX = Integer.MIN_VALUE;
        centerZ = Integer.MIN_VALUE;
        cursor = 0;
        lastScanAge = -1_000_000_000;
        lastWorld = null;
    }
}
