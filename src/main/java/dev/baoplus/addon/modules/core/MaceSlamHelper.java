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
import net.minecraft.item.Items;
import net.minecraft.util.math.MathHelper;

public final class MaceSlamHelper extends Module {
    private final Setting<Double> minFall = settings.getDefaultGroup().add(
        new DoubleSetting.Builder().name("do-cao-roi-toi-thieu")
            .description("Độ cao rơi tối thiểu để kích hoạt hỗ trợ combo chùy.")
            .defaultValue(2.5).min(0.5).max(20.0).sliderMin(0.5).sliderMax(10.0).build());
    private final Setting<Double> range = settings.getDefaultGroup().add(
        new DoubleSetting.Builder().name("tam-muc-tieu")
            .description("Khoảng cách tối đa tới mục tiêu khi đang rơi.")
            .defaultValue(5.0).min(1.0).max(12.0).sliderMin(1.0).sliderMax(8.0).build());
    private final Setting<Boolean> rotate = settings.getDefaultGroup().add(
        new BoolSetting.Builder().name("ho-tro-xoay")
            .description("Xoay hướng nhìn về mục tiêu dưới chân khi đủ điều kiện rơi.")
            .defaultValue(true).build());

    private String status = "chờ rơi";

    public MaceSlamHelper() {
        super(BaoPlusAddon.CORE, "mace-slam-helper",
            "Hỗ trợ combo chùy rơi bằng cách nhận biết độ rơi và căn hướng về mục tiêu; không tự tạo sát thương hay bảo đảm one-shot.");
    }

    @EventHandler
    private void onTick(TickEvent.Post event) {
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc.player == null || mc.world == null || !mc.player.getMainHandStack().isOf(Items.MACE)
            || mc.player.isOnGround() || mc.player.fallDistance < minFall.get()) {
            status = "chờ rơi";
            return;
        }
        LivingEntity target = mc.world.getEntitiesByClass(LivingEntity.class,
            mc.player.getBoundingBox().expand(range.get()),
            entity -> entity != mc.player && entity.isAlive() && entity.getY() < mc.player.getY()
                && entity.squaredDistanceTo(mc.player) <= range.get() * range.get())
            .stream().min(java.util.Comparator.comparingDouble(entity -> entity.squaredDistanceTo(mc.player))).orElse(null);
        if (target == null) { status = "không có mục tiêu"; return; }
        if (rotate.get()) {
            var delta = target.getEyePos().subtract(mc.player.getEyePos());
            double horizontal = Math.sqrt(delta.x * delta.x + delta.z * delta.z);
            float yaw = (float) (Math.toDegrees(Math.atan2(delta.z, delta.x)) - 90.0);
            float pitch = (float) -Math.toDegrees(Math.atan2(delta.y, horizontal));
            mc.player.setYaw(mc.player.getYaw() + MathHelper.wrapDegrees(yaw - mc.player.getYaw()) * 0.35F);
            mc.player.setPitch(mc.player.getPitch() + (pitch - mc.player.getPitch()) * 0.35F);
        }
        status = "slam " + String.format(java.util.Locale.ROOT, "%.1fm", mc.player.fallDistance);
    }

    @Override public String getInfoString() { return status; }
}
