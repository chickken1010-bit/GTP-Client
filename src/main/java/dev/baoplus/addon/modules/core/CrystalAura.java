package dev.baoplus.addon.modules.core;

import dev.baoplus.addon.BaoPlusAddon;
import meteordevelopment.meteorclient.events.world.TickEvent;
import meteordevelopment.meteorclient.settings.DoubleSetting;
import meteordevelopment.meteorclient.settings.IntSetting;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.decoration.EndCrystalEntity;

import java.util.Comparator;

/** Tấn công end crystal gần nhất trong phạm vi cấu hình theo hồi chiêu. */
public final class CrystalAura extends Module {
    private final Setting<Double> range = settings.getDefaultGroup().add(
        new DoubleSetting.Builder().name("tam-danh")
            .description("Khoảng cách tối đa tới end crystal; máy chủ vẫn kiểm tra reach.")
            .defaultValue(4.0).min(1.0).max(6.0).sliderMin(1.0).sliderMax(5.0).build());
    private final Setting<Integer> delay = settings.getDefaultGroup().add(
        new IntSetting.Builder().name("tre-tick")
            .description("Số tick tối thiểu giữa hai lần tấn công crystal.")
            .defaultValue(2).range(0, 20).sliderRange(0, 10).build());

    private int ticks;

    public CrystalAura() {
        super(BaoPlusAddon.CORE, "crystal-aura",
            "Tự chọn và tấn công end crystal gần nhất; không tự đặt crystal hoặc bypass giới hạn máy chủ.");
    }

    @EventHandler
    private void onTick(TickEvent.Post event) {
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc.player == null || mc.world == null || mc.interactionManager == null) return;
        if (ticks++ < delay.get()) return;
        ticks = 0;
        double max = range.get() * range.get();
        EndCrystalEntity crystal = mc.world.getEntitiesByClass(EndCrystalEntity.class,
            mc.player.getBoundingBox().expand(range.get()),
            entity -> entity.isAlive() && entity.squaredDistanceTo(mc.player) <= max)
            .stream().min(Comparator.comparingDouble(entity -> entity.squaredDistanceTo(mc.player))).orElse(null);
        if (crystal == null || mc.player.getAttackCooldownProgress(0.5F) < 0.9F) return;
        mc.interactionManager.attackEntity(mc.player, crystal);
        mc.player.swingHand(net.minecraft.util.Hand.MAIN_HAND);
    }

    @Override public String getInfoString() { return String.format(java.util.Locale.ROOT, "%.1fm", range.get()); }
}
