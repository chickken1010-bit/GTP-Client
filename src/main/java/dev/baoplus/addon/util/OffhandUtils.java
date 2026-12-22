package dev.baoplus.addon.util;

import net.minecraft.client.MinecraftClient;
import net.minecraft.item.Item;
import net.minecraft.item.Items;
import net.minecraft.screen.slot.SlotActionType;

/** Tiện ích đổi vật phẩm từ inventory người chơi sang tay phụ. */
public final class OffhandUtils {
    private OffhandUtils() {}

    public static Item resolve(String key) {
        return switch (key == null ? "" : key.trim().toLowerCase(java.util.Locale.ROOT)) {
            case "golden_apple", "apple" -> Items.GOLDEN_APPLE;
            case "enchanted_golden_apple", "gap" -> Items.ENCHANTED_GOLDEN_APPLE;
            case "shield" -> Items.SHIELD;
            case "totem", "totem_of_undying" -> Items.TOTEM_OF_UNDYING;
            default -> Items.TOTEM_OF_UNDYING;
        };
    }

    public static boolean swapToOffhand(MinecraftClient mc, Item item) {
        if (mc.player == null || mc.interactionManager == null
            || mc.player.currentScreenHandler != mc.player.playerScreenHandler
            || mc.player.getOffHandStack().isOf(item)) return false;
        var handler = mc.player.playerScreenHandler;
        for (int slot = 9; slot <= 35 && slot < handler.slots.size(); slot++) {
            if (handler.getSlot(slot).getStack().isOf(item)) {
                mc.interactionManager.clickSlot(handler.syncId, slot, 40, SlotActionType.SWAP, mc.player);
                return true;
            }
        }
        return false;
    }
}
