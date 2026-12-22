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

public final class MaceSwap extends Module {
    private final Setting<Double> fallHeight = settings.getDefaultGroup().add(
        new DoubleSetting.Builder().name("do-cao-doi-chuy")
            .description("Độ cao rơi tối thiểu trước khi chuyển sang chùy.")
            .defaultValue(2.0).min(0.5).max(20.0).sliderMin(0.5).sliderMax(10.0).build());
    private final Setting<Integer> swapDelay = settings.getDefaultGroup().add(
        new IntSetting.Builder().name("tre-doi-tick")
            .description("Số tick tối thiểu trước khi cho phép đổi sang chùy.")
            .defaultValue(1).range(0, 10).sliderRange(0, 5).build());

    private int originalSlot = -1;
    private int maceSlot = -1;
    private int ticks;

    public MaceSwap() {
        super(BaoPlusAddon.CORE, "mace-swap",
            "Tự chuyển sang chùy trong hotbar khi đang rơi đủ độ cao và khôi phục ô cũ khi tiếp đất.");
    }

    @Override public void onActivate() { originalSlot = -1; maceSlot = -1; ticks = 0; }

    @EventHandler
    private void onTick(TickEvent.Post event) {
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc.player == null) return;
        if (mc.player.isOnGround() || mc.player.isSpectator()) {
            restore(mc);
            return;
        }
        if (mc.player.fallDistance < fallHeight.get()) return;
        if (ticks++ < swapDelay.get()) return;
        if (maceSlot < 0) {
            for (int i = 0; i < 9; i++) {
                if (mc.player.getInventory().getStack(i).isOf(Items.MACE)) { maceSlot = i; break; }
            }
        }
        if (maceSlot < 0) return;
        if (originalSlot < 0) originalSlot = mc.player.getInventory().selectedSlot;
        mc.player.getInventory().selectedSlot = maceSlot;
    }

    private void restore(MinecraftClient mc) {
        if (mc.player != null && originalSlot >= 0 && maceSlot >= 0
            && mc.player.getInventory().selectedSlot == maceSlot) {
            mc.player.getInventory().selectedSlot = originalSlot;
        }
        originalSlot = -1;
        maceSlot = -1;
        ticks = 0;
    }

    @Override public void onDeactivate() { restore(MinecraftClient.getInstance()); }
    @Override public String getInfoString() { return fallHeight.get() + "m"; }
}
