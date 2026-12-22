package dev.baoplus.addon.modules.core;

import dev.baoplus.addon.BaoPlusAddon;
import meteordevelopment.meteorclient.events.world.TickEvent;
import meteordevelopment.meteorclient.settings.BoolSetting;
import meteordevelopment.meteorclient.settings.DoubleSetting;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Items;
import net.minecraft.util.math.MathHelper;

import java.util.Comparator;

public final class BowAim extends Module {
    private final Setting<Double> range = settings.getDefaultGroup().add(
        new DoubleSetting.Builder().name("tam-ho-tro")
            .description("Khoảng cách tối đa tìm mục tiêu khi đang kéo cung.")
            .defaultValue(32.0).min(4.0).max(128.0).sliderMin(4.0).sliderMax(64.0).build());
    private final Setting<Double> smooth = settings.getDefaultGroup().add(
        new DoubleSetting.Builder().name("do-muot")
            .description("Tỷ lệ xoay về mục tiêu mỗi tick.")
            .defaultValue(0.2).min(0.02).max(1.0).sliderMin(0.02).sliderMax(0.5).build());
    private final Setting<Boolean> playersOnly = settings.getDefaultGroup().add(
        new BoolSetting.Builder().name("chi-nguoi-choi")
            .description("Chỉ hỗ trợ ngắm người chơi khác.")
            .defaultValue(true).build());

    public BowAim() {
        super(BaoPlusAddon.CORE, "bow-aim",
            "Hỗ trợ căn hướng về mục tiêu khi đang kéo cung; không mô phỏng chính xác quỹ đạo, lực kéo hay độ rơi của từng projectile.");
    }

    @EventHandler
    private void onTick(TickEvent.Post event) {
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc.player == null || mc.world == null || !mc.player.isUsingItem()) return;
        var held = mc.player.getActiveItem();
        if (!held.isOf(Items.BOW) && !held.isOf(Items.CROSSBOW)) return;
        double max = range.get() * range.get();
        LivingEntity target = mc.world.getEntitiesByClass(LivingEntity.class,
            mc.player.getBoundingBox().expand(range.get()),
            entity -> entity != mc.player && entity.isAlive() && !entity.isSpectator()
                && entity.squaredDistanceTo(mc.player) <= max && mc.player.canSee(entity)
                && (!playersOnly.get() || entity instanceof PlayerEntity))
            .stream().min(Comparator.comparingDouble(entity -> entity.squaredDistanceTo(mc.player))).orElse(null);
        if (target == null) return;
        var delta = target.getEyePos().subtract(mc.player.getEyePos());
        double horizontal = Math.sqrt(delta.x * delta.x + delta.z * delta.z);
        float yaw = (float) (Math.toDegrees(Math.atan2(delta.z, delta.x)) - 90.0);
        float pitch = (float) -Math.toDegrees(Math.atan2(delta.y, horizontal));
        float factor = smooth.get().floatValue();
        mc.player.setYaw(mc.player.getYaw() + MathHelper.wrapDegrees(yaw - mc.player.getYaw()) * factor);
        mc.player.setPitch(mc.player.getPitch() + (pitch - mc.player.getPitch()) * factor);
    }

    @Override public String getInfoString() { return range.get() + " block"; }
}
