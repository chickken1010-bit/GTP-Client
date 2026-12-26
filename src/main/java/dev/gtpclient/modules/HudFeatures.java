package dev.gtpclient.modules;

import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.minecraft.client.MinecraftClient;
import net.minecraft.item.Items;
import net.minecraft.text.Text;

import java.util.Locale;

public final class HudFeatures {
    private static final String[] DIRECTIONS = {"S", "SW", "W", "NW", "N", "NE", "E", "SE"};

    private HudFeatures() {}

    public static void register() {
        HudRenderCallback.EVENT.register((draw, tick) -> {
            MinecraftClient mc = MinecraftClient.getInstance();
            if (mc.player == null || mc.world == null) return;

            int x = 8;
            int y = 8;

            if (ModuleManager.on("Watermark")) {
                draw.drawTextWithShadow(mc.textRenderer, Text.literal("GTP Matrix Safe"), x, y, 0xFFFFFFFF);
                y += 11;
            }
            if (ModuleManager.on("FPS")) {
                draw.drawTextWithShadow(mc.textRenderer, Text.literal("FPS: " + mc.getCurrentFps()), x, y, 0xFFFFFFFF);
                y += 11;
            }
            if (ModuleManager.on("Coordinates")) {
                var pos = mc.player.getBlockPos();
                draw.drawTextWithShadow(mc.textRenderer,
                    Text.literal("XYZ: " + pos.getX() + " " + pos.getY() + " " + pos.getZ()),
                    x, y, 0xFFFFFFFF);
                y += 11;
            }
            if (ModuleManager.on("Ping") && mc.getNetworkHandler() != null) {
                var entry = mc.getNetworkHandler().getPlayerListEntry(mc.player.getUuid());
                if (entry != null) {
                    draw.drawTextWithShadow(mc.textRenderer,
                        Text.literal("Ping: " + entry.getLatency() + " ms"), x, y, 0xFFFFFFFF);
                    y += 11;
                }
            }
            if (ModuleManager.on("ArmorHUD")) {
                draw.drawTextWithShadow(mc.textRenderer,
                    Text.literal("Armor: " + mc.player.getArmor()), x, y, 0xFFFFFFFF);
                y += 11;
            }
            if (ModuleManager.on("DurabilityAlert")) {
                for (var stack : mc.player.getInventory().main) {
                    if (stack.isEmpty() || !stack.isDamageable()) continue;
                    int left = stack.getMaxDamage() - stack.getDamage();
                    int threshold = Math.max(5, stack.getMaxDamage() * ModuleSettings.durabilityPercent / 100);
                    if (left <= threshold) {
                        draw.drawTextWithShadow(mc.textRenderer,
                            Text.literal("Low durability: " + stack.getName().getString() + " (" + left + ")"),
                            x, y, 0xFFFF7777);
                        y += 11;
                    }
                }
            }
            if (ModuleManager.on("SessionStats")) {
                long seconds = Math.max(0, mc.player.age / 20L);
                String elapsed = (seconds / 3600) + "h " + ((seconds / 60) % 60) + "m " + (seconds % 60) + "s";
                draw.drawTextWithShadow(mc.textRenderer, Text.literal("Session: " + elapsed), x, y, 0xFFB5D8FF);
                y += 11;
            }
            if (ModuleManager.on("PerformanceHUD")) {
                Runtime runtime = Runtime.getRuntime();
                long used = (runtime.totalMemory() - runtime.freeMemory()) / (1024L * 1024L);
                long max = runtime.maxMemory() / (1024L * 1024L);
                int view = mc.options.getViewDistance().getValue();
                boolean sodium = net.fabricmc.loader.api.FabricLoader.getInstance().isModLoaded("sodium");
                draw.drawTextWithShadow(mc.textRenderer,
                    Text.literal("Perf: " + mc.getCurrentFps() + " FPS | Heap " + used + "/" + max
                        + " MB | VD " + view + " | Sodium " + (sodium ? "ON" : "OFF")),
                    x, y, 0xFF9BE8B7);
                y += 11;
            }
            if (ModuleManager.on("EffectsHUD")) {
                int shown = 0;
                for (var effect : mc.player.getStatusEffects()) {
                    if (shown++ >= 8) break;
                    String name = effect.getEffectType().value().getName().getString();
                    String duration = effect.getDuration() < 0 ? "∞" : formatDuration(effect.getDuration());
                    String level = effect.getAmplifier() > 0 ? " " + (effect.getAmplifier() + 1) : "";
                    draw.drawTextWithShadow(mc.textRenderer,
                        Text.literal(name + level + "  " + duration), x, y, 0xFFB6D9FF);
                    y += 11;
                }
            }
            if (ModuleManager.on("FoodHUD")) {
                int food = mc.player.getHungerManager().getFoodLevel();
                float saturation = mc.player.getHungerManager().getSaturationLevel();
                draw.drawTextWithShadow(mc.textRenderer,
                    Text.literal("Food: " + food + "/20 | Saturation: " + String.format(Locale.ROOT, "%.1f", saturation)),
                    x, y, 0xFFFFD080);
                y += 11;
            }
            if (ModuleManager.on("TotemCounter")) {
                int count = 0;
                for (var stack : mc.player.getInventory().main) {
                    if (stack.isOf(Items.TOTEM_OF_UNDYING)) count += stack.getCount();
                }
                var offhand = mc.player.getOffHandStack();
                if (offhand.isOf(Items.TOTEM_OF_UNDYING)) count += offhand.getCount();
                draw.drawTextWithShadow(mc.textRenderer,
                    Text.literal("Totems: " + count), x, y, 0xFFFFD86B);
                y += 11;
            }
            if (ModuleManager.on("DirectionHUD")) {
                int sector = Math.floorMod((int) Math.floor((mc.player.getYaw() + 22.5f) / 45.0f), 8);
                draw.drawTextWithShadow(mc.textRenderer,
                    Text.literal("Facing: " + DIRECTIONS[sector]), x, y, 0xFFFFFFFF);
                y += 11;
            }

            ItemStackAggregator.renderHud(draw, mc);

            if (ModuleManager.on("Keystrokes")) {
                String keys = (mc.options.forwardKey.isPressed() ? "W " : "")
                    + (mc.options.leftKey.isPressed() ? "A " : "")
                    + (mc.options.backKey.isPressed() ? "S " : "")
                    + (mc.options.rightKey.isPressed() ? "D " : "")
                    + (mc.options.jumpKey.isPressed() ? "SPACE " : "")
                    + (mc.options.sprintKey.isPressed() ? "SPRINT" : "");
                draw.drawTextWithShadow(mc.textRenderer, Text.literal(keys),
                    8, mc.getWindow().getScaledHeight() - 18, 0xFFFFFFFF);
            }
        });
    }

    private static String formatDuration(int ticks) {
        int seconds = Math.max(0, ticks) / 20;
        return String.format(Locale.ROOT, "%d:%02d", seconds / 60, seconds % 60);
    }
}
