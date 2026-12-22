package dev.baoplus.addon.modules.core;

import dev.baoplus.addon.BaoPlusAddon;
import meteordevelopment.meteorclient.settings.DoubleSetting;
import meteordevelopment.meteorclient.settings.IntSetting;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.systems.modules.Module;
import net.fabricmc.fabric.api.client.rendering.v1.WorldRenderContext;
import net.fabricmc.fabric.api.client.rendering.v1.WorldRenderEvents;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.WorldRenderer;
import net.minecraft.entity.LivingEntity;
import net.minecraft.util.math.Vec3d;

/** Hiển thị khung va chạm thực thể để quan sát vùng chọn mục tiêu. */
public final class Hitboxes extends Module {
    private final Setting<Integer> range = settings.getDefaultGroup().add(
        new IntSetting.Builder().name("tam-nhin")
            .description("Khoảng cách tối đa để vẽ hitbox thực thể.")
            .defaultValue(48).range(8, 128).sliderRange(8, 96).build());
    private final Setting<Double> expand = settings.getDefaultGroup().add(
        new DoubleSetting.Builder().name("mo-rong-hien-thi")
            .description("Nới khung hiển thị để dễ quan sát; chỉ thay đổi hình vẽ, không thay hitbox thật.")
            .defaultValue(0.0).min(0.0).max(0.5).sliderMin(0.0).sliderMax(0.25).build());

    public Hitboxes() {
        super(BaoPlusAddon.CORE, "hitboxes",
            "Vẽ khung va chạm của sinh vật sống đã được client tải; setting mở rộng chỉ đổi hình vẽ, không đổi hitbox thật.");
        WorldRenderEvents.AFTER_ENTITIES.register(this::render);
    }

    private void render(WorldRenderContext context) {
        if (!isActive() || context.matrixStack() == null || context.consumers() == null || context.world() == null) return;
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc.player == null) return;
        Vec3d camera = context.camera().getPos();
        VertexConsumer lines = context.consumers().getBuffer(RenderLayer.getLines());
        var matrices = context.matrixStack();
        matrices.push();
        matrices.translate(-camera.x, -camera.y, -camera.z);
        double maxDistance = (double) range.get() * range.get();
        for (var entity : context.world().getEntities()) {
            if (!(entity instanceof LivingEntity) || entity == mc.player || entity.isRemoved()
                || entity.squaredDistanceTo(camera) > maxDistance) continue;
            WorldRenderer.drawBox(matrices, lines, entity.getBoundingBox().expand(expand.get()),
                0.9f, 0.75f, 0.2f, 0.9f);
        }
        matrices.pop();
    }

    @Override public String getInfoString() { return range.get() + " block"; }
}
