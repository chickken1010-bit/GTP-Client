package dev.gtpclient.modules;

import net.minecraft.client.MinecraftClient;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.network.packet.s2c.play.ScreenHandlerSlotUpdateS2CPacket;
import net.minecraft.screen.slot.SlotActionType;

import java.util.List;

/**
 * Server-confirmed offhand totem equip.
 *
 * A local click prediction is never treated as proof that the server equipped the totem.
 * The module waits for the authoritative offhand slot update before declaring success
 * or attempting another swap.
 */
public final class AutoTotem {
    public static boolean enabled = true;
    public static int delayTicks = 20;

    private static int cooldown;
    private static int pendingTicks;
    private static boolean pending;
    private static boolean awaitingResync;
    private static boolean serverOffhandKnown;
    private static boolean serverOffhandHasTotem;

    private AutoTotem() {}

    public static void onServerSlotUpdate(int syncId, int slot, ItemStack stack) {
        MinecraftClient client = MinecraftClient.getInstance();
        if (client.player == null || stack == null) return;

        boolean playerHandlerSlot = syncId == client.player.playerScreenHandler.syncId && slot == 45;
        boolean inventorySlot = syncId == ScreenHandlerSlotUpdateS2CPacket.UPDATE_PLAYER_INVENTORY_SYNC_ID && slot == 40;
        if (!playerHandlerSlot && !inventorySlot) return;

        acceptServerOffhand(stack);
    }

    public static void onServerInventoryUpdate(int syncId, List<ItemStack> contents) {
        MinecraftClient client = MinecraftClient.getInstance();
        if (client.player == null || contents == null) return;

        int offhandIndex = -1;
        if (syncId == client.player.playerScreenHandler.syncId && contents.size() > 45) offhandIndex = 45;
        else if (syncId == ScreenHandlerSlotUpdateS2CPacket.UPDATE_PLAYER_INVENTORY_SYNC_ID && contents.size() > 40) offhandIndex = 40;
        if (offhandIndex < 0) return;

        acceptServerOffhand(contents.get(offhandIndex));
    }

    private static void acceptServerOffhand(ItemStack stack) {
        serverOffhandKnown = true;
        serverOffhandHasTotem = stack.isOf(Items.TOTEM_OF_UNDYING);
        pending = false;
        awaitingResync = false;
        pendingTicks = 0;
        cooldown = serverOffhandHasTotem
            ? Math.max(1, ModuleManager.settingValue("AutoTotem", "delayTicks", Integer.class, delayTicks))
            : Math.max(2, Math.min(5, delayTicks));
    }

    private static void resetSession() {
        cooldown = 0;
        pendingTicks = 0;
        pending = false;
        awaitingResync = false;
        serverOffhandKnown = false;
        serverOffhandHasTotem = false;
    }

    public static void tick(MinecraftClient client) {
        if (client == null || client.player == null || client.interactionManager == null) {
            resetSession();
            return;
        }
        if (!enabled) {
            pending = false;
            pendingTicks = 0;
            awaitingResync = false;
            return;
        }

        var player = client.player;
        // Never interact with an external chest/shop/container handler.
        TheScreenCheck:
        if (player.currentScreenHandler != player.playerScreenHandler) return;

        // Initial inventory sync is required before making an authoritative decision.
        if (!serverOffhandKnown || awaitingResync) return;

        if (pending) {
            pendingTicks++;
            // A missing server update is not permission to resend. Wait for a real
            // inventory sync instead of trusting the client's optimistic slot state.
            if (pendingTicks > 20) {
                pending = false;
                awaitingResync = true;
                pendingTicks = 0;
            }
            return;
        }

        if (cooldown > 0) {
            cooldown--;
            return;
        }
        if (serverOffhandHasTotem) return;

        var handler = player.playerScreenHandler;
        // Main inventory (9-35) and hotbar (36-44). Offhand itself is slot 45.
        for (int slot = 9; slot <= 44 && slot < handler.slots.size(); slot++) {
            if (!handler.getSlot(slot).getStack().isOf(Items.TOTEM_OF_UNDYING)) continue;

            try {
                client.interactionManager.clickSlot(handler.syncId, slot, 40, SlotActionType.SWAP, player);
                pending = true;
                pendingTicks = 0;
            } catch (RuntimeException ignored) {
                cooldown = 5;
            }
            return;
        }
    }
}
