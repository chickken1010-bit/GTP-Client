package dev.baoplus.addon.modules.core;

import dev.baoplus.addon.BaoPlusAddon;
import meteordevelopment.meteorclient.events.world.TickEvent;
import meteordevelopment.meteorclient.settings.IntSetting;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.block.Block;
import net.minecraft.block.Blocks;
import net.minecraft.client.MinecraftClient;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.ChunkPos;

import java.util.HashSet;
import java.util.Set;

/** Tìm chunk có mật độ block lưu trữ cao trong các chunk mà client đã tải. */
public final class PrimeChunkFinder extends Module {
    private final Setting<Integer> radius = settings.getDefaultGroup().add(
        new IntSetting.Builder().name("ban-kinh-chunk")
            .description("Bán kính chunk quanh người chơi được quét.")
            .defaultValue(4).range(1, 10).sliderRange(1, 8).build());
    private final Setting<Integer> storageThreshold = settings.getDefaultGroup().add(
        new IntSetting.Builder().name("nguong-block-luu-tru")
            .description("Số block lưu trữ tối thiểu để xếp chunk vào nhóm đáng chú ý.")
            .defaultValue(8).range(2, 128).sliderRange(2, 32).build());

    private final Set<Long> scanned = new HashSet<>();
    private int centerX = Integer.MIN_VALUE, centerZ = Integer.MIN_VALUE, cursor, matches;

    public PrimeChunkFinder() {
        super(BaoPlusAddon.CORE, "prime-chunk-finder",
            "Tìm chunk có mật độ rương, thùng, phễu và shulker cao; chỉ phân tích chunk đã tải, không xác nhận giá trị chiến lợi phẩm.");
    }

    @Override public void onActivate() { reset(); }
    @Override public void onDeactivate() { reset(); }

    private void reset() {
        scanned.clear(); centerX = Integer.MIN_VALUE; centerZ = Integer.MIN_VALUE; cursor = 0; matches = 0;
    }

    @EventHandler
    private void onTick(TickEvent.Post event) {
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc.player == null || mc.world == null) return;
        int cx = mc.player.getBlockX() >> 4, cz = mc.player.getBlockZ() >> 4;
        if (Math.abs(cx - centerX) > 2 || Math.abs(cz - centerZ) > 2) {
            reset(); centerX = cx; centerZ = cz;
        }
        int d = radius.get() * 2 + 1, total = d * d;
        for (int tries = 0; tries < total; tries++) {
            int i = cursor++ % total, x = centerX + i % d - radius.get(), z = centerZ + i / d - radius.get();
            long key = ChunkPos.toLong(x, z);
            if (scanned.contains(key) || !mc.world.getChunkManager().isChunkLoaded(x, z)) continue;
            scanned.add(key);
            int count = countStorage(mc, x, z);
            if (count >= storageThreshold.get()) {
                matches++;
                info("Prime chunk %d, %d: %d block lưu trữ.", x, z, count);
            }
            break;
        }
    }

    private static int countStorage(MinecraftClient mc, int cx, int cz) {
        int count = 0;
        BlockPos.Mutable pos = new BlockPos.Mutable();
        for (int x = cx << 4; x < (cx << 4) + 16; x++)
            for (int z = cz << 4; z < (cz << 4) + 16; z++)
                for (int y = mc.world.getBottomY(); y < mc.world.getTopY(); y++) {
                    Block b = mc.world.getBlockState(pos.set(x, y, z)).getBlock();
                    if (b == Blocks.CHEST || b == Blocks.TRAPPED_CHEST || b == Blocks.BARREL
                        || b == Blocks.HOPPER || b == Blocks.ENDER_CHEST || b == Blocks.SHULKER_BOX) count++;
                }
        return count;
    }

    @Override public String getInfoString() { return matches + " prime | " + scanned.size() + " chunk"; }
}
