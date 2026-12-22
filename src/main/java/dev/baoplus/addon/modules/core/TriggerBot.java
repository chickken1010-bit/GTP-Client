package dev.baoplus.addon.modules.core;

import dev.baoplus.addon.BaoPlusAddon;
import meteordevelopment.meteorclient.events.world.TickEvent;
import meteordevelopment.meteorclient.settings.BoolSetting;
import meteordevelopment.meteorclient.settings.IntSetting;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;

public final class TriggerBot extends Module {
    private final Setting<Integer> delayTicks = settings.getDefaultGroup().add(
        new IntSetting.Builder().name("tre-danh-tick")
            .description("Số tick chờ tối thiểu giữa hai lần đánh.")
            .defaultValue(2).range(0, 20).sliderRange(0, 10).build());
    private final Setting<Boolean> playersOnly = settings.getDefaultGroup().add(
        new BoolSetting.Builder().name("chi-nguoi-choi")
            .description("Chỉ kích hoạt khi crosshair đang nhắm người chơi khác.")
            .defaultValue(false).build());
    private final Setting<Boolean> requireCooldown = settings.getDefaultGroup().add(
        new BoolSetting.Builder().name("theo-hoi-chieu")
            .description("Chỉ đánh khi thanh hồi chiêu vanilla đạt ít nhất 90%.")
            .defaultValue(true).build());

    private int cooldown;

    public TriggerBot() {
        super(BaoPlusAddon.CORE, "trigger-bot",
            "Tự đánh khi crosshair đang nhắm sinh vật sống; máy chủ vẫn kiểm tra reach, hồi chiêu và luật PvP.");
    }

    @Override public void onActivate() { cooldown = 0; }

    @EventHandler
    private void onTick(TickEvent.Post event) {
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc.player == null || mc.world == null || mc.interactionManager == null || mc.player.isUsingItem()) return;
        if (cooldown > 0) { cooldown--; return; }
        if (!(mc.targetedEntity instanceof LivingEntity target) || target == mc.player
            || !target.isAlive() || target.isSpectator() || !mc.player.canSee(target)) return;
        if (playersOnly.get() && !(target instanceof PlayerEntity)) return;
        if (requireCooldown.get() && mc.player.getAttackCooldownProgress(0.5F) < 0.9F) return;
        mc.interactionManager.attackEntity(mc.player, target);
        mc.player.swingHand(net.minecraft.util.Hand.MAIN_HAND);
        cooldown = delayTicks.get();
    }

    @Override public String getInfoString() { return delayTicks.get() + " tick"; }
}
