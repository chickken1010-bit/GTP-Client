package dev.baoplus.addon.modules.core;

import dev.baoplus.addon.BaoPlusAddon;
import meteordevelopment.meteorclient.settings.IntSetting;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.settings.StringSetting;
import meteordevelopment.meteorclient.systems.modules.Module;
import net.fabricmc.fabric.api.client.rendering.v1.WorldRenderContext;
import net.fabricmc.fabric.api.client.rendering.v1.WorldRenderEvents;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.WorldRenderer;
import net.minecraft.util.math.Vec3d;

/** Đánh dấu một tọa độ waypoint do người dùng cấu hình. */
public final class Waypoints extends Module {
    private final Setting<String> label = settings.getDefaultGroup().add(
        new StringSetting.Builder().name("ten-waypoint")
            .description("Tên hiển thị cho điểm đánh dấu.")
            .defaultValue("Home").build());
    private final Setting<Integer> x = settings.getDefaultGroup().add(
        new IntSetting.Builder().name("toa-do-x").description("Tọa độ X của waypoint.")
            .defaultValue(0).sliderRange(-1000, 1000).build());
    private final Setting<Integer> y = settings.getDefaultGroup().add(
        new IntSetting.Builder().name("toa-do-y").description("Tọa độ Y của waypoint.")
            .defaultValue(64).sliderRange(-64, 320).build());
    private final Setting<Integer> z = settings.getDefaultGroup().add(
        new IntSetting.Builder().name("toa-do-z").description("Tọa độ Z của waypoint.")
            .defaultValue(0).sliderRange(-1000, 1000).build());

    public Waypoints() {
        super(BaoPlusAddon.CORE, "waypoints",
            "Vẽ cột đánh dấu tại tọa độ X/Y/Z do người dùng nhập; chỉ lưu một waypoint trong phiên cấu hình module.");
        WorldRenderEvents.AFTER_ENTITIES.register(this::render);
    }

    private void render(WorldRenderContext context) {
        if (!isActive() || context.matrixStack() == null || context.consumers() == null || context.world() == null) return;
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc.player == null || !context.world().getRegistryKey().equals(mc.world.getRegistryKey())) return;
        Vec3d camera = context.camera().getPos();
        double dx = x.get() + 0.5 - camera.x, dy = y.get() - camera.y, dz = z.get() + 0.5 - camera.z;
        if (dx * dx + dy * dy + dz * dz > 512.0 * 512.0) return;
        VertexConsumer lines = context.consumers().getBuffer(RenderLayer.getLines());
        var matrices = context.matrixStack();
        matrices.push();
        matrices.translate(-camera.x, -camera.y, -camera.z);
        WorldRenderer.drawBox(matrices, lines, x.get(), y.get(), z.get(), x.get() + 1.0, y.get() + 2.0,
            z.get() + 1.0, 0.2f, 1.0f, 0.3f, 1.0f);
        matrices.pop();
    }

    @Override
    public String getInfoString() {
        return label.get() + " " + x.get() + " " + y.get() + " " + z.get();
    }
}
