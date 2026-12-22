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
import net.minecraft.client.render.WorldRenderer;
import net.minecraft.entity.mob.HostileEntity;
import net.minecraft.util.math.Vec3d;

/** Vẽ khung quanh mob thù địch đang được client tải trong phạm vi cấu hình. */
public final class MobESP extends Module {
    private final Setting<Integer> range = settings.getDefaultGroup().add(
        new IntSetting.Builder().name("tam-nhin")
            .description("Khoảng cách tối đa để vẽ khung mob thù địch, tính bằng block.")
            .defaultValue(48).range(8, 128).sliderRange(8, 96).build());

    public MobESP() {
        super(BaoPlusAddon.CORE, "mob-esp",
            "Vẽ khung quanh mob thù địch đã được client tải; không hiển thị mob ở chunk chưa tải.");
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
            if (!(entity instanceof HostileEntity) || entity.isRemoved() || entity.squaredDistanceTo(camera) > maxDistance) continue;
            WorldRenderer.drawBox(matrices, lines, entity.getBoundingBox().expand(0.04), 1.0f, 0.3f, 0.2f, 1.0f);
        }
        matrices.pop();
    }

    @Override public String getInfoString() { return range.get() + " block"; }
}
