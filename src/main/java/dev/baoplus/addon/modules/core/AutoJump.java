package dev.baoplus.addon.modules.core;

import dev.baoplus.addon.BaoPlusAddon;
import meteordevelopment.meteorclient.events.world.TickEvent;
import meteordevelopment.meteorclient.settings.BoolSetting;
import meteordevelopment.meteorclient.settings.IntSetting;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.client.MinecraftClient;

public final class AutoJump extends Module {
    private final Setting<Integer> interval = settings.getDefaultGroup().add(
        new IntSetting.Builder().name("nhip-nhay-tick")
            .description("Số tick tối thiểu giữa các lần nhảy tự động.")
            .defaultValue(6).range(1, 30).sliderRange(1, 15).build());
    private final Setting<Boolean> forwardOnly = settings.getDefaultGroup().add(
        new BoolSetting.Builder().name("chi-khi-tien")
            .description("Chỉ tự nhảy khi đang nhấn tiến về phía trước.")
            .defaultValue(true).build());
    private final Setting<Boolean> obstacleOnly = settings.getDefaultGroup().add(
        new BoolSetting.Builder().name("chi-khi-gap-vat-can")
            .description("Chỉ nhảy khi có va chạm ngang hoặc block ngay phía trước.")
            .defaultValue(false).build());

    private int ticks;

    public AutoJump() {
        super(BaoPlusAddon.CORE, "auto-jump",
            "Tự nhảy theo nhịp khi di chuyển hoặc khi gặp vật cản; không tự vượt khoảng trống nguy hiểm.");
    }

    @EventHandler
    private void onTick(TickEvent.Post event) {
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc.player == null || mc.options == null || !mc.player.isOnGround()) return;
        if (++ticks < interval.get()) return;
        boolean moving = forwardOnly.get() ? mc.options.forwardKey.isPressed()
            : mc.options.forwardKey.isPressed() || mc.options.backKey.isPressed()
                || mc.options.leftKey.isPressed() || mc.options.rightKey.isPressed();
        if (!moving) return;
        if (obstacleOnly.get() && !mc.player.horizontalCollision) return;
        mc.player.jump();
        ticks = 0;
    }

    @Override public String getInfoString() { return interval.get() + " tick"; }
}
