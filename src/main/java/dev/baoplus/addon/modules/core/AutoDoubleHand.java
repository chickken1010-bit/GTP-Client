package dev.baoplus.addon.modules.core;

import dev.baoplus.addon.BaoPlusAddon;
import meteordevelopment.meteorclient.events.world.TickEvent;
import meteordevelopment.meteorclient.settings.IntSetting;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.client.MinecraftClient;
import net.minecraft.util.Hand;
import net.minecraft.util.ActionResult;

public final class AutoDoubleHand extends Module {
    private final Setting<Integer> retryDelay = settings.getDefaultGroup().add(
        new IntSetting.Builder().name("tre-thu-lai-tick")
            .description("Khoảng chờ tối thiểu giữa các lần thử dùng vật phẩm tay phụ.")
            .defaultValue(4).range(1, 20).sliderRange(1, 10).build());

    private int ticks;

    public AutoDoubleHand() {
        super(BaoPlusAddon.CORE, "auto-double-hand",
            "Khi giữ nút sử dụng và tay chính không có hành động dùng, thử tương tác tay phụ một lần theo chu kỳ; không tạo vật phẩm hay nhân đôi packet.");
    }

    @EventHandler
    private void onTick(TickEvent.Post event) {
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc.player == null || mc.interactionManager == null || !mc.options.useKey.isPressed()
            || mc.player.getOffHandStack().isEmpty() || mc.player.isUsingItem()) return;
        if (!mc.player.getMainHandStack().getUseAction().equals(net.minecraft.util.UseAction.NONE)) return;
        if (++ticks < retryDelay.get()) return;
        ticks = 0;
        ActionResult result = mc.interactionManager.interactItem(mc.player, Hand.OFF_HAND);
        if (result.isAccepted()) mc.player.swingHand(Hand.OFF_HAND);
    }

    @Override public String getInfoString() { return retryDelay.get() + " tick"; }
}
