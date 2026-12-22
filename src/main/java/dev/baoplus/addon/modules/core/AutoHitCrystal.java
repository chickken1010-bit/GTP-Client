package dev.baoplus.addon.modules.core;

import dev.baoplus.addon.BaoPlusAddon;
import meteordevelopment.meteorclient.events.world.TickEvent;
import meteordevelopment.meteorclient.settings.BoolSetting;
import meteordevelopment.meteorclient.settings.DoubleSetting;
import meteordevelopment.meteorclient.settings.IntSetting;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.block.Blocks;
import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.decoration.EndCrystalEntity;
import net.minecraft.item.Items;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.BlockHitResult;

import java.util.concurrent.ThreadLocalRandom;

public final class AutoHitCrystal extends Module {
    private final Setting<Double> range = settings.getDefaultGroup().add(
        new DoubleSetting.Builder().name("tam-danh")
            .description("Khoảng cách tối đa để đánh end crystal.")
            .defaultValue(4.0).min(1.0).max(6.0).sliderMin(1.0).sliderMax(5.0).build());
    private final Setting<Integer> minDelay = settings.getDefaultGroup().add(
        new IntSetting.Builder().name("tre-toi-thieu")
            .description("Số tick tối thiểu giữa các chu kỳ crystal.")
            .defaultValue(2).range(0, 20).sliderRange(0, 10).build());
    private final Setting<Integer> maxDelay = settings.getDefaultGroup().add(
        new IntSetting.Builder().name("tre-toi-da")
            .description("Số tick tối đa giữa các chu kỳ crystal.")
            .defaultValue(4).range(0, 30).sliderRange(0, 15).build());
    private final Setting<Boolean> jitter = settings.getDefaultGroup().add(
        new BoolSetting.Builder().name("ngau-nhien-hoa")
            .description("Ngẫu nhiên hóa độ trễ trong khoảng min/max.")
            .defaultValue(true).build());
    private final Setting<Boolean> autoPlace = settings.getDefaultGroup().add(
        new BoolSetting.Builder().name("tu-dat-crystal")
            .description("Đặt crystal khi cầm end crystal và crosshair nhắm obsidian/bedrock.")
            .defaultValue(false).build());
    private final Setting<Boolean> safeMode = settings.getDefaultGroup().add(
        new BoolSetting.Builder().name("che-do-an-toan")
            .description("Không tự đặt crystal khi máu người chơi dưới 8 HP.")
            .defaultValue(true).build());

    private int ticks;

    public AutoHitCrystal() {
        super(BaoPlusAddon.CORE, "auto-hit-crystal",
            "Đánh crystal gần nhất và tùy chọn đặt crystal theo chu kỳ; safe mode chỉ chặn thao tác đặt khi máu thấp, không bảo đảm an toàn trước vụ nổ.");
    }

    @EventHandler
    private void onTick(TickEvent.Post event) {
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc.player == null || mc.world == null || mc.interactionManager == null) return;
        if (ticks > 0) { ticks--; return; }
        double max = range.get() * range.get();
        var crystal = mc.world.getEntitiesByClass(EndCrystalEntity.class, mc.player.getBoundingBox().expand(range.get()),
            entity -> entity.isAlive() && entity.squaredDistanceTo(mc.player) <= max)
            .stream().min(java.util.Comparator.comparingDouble(entity -> entity.squaredDistanceTo(mc.player))).orElse(null);
        if (crystal != null && mc.player.getAttackCooldownProgress(0.5F) >= 0.9F) {
            mc.interactionManager.attackEntity(mc.player, crystal);
            mc.player.swingHand(Hand.MAIN_HAND);
            scheduleNext();
            return;
        }
        if (!autoPlace.get() || !mc.player.getMainHandStack().isOf(Items.END_CRYSTAL)
            || (safeMode.get() && mc.player.getHealth() < 8.0F)
            || !(mc.crosshairTarget instanceof BlockHitResult hit)) return;
        var block = mc.world.getBlockState(hit.getBlockPos()).getBlock();
        if (block != Blocks.OBSIDIAN && block != Blocks.BEDROCK) return;
        mc.interactionManager.interactBlock(mc.player, Hand.MAIN_HAND, hit);
        mc.player.swingHand(Hand.MAIN_HAND);
        scheduleNext();
    }

    private void scheduleNext() {
        int min = minDelay.get(), max = Math.max(min, maxDelay.get());
        ticks = jitter.get() && max > min
            ? ThreadLocalRandom.current().nextInt(min, max + 1) : min;
    }

    @Override public String getInfoString() { return minDelay.get() + "-" + maxDelay.get() + "t"; }
}
