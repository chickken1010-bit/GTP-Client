package dev.gtpclient.modules;

import net.minecraft.client.MinecraftClient;
import net.minecraft.registry.Registries;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.Set;

/**
 * BlockRadar searches only already-loaded client chunks. It never requests
 * hidden chunks and cannot reveal blocks that the server has not sent.
 */
public final class BlockRadar {
    private static final Set<BlockPos> MATCHES = new LinkedHashSet<>();
    private static World lastWorld;
    private static int lastScanTick = Integer.MIN_VALUE;
    private BlockRadar() {}

    public static void tick(MinecraftClient client) {
        if (!ModuleManager.on("BlockRadar") || client.player == null || client.world == null) {
            MATCHES.clear();
            lastWorld = client.world;
            return;
        }
        if (client.world != lastWorld) {
            MATCHES.clear();
            lastWorld = client.world;
            lastScanTick = Integer.MIN_VALUE;
        }
        int refresh = ModuleManager.settingValue("BlockRadar","refreshTicks",Integer.class,20);
        if (client.player.age - lastScanTick < refresh) return;
        lastScanTick = client.player.age;
        MATCHES.clear();
        int radius = ModuleManager.settingValue("BlockRadar","radius",Integer.class,8);
        int vertical = ModuleManager.settingValue("BlockRadar","verticalRange",Integer.class,4);
        int max = ModuleManager.settingValue("BlockRadar","maxResults",Integer.class,128);
        Set<?> rawTargets = ModuleManager.settingValue("BlockRadar","targets",Set.class,Set.of());
        Set<String> targets = new LinkedHashSet<>();
        for (Object value : rawTargets) if (value instanceof String id) targets.add(id);
        if (targets.isEmpty()) return;
        BlockPos center = client.player.getBlockPos();
        int minY = Math.max(client.world.getBottomY(),center.getY()-vertical);
        int maxY = Math.min(client.world.getTopY()-1,center.getY()+vertical);
        for (int x=center.getX()-radius;x<=center.getX()+radius;x++) {
            for (int z=center.getZ()-radius;z<=center.getZ()+radius;z++) {
                if (!client.world.getChunkManager().isChunkLoaded(x>>4,z>>4)) continue;
                for (int y=minY;y<=maxY;y++) {
                    BlockPos pos = new BlockPos(x,y,z);
                    String id = Registries.BLOCK.getId(client.world.getBlockState(pos).getBlock()).toString();
                    if (targets.contains(id)) {
                        MATCHES.add(pos.toImmutable());
                        if (MATCHES.size() >= max) return;
                    }
                }
            }
        }
    }

    public static void clear(){MATCHES.clear();lastWorld=null;lastScanTick=Integer.MIN_VALUE;}
    public static Set<BlockPos> matches() { return Collections.unmodifiableSet(MATCHES); }
}
