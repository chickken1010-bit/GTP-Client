package dev.gtpclient.modules;

import dev.gtpclient.gui.HudLayoutManager;
import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.text.Text;

public final class HudFeatures {
    private HudFeatures() {}

    public static void register() {
        HudLayoutManager.load();
        HudRenderCallback.EVENT.register((draw, tick) -> {
            MinecraftClient client = MinecraftClient.getInstance();
            if (client.player == null) return;

            HudLayoutManager.GroupState core = HudLayoutManager.group("core");
            HudLayoutManager.GroupState telemetry = HudLayoutManager.group("telemetry");
            if (!core.visible && !telemetry.visible) return;

            if (telemetry.visible) {
                HudTelemetry.renderEnabled(draw, client, telemetry.x, telemetry.y);
            }
            if (!core.visible) return;

            int y = core.y;
            if (ModuleManager.on("Watermark")) y = HudLayoutManager.renderElement(draw, client,
                "Watermark", "core", y, HudFeatures::watermark);
            if (ModuleManager.on("PotionTimer")) y = HudLayoutManager.renderElement(draw, client,
                "PotionTimer", "core", y, PotionTimer::render);
            if (ModuleManager.on("ChunkCoordinates")) y = HudLayoutManager.renderElement(draw, client,
                "ChunkCoordinates", "core", y, ChunkCoordinates::render);
            if (ModuleManager.on("InventoryLedger")
                && ModuleManager.settingValue("InventoryLedger", "showOnHud", Boolean.class, true)) {
                y = HudLayoutManager.renderElement(draw, client, "InventoryLedger", "core", y, HudFeatures::inventoryLedger);
            }
            if (ModuleManager.on("BlockRadar")) y = HudLayoutManager.renderElement(draw, client,
                "BlockRadar", "core", y, HudFeatures::blockRadar);
            if (ModuleManager.on("FPS")) y = HudLayoutManager.renderElement(draw, client,
                "FPS", "core", y, HudFeatures::fps);
            if (ModuleManager.on("Coordinates")) y = HudLayoutManager.renderElement(draw, client,
                "Coordinates", "core", y, HudFeatures::coordinates);
            if (ModuleManager.on("Ping")) y = HudLayoutManager.renderElement(draw, client,
                "Ping", "core", y, HudFeatures::ping);
            if (ModuleManager.on("NameTags")) y = HudLayoutManager.renderElement(draw, client,
                "NameTags", "core", y, HudFeatures::nameTags);
            if (ModuleManager.on("ArmorHUD")) y = HudLayoutManager.renderElement(draw, client,
                "ArmorHUD", "core", y, HudFeatures::armor);
            if (ModuleManager.on("DurabilityAlert")) y = HudLayoutManager.renderElement(draw, client,
                "DurabilityAlert", "core", y, HudFeatures::durability);
            if (ModuleManager.on("SessionStats")) y = HudLayoutManager.renderElement(draw, client,
                "SessionStats", "core", y, HudFeatures::session);
            if (ModuleManager.on("PerformanceHUD")) y = HudLayoutManager.renderElement(draw, client,
                "PerformanceHUD", "core", y, HudFeatures::performance);
            if (ModuleManager.on("Keystrokes")) y = HudLayoutManager.renderElement(draw, client,
                "Keystrokes", "core", y, HudFeatures::keystrokes);
            if (ModuleManager.on("ItemOptimizer")) HudLayoutManager.renderElement(draw, client,
                "ItemStackAggregator", "core", y, ItemStackAggregator::renderHud);
        });
    }

    private static int watermark(DrawContext draw, MinecraftClient client, int x, int y) {
        draw.drawTextWithShadow(client.textRenderer, Text.literal("BảoPlusClient 1.0"), x, y, 0xFFFFFFFF);
        return y + 11;
    }

    private static int inventoryLedger(DrawContext draw, MinecraftClient client, int x, int y) {
        for (String entry : InventoryLedger.recent()) {
            draw.drawTextWithShadow(client.textRenderer, Text.literal(entry), x, y, 0xFFB9D9FF);
            y += 11;
        }
        return y;
    }

    private static int blockRadar(DrawContext draw, MinecraftClient client, int x, int y) {
        draw.drawTextWithShadow(client.textRenderer,
            Text.literal("BlockRadar: " + BlockRadar.matches().size() + " matches"), x, y, 0xFF55D6A5);
        return y + 11;
    }

