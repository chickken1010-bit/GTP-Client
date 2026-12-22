package dev.baoplus.addon.modules.core;

import dev.baoplus.addon.BaoPlusAddon;
import meteordevelopment.meteorclient.events.world.TickEvent;
import meteordevelopment.meteorclient.settings.IntSetting;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.client.MinecraftClient;

public final class AutoJumpReset extends Module {
    private final Setting<Integer> cooldownTicks = settings.getDefaultGroup().add(
        new IntSetting.Builder().name("hoi-giua-lan-nhay")
            .description("Số tick tối thiểu giữa các lần tự nhảy khi vừa nhận sát thương.")
            .defaultValue(8).range(1, 40).sliderRange(1, 20).build());

    private int cooldown;

    public AutoJumpReset() {
        super(BaoPlusAddon.CORE, "auto-jump-reset",
            "Tự nhảy một lần khi nhận sát thương và đang đứng đất để hỗ trợ reset chuyển động; không bảo đảm giảm knockback trên mọi server.");
    }

    @EventHandler
    private void onTick(TickEvent.Post event) {
        MinecraftClient mc = MinecraftClient.getInstance();
        if (cooldown > 0) cooldown--;
        if (mc.player == null || mc.player.isSpectator() || !mc.player.isOnGround()
            || mc.player.hurtTime <= 0 || cooldown > 0) return;
        mc.player.jump();
        cooldown = cooldownTicks.get();
    }

    @Override public String getInfoString() { return cooldown + " tick"; }
}
