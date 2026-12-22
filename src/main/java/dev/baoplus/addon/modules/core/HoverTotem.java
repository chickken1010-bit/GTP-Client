package dev.baoplus.addon.modules.core;

import dev.baoplus.addon.BaoPlusAddon;
import dev.baoplus.addon.util.TotemUtils;
import meteordevelopment.meteorclient.events.world.TickEvent;
import meteordevelopment.meteorclient.settings.DoubleSetting;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.client.MinecraftClient;

public final class HoverTotem extends Module {
    private final Setting<Double> fallDistance = settings.getDefaultGroup().add(
        new DoubleSetting.Builder().name("nguong-roi")
            .description("Khoảng rơi tối thiểu trước khi tự đưa totem vào tay phụ.")
            .defaultValue(3.0).min(1.0).max(20.0).sliderMin(1.0).sliderMax(10.0).build());

    public HoverTotem() {
        super(BaoPlusAddon.CORE, "hover-totem",
            "Ưu tiên đưa totem vào tay phụ khi nhân vật đang rơi nguy hiểm; không thể bảo đảm cứu mạng nếu server/latency từ chối thao tác.");
    }

    @EventHandler
    private void onTick(TickEvent.Post event) {
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc.player == null || mc.interactionManager == null || mc.player.isOnGround()
            || mc.player.getVelocity().y >= 0.0 || mc.player.fallDistance < fallDistance.get()) return;
        TotemUtils.swapInventoryTotemToOffhand(mc);
    }

    @Override public String getInfoString() { return fallDistance.get() + "m fall"; }
}
