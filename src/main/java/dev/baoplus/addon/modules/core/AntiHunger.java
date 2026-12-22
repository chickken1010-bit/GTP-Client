package dev.baoplus.addon.modules.core;

import dev.baoplus.addon.BaoPlusAddon;
import meteordevelopment.meteorclient.events.world.TickEvent;
import meteordevelopment.meteorclient.settings.IntSetting;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.client.MinecraftClient;

/** Hạn chế tiêu hao đói bằng cách tự tắt sprint dưới ngưỡng cấu hình. */
public final class AntiHunger extends Module {
    private final Setting<Integer> foodThreshold = settings.getDefaultGroup().add(
        new IntSetting.Builder().name("nguong-doi")
            .description("Tắt sprint khi mức thức ăn bằng hoặc thấp hơn ngưỡng này.")
            .defaultValue(6).range(0, 20).sliderRange(0, 12).build());

    public AntiHunger() {
        super(BaoPlusAddon.CORE, "anti-hunger",
            "Tắt sprint khi thanh thức ăn thấp để giảm tiêu hao; không chỉnh sửa chỉ số đói và không ngăn server xử lý.");
    }

    @EventHandler
    private void onTick(TickEvent.Post event) {
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc.player == null) return;
        if (mc.player.getHungerManager().getFoodLevel() <= foodThreshold.get()) {
            mc.player.setSprinting(false);
        }
    }

    @Override
    public String getInfoString() {
        return "đói ≤ " + foodThreshold.get();
    }
}
