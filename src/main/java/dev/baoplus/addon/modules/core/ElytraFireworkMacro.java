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

public final class ElytraFireworkMacro extends Module {
    private final Setting<Integer> cooldown = settings.getDefaultGroup().add(
        new IntSetting.Builder().name("hoi-chieu-tick")
            .description("Số tick tối thiểu giữa hai lần dùng pháo hoa.")
            .defaultValue(30).range(5, 200).sliderRange(5, 100).build());
    private final Setting<Double> descendThreshold = settings.getDefaultGroup().add(
        new DoubleSetting.Builder().name("nguong-roi")
            .description("Chỉ dùng pháo hoa khi vận tốc dọc thấp hơn ngưỡng này.")
            .defaultValue(-0.08).min(-1.0).max(0.0).sliderMin(-0.5).sliderMax(0.0).build());

    private int ticks;
    private int restoreSlot = -1;
    private int restoreIn;

    public ElytraFireworkMacro() {
        super(BaoPlusAddon.CORE, "elytra-firework-macro",
            "Tự dùng pháo hoa khi đang bay elytra và bắt đầu tụt độ cao; tự khôi phục ô hotbar sau khi dùng.");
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
        if (!mc.player.isFallFlying() || mc.player.getVelocity().y > descendThreshold.get()) return;
        int slot = -1;
        for (int i = 0; i < 9; i++) if (mc.player.getInventory().getStack(i).isOf(Items.FIREWORK_ROCKET)) { slot = i; break; }
        if (slot < 0) return;
        restoreSlot = mc.player.getInventory().selectedSlot;
        mc.player.getInventory().selectedSlot = slot;
        mc.interactionManager.interactItem(mc.player, Hand.MAIN_HAND);
        mc.player.swingHand(Hand.MAIN_HAND);
        restoreIn = 2;
        ticks = cooldown.get();
    }

    @Override public String getInfoString() { return cooldown.get() + " tick"; }
}
