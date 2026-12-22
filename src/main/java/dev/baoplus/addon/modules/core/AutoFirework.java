package dev.baoplus.addon.modules.core;

import dev.baoplus.addon.BaoPlusAddon;
import meteordevelopment.meteorclient.events.world.TickEvent;
import meteordevelopment.meteorclient.settings.DoubleSetting;
import meteordevelopment.meteorclient.settings.IntSetting;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.client.MinecraftClient;
import net.minecraft.item.Items;
import net.minecraft.util.Hand;

public final class AutoFirework extends Module {
    private final Setting<Double> minSpeed = settings.getDefaultGroup().add(
        new DoubleSetting.Builder().name("toc-do-toi-thieu")
            .description("Dùng pháo hoa khi tốc độ ngang elytra thấp hơn ngưỡng.")
            .defaultValue(0.7).min(0.1).max(2.5).sliderMin(0.1).sliderMax(1.5).build());
    private final Setting<Integer> cooldown = settings.getDefaultGroup().add(
        new IntSetting.Builder().name("hoi-chieu-tick")
            .description("Số tick tối thiểu giữa các lần dùng pháo hoa.")
            .defaultValue(40).range(5, 200).sliderRange(5, 100).build());
    private final Setting<Integer> maxPerMinute = settings.getDefaultGroup().add(
        new IntSetting.Builder().name("gioi-han-moi-phut")
            .description("Giới hạn số lần dùng pháo hoa mỗi phút.")
            .defaultValue(12).range(1, 40).sliderRange(1, 20).build());

    private int ticks, uses, restoreSlot = -1, restoreIn;
    private long windowStart;

    public AutoFirework() {
        super(BaoPlusAddon.CORE, "auto-firework",
            "Tự dùng rocket khi đang bay elytra và tốc độ ngang thấp; có cooldown, giới hạn/phút và khôi phục hotbar.");
    }

    @EventHandler
    private void onTick(TickEvent.Post event) {
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc.player == null || mc.interactionManager == null) return;
        if (restoreIn > 0 && --restoreIn == 0 && restoreSlot >= 0) {
            mc.player.getInventory().selectedSlot = restoreSlot;
            restoreSlot = -1;
        }
        if (ticks > 0) { ticks--; return; }
        long now = System.currentTimeMillis();
        if (now - windowStart >= 60_000L) { windowStart = now; uses = 0; }
        if (uses >= maxPerMinute.get() || !mc.player.isFallFlying()) return;
        var v = mc.player.getVelocity();
        if (Math.sqrt(v.x * v.x + v.z * v.z) >= minSpeed.get()) return;
        int slot = -1;
        for (int i = 0; i < 9; i++) if (mc.player.getInventory().getStack(i).isOf(Items.FIREWORK_ROCKET)) { slot = i; break; }
        if (slot < 0) return;
        restoreSlot = mc.player.getInventory().selectedSlot;
        mc.player.getInventory().selectedSlot = slot;
        mc.interactionManager.interactItem(mc.player, Hand.MAIN_HAND);
        mc.player.swingHand(Hand.MAIN_HAND);
        restoreIn = 2;
        ticks = cooldown.get();
        uses++;
    }

    @Override public String getInfoString() { return uses + "/" + maxPerMinute.get(); }
}
