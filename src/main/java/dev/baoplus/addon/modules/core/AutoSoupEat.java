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

public final class AutoSoupEat extends Module {
    private final Setting<Double> health = settings.getDefaultGroup().add(
        new DoubleSetting.Builder().name("nguong-mau")
            .description("Tự dùng soup khi máu thấp hơn ngưỡng.")
            .defaultValue(14.0).min(1.0).max(20.0).sliderMin(1.0).sliderMax(20.0).build());
    private final Setting<Integer> delay = settings.getDefaultGroup().add(
        new IntSetting.Builder().name("tre-tick")
            .description("Số tick tối thiểu giữa hai lần thử dùng soup.")
            .defaultValue(8).range(1, 40).sliderRange(1, 20).build());

    private int ticks;

    public AutoSoupEat() {
        super(BaoPlusAddon.CORE, "auto-soup-eat",
            "Tự dùng mushroom stew/rabbit stew/beetroot soup trong hotbar khi máu thấp; hiệu quả hồi máu phụ thuộc server/plugin.");
    }

    @EventHandler
    private void onTick(TickEvent.Post event) {
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc.player == null || mc.interactionManager == null || mc.player.getHealth() > health.get()
            || mc.player.isUsingItem() || mc.player.getHungerManager().isNotFull() == false) return;
        if (++ticks < delay.get()) return;
        ticks = 0;
        int slot = -1;
        for (int i = 0; i < 9; i++) {
            var item = mc.player.getInventory().getStack(i).getItem();
            if (item == Items.MUSHROOM_STEW || item == Items.RABBIT_STEW || item == Items.BEETROOT_SOUP) {
                slot = i; break;
            }
        }
        if (slot < 0) return;
        int old = mc.player.getInventory().selectedSlot;
        mc.player.getInventory().selectedSlot = slot;
        mc.interactionManager.interactItem(mc.player, Hand.MAIN_HAND);
        mc.player.swingHand(Hand.MAIN_HAND);
        mc.player.getInventory().selectedSlot = old;
    }

    @Override public String getInfoString() { return health.get() + " HP"; }
}
