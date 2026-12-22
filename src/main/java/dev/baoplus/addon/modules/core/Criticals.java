package dev.baoplus.addon.modules.core;

import dev.baoplus.addon.BaoPlusAddon;
import meteordevelopment.meteorclient.events.world.TickEvent;
import meteordevelopment.meteorclient.settings.BoolSetting;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.LivingEntity;

public final class Criticals extends Module {
    private final Setting<Boolean> onlyWhenFalling = settings.getDefaultGroup().add(
        new BoolSetting.Builder().name("chi-danh-khi-roi")
            .description("Chỉ đánh mục tiêu crosshair khi nhân vật đang rơi tự nhiên để có cơ hội gây critical.")
            .defaultValue(true).build());

    public Criticals() {
        super(BaoPlusAddon.CORE, "criticals",
            "Canh đòn đánh khi nhân vật đang rơi tự nhiên; không gửi packet giả hoặc bảo đảm critical trên mọi máy chủ.");
    }

    @EventHandler
    private void onTick(TickEvent.Post event) {
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc.player == null || mc.interactionManager == null || mc.player.isUsingItem()) return;
        if (!(mc.targetedEntity instanceof LivingEntity target) || target == mc.player
            || !target.isAlive() || target.isSpectator()) return;
        if (onlyWhenFalling.get() && (mc.player.isOnGround() || mc.player.fallDistance <= 0.0F
            || mc.player.isTouchingWater() || mc.player.isClimbing() || mc.player.hasVehicle())) return;
        if (mc.player.getAttackCooldownProgress(0.5F) < 0.9F) return;
        mc.interactionManager.attackEntity(mc.player, target);
        mc.player.swingHand(net.minecraft.util.Hand.MAIN_HAND);
    }

    @Override public String getInfoString() { return onlyWhenFalling.get() ? "fall only" : "normal"; }
}
