package dev.baoplus.addon.modules.core;

import dev.baoplus.addon.BaoPlusAddon;
import meteordevelopment.meteorclient.events.world.TickEvent;
import meteordevelopment.meteorclient.settings.BoolSetting;
import meteordevelopment.meteorclient.settings.DoubleSetting;
import meteordevelopment.meteorclient.settings.IntSetting;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;

import java.util.Comparator;

/** Tự chọn mục tiêu sinh vật sống gần nhất, xoay nhìn và tấn công theo hồi chiêu. */
public final class KillAura extends Module {
    private final Setting<Double> range = settings.getDefaultGroup().add(
        new DoubleSetting.Builder().name("tam-danh")
            .description("Khoảng cách tối đa tìm mục tiêu; máy chủ vẫn có thể từ chối đòn đánh ngoài reach.")
            .defaultValue(3.2).min(1.0).max(6.0).sliderMin(1.0).sliderMax(5.0).build());
    private final Setting<Integer> delayTicks = settings.getDefaultGroup().add(
        new IntSetting.Builder().name("tre-danh-tick")
            .description("Số tick tối thiểu giữa hai lần đánh; 0 dùng hồi chiêu vanilla.")
            .defaultValue(0).range(0, 20).sliderRange(0, 10).build());
    private final Setting<Boolean> playersOnly = settings.getDefaultGroup().add(
        new BoolSetting.Builder().name("chi-nguoi-choi")
            .description("Chỉ nhắm người chơi khác, không đánh mob.")
            .defaultValue(false).build());
    private final Setting<Boolean> rotate = settings.getDefaultGroup().add(
        new BoolSetting.Builder().name("tu-xoay-nhin")
            .description("Xoay hướng nhìn client về mục tiêu trước khi đánh.")
            .defaultValue(true).build());

    private int cooldown;

    public KillAura() {
        super(BaoPlusAddon.CORE, "kill-aura",
            "Tự nhắm và tấn công mục tiêu sống gần nhất theo cài đặt; hành vi PvP có thể bị máy chủ/anti-cheat phát hiện hoặc từ chối.");
    }

    @Override public void onActivate() { cooldown = 0; }

    @EventHandler
    private void onTick(TickEvent.Post event) {
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc.player == null || mc.world == null || mc.interactionManager == null || mc.player.isUsingItem()) return;
        if (cooldown > 0) { cooldown--; return; }
        double max = range.get() * range.get();
        LivingEntity target = mc.world.getEntitiesByClass(LivingEntity.class,
            mc.player.getBoundingBox().expand(range.get()),
            entity -> entity != mc.player && entity.isAlive() && !entity.isSpectator()
                && entity.squaredDistanceTo(mc.player) <= max
                && (!playersOnly.get() || entity instanceof PlayerEntity)
                && mc.player.canSee(entity)
        ).stream().min(Comparator.comparingDouble(entity -> entity.squaredDistanceTo(mc.player))).orElse(null);
        if (target == null) return;
        if (rotate.get()) {
            var delta = target.getEyePos().subtract(mc.player.getEyePos());
            double horizontal = Math.sqrt(delta.x * delta.x + delta.z * delta.z);
            mc.player.setYaw((float) (Math.toDegrees(Math.atan2(delta.z, delta.x)) - 90.0));
            mc.player.setPitch((float) -Math.toDegrees(Math.atan2(delta.y, horizontal)));
        }
        if (mc.player.getAttackCooldownProgress(0.5F) < 0.9F) return;
        mc.interactionManager.attackEntity(mc.player, target);
        mc.player.swingHand(net.minecraft.util.Hand.MAIN_HAND);
        cooldown = delayTicks.get();
    }

    @Override public String getInfoString() { return String.format(java.util.Locale.ROOT, "%.1fm", range.get()); }
}
