package dev.baoplus.addon.modules.core;

import dev.baoplus.addon.BaoPlusAddon;
import meteordevelopment.meteorclient.events.world.TickEvent;
import meteordevelopment.meteorclient.settings.IntSetting;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.client.MinecraftClient;
import net.minecraft.screen.slot.SlotActionType;

public final class AutoReplenish extends Module {
    private final Setting<Integer> threshold = settings.getDefaultGroup().add(
        new IntSetting.Builder().name("nguong-stack")
            .description("Bù stack hotbar khi số lượng bằng hoặc thấp hơn ngưỡng.")
            .defaultValue(8).range(1, 32).sliderRange(1, 16).build());
    private final Setting<Integer> delay = settings.getDefaultGroup().add(
        new IntSetting.Builder().name("tre-bu-tick")
            .description("Số tick tối thiểu giữa hai lần bù stack.")
            .defaultValue(10).range(1, 60).sliderRange(1, 30).build());
    private final Setting<Integer> maxPerMinute = settings.getDefaultGroup().add(
        new IntSetting.Builder().name("gioi-han-moi-phut")
            .description("Giới hạn số lần bù stack trong một phút.")
            .defaultValue(30).range(1, 120).sliderRange(1, 60).build());

    private int ticks, replenishments;
    private long windowStart;

    public AutoReplenish() {
        super(BaoPlusAddon.CORE, "auto-replenish",
            "Tự bù stack hotbar từ inventory người chơi khi số lượng thấp; không thao tác trong container bên ngoài.");
    }

    @EventHandler
    private void onTick(TickEvent.Post event) {
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc.player == null || mc.interactionManager == null
            || mc.player.currentScreenHandler != mc.player.playerScreenHandler
            || !mc.player.playerScreenHandler.getCursorStack().isEmpty()) return;
        if (ticks > 0) { ticks--; return; }
        long now = System.currentTimeMillis();
        if (now - windowStart >= 60_000L) { windowStart = now; replenishments = 0; }
        if (replenishments >= maxPerMinute.get()) return;
        var handler = mc.player.playerScreenHandler;
        for (int hotbar = 0; hotbar < 9; hotbar++) {
            var target = handler.getSlot(36 + hotbar).getStack();
            if (target.isEmpty() || target.getCount() > threshold.get() || target.isDamageable()) continue;
            for (int source = 9; source <= 35; source++) {
                var candidate = handler.getSlot(source).getStack();
                if (candidate.isEmpty() || candidate.getItem() != target.getItem()) continue;
                mc.interactionManager.clickSlot(handler.syncId, source, 0, SlotActionType.PICKUP, mc.player);
                mc.interactionManager.clickSlot(handler.syncId, 36 + hotbar, 0, SlotActionType.PICKUP, mc.player);
                mc.interactionManager.clickSlot(handler.syncId, source, 0, SlotActionType.PICKUP, mc.player);
                replenishments++;
                ticks = delay.get();
                return;
            }
        }
    }

    @Override public String getInfoString() { return replenishments + "/" + maxPerMinute.get(); }
}
