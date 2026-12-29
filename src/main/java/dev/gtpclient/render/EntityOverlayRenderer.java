package dev.gtpclient.render;

import dev.gtpclient.modules.ModuleManager;
import net.fabricmc.fabric.api.client.rendering.v1.WorldRenderContext;
import net.fabricmc.fabric.api.client.rendering.v1.WorldRenderEvents;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.WorldRenderer;
import net.minecraft.entity.Entity;
import net.minecraft.entity.ItemEntity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.mob.HostileEntity;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.entity.passive.AnimalEntity;
import net.minecraft.entity.passive.VillagerEntity;
import net.minecraft.entity.projectile.ProjectileEntity;
import net.minecraft.entity.vehicle.AbstractMinecartEntity;
import net.minecraft.entity.vehicle.BoatEntity;
import net.minecraft.util.math.Vec3d;

public final class EntityOverlayRenderer {
    private static final String[] MODULES = {
        "MobESP", "HostileESP", "PassiveESP", "AnimalESP", "VillagerESP",
        "ProjectileESP", "VehicleESP", "BoatESP", "MinecartESP", "DroppedItemESP"
    };

    private EntityOverlayRenderer() {}

    public static void register() {
        WorldRenderEvents.AFTER_ENTITIES.register(EntityOverlayRenderer::render);
    }

    private static void render(WorldRenderContext context) {
        if (context.matrixStack() == null || context.consumers() == null || context.world() == null) return;
        boolean any = false;
        for (String module : MODULES) if (ModuleManager.on(module)) { any = true; break; }
        if (!any) return;

        Vec3d camera = context.camera().getPos();
        var mc = net.minecraft.client.MinecraftClient.getInstance();
        var matrices = context.matrixStack();
        VertexConsumer lines = context.consumers().getBuffer(RenderLayer.getLines());
        matrices.push();
        matrices.translate(-camera.x, -camera.y, -camera.z);

        for (String module : MODULES) {
            if (!ModuleManager.on(module)) continue;
            int range = ModuleManager.settingValue(module, "range", Integer.class, 64);
            int maxTargets = ModuleManager.settingValue(module, "maxTargets", Integer.class, 64);
            int argb = ModuleManager.settingValue(module, "color", Integer.class, 0xFF55D6A5);
            boolean excludeSelf = ModuleManager.settingValue(module, "excludeSelf", Boolean.class, true);
            boolean requireAlive = ModuleManager.settingValue(module, "requireAlive", Boolean.class, true);
            float red = ((argb >> 16) & 255) / 255.0f;
            float green = ((argb >> 8) & 255) / 255.0f;
            float blue = (argb & 255) / 255.0f;
            float alpha = ((argb >>> 24) & 255) / 255.0f;
            int drawn = 0;

            for (Entity entity : context.world().getEntities()) {
                if (drawn >= maxTargets) break;
                if (excludeSelf && entity == mc.player) continue;
                if (requireAlive && entity instanceof LivingEntity living && !living.isAlive()) continue;
                if (entity.squaredDistanceTo(camera) > (double) range * range || !matches(module, entity)) continue;
                WorldRenderer.drawBox(matrices, lines, entity.getBoundingBox(), red, green, blue, alpha);
                drawn++;
            }
        }
        matrices.pop();
    }

    private static boolean matches(String module, Entity entity) {
        return switch (module) {
            case "MobESP" -> entity instanceof MobEntity;
            case "HostileESP" -> entity instanceof HostileEntity;
            case "PassiveESP" -> entity instanceof AnimalEntity || entity instanceof VillagerEntity;
            case "AnimalESP" -> entity instanceof AnimalEntity;
            case "VillagerESP" -> entity instanceof VillagerEntity;
            case "ProjectileESP" -> entity instanceof ProjectileEntity;
            case "VehicleESP" -> entity instanceof BoatEntity || entity instanceof AbstractMinecartEntity;
            case "BoatESP" -> entity instanceof BoatEntity;
            case "MinecartESP" -> entity instanceof AbstractMinecartEntity;
            case "DroppedItemESP" -> entity instanceof ItemEntity;
            default -> false;
        };
    }
}
