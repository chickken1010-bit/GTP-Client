package dev.baoplus.addon.modules.core;

import dev.baoplus.addon.BaoPlusAddon;
import meteordevelopment.meteorclient.events.world.TickEvent;
import meteordevelopment.meteorclient.settings.BoolSetting;
import meteordevelopment.meteorclient.settings.IntSetting;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.ingame.GenericContainerScreen;
import net.minecraft.screen.GenericContainerScreenHandler;
import net.minecraft.screen.slot.SlotActionType;

public final class ChestStealer extends Module {
    private final Setting<Integer> delay = settings.getDefaultGroup().add(
        new IntSetting.Builder().name("tre-lay-tick")
            .description("Số tick chờ giữa hai lần chuyển item.")
            .defaultValue(4).range(1, 40).sliderRange(1, 20).build());
    private final Setting<Boolean> randomize = settings.getDefaultGroup().add(
        new BoolSetting.Builder().name("ngau-nhien-hoa")
            .description("Thêm dao động nhỏ vào thời gian chờ giữa các lần chuyển.")
            .defaultValue(true).build());
    private final Setting<Integer> maxPerMinute = settings.getDefaultGroup().add(
        new IntSetting.Builder().name("gioi-han-moi-phut")
            .description("Giới hạn số lần shift-click mỗi phút.")
            .defaultValue(120).range(10, 300).sliderRange(10, 200).build());

    private int ticks, transfers;
    private long windowStart;

    public ChestStealer() {
        super(BaoPlusAddon.CORE, "chest-stealer",
            "Tự chuyển item từ màn hình chest/container dạng rương vào inventory người chơi; có delay/randomize/giới hạn.");
    }

    @EventHandler
    private void onTick(TickEvent.Post event) {
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc.player == null || mc.interactionManager == null
            || !(mc.currentScreen instanceof GenericContainerScreen<?>)
            || !(mc.player.currentScreenHandler instanceof GenericContainerScreenHandler handler)) return;
        if (ticks > 0) { ticks--; return; }
        long now = System.currentTimeMillis();
        if (now - windowStart >= 60_000L) { windowStart = now; transfers = 0; }
        if (transfers >= maxPerMinute.get()) return;
        int containerSlots = handler.getRows() * 9;
        for (int slot = 0; slot < containerSlots; slot++) {
            if (handler.getSlot(slot).hasStack()) {
                mc.interactionManager.clickSlot(handler.syncId, slot, 0, SlotActionType.QUICK_MOVE, mc.player);
                transfers++;
                ticks = delay.get() + (randomize.get() ? (transfers % 3) : 0);
                return;
            }
        }
    }

    @Override public String getInfoString() { return transfers + "/" + maxPerMinute.get(); }
}
