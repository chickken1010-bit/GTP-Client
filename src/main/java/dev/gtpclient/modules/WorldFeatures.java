package dev.gtpclient.modules;

import net.minecraft.block.Blocks;
import net.minecraft.client.MinecraftClient;
import net.minecraft.util.math.BlockPos;

import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.Set;

/** Bounded scanner for common 1x1 bedrock/obsidian safe holes near the player. */
public final class WorldFeatures {
    private static final Set<BlockPos> HOLES = new LinkedHashSet<>();
    public static int holeRadius = 8; private static int maxResults = 256;
    private static int lastScan = Integer.MIN_VALUE;
    private static net.minecraft.world.World lastWorld;

    private WorldFeatures() {}

    public static void tick(MinecraftClient mc) {
        if (!ModuleManager.on("HoleESP") || mc.player == null || mc.world == null) {
            HOLES.clear();
            lastWorld = mc.world;
            return;
        }
        if (mc.world != lastWorld) {
            HOLES.clear();
            lastWorld = mc.world;
            lastScan = Integer.MIN_VALUE;
        }
        int scanInterval = ModuleManager.settingValue("HoleESP", "scanInterval", Integer.class, 10);
        holeRadius = ModuleManager.settingValue("HoleESP", "radius", Integer.class, holeRadius);
        maxResults = ModuleManager.settingValue("HoleESP", "maxResults", Integer.class, maxResults);
        if (mc.player.age - lastScan < Math.max(2, scanInterval)) return;
        lastScan = mc.player.age;
        HOLES.clear();
        BlockPos center = mc.player.getBlockPos();
        int radius = Math.max(2, Math.min(16, holeRadius));
        int minY = Math.max(mc.world.getBottomY() + 1, center.getY() - 3);
        int maxY = Math.min(mc.world.getTopY() - 2, center.getY() + 1);
        for (int x = center.getX() - radius; x <= center.getX() + radius; x++) {
            for (int z = center.getZ() - radius; z <= center.getZ() + radius; z++) {
                for (int y = minY; y <= maxY; y++) {
                    if (HOLES.size() >= Math.max(16, Math.min(512, maxResults))) return;
                    BlockPos feet = new BlockPos(x, y, z);
                    if (!mc.world.getBlockState(feet).isAir() || !mc.world.getBlockState(feet.up()).isAir()) continue;
                    if (!isSafe(mc.world.getBlockState(feet.down()).getBlock())) continue;
                    if (!isSafe(mc.world.getBlockState(feet.north()).getBlock())
                        || !isSafe(mc.world.getBlockState(feet.south()).getBlock())
                        || !isSafe(mc.world.getBlockState(feet.east()).getBlock())
                        || !isSafe(mc.world.getBlockState(feet.west()).getBlock())) continue;
                    HOLES.add(feet.toImmutable());
                }
            }
        }
    }

    private static boolean isSafe(net.minecraft.block.Block block) {
        return block == Blocks.BEDROCK || block == Blocks.OBSIDIAN;
    }

    public static Set<BlockPos> holes() {
        return Collections.unmodifiableSet(HOLES);
    }
}
