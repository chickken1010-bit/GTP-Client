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
import net.minecraft.item.Items;
import net.minecraft.util.Hand;

public final class PearlCatch extends Module {
    private final Setting<Double> fallDistance = settings.getDefaultGroup().add(
        new DoubleSetting.Builder().name("nguong-roi")
            .description("Độ rơi tối thiểu để tự ném ender pearl.")
            .defaultValue(8.0).min(2.0).max(40.0).sliderMin(2.0).sliderMax(20.0).build());
    private final Setting<Double> minHealth = settings.getDefaultGroup().add(
        new DoubleSetting.Builder().name("mau-toi-thieu")
            .description("Không ném pearl nếu máu thấp hơn ngưỡng an toàn.")
            .defaultValue(8.0).min(1.0).max(20.0).sliderMin(1.0).sliderMax(16.0).build());
    private final Setting<Integer> cooldown = settings.getDefaultGroup().add(
        new IntSetting.Builder().name("hoi-chieu-tick")
            .description("Số tick tối thiểu giữa các lần ném pearl.")
            .defaultValue(40).range(10, 200).sliderRange(10, 100).build());
    private final Setting<Boolean> safeMode = settings.getDefaultGroup().add(
        new BoolSetting.Builder().name("che-do-an-toan")
            .description("Chỉ ném khi đang rơi, không ở trong nước/lava và máu đạt ngưỡng.")
            .defaultValue(true).build());

    private int ticks;
    private int restoreSlot = -1;
    private int restoreIn;

    public PearlCatch() {
        super(BaoPlusAddon.CORE, "pearl-catch",
            "Tự ném ender pearl khi rơi cao để thử cứu khỏi rơi chết; kết quả phụ thuộc ping, vị trí ném và server.");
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
        if (mc.player.isOnGround() || mc.player.getVelocity().y >= 0.0
            || mc.player.fallDistance < fallDistance.get()) return;
        if (safeMode.get() && (mc.player.getHealth() < minHealth.get()
            || mc.player.isTouchingWater() || mc.player.isInLava())) return;
        int slot = -1;
        for (int i = 0; i < 9; i++) if (mc.player.getInventory().getStack(i).isOf(Items.ENDER_PEARL)) { slot = i; break; }
        if (slot < 0) return;
        restoreSlot = mc.player.getInventory().selectedSlot;
        mc.player.getInventory().selectedSlot = slot;
        mc.interactionManager.interactItem(mc.player, Hand.MAIN_HAND);
        mc.player.swingHand(Hand.MAIN_HAND);
        restoreIn = 2;
        ticks = cooldown.get();
    }

    @Override public String getInfoString() { return fallDistance.get() + "m fall"; }
}
