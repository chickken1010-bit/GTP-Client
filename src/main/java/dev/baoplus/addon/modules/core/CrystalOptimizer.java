package dev.baoplus.addon.modules.core;

import dev.baoplus.addon.BaoPlusAddon;
import meteordevelopment.meteorclient.events.world.TickEvent;
import meteordevelopment.meteorclient.settings.BoolSetting;
import meteordevelopment.meteorclient.settings.DoubleSetting;
import meteordevelopment.meteorclient.settings.IntSetting;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.decoration.EndCrystalEntity;

import java.util.Comparator;
import java.util.concurrent.ThreadLocalRandom;

/** Tối ưu nhịp đánh crystal bằng khoảng delay có giới hạn, jitter và kiểm tra hồi chiêu. */
public final class CrystalOptimizer extends Module {
    private final Setting<Integer> minDelay = settings.getDefaultGroup().add(
        new IntSetting.Builder().name("delay-min")
            .description("Độ trễ tối thiểu giữa hai lần đánh crystal.")
            .defaultValue(1).range(0, 20).sliderRange(0, 10).build());
    private final Setting<Integer> maxDelay = settings.getDefaultGroup().add(
        new IntSetting.Builder().name("delay-max")
            .description("Độ trễ tối đa giữa hai lần đánh crystal.")
            .defaultValue(3).range(0, 30).sliderRange(0, 15).build());
    private final Setting<Boolean> jitter = settings.getDefaultGroup().add(
        new BoolSetting.Builder().name("jitter")
            .description("Thêm độ trễ ngẫu nhiên trong khoảng min/max để điều chỉnh nhịp.")
            .defaultValue(true).build());
    private final Setting<Boolean> cooldownCheck = settings.getDefaultGroup().add(
        new BoolSetting.Builder().name("kiem-tra-hoi-chieu")
            .description("Chỉ đánh khi hồi chiêu vanilla đạt ít nhất 90%.")
            .defaultValue(true).build());
    private final Setting<Double> range = settings.getDefaultGroup().add(
        new DoubleSetting.Builder().name("tam-danh")
            .description("Khoảng cách tối đa tới end crystal.")
            .defaultValue(4.0).min(1.0).max(6.0).sliderMin(1.0).sliderMax(5.0).build());

    private int ticks;
    private int lastDelay;

    public CrystalOptimizer() {
        super(BaoPlusAddon.CORE, "crystal-optimizer",
            "Điều phối chu kỳ tấn công crystal bằng delay min/max, jitter và kiểm tra hồi chiêu; không làm tăng tốc độ được máy chủ cho phép.");
    }

    @EventHandler
    private void onTick(TickEvent.Post event) {
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc.player == null || mc.world == null || mc.interactionManager == null) return;
        if (ticks > 0) { ticks--; return; }
        double max = range.get() * range.get();
        EndCrystalEntity target = mc.world.getEntitiesByClass(EndCrystalEntity.class,
            mc.player.getBoundingBox().expand(range.get()),
            entity -> entity.isAlive() && entity.squaredDistanceTo(mc.player) <= max)
            .stream().min(Comparator.comparingDouble(entity -> entity.squaredDistanceTo(mc.player))).orElse(null);
        if (target == null) return;
        if (cooldownCheck.get() && mc.player.getAttackCooldownProgress(0.5F) < 0.9F) return;
        mc.interactionManager.attackEntity(mc.player, target);
        mc.player.swingHand(net.minecraft.util.Hand.MAIN_HAND);
        int min = minDelay.get(), maxDelayValue = Math.max(min, maxDelay.get());
        lastDelay = jitter.get() && maxDelayValue > min
            ? ThreadLocalRandom.current().nextInt(min, maxDelayValue + 1) : min;
        ticks = lastDelay;
    }

    @Override public String getInfoString() { return lastDelay + " tick"; }
}
