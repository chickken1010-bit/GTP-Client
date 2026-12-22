package dev.baoplus.addon.modules.core;

import dev.baoplus.addon.BaoPlusAddon;
import dev.baoplus.addon.util.OffhandUtils;
import meteordevelopment.meteorclient.events.world.TickEvent;
import meteordevelopment.meteorclient.settings.IntSetting;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.settings.StringSetting;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.client.MinecraftClient;

public final class OffhandSwap extends Module {
    private final Setting<String> itemName = settings.getDefaultGroup().add(
        new StringSetting.Builder().name("vat-pham-tay-phu")
            .description("Chọn: totem, golden_apple, enchanted_golden_apple hoặc shield.")
            .defaultValue("totem").build());
    private final Setting<Integer> delay = settings.getDefaultGroup().add(
        new IntSetting.Builder().name("tre-tick")
            .description("Số tick giữa các lần thử đổi vật phẩm.")
            .defaultValue(10).range(1, 40).sliderRange(1, 20).build());

    private int ticks;
    private String status = "sẵn sàng";

    public OffhandSwap() {
        super(BaoPlusAddon.CORE, "offhand-swap",
            "Tự đổi totem/táo vàng/khiên từ inventory người chơi sang tay phụ; không thao tác khi đang mở container.");
    }

    @EventHandler
    private void onTick(TickEvent.Post event) {
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc.player == null || mc.interactionManager == null) return;
        if (++ticks < delay.get()) return;
        ticks = 0;
        var item = OffhandUtils.resolve(itemName.get());
        if (mc.player.getOffHandStack().isOf(item)) { status = "đã trang bị"; return; }
        status = OffhandUtils.swapToOffhand(mc, item) ? "đang đổi" : "không tìm thấy";
    }

    @Override public String getInfoString() { return status; }
}
