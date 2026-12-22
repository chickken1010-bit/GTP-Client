package dev.baoplus.addon.modules.core;

import dev.baoplus.addon.BaoPlusAddon;
import meteordevelopment.meteorclient.settings.BoolSetting;
import meteordevelopment.meteorclient.settings.DoubleSetting;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.meteorclient.events.world.TickEvent;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.math.MathHelper;

import java.util.Comparator;

/** Hỗ trợ căn hướng nhìn dần về mục tiêu gần nhất trong góc nhìn cấu hình. */
public final class AimAssist extends Module {
    private final Setting<Double> range = settings.getDefaultGroup().add(
        new DoubleSetting.Builder().name("tam-ho-tro")
            .description("Khoảng cách tối đa để tìm mục tiêu hỗ trợ ngắm.")
            .defaultValue(4.0).min(1.0).max(8.0).sliderMin(1.0).sliderMax(6.0).build());
    private final Setting<Double> strength = settings.getDefaultGroup().add(
        new DoubleSetting.Builder().name("do-muot")
            .description("Tỷ lệ điều chỉnh góc mỗi tick; nhỏ hơn sẽ xoay chậm và mượt hơn.")
            .defaultValue(0.18).min(0.02).max(1.0).sliderMin(0.02).sliderMax(0.5).build());
    private final Setting<Double> fov = settings.getDefaultGroup().add(
        new DoubleSetting.Builder().name("goc-nhin")
            .description("Góc lệch tối đa theo yaw để chọn mục tiêu.")
            .defaultValue(70.0).min(10.0).max(180.0).sliderMin(10.0).sliderMax(120.0).build());
    private final Setting<Boolean> playersOnly = settings.getDefaultGroup().add(
        new BoolSetting.Builder().name("chi-nguoi-choi")
            .description("Chỉ hỗ trợ ngắm người chơi khác.")
            .defaultValue(false).build());

    public AimAssist() {
        super(BaoPlusAddon.CORE, "aim-assist",
            "Điều chỉnh yaw/pitch dần về mục tiêu hợp lệ gần nhất; thay đổi góc nhìn phía client và có thể bị máy chủ phát hiện.");
    }

    @EventHandler
    private void onTick(TickEvent.Post event) {
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc.player == null || mc.world == null || mc.player.isUsingItem()) return;
        double max = range.get() * range.get();
        LivingEntity target = mc.world.getEntitiesByClass(LivingEntity.class, mc.player.getBoundingBox().expand(range.get()),
            entity -> entity != mc.player && entity.isAlive() && !entity.isSpectator()
                && entity.squaredDistanceTo(mc.player) <= max && mc.player.canSee(entity)
                && (!playersOnly.get() || entity instanceof PlayerEntity))
            .stream().filter(entity -> Math.abs(MathHelper.wrapDegrees(yawTo(mc, entity) - mc.player.getYaw())) <= fov.get() * 0.5)
            .min(Comparator.comparingDouble(entity -> entity.squaredDistanceTo(mc.player))).orElse(null);
        if (target == null) return;
        float targetYaw = yawTo(mc, target);
        float targetPitch = pitchTo(mc, target);
        float factor = strength.get().floatValue();
        mc.player.setYaw(mc.player.getYaw() + MathHelper.wrapDegrees(targetYaw - mc.player.getYaw()) * factor);
        mc.player.setPitch(mc.player.getPitch() + (targetPitch - mc.player.getPitch()) * factor);
    }

    private static float yawTo(MinecraftClient mc, LivingEntity target) {
        var d = target.getEyePos().subtract(mc.player.getEyePos());
        return (float) (Math.toDegrees(Math.atan2(d.z, d.x)) - 90.0);
    }

    private static float pitchTo(MinecraftClient mc, LivingEntity target) {
        var d = target.getEyePos().subtract(mc.player.getEyePos());
        return (float) -Math.toDegrees(Math.atan2(d.y, Math.sqrt(d.x * d.x + d.z * d.z)));
    }

    @Override public String getInfoString() { return String.format(java.util.Locale.ROOT, "%.0f%%", strength.get() * 100); }
}
