package dev.baoplus.addon.modules.core;

import dev.baoplus.addon.BaoPlusAddon;
import meteordevelopment.meteorclient.events.world.TickEvent;
import meteordevelopment.meteorclient.settings.IntSetting;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.client.MinecraftClient;

/** Theo dõi tọa độ chunk hiện tại và số chunk đang được client tải quanh người chơi. */
public final class ChunkFinder extends Module {
    private final Setting<Integer> radius = settings.getDefaultGroup().add(
        new IntSetting.Builder().name("ban-kinh-chunk")
            .description("Bán kính kiểm tra chunk đã tải quanh người chơi, tính theo số chunk.")
            .defaultValue(4).range(1, 12).sliderRange(1, 8).build());
    private final Setting<Integer> updateTicks = settings.getDefaultGroup().add(
        new IntSetting.Builder().name("chu-ky-cap-nhat-tick")
            .description("Số tick giữa hai lần cập nhật thống kê chunk để giảm tải CPU.")
            .defaultValue(20).range(5, 100).sliderRange(5, 40).build());

    private int ticks;
    private int loaded;
    private int chunkX;
    private int chunkZ;

    public ChunkFinder() {
        super(BaoPlusAddon.CORE, "chunk-finder",
            "Theo dõi chunk người chơi đang đứng và đếm các chunk đã tải trong bán kính cấu hình; không đọc chunk chưa được máy chủ gửi.");
    }

    @Override
    public void onActivate() {
        ticks = 0;
        loaded = 0;
    }

    @EventHandler
    private void onTick(TickEvent.Post event) {
        if (++ticks < updateTicks.get()) return;
        ticks = 0;
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc.player == null || mc.world == null) {
            loaded = 0;
            return;
        }
        chunkX = mc.player.getBlockX() >> 4;
        chunkZ = mc.player.getBlockZ() >> 4;
        int count = 0;
        int r = radius.get();
        for (int x = chunkX - r; x <= chunkX + r; x++) {
            for (int z = chunkZ - r; z <= chunkZ + r; z++) {
                if (mc.world.getChunkManager().isChunkLoaded(x, z)) count++;
            }
        }
        loaded = count;
    }

    public int getLoadedChunkCount() {
        return loaded;
    }

    @Override
    public String getInfoString() {
        return loaded + " chunk | " + chunkX + ", " + chunkZ;
    }
}
