package dev.baoplus.addon.util;

import net.minecraft.client.MinecraftClient;
import net.minecraft.item.Items;
import net.minecraft.screen.slot.SlotActionType;

/** Thao tác an toàn với totem trong inventory người chơi, không đụng container bên ngoài. */
public final class TotemUtils {
    private TotemUtils() {}

    public static boolean hasOffhandTotem(MinecraftClient mc) {
        return mc.player != null && mc.player.getOffHandStack().isOf(Items.TOTEM_OF_UNDYING);
    }

    public static boolean swapInventoryTotemToOffhand(MinecraftClient mc) {
        if (mc.player == null || mc.interactionManager == null
            || mc.player.currentScreenHandler != mc.player.playerScreenHandler
            || hasOffhandTotem(mc)) return false;
        var handler = mc.player.playerScreenHandler;
        for (int slot = 9; slot <= 35 && slot < handler.slots.size(); slot++) {
            if (handler.getSlot(slot).getStack().isOf(Items.TOTEM_OF_UNDYING)) {
                mc.interactionManager.clickSlot(handler.syncId, slot, 40, SlotActionType.SWAP, mc.player);
                return true;
            }
        }
        return false;
    }
}
