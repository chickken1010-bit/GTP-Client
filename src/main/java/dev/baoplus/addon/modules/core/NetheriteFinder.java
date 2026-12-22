package dev.baoplus.addon.modules.core;

import dev.baoplus.addon.BaoPlusAddon;
import meteordevelopment.meteorclient.events.world.TickEvent;
import meteordevelopment.meteorclient.settings.IntSetting;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.block.Blocks;
import net.minecraft.client.MinecraftClient;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.ChunkPos;

import java.util.HashSet;
import java.util.Set;

/** Thống kê ancient debris và block netherite trong chunk Nether đã được client tải. */
public final class NetheriteFinder extends Module {
    private final Setting<Integer> radius = settings.getDefaultGroup().add(
        new IntSetting.Builder().name("ban-kinh-chunk")
            .description("Bán kính chunk quanh người chơi được quét.")
            .defaultValue(3).range(1, 8).sliderRange(1, 6).build());
    private final Setting<Integer> threshold = settings.getDefaultGroup().add(
        new IntSetting.Builder().name("nguong-phat-hien")
            .description("Số ancient debris/netherite block tối thiểu để báo chunk.")
            .defaultValue(2).range(1, 32).sliderRange(1, 12).build());

    private final Set<Long> scanned = new HashSet<>();
    private int centerX = Integer.MIN_VALUE, centerZ = Integer.MIN_VALUE, cursor, matches;

    public NetheriteFinder() {
        super(BaoPlusAddon.CORE, "netherite-finder",
            "Tìm chunk Nether đã tải có ancient debris hoặc block netherite; không thể nhìn thấy chunk chưa tải hay vượt anti-xray máy chủ.");
    }

    @Override public void onActivate() { reset(); }
    @Override public void onDeactivate() { reset(); }

    private void reset() {
        scanned.clear(); centerX = Integer.MIN_VALUE; centerZ = Integer.MIN_VALUE; cursor = 0; matches = 0;
    }

    @EventHandler
    private void onTick(TickEvent.Post event) {
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc.player == null || mc.world == null || !mc.world.getRegistryKey().getValue().getPath().equals("the_nether")) return;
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
            int count = 0;
            BlockPos.Mutable pos = new BlockPos.Mutable();
            for (int bx = x << 4; bx < (x << 4) + 16; bx++)
                for (int bz = z << 4; bz < (z << 4) + 16; bz++)
                    for (int y = mc.world.getBottomY(); y < mc.world.getTopY(); y++) {
                        var block = mc.world.getBlockState(pos.set(bx, y, bz)).getBlock();
                        if (block == Blocks.ANCIENT_DEBRIS || block == Blocks.NETHERITE_BLOCK) count++;
                    }
            if (count >= threshold.get()) {
                matches++;
                info("Netherite chunk %d, %d: %d block.", x, z, count);
            }
            break;
        }
    }

    @Override public String getInfoString() { return matches + " chunk | " + scanned.size() + " đã quét"; }
}
