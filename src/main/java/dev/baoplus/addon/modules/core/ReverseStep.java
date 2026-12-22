package dev.baoplus.addon.modules.core;

import dev.baoplus.addon.BaoPlusAddon;
import meteordevelopment.meteorclient.settings.DoubleSetting;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.meteorclient.events.world.TickEvent;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.client.MinecraftClient;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.RaycastContext;

public final class ReverseStep extends Module {
    private final Setting<Double> speed = settings.getDefaultGroup().add(
        new DoubleSetting.Builder().name("toc-do-ha")
            .description("Tốc độ rơi tối thiểu khi hạ xuống bậc thấp.")
            .defaultValue(0.35).min(0.1).max(1.2).sliderMin(0.1).sliderMax(0.8).build());
    private final Setting<Double> maxDrop = settings.getDefaultGroup().add(
        new DoubleSetting.Builder().name("do-cao-ha-toi-da")
            .description("Chỉ tăng tốc khi mặt đất gần hơn độ cao này để tránh rơi quá sâu.")
            .defaultValue(2.5).min(0.5).max(3.0).sliderMin(0.5).sliderMax(3.0).build());

    public ReverseStep() {
        super(BaoPlusAddon.CORE, "reverse-step",
            "Tăng nhẹ tốc độ rơi khi đang hạ xuống và mặt đất gần, hỗ trợ xuống bậc gọn; không loại bỏ fall damage.");
    }

    @EventHandler
    private void onTick(TickEvent.Post event) {
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc.player == null || mc.world == null || mc.player.isOnGround() || mc.player.getVelocity().y >= 0.0) return;
        Vec3d start = mc.player.getPos();
        Vec3d end = start.subtract(0.0, maxDrop.get(), 0.0);
        var hit = mc.world.raycast(new RaycastContext(start, end, RaycastContext.ShapeType.COLLIDER,
            RaycastContext.FluidHandling.NONE, mc.player));
        if (!(hit instanceof BlockHitResult) || hit.getType() == net.minecraft.util.hit.HitResult.Type.MISS) return;
        double distance = start.y - hit.getPos().y;
        if (distance <= maxDrop.get()) {
            Vec3d velocity = mc.player.getVelocity();
            mc.player.setVelocity(velocity.x, Math.min(velocity.y, -speed.get()), velocity.z);
        }
    }

    @Override public String getInfoString() { return speed.get() + " m/t"; }
}
