package dev.baoplus.addon.modules.core;

import dev.baoplus.addon.BaoPlusAddon;
import meteordevelopment.meteorclient.events.world.TickEvent;
import meteordevelopment.meteorclient.settings.DoubleSetting;
import meteordevelopment.meteorclient.settings.IntSetting;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.settings.BoolSetting;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.block.Blocks;
import net.minecraft.client.MinecraftClient;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;

import java.util.concurrent.ThreadLocalRandom;

public final class CobwebEscape extends Module {
    private final Setting<Double> boost = settings.getDefaultGroup().add(
        new DoubleSetting.Builder().name("luc-thoat")
            .description("Gia tốc bổ sung theo hướng nhìn khi đang ở mạng nhện.")
            .defaultValue(0.08).min(0.01).max(0.3).sliderMin(0.01).sliderMax(0.15).build());
    private final Setting<Integer> delay = settings.getDefaultGroup().add(
        new IntSetting.Builder().name("tre-tick")
            .description("Số tick giữa các lần hỗ trợ thoát mạng nhện.")
            .defaultValue(2).range(1, 20).sliderRange(1, 10).build());
    private final Setting<Integer> maxPerMinute = settings.getDefaultGroup().add(
        new IntSetting.Builder().name("gioi-han-moi-phut")
            .description("Giới hạn số lần hỗ trợ mỗi phút.")
            .defaultValue(30).range(1, 120).sliderRange(1, 60).build());
    private final Setting<Boolean> randomize = settings.getDefaultGroup().add(
        new BoolSetting.Builder().name("ngau-nhien-hoa")
            .description("Thêm dao động nhỏ vào lực hỗ trợ.")
            .defaultValue(true).build());

    private int ticks, boosts;
    private long windowStart;

    public CobwebEscape() {
        super(BaoPlusAddon.CORE, "cobweb-escape",
            "Tăng nhẹ vận tốc khi ở trong mạng nhện để hỗ trợ thoát; có delay, randomize và giới hạn/phút.");
    }

    @EventHandler
    private void onTick(TickEvent.Post event) {
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc.player == null || mc.world == null) return;
        if (ticks > 0) { ticks--; return; }
        long now = System.currentTimeMillis();
        if (now - windowStart >= 60_000L) { windowStart = now; boosts = 0; }
        if (boosts >= maxPerMinute.get()) return;
        BlockPos pos = mc.player.getBlockPos();
        boolean inWeb = mc.world.getBlockState(pos).isOf(Blocks.COBWEB)
            || mc.world.getBlockState(pos.up()).isOf(Blocks.COBWEB);
        if (!inWeb) return;
        Vec3d velocity = mc.player.getVelocity();
        Vec3d look = mc.player.getRotationVec(1.0F);
        double factor = boost.get() * (randomize.get() ? ThreadLocalRandom.current().nextDouble(0.85, 1.15) : 1.0);
        mc.player.setVelocity(velocity.x + look.x * factor, velocity.y + look.y * factor, velocity.z + look.z * factor);
        boosts++;
        ticks = delay.get();
    }

    @Override public String getInfoString() { return boosts + "/" + maxPerMinute.get(); }
}
