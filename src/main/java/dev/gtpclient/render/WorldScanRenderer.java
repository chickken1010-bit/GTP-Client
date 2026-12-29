package dev.gtpclient.render;

import dev.gtpclient.modules.ModuleManager;
import dev.gtpclient.modules.WorldScanFeatures;
import net.fabricmc.fabric.api.client.rendering.v1.WorldRenderContext;
import net.fabricmc.fabric.api.client.rendering.v1.WorldRenderEvents;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.WorldRenderer;
import net.minecraft.util.math.Vec3d;

public final class WorldScanRenderer {
    private static final String[] MODULES = {
        "OreDensityAnalyzer", "AncientDebrisFinder", "DiamondVeinFinder", "SpawnerFinder",
        "TrialChamberFinder", "VaultFinder", "ChestClusterFinder", "ShulkerClusterFinder",
        "BarrelClusterFinder", "HopperClusterFinder", "FurnaceClusterFinder"
    };

    private WorldScanRenderer() {}

    public static void register() {
        WorldRenderEvents.AFTER_ENTITIES.register(WorldScanRenderer::render);
    }

    private static void render(WorldRenderContext context) {
        if (context.matrixStack() == null || context.consumers() == null || context.world() == null) return;
        boolean any = false;
        for (String module : MODULES) if (ModuleManager.on(module)) { any = true; break; }
        if (!any) return;

        Vec3d camera = context.camera().getPos();
        var matrices = context.matrixStack();
        VertexConsumer lines = context.consumers().getBuffer(RenderLayer.getLines());
        matrices.push();
        matrices.translate(-camera.x, -camera.y, -camera.z);
        for (String module : MODULES) {
            if (!ModuleManager.on(module)) continue;
            int argb = ModuleManager.settingValue(module, "color", Integer.class, 0xFF55D6A5);
            float red = ((argb >> 16) & 255) / 255.0f;
            float green = ((argb >> 8) & 255) / 255.0f;
            float blue = (argb & 255) / 255.0f;
            float alpha = ((argb >>> 24) & 255) / 255.0f;
            for (var pos : WorldScanFeatures.results(module)) {
                WorldRenderer.drawBox(matrices, lines, pos.getX(), pos.getY(), pos.getZ(),
                    pos.getX() + 1.0, pos.getY() + 1.0, pos.getZ() + 1.0, red, green, blue, alpha);
            }
        }
        matrices.pop();
    }
}
