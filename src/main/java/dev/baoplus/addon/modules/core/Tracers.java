package dev.baoplus.addon.modules.core;

import dev.baoplus.addon.BaoPlusAddon;
import meteordevelopment.meteorclient.settings.IntSetting;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.systems.modules.Module;
import net.fabricmc.fabric.api.client.rendering.v1.WorldRenderContext;
import net.fabricmc.fabric.api.client.rendering.v1.WorldRenderEvents;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.entity.Entity;
import net.minecraft.entity.ItemEntity;
import net.minecraft.util.math.Vec3d;

/** Vẽ đường chỉ hướng từ camera tới thực thể đang được client tải. */
public final class Tracers extends Module {
    private final Setting<Integer> range = settings.getDefaultGroup().add(
        new IntSetting.Builder().name("tam-nhin")
            .description("Khoảng cách tối đa để vẽ đường chỉ hướng, tính bằng block.")
            .defaultValue(48).range(8, 128).sliderRange(8, 96).build());
    private final Setting<Boolean> includeItems = settings.getDefaultGroup().add(
        new meteordevelopment.meteorclient.settings.BoolSetting.Builder().name("bao-gom-vat-pham")
            .description("Vẽ đường tới vật phẩm rơi ngoài các thực thể khác.")
            .defaultValue(false).build());

    public Tracers() {
        super(BaoPlusAddon.CORE, "tracers",
            "Vẽ đường từ camera tới thực thể đã được client tải; không dò thực thể ngoài tầm tải.");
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
        var entry = matrices.peek();
        double maxDistance = (double) range.get() * range.get();
        for (Entity entity : context.world().getEntities()) {
            if (entity == mc.player || entity.isRemoved() || entity.squaredDistanceTo(camera) > maxDistance) continue;
            if (!includeItems.get() && entity instanceof ItemEntity) continue;
            lines.vertex(entry, (float) camera.x, (float) camera.y, (float) camera.z)
                .color(0.95f, 0.25f, 0.25f, 0.85f).normal(entry, 0.0f, 1.0f, 0.0f);
            lines.vertex(entry, (float) entity.getX(), (float) (entity.getY() + entity.getHeight() * 0.5), (float) entity.getZ())
                .color(0.95f, 0.25f, 0.25f, 0.85f).normal(entry, 0.0f, 1.0f, 0.0f);
        }
        matrices.pop();
    }

    @Override public String getInfoString() { return range.get() + " block"; }
}
