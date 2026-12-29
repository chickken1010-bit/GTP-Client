package dev.gtpclient.modules;

import net.minecraft.client.MinecraftClient;
import net.minecraft.item.Items;
import net.minecraft.screen.slot.SlotActionType;

/** Fast, conservative offhand totem refill using the vanilla player inventory handler. */
public final class AutoTotem {
    public static boolean enabled = true;
    public static int delayTicks = 1;
    private static int wait;
    private static net.minecraft.client.network.ClientPlayerEntity owner;

    private AutoTotem() {}

    public static void tick(MinecraftClient client) {
        if (!enabled || client.player == null || client.interactionManager == null) {
            wait = 0;
            owner = null;
            return;
        }
        var player = client.player;
        delayTicks = ModuleManager.settingValue("AutoTotem", "delayTicks", Integer.class, 1);
        boolean includeHotbar = ModuleManager.settingValue("AutoTotem", "includeHotbar", Boolean.class, true);
        if (owner != null && owner != player) wait = 0;
        owner = player;

        // Never send inventory clicks while a chest, shop, or custom screen is open.
        if (player.currentScreenHandler != player.playerScreenHandler) {
            wait = 0;
            return;
        }
        if (player.getOffHandStack().isOf(Items.TOTEM_OF_UNDYING)) {
            wait = 0;
            return;
        }
        if (wait > 0) {
            wait--;
            return;
        }

        // PlayerScreenHandler: main inventory 9-35, hotbar 36-44.
        // SWAP button 40 is the offhand slot; one vanilla click swaps the totem directly.
        var handler = player.playerScreenHandler;
        for (int slot = 9; slot <= (includeHotbar ? 44 : 35) && slot < handler.slots.size(); slot++) {
            if (handler.getSlot(slot).getStack().isOf(Items.TOTEM_OF_UNDYING)) {
                client.interactionManager.clickSlot(handler.syncId, slot, 40, SlotActionType.SWAP, player);
                wait = Math.max(0, Math.min(5, delayTicks));
                return;
            }
        }
        // Retry quickly if a totem is acquired or moved into inventory.
        wait = 1;
    }

    public static void cleanup() {
        wait = 0;
        owner = null;
    }
}