    private static int fps(DrawContext draw, MinecraftClient client, int x, int y) {
        draw.drawTextWithShadow(client.textRenderer, Text.literal("FPS: " + client.getCurrentFps()), x, y, 0xFFFFFFFF);
        return y + 11;
    }

    private static int coordinates(DrawContext draw, MinecraftClient client, int x, int y) {
        var pos = client.player.getBlockPos();
        draw.drawTextWithShadow(client.textRenderer,
            Text.literal("XYZ: " + pos.getX() + " " + pos.getY() + " " + pos.getZ()), x, y, 0xFFFFFFFF);
        return y + 11;
    }

    private static int ping(DrawContext draw, MinecraftClient client, int x, int y) {
        if (client.getNetworkHandler() == null) return y;
        var entry = client.getNetworkHandler().getPlayerListEntry(client.player.getUuid());
        if (entry == null) return y;
        draw.drawTextWithShadow(client.textRenderer, Text.literal("Ping: " + entry.getLatency() + " ms"),
            x, y, 0xFFFFFFFF);
        return y + 11;
    }

    private static int nameTags(DrawContext draw, MinecraftClient client, int x, int y) {
        if (client.world == null) return y;
        for (var other : client.world.getPlayers()) {
            if (other == client.player || other.squaredDistanceTo(client.player) > 128.0 * 128.0) continue;
            String label = other.getGameProfile().getName() + "  "
                + String.format(java.util.Locale.ROOT, "%.1fm", Math.sqrt(other.squaredDistanceTo(client.player)));
            draw.drawTextWithShadow(client.textRenderer, Text.literal(label), x, y, 0xFFFFD080);
            y += 11;
        }
        return y;
    }

    private static int armor(DrawContext draw, MinecraftClient client, int x, int y) {
        draw.drawTextWithShadow(client.textRenderer, Text.literal("Armor: " + client.player.getArmor()),
            x, y, 0xFFFFFFFF);
        return y + 11;
    }

    private static int durability(DrawContext draw, MinecraftClient client, int x, int y) {
        for (var stack : client.player.getInventory().main) {
            if (stack.isEmpty() || !stack.isDamageable()) continue;
            int remaining = stack.getMaxDamage() - stack.getDamage();
            int threshold = Math.max(5, stack.getMaxDamage() * ModuleSettings.durabilityPercent / 100);
            if (remaining > threshold) continue;
            draw.drawTextWithShadow(client.textRenderer,
                Text.literal("Low durability: " + stack.getName().getString() + " (" + remaining + ")"),
                x, y, 0xFFFF7777);
            y += 11;
        }
        return y;
    }

    private static int session(DrawContext draw, MinecraftClient client, int x, int y) {
        long seconds = Math.max(0, client.player.age / 20L);
        String value = "Session: " + (seconds / 3600) + "h " + ((seconds / 60) % 60)
            + "m " + (seconds % 60) + "s";
        draw.drawTextWithShadow(client.textRenderer, Text.literal(value), x, y, 0xFFB5D8FF);
        return y + 11;
    }

    private static int performance(DrawContext draw, MinecraftClient client, int x, int y) {
        Runtime runtime = Runtime.getRuntime();
        long used = (runtime.totalMemory() - runtime.freeMemory()) / (1024L * 1024L);
        long max = runtime.maxMemory() / (1024L * 1024L);
        int viewDistance = client.options.getViewDistance().getValue();
        boolean sodium = net.fabricmc.loader.api.FabricLoader.getInstance().isModLoaded("sodium");
        String value = "Perf: " + client.getCurrentFps() + " FPS | Heap " + used + "/" + max
            + " MB | VD " + viewDistance + " | Sodium " + (sodium ? "ON" : "OFF");
        draw.drawTextWithShadow(client.textRenderer, Text.literal(value), x, y, 0xFF9BE8B7);
        return y + 11;
    }

    private static int keystrokes(DrawContext draw, MinecraftClient client, int x, int y) {
        String keys = (client.options.forwardKey.isPressed() ? "W " : "")
            + (client.options.leftKey.isPressed() ? "A " : "")
            + (client.options.backKey.isPressed() ? "S " : "")
            + (client.options.rightKey.isPressed() ? "D " : "")
            + (client.options.jumpKey.isPressed() ? "SPACE " : "")
            + (client.options.sprintKey.isPressed() ? "SPRINT" : "");
        draw.drawTextWithShadow(client.textRenderer, Text.literal(keys), x, y, 0xFFFFFFFF);
        return y + 11;
    }
}
