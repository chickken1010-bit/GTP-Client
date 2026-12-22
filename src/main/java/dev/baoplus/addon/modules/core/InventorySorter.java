package dev.baoplus.addon.modules.core;

import dev.baoplus.addon.BaoPlusAddon;
import meteordevelopment.meteorclient.events.world.TickEvent;
import meteordevelopment.meteorclient.settings.BoolSetting;
import meteordevelopment.meteorclient.settings.IntSetting;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.ingame.InventoryScreen;
import net.minecraft.registry.Registries;
import net.minecraft.screen.slot.SlotActionType;

public final class InventorySorter extends Module {
    private final Setting<Boolean> includeHotbar = settings.getDefaultGroup().add(
        new BoolSetting.Builder().name("sap-xep-hotbar")
            .description("Bật để sắp xếp cả 9 ô hotbar cùng inventory chính.")
            .defaultValue(false).build());
    private final Setting<Integer> delay = settings.getDefaultGroup().add(
        new IntSetting.Builder().name("tre-so-sanh-tick")
            .description("Số tick giữa các bước sắp xếp.")
            .defaultValue(2).range(1, 20).sliderRange(1, 10).build());
    private final Setting<Integer> maxPerMinute = settings.getDefaultGroup().add(
        new IntSetting.Builder().name("gioi-han-thao-tac-phut")
            .description("Giới hạn số lần so sánh/swap mỗi phút.")
            .defaultValue(300).range(30, 1200).sliderRange(30, 600).build());

    private int left = 9, right = 10, ticks, operations;
    private long windowStart;

    public InventorySorter() {
        super(BaoPlusAddon.CORE, "inventory-sorter",
            "Sắp xếp inventory theo ID item khi mở inventory người chơi; có delay và giới hạn thao tác.");
    }

    @EventHandler
    private void onTick(TickEvent.Post event) {
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc.player == null || mc.interactionManager == null
            || !(mc.currentScreen instanceof InventoryScreen)
            || mc.player.currentScreenHandler != mc.player.playerScreenHandler
            || !mc.player.playerScreenHandler.getCursorStack().isEmpty()) return;
        if (ticks > 0) { ticks--; return; }
        long now = System.currentTimeMillis();
        if (now - windowStart >= 60_000L) { windowStart = now; operations = 0; }
        if (operations >= maxPerMinute.get()) return;
        int end = includeHotbar.get() ? 45 : 36;
        if (right >= end) { left++; right = left + 1; }
        if (left >= end - 1) { left = 9; right = 10; return; }
        var handler = mc.player.playerScreenHandler;
        var a = handler.getSlot(left).getStack();
        var b = handler.getSlot(right).getStack();
        String keyA = a.isEmpty() ? "" : Registries.ITEM.getId(a.getItem()).toString();
        String keyB = b.isEmpty() ? "" : Registries.ITEM.getId(b.getItem()).toString();
        if (keyA.compareTo(keyB) > 0) {
            mc.interactionManager.clickSlot(handler.syncId, left, 0, SlotActionType.PICKUP, mc.player);
            mc.interactionManager.clickSlot(handler.syncId, right, 0, SlotActionType.PICKUP, mc.player);
            mc.interactionManager.clickSlot(handler.syncId, left, 0, SlotActionType.PICKUP, mc.player);
        }
        right++;
        operations++;
        ticks = delay.get();
    }

    @Override public void onActivate() { left = 9; right = 10; ticks = 0; operations = 0; windowStart = System.currentTimeMillis(); }
    @Override public String getInfoString() { return operations + "/" + maxPerMinute.get(); }
}
