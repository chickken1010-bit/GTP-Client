package dev.gtpclient.render;

import dev.gtpclient.modules.ChunkMapFeatures;
import dev.gtpclient.modules.ModuleManager;
import net.fabricmc.fabric.api.client.rendering.v1.WorldRenderContext;
import net.fabricmc.fabric.api.client.rendering.v1.WorldRenderEvents;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.WorldRenderer;
import net.minecraft.util.math.Vec3d;

public final class ChunkMapRenderer {
    private ChunkMapRenderer() {}
    public static void register() { WorldRenderEvents.AFTER_ENTITIES.register(ChunkMapRenderer::render); }

    private static void render(WorldRenderContext context) {
        if (context.matrixStack() == null || context.consumers() == null || context.world() == null) return;
        boolean any = false;
        for (String module : ChunkMapFeatures.MODULES) if (ModuleManager.on(module) && !module.equals("WorldSeedNotes")) { any = true; break; }
        if (!any) return;
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc.player == null) return;
        Vec3d camera = context.camera().getPos();
        var matrices = context.matrixStack();
        VertexConsumer lines = context.consumers().getBuffer(RenderLayer.getLines());
        matrices.push();
        matrices.translate(-camera.x, -camera.y, -camera.z);
        for (String module : ChunkMapFeatures.MODULES) {
            if (!ModuleManager.on(module) || module.equals("WorldSeedNotes")) continue;
            int argb = ModuleManager.settingValue(module, "color", Integer.class, 0xAA55D6A5);
            float alpha = ModuleManager.settingValue(module, "opacity", Double.class, 0.65).floatValue();
            float red = ((argb >> 16) & 255) / 255.0f;
            float green = ((argb >> 8) & 255) / 255.0f;
            float blue = (argb & 255) / 255.0f;
            for (var chunk : ChunkMapFeatures.visibleChunks(mc, module)) {
                if (module.equals("ChunkEntityHeatmap") && chunk.entityCount == 0) continue;
                if (module.equals("ChunkBlockHeatmap") && chunk.surfaceSamples == 0) continue;
                double minX = chunk.x * 16.0, minZ = chunk.z * 16.0;
                double maxX = minX + 16.0, maxZ = minZ + 16.0;
                double y = mc.player.getY() + 0.05;
                if (module.equals("HeightmapOverlay")) y = chunk.averageSurfaceY + 0.05;
                if (module.equals("BiomeOverlay")) {
                    if (chunk.biomeTemperature < 0.3f) { red = 0.25f; green = 0.55f; blue = 1.0f; }
                    else if (chunk.biomeTemperature > 1.0f) { red = 1.0f; green = 0.45f; blue = 0.15f; }
                } else if (module.equals("ChunkAgeMap")) {
                    float age = Math.min(1.0f, Math.max(0.0f, (mc.player.age - chunk.firstSeenTick) / 12000.0f));
                    red = 0.2f + age * 0.8f; green = 0.9f - age * 0.65f; blue = 0.25f;
                } else if (module.equals("ChunkEntityHeatmap")) {
                    float heat = Math.min(1.0f, chunk.entityCount / 20.0f);
                    red = 0.25f + heat * 0.75f; green = 0.85f - heat * 0.65f; blue = 0.2f;
                } else if (module.equals("ChunkBlockHeatmap")) {
                    float density = chunk.surfaceSamples / 4.0f;
                    red = 0.25f; green = 0.35f + density * 0.55f; blue = 0.95f - density * 0.5f;
                }
                if (module.equals("RegionFileOverlay")) {
                    if (Math.floorMod(chunk.x, 32) != 0 && Math.floorMod(chunk.z, 32) != 0) continue;
                }
                if (module.equals("ChunkClaimOverlay")) continue;
                WorldRenderer.drawBox(matrices, lines, minX, y, minZ, maxX, y + 0.08, maxZ, red, green, blue, alpha);
            }
            if (module.equals("ChunkClaimOverlay")) {
                String claims = ModuleManager.settingValue(module, "claims", String.class, "");
                for (int[] claim : ChunkMapFeatures.claimedChunks(claims)) {
                    int cx = claim[0], cz = claim[1];
                    if (!context.world().getChunkManager().isChunkLoaded(cx, cz)) continue;
                    double minX = cx * 16.0, minZ = cz * 16.0, y = mc.player.getY() + 0.12;
                    WorldRenderer.drawBox(matrices, lines, minX, y, minZ, minX + 16, y + 0.08, minZ + 16, red, green, blue, alpha);
                }
            }
        }
        matrices.pop();
    }
}
