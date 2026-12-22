package dev.baoplus.addon.modules.core;

import dev.baoplus.addon.BaoPlusAddon;
import meteordevelopment.meteorclient.events.world.TickEvent;
import meteordevelopment.meteorclient.settings.BoolSetting;
import meteordevelopment.meteorclient.settings.IntSetting;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.projectile.FishingBobberEntity;
import net.minecraft.item.Items;
import net.minecraft.util.Hand;

import java.util.concurrent.ThreadLocalRandom;

public final class AutoFish extends Module {
    private final Setting<Integer> minDelay = settings.getDefaultGroup().add(
        new IntSetting.Builder().name("tre-min")
            .description("Số tick chờ tối thiểu giữa các thao tác câu cá.")
            .defaultValue(8).range(1, 40).sliderRange(1, 20).build());
    private final Setting<Integer> maxDelay = settings.getDefaultGroup().add(
        new IntSetting.Builder().name("tre-max")
            .description("Số tick chờ tối đa khi randomize.")
            .defaultValue(12).range(1, 60).sliderRange(1, 30).build());
    private final Setting<Boolean> randomize = settings.getDefaultGroup().add(
        new BoolSetting.Builder().name("ngau-nhien-hoa")
            .description("Ngẫu nhiên hóa khoảng chờ giữa min/max.")
            .defaultValue(true).build());
    private final Setting<Integer> maxPerMinute = settings.getDefaultGroup().add(
        new IntSetting.Builder().name("gioi-han-moi-phut")
            .description("Giới hạn số lần thả/thu cần câu mỗi phút.")
            .defaultValue(30).range(1, 120).sliderRange(1, 60).build());

    private int ticks, actions;
    private long windowStart;
    private double lastBobberY = Double.NaN;

    public AutoFish() {
        super(BaoPlusAddon.CORE, "auto-fish",
            "Tự thả cần và thu dây khi phao có dấu hiệu giật; phát hiện cá cắn bằng chuyển động phao nên có thể phụ thuộc server.");
    }

    @EventHandler
    private void onTick(TickEvent.Post event) {
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc.player == null || mc.world == null || mc.interactionManager == null) return;
        if (ticks > 0) { ticks--; return; }
        long now = System.currentTimeMillis();
        if (now - windowStart >= 60_000L) { windowStart = now; actions = 0; }
        if (actions >= maxPerMinute.get()) return;
        int rodSlot = -1;
        for (int i = 0; i < 9; i++) if (mc.player.getInventory().getStack(i).isOf(Items.FISHING_ROD)) { rodSlot = i; break; }
        if (rodSlot < 0) return;
        if (mc.player.getInventory().selectedSlot != rodSlot) mc.player.getInventory().selectedSlot = rodSlot;
        FishingBobberEntity bobber = mc.player.fishHook;
        if (bobber == null) {
            mc.interactionManager.interactItem(mc.player, Hand.MAIN_HAND);
            mc.player.swingHand(Hand.MAIN_HAND);
            lastBobberY = Double.NaN;
            actions++;
            schedule();
            return;
        }
        double y = bobber.getY();
        boolean dipped = bobber.getVelocity().y < -0.08 || (!Double.isNaN(lastBobberY) && lastBobberY - y > 0.12);
        lastBobberY = y;
        if (dipped || bobber.getHookedEntity() != null) {
            mc.interactionManager.interactItem(mc.player, Hand.MAIN_HAND);
            mc.player.swingHand(Hand.MAIN_HAND);
            lastBobberY = Double.NaN;
            actions++;
            schedule();
        }
    }

    private void schedule() {
        int min = minDelay.get(), max = Math.max(min, maxDelay.get());
        ticks = randomize.get() && max > min ? ThreadLocalRandom.current().nextInt(min, max + 1) : min;
    }

    @Override public String getInfoString() { return actions + "/" + maxPerMinute.get(); }
}
