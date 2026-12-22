package dev.baoplus.addon.modules.core;

import dev.baoplus.addon.BaoPlusAddon;
import meteordevelopment.meteorclient.events.world.TickEvent;
import meteordevelopment.meteorclient.settings.DoubleSetting;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.client.MinecraftClient;
import net.minecraft.item.Items;
import net.minecraft.screen.slot.SlotActionType;

public final class ElytraSwap extends Module {
    private final Setting<Double> fallThreshold = settings.getDefaultGroup().add(
        new DoubleSetting.Builder().name("nguong-roi")
            .description("Độ rơi tối thiểu để tự đổi sang elytra.")
            .defaultValue(1.0).min(0.0).max(8.0).sliderMin(0.0).sliderMax(4.0).build());

    private int sourceSlot = -1;
    private net.minecraft.item.Item originalChestItem;
    private boolean equipped;

    public ElytraSwap() {
        super(BaoPlusAddon.CORE, "elytra-swap",
            "Tự đổi áo ngực sang elytra khi rơi đủ ngưỡng và khôi phục giáp cũ khi tiếp đất; chỉ thao tác inventory người chơi.");
    }

    @EventHandler
    private void onTick(TickEvent.Post event) {
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc.player == null || mc.interactionManager == null
            || mc.player.currentScreenHandler != mc.player.playerScreenHandler) return;
        var handler = mc.player.playerScreenHandler;
        var chest = handler.getSlot(6).getStack();
        boolean falling = !mc.player.isOnGround() && mc.player.getVelocity().y < 0.0
            && mc.player.fallDistance >= fallThreshold.get();
        if (falling && !equipped && !chest.isOf(Items.ELYTRA)) equipElytra(mc);
        else if (!falling && equipped && mc.player.isOnGround()) restoreChest(mc);
    }

    private void equipElytra(MinecraftClient mc) {
        var handler = mc.player.playerScreenHandler;
        int source = -1;
        for (int i = 9; i < Math.min(45, handler.slots.size()); i++) {
            if (handler.getSlot(i).getStack().isOf(Items.ELYTRA)) { source = i; break; }
        }
        if (source < 0) return;
        var chestStack = handler.getSlot(6).getStack();
        originalChestItem = chestStack.isEmpty() ? null : chestStack.getItem();
        sourceSlot = source;
        if (!chestStack.isEmpty()) mc.interactionManager.clickSlot(handler.syncId, 6, 0, SlotActionType.PICKUP, mc.player);
        mc.interactionManager.clickSlot(handler.syncId, source, 0, SlotActionType.PICKUP, mc.player);
        mc.interactionManager.clickSlot(handler.syncId, 6, 0, SlotActionType.PICKUP, mc.player);
        equipped = true;
    }

    private void restoreChest(MinecraftClient mc) {
        if (sourceSlot < 0 || sourceSlot >= mc.player.playerScreenHandler.slots.size()) {
            reset(); return;
        }
        var handler = mc.player.playerScreenHandler;
        if (!handler.getSlot(6).getStack().isOf(Items.ELYTRA)) { reset(); return; }
        mc.interactionManager.clickSlot(handler.syncId, 6, 0, SlotActionType.PICKUP, mc.player);
        mc.interactionManager.clickSlot(handler.syncId, sourceSlot, 0, SlotActionType.PICKUP, mc.player);
        if (originalChestItem != null) mc.interactionManager.clickSlot(handler.syncId, 6, 0, SlotActionType.PICKUP, mc.player);
        else mc.player.getInventory().offerOrDrop(mc.player.currentScreenHandler.getCursorStack().copy());
        reset();
    }

    private void reset() { sourceSlot = -1; originalChestItem = null; equipped = false; }

    @Override public void onDeactivate() {
        MinecraftClient mc = MinecraftClient.getInstance();
        if (equipped && mc.player != null && mc.interactionManager != null
            && mc.player.currentScreenHandler == mc.player.playerScreenHandler) restoreChest(mc);
        else reset();
    }

    @Override public String getInfoString() { return fallThreshold.get() + "m"; }
}
