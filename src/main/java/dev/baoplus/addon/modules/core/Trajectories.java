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
import net.minecraft.util.math.Vec3d;

/** Vẽ đường parabol giả lập theo hướng nhìn để hỗ trợ ước lượng quỹ đạo. */
public final class Trajectories extends Module {
    private final Setting<Double> speed = settings.getDefaultGroup().add(
        new DoubleSetting.Builder().name("toc-do-gia-lap")
            .description("Tốc độ ban đầu giả lập; không đại diện chính xác cho mọi loại projectile.")
            .defaultValue(1.5).min(0.2).max(4.0).sliderMin(0.2).sliderMax(3.0).build());
    private final Setting<Double> gravity = settings.getDefaultGroup().add(
        new DoubleSetting.Builder().name("trong-luc")
            .description("Gia tốc rơi giả lập mỗi tick.")
            .defaultValue(0.05).min(0.0).max(0.2).sliderMin(0.0).sliderMax(0.1).build());
    private final Setting<Integer> steps = settings.getDefaultGroup().add(
        new IntSetting.Builder().name("so-buoc")
            .description("Số đoạn đường dự đoán được vẽ.")
            .defaultValue(40).range(5, 100).sliderRange(5, 60).build());

    public Trajectories() {
        super(BaoPlusAddon.CORE, "trajectories",
            "Vẽ quỹ đạo parabol giả lập theo hướng nhìn; không mô phỏng riêng vận tốc, lực cản và trọng lực của từng loại đạn.");
        WorldRenderEvents.AFTER_ENTITIES.register(this::render);
    }

    private void render(WorldRenderContext context) {
        if (!isActive() || context.matrixStack() == null || context.consumers() == null || context.world() == null) return;
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc.player == null) return;
        Vec3d camera = context.camera().getPos();
        Vec3d start = mc.player.getCameraPosVec(1.0F);
        Vec3d velocity = mc.player.getRotationVec(1.0F).multiply(speed.get());
        VertexConsumer lines = context.consumers().getBuffer(RenderLayer.getLines());
        var matrices = context.matrixStack();
        matrices.push();
        matrices.translate(-camera.x, -camera.y, -camera.z);
        var entry = matrices.peek();
        Vec3d previous = start;
        for (int i = 1; i <= steps.get(); i++) {
            double t = i;
            Vec3d next = start.add(velocity.multiply(t)).add(0.0, -0.5 * gravity.get() * t * t, 0.0);
            lines.vertex(entry, (float) previous.x, (float) previous.y, (float) previous.z)
                .color(1.0f, 0.75f, 0.15f, 0.95f).normal(entry, 0.0f, 1.0f, 0.0f);
            lines.vertex(entry, (float) next.x, (float) next.y, (float) next.z)
                .color(1.0f, 0.75f, 0.15f, 0.95f).normal(entry, 0.0f, 1.0f, 0.0f);
            previous = next;
        }
        matrices.pop();
    }

    @Override public String getInfoString() { return steps.get() + " bước"; }
}
