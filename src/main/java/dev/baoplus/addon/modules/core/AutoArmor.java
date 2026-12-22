package dev.baoplus.addon.modules.core;

import dev.baoplus.addon.BaoPlusAddon;
import meteordevelopment.meteorclient.events.world.TickEvent;
import meteordevelopment.meteorclient.settings.IntSetting;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.item.ArmorItem;
import net.minecraft.screen.slot.SlotActionType;

public final class AutoArmor extends Module {
    private final Setting<Integer> delay = settings.getDefaultGroup().add(
        new IntSetting.Builder().name("tre-tick")
            .description("Số tick chờ giữa các lần kiểm tra trang bị giáp.")
            .defaultValue(10).range(1, 60).sliderRange(1, 30).build());

    private int ticks;
    private String status = "sẵn sàng";

    public AutoArmor() {
        super(BaoPlusAddon.CORE, "auto-armor",
            "Tự trang bị mảnh giáp phù hợp vào ô giáp đang trống từ inventory người chơi; không thao tác trong container bên ngoài.");
    }

    @EventHandler
    private void onTick(TickEvent.Post event) {
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc.player == null || mc.interactionManager == null
            || mc.player.currentScreenHandler != mc.player.playerScreenHandler) return;
        if (++ticks < delay.get()) return;
        ticks = 0;
        var handler = mc.player.playerScreenHandler;
        for (int source = 9; source <= 35 && source < handler.slots.size(); source++) {
            var stack = handler.getSlot(source).getStack();
            if (!(stack.getItem() instanceof ArmorItem armor)) continue;
            EquipmentSlot equipmentSlot = armor.getSlotType();
            if (equipmentSlot == EquipmentSlot.MAINHAND || equipmentSlot == EquipmentSlot.OFFHAND) continue;
            if (!mc.player.getEquippedStack(equipmentSlot).isEmpty()) continue;
            mc.interactionManager.clickSlot(handler.syncId, source, 0, SlotActionType.QUICK_MOVE, mc.player);
            status = "đã trang bị " + equipmentSlot.getName();
            return;
        }
        status = "không có ô giáp trống";
    }

    @Override public String getInfoString() { return status; }
}
