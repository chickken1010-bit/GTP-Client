package dev.baoplus.addon.modules.core;

import dev.baoplus.addon.BaoPlusAddon;
import meteordevelopment.meteorclient.events.world.TickEvent;
import meteordevelopment.meteorclient.settings.IntSetting;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.client.MinecraftClient;

/** Tự yêu cầu hồi sinh sau khi nhân vật chết, với thời gian chờ do người dùng cấu hình. */
public final class AutoRespawn extends Module {
    private final Setting<Integer> delay = settings.getDefaultGroup().add(
        new IntSetting.Builder().name("tre-hoi-sinh-tick")
            .description("Số tick chờ sau khi chết trước khi gửi yêu cầu hồi sinh.")
            .defaultValue(20).range(0, 200).sliderRange(0, 60).build());

    private int deadTicks;

    public AutoRespawn() {
        super(BaoPlusAddon.CORE, "auto-respawn",
            "Tự yêu cầu hồi sinh khi màn hình chết xuất hiện; không bỏ qua hình phạt, thời gian chờ hoặc luật máy chủ.");
    }

    @Override
    public void onActivate() {
        deadTicks = 0;
    }

    @EventHandler
    private void onTick(TickEvent.Post event) {
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc.player == null || !mc.player.isDead()) {
            deadTicks = 0;
            return;
        }
        if (deadTicks++ >= delay.get()) {
            mc.player.requestRespawn();
            deadTicks = 0;
        }
    }

    @Override
    public String getInfoString() {
        return delay.get() + " tick";
    }
}
