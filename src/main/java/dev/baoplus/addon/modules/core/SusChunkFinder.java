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

/** Phát hiện chunk có mật độ block hiếm hoặc block phòng thủ cao bất thường trong vùng đã tải. */
public final class SusChunkFinder extends Module {
    private final Setting<Integer> radius = settings.getDefaultGroup().add(
        new IntSetting.Builder().name("ban-kinh-quet")
            .description("Bán kính chunk quanh người chơi được phép kiểm tra.")
            .defaultValue(4).range(1, 10).sliderRange(1, 8).build());
    private final Setting<Integer> threshold = settings.getDefaultGroup().add(
        new IntSetting.Builder().name("nguong-dau-hieu")
            .description("Số block đáng chú ý tối thiểu để phát cảnh báo ứng viên.")
            .defaultValue(12).range(1, 128).sliderRange(1, 32).build());

    private final Set<Long> scanned = new HashSet<>();
    private int centerX = Integer.MIN_VALUE, centerZ = Integer.MIN_VALUE, cursor, matches;

    public SusChunkFinder() {
        super(BaoPlusAddon.CORE, "sus-chunk-finder",
            "Tìm chunk có nhiều obsidian, crying obsidian, respawn anchor, lodestone hoặc block netherite; chỉ là tín hiệu thống kê, không kết luận có người chơi/căn cứ.");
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
            int count = countSignals(mc, x, z);
            if (count >= threshold.get()) {
                matches++;
                info("Chunk đáng chú ý %d, %d: %d dấu hiệu block.", x, z, count);
            }
            break;
        }
    }

    private static int countSignals(MinecraftClient mc, int cx, int cz) {
        int count = 0;
        BlockPos.Mutable pos = new BlockPos.Mutable();
        for (int x = cx << 4; x < (cx << 4) + 16; x++)
            for (int z = cz << 4; z < (cz << 4) + 16; z++)
                for (int y = mc.world.getBottomY(); y < mc.world.getTopY(); y++) {
                    Block b = mc.world.getBlockState(pos.set(x, y, z)).getBlock();
                    if (isSignal(b)) count++;
                }
        return count;
    }

    private static boolean isSignal(Block b) {
        return b == Blocks.OBSIDIAN || b == Blocks.CRYING_OBSIDIAN || b == Blocks.RESPAWN_ANCHOR
            || b == Blocks.LODESTONE || b == Blocks.NETHERITE_BLOCK || b == Blocks.ANCIENT_DEBRIS;
    }

    @Override public String getInfoString() { return matches + " nghi vấn | " + scanned.size() + " chunk"; }
}
