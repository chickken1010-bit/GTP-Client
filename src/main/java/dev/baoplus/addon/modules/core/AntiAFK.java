package dev.baoplus.addon.modules.core;

import dev.baoplus.addon.BaoPlusAddon;
import meteordevelopment.meteorclient.events.world.TickEvent;
import meteordevelopment.meteorclient.settings.BoolSetting;
import meteordevelopment.meteorclient.settings.IntSetting;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.client.MinecraftClient;
import net.minecraft.util.Hand;

/** Tạo hoạt động nhẹ theo chu kỳ để hạn chế bị máy chủ kick do đứng yên quá lâu. */
public final class AntiAFK extends Module {
    private final Setting<Integer> intervalSeconds = settings.getDefaultGroup().add(
        new IntSetting.Builder().name("chu-ky-giay")
            .description("Khoảng thời gian giữa các hành động chống đứng yên.")
            .defaultValue(45).range(10, 600).sliderRange(10, 180).build());
    private final Setting<Boolean> jump = settings.getDefaultGroup().add(
        new BoolSetting.Builder().name("nhay-khi-dung-dat")
            .description("Nhảy một lần nếu nhân vật đang đứng trên mặt đất.")
            .defaultValue(true).build());
    private final Setting<Boolean> swing = settings.getDefaultGroup().add(
        new BoolSetting.Builder().name("vung-tay-du-phong")
            .description("Vung tay nhẹ nếu không thể nhảy tại thời điểm hành động.")
            .defaultValue(true).build());

    private int ticksUntilAction;

    public AntiAFK() {
        super(BaoPlusAddon.CORE, "anti-afk",
            "Thực hiện hành động nhẹ theo chu kỳ cấu hình để hạn chế kick do AFK; máy chủ vẫn có thể nhận diện hoặc chặn macro.");
    }

    @Override
    public void onActivate() {
        ticksUntilAction = intervalSeconds.get() * 20;
    }

    @EventHandler
    private void onTick(TickEvent.Post event) {
        if (--ticksUntilAction > 0) return;
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc.player != null && !mc.player.isSpectator()) {
            if (jump.get() && mc.player.isOnGround()) {
                mc.player.jump();
            } else if (swing.get()) {
                mc.player.swingHand(Hand.MAIN_HAND);
            }
        }
        ticksUntilAction = intervalSeconds.get() * 20;
    }

    @Override
    public String getInfoString() {
        return intervalSeconds.get() + "s";
    }
}
