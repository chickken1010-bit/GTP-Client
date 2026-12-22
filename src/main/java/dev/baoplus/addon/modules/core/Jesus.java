package dev.baoplus.addon.modules.core;

import dev.baoplus.addon.BaoPlusAddon;
import meteordevelopment.meteorclient.settings.BoolSetting;
import meteordevelopment.meteorclient.settings.DoubleSetting;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.meteorclient.events.world.TickEvent;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.util.math.Vec3d;

public final class Jesus extends Module {
    private final Setting<Double> lift = settings.getDefaultGroup().add(
        new DoubleSetting.Builder().name("luc-noi")
            .description("Vận tốc nâng lên khi đang chìm trong nước/lava.")
            .defaultValue(0.08).min(0.01).max(0.3).sliderMin(0.01).sliderMax(0.15).build());
    private final Setting<Boolean> lavaSafe = settings.getDefaultGroup().add(
        new BoolSetting.Builder().name("chi-lava-khi-chong-chay")
            .description("Chỉ áp dụng hỗ trợ nổi trong lava khi có hiệu ứng Fire Resistance.")
            .defaultValue(true).build());

    public Jesus() {
        super(BaoPlusAddon.CORE, "jesus",
            "Hỗ trợ nổi lên mặt nước; với lava mặc định yêu cầu Fire Resistance. Không biến nước/lava thành block thật.");
    }

    @EventHandler
    private void onTick(TickEvent.Post event) {
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc.player == null) return;
        boolean water = mc.player.isTouchingWater();
        boolean lava = mc.player.isInLava();
        if (!water && !lava) return;
        if (lava && lavaSafe.get() && !mc.player.hasStatusEffect(StatusEffects.FIRE_RESISTANCE)) return;
        if (mc.player.isSwimming()) return;
        Vec3d velocity = mc.player.getVelocity();
        if (velocity.y < lift.get()) mc.player.setVelocity(velocity.x, lift.get(), velocity.z);
    }

    @Override public String getInfoString() { return String.format(java.util.Locale.ROOT, "%.2f", lift.get()); }
}
