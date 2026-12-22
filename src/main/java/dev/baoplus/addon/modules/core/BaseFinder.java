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

/** Quét từng chunk đã tải để phát hiện mật độ block lưu trữ hoặc block quartz đáng chú ý. */
public final class BaseFinder extends Module {
    private final Setting<Integer> radius = settings.getDefaultGroup().add(
        new IntSetting.Builder().name("ban-kinh-quet")
            .description("Bán kính chunk quanh người chơi được phép quét; chỉ quét chunk đã tải.")
            .defaultValue(3).range(1, 8).sliderRange(1, 6).build());
    private final Setting<Integer> storageThreshold = settings.getDefaultGroup().add(
        new IntSetting.Builder().name("nguong-kho")
            .description("Số block lưu trữ tối thiểu trong một chunk để đánh dấu ứng viên.")
            .defaultValue(4).range(1, 64).sliderRange(1, 24).build());
    private final Setting<Integer> quartzThreshold = settings.getDefaultGroup().add(
        new IntSetting.Builder().name("nguong-quartz")
            .description("Số block xây dựng quartz tối thiểu trong một chunk để đánh dấu ứng viên.")
            .defaultValue(24).range(1, 256).sliderRange(1, 96).build());
    private final Setting<Integer> chunksPerTick = settings.getDefaultGroup().add(
        new IntSetting.Builder().name("chunk-moi-dot")
            .description("Số chunk tối đa quét trong mỗi đợt cập nhật; giảm nếu máy yếu.")
            .defaultValue(1).range(1, 4).sliderRange(1, 2).build());

    private final Set<Long> scanned = new HashSet<>();
    private int centerX = Integer.MIN_VALUE;
    private int centerZ = Integer.MIN_VALUE;
    private int cursor;
    private int candidates;

    public BaseFinder() {
        super(BaoPlusAddon.CORE, "base-finder",
            "Tìm chunk có mật độ rương/thùng/phễu hoặc block quartz cao bất thường trong vùng client đã tải; chỉ là gợi ý, không khẳng định có căn cứ.");
    }

    @Override
    public void onActivate() {
        reset();
    }

    @Override
    public void onDeactivate() {
        reset();
    }

    private void reset() {
        scanned.clear();
        centerX = Integer.MIN_VALUE;
        centerZ = Integer.MIN_VALUE;
        cursor = 0;
        candidates = 0;
    }

    @EventHandler
    private void onTick(TickEvent.Post event) {
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc.player == null || mc.world == null) return;
        int cx = mc.player.getBlockX() >> 4;
        int cz = mc.player.getBlockZ() >> 4;
        if (Math.abs(cx - centerX) > 2 || Math.abs(cz - centerZ) > 2) {
            reset();
            centerX = cx;
            centerZ = cz;
        }
        int r = radius.get();
        int diameter = r * 2 + 1;
        int total = diameter * diameter;
        int scannedThisTick = 0;
        int attempts = 0;
        while (scannedThisTick < chunksPerTick.get() && attempts++ < total) {
            int index = cursor++ % total;
            int x = centerX + index % diameter - r;
            int z = centerZ + index / diameter - r;
            long key = ChunkPos.toLong(x, z);
            if (scanned.contains(key) || !mc.world.getChunkManager().isChunkLoaded(x, z)) continue;
            scanned.add(key);
            scannedThisTick++;
            scanChunk(mc, x, z);
        }
    }

    private void scanChunk(MinecraftClient mc, int chunkX, int chunkZ) {
        int storage = 0;
        int quartz = 0;
        int minY = mc.world.getBottomY();
        int maxY = mc.world.getTopY();
        BlockPos.Mutable pos = new BlockPos.Mutable();
        for (int x = chunkX << 4; x < (chunkX << 4) + 16; x++) {
            for (int z = chunkZ << 4; z < (chunkZ << 4) + 16; z++) {
                for (int y = minY; y < maxY; y++) {
                    Block block = mc.world.getBlockState(pos.set(x, y, z)).getBlock();
                    if (isStorage(block)) storage++;
                    if (isQuartz(block)) quartz++;
                }
            }
        }
        if (storage >= storageThreshold.get() || quartz >= quartzThreshold.get()) {
            candidates++;
            info("Ứng viên chunk %d, %d: %d block lưu trữ, %d block quartz (không phải xác nhận căn cứ).",
                chunkX, chunkZ, storage, quartz);
        }
    }

    private static boolean isStorage(Block block) {
        return block == Blocks.CHEST || block == Blocks.TRAPPED_CHEST || block == Blocks.BARREL
            || block == Blocks.HOPPER || block == Blocks.ENDER_CHEST || block == Blocks.SHULKER_BOX;
    }

    private static boolean isQuartz(Block block) {
        return block == Blocks.QUARTZ_BLOCK || block == Blocks.CHISELED_QUARTZ_BLOCK
            || block == Blocks.QUARTZ_PILLAR || block == Blocks.SMOOTH_QUARTZ || block == Blocks.QUARTZ_BRICKS;
    }

    @Override
    public String getInfoString() {
        return candidates + " ứng viên | " + scanned.size() + " chunk";
    }
}
