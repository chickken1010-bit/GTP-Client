package dev.gtpclient.modules;

import net.minecraft.block.Block;
import net.minecraft.block.Blocks;
import net.minecraft.client.MinecraftClient;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.ChunkPos;

import java.util.ArrayDeque;
import java.util.HashSet;
import java.util.Set;

public final class BaseFinder {
    public static boolean enabled = false;
    private static final int CHUNK_RADIUS = 3;
    private static final int MIN_QUARTZ_CLUSTER = 12;
    private static final Set<Long> scanned = new HashSet<>();
    private static int centerX = Integer.MIN_VALUE, centerZ = Integer.MIN_VALUE, cursor = 0;

    private static final Block[] QUARTZ_BUILD_BLOCKS = {
            Blocks.QUARTZ_BLOCK, Blocks.CHISELED_QUARTZ_BLOCK, Blocks.QUARTZ_PILLAR,
            Blocks.SMOOTH_QUARTZ, Blocks.QUARTZ_BRICKS
    };
    private static final Block[] STORAGE_BLOCKS = {
            Blocks.CHEST, Blocks.TRAPPED_CHEST, Blocks.BARREL, Blocks.HOPPER,
            Blocks.ENDER_CHEST, Blocks.FURNACE, Blocks.BLAST_FURNACE, Blocks.SMOKER
    };

    private BaseFinder() {}

    public static void tick(MinecraftClient client) {
        if (!enabled || client.player == null || client.world == null) return;
        int cx = client.player.getBlockPos().getX() >> 4;
        int cz = client.player.getBlockPos().getZ() >> 4;
        if (Math.abs(cx - centerX) > 2 || Math.abs(cz - centerZ) > 2) {
            centerX = cx;
            centerZ = cz;
            scanned.clear();
            cursor = 0;
        }
        if (client.player.age % 20 != 0) return;

        int diameter = CHUNK_RADIUS * 2 + 1;
        int total = diameter * diameter;
        for (int n = 0; n < total; n++) {
            int index = cursor++ % total;
            int x = centerX + index % diameter - CHUNK_RADIUS;
            int z = centerZ + index / diameter - CHUNK_RADIUS;
            long key = ChunkPos.toLong(x, z);
            if (scanned.contains(key) || !client.world.getChunkManager().isChunkLoaded(x, z)) continue;
            scanned.add(key);
            scanChunk(client, x, z);
            break;
        }
    }

    private static void scanChunk(MinecraftClient client, int chunkX, int chunkZ) {
        Set<BlockPos> quartzBlocks = new HashSet<>();
        int storage = 0;
        int minY = client.world.getBottomY();
        int maxY = client.world.getTopY();
        int startX = chunkX << 4;
        int startZ = chunkZ << 4;

        for (int x = startX; x < startX + 16; x++) {
            for (int z = startZ; z < startZ + 16; z++) {
                for (int y = minY; y < maxY; y++) {
                    BlockPos pos = new BlockPos(x, y, z);
                    Block block = client.world.getBlockState(pos).getBlock();
                    if (isOneOf(block, QUARTZ_BUILD_BLOCKS)) quartzBlocks.add(pos.toImmutable());
                    if (isOneOf(block, STORAGE_BLOCKS)) storage++;
                }
            }
        }

        int largestQuartzCluster = largestConnectedCluster(quartzBlocks);
        int score = largestQuartzCluster * 2 + storage * 8;
        if (largestQuartzCluster >= MIN_QUARTZ_CLUSTER || storage >= 3) {
            client.player.sendMessage(net.minecraft.text.Text.literal(
                    "[GTP] Possible base: chunk " + chunkX + ", " + chunkZ
                            + " | largest quartz cluster=" + largestQuartzCluster
                            + " | storage=" + storage + " | score=" + score
            ), false);
        }
    }

    private static int largestConnectedCluster(Set<BlockPos> remaining) {
        int largest = 0;
        int[][] directions = {{1,0,0},{-1,0,0},{0,1,0},{0,-1,0},{0,0,1},{0,0,-1}};
        ArrayDeque<BlockPos> queue = new ArrayDeque<>();
        while (!remaining.isEmpty()) {
            BlockPos start = remaining.iterator().next();
            remaining.remove(start);
            queue.add(start);
            int size = 0;
            while (!queue.isEmpty()) {
                BlockPos current = queue.removeFirst();
                size++;
                for (int[] d : directions) {
                    BlockPos next = current.add(d[0], d[1], d[2]);
                    if (remaining.remove(next)) queue.addLast(next);
                }
            }
            largest = Math.max(largest, size);
        }
        return largest;
    }

    private static boolean isOneOf(Block target, Block[] blocks) {
        for (Block block : blocks) if (target == block) return true;
        return false;
    }
}
