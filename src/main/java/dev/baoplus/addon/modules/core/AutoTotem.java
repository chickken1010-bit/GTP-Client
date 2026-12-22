package dev.baoplus.addon.modules.core;

import dev.baoplus.addon.BaoPlusAddon;
import dev.baoplus.addon.util.TotemUtils;
import meteordevelopment.meteorclient.events.world.TickEvent;
import meteordevelopment.meteorclient.settings.BoolSetting;
import meteordevelopment.meteorclient.settings.DoubleSetting;
import meteordevelopment.meteorclient.settings.IntSetting;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.client.MinecraftClient;

public final class AutoTotem extends Module {
    private final Setting<Double> health = settings.getDefaultGroup().add(
        new DoubleSetting.Builder().name("nguong-mau")
            .description("Chỉ đổi totem vào tay phụ khi máu + hấp thụ thấp hơn ngưỡng.")
            .defaultValue(12.0).min(1.0).max(40.0).sliderMin(1.0).sliderMax(24.0).build());
    private final Setting<Integer> delay = settings.getDefaultGroup().add(
        new IntSetting.Builder().name("tre-tick")
            .description("Số tick chờ giữa các lần thử đổi totem.")
            .defaultValue(10).range(1, 40).sliderRange(1, 20).build());
    private final Setting<Boolean> alwaysKeep = settings.getDefaultGroup().add(
        new BoolSetting.Builder().name("luon-giu-totem")
            .description("Bật để luôn cố giữ totem ở tay phụ, không cần chờ máu thấp.")
            .defaultValue(false).build());

    private int ticks;

    public AutoTotem() {
        super(BaoPlusAddon.CORE, "auto-totem",
            "Tự đổi totem từ inventory người chơi sang tay phụ khi máu thấp; không thao tác khi đang mở rương/container.");
    }

    @EventHandler
    private void onTick(TickEvent.Post event) {
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc.player == null || mc.interactionManager == null) return;
        if (++ticks < delay.get()) return;
        ticks = 0;
        if (TotemUtils.hasOffhandTotem(mc)) return;
        double totalHealth = mc.player.getHealth() + mc.player.getAbsorptionAmount();
        if (alwaysKeep.get() || totalHealth <= health.get()) TotemUtils.swapInventoryTotemToOffhand(mc);
    }

    @Override public String getInfoString() { return alwaysKeep.get() ? "always" : health.get() + " HP"; }
}
