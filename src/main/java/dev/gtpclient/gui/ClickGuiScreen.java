package dev.gtpclient.gui;

import dev.gtpclient.modules.*;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.TextFieldWidget;
import net.minecraft.text.Text;
import org.lwjgl.glfw.GLFW;

import java.util.*;

/**
 * Krypton-style multi-column ClickGUI.
 * Left click toggles; right click opens the selected module's settings.
 */
public final class ClickGuiScreen extends Screen {
    private static final int OUTER = 12;
    private static final int TOP = 18;
    private static final int HEADER = 22;
    private static final int ROW = 21;
    private static final int GAP = 7;

    private TextFieldWidget search;
    private int scroll;
    private String selected;
    private final Map<ModuleManager.Category, Integer> categoryScroll = new EnumMap<>(ModuleManager.Category.class);

    public ClickGuiScreen() {
        super(Text.literal("GTP Client"));
    }

    @Override
    protected void init() {
        int fieldWidth = Math.max(1, Math.min(260, width - OUTER * 2));
        search = new TextFieldWidget(textRenderer, OUTER, TOP + 25, fieldWidth, 18, Text.literal("Search"));
        search.setPlaceholder(Text.literal("Search modules..."));
        addDrawableChild(search);
    }

    private List<ModuleManager.Module> filtered(ModuleManager.Category category) {
        String q = search == null ? "" : search.getText().trim().toLowerCase();
        return ModuleManager.all().stream()
            .filter(m -> m.category == category)
            .filter(m -> q.isEmpty() || m.name.toLowerCase().contains(q) || m.description.toLowerCase().contains(q))
            .toList();
    }

    private int columns() {
        return ClickGuiLayout.columns(width);
    }

    private int categoriesCount() { return ModuleManager.Category.values().length; }

    private int panelWidth() {
        return ClickGuiLayout.panelWidth(width, columns());
    }

    @Override
    public void render(DrawContext ctx, int mouseX, int mouseY, float delta) {
        ctx.fill(0, 0, width, height, 0xC9080D15);
        ctx.fill(OUTER, TOP, width - OUTER, height - OUTER, 0xFF101722);
        ctx.fill(OUTER, TOP, width - OUTER, TOP + 23, 0xFF202D3F);
        ctx.fill(OUTER, TOP, width - OUTER, TOP + 2, 0xFF55C4FF);
        ctx.drawTextWithShadow(textRenderer, Text.literal("GTP CLIENT"), OUTER + 8, TOP + 7, 0xFF70D3FF);
        ctx.drawTextWithShadow(textRenderer, Text.literal("MINECRAFT 1.21.1"), OUTER + 105, TOP + 7, 0xFFD5DFEE);
        long enabledTotal = ModuleManager.all().stream().filter(module -> module.enabled).count();
        String totalText = enabledTotal + " / " + ModuleManager.all().size() + " ACTIVE";
        ctx.drawTextWithShadow(textRenderer, Text.literal(totalText),
            width - OUTER - textRenderer.getWidth(totalText) - 8, TOP + 7, 0xFF9FE7C2);
        super.render(ctx, mouseX, mouseY, delta);

        int cols = columns();
        int pw = panelWidth();
        int contentTop = TOP + 55;
        int contentBottom = height - 34;
        int groupCount = (categoriesCount() + cols - 1) / cols;
        int availableHeight = Math.max(1, contentBottom - contentTop - GAP * (groupCount - 1));
        int panelHeight = Math.max(84, availableHeight / Math.max(1, groupCount));
        ModuleManager.Category[] categories = ModuleManager.Category.values();

        for (int i = 0; i < categories.length; i++) {
            int col = i % cols;
            int rowGroup = i / cols;
            int x = OUTER + col * (pw + GAP);
            int y = contentTop + rowGroup * (panelHeight + GAP) - scroll;
            if (y > contentBottom || y + panelHeight < contentTop) continue;

            ctx.fill(x - 1, y - 1, x + pw + 1, y + panelHeight + 1, 0xFF35445A);
            ctx.fill(x, y, x + pw, y + panelHeight, 0xFF172130);
            ctx.fill(x, y, x + pw, y + HEADER, 0xFF26364B);
            ctx.fill(x, y, x + pw, y + 2, 0xFF45A9DE);

            List<ModuleManager.Module> modules = filtered(categories[i]);
            long activeInCategory = modules.stream().filter(module -> module.enabled).count();
            String categoryName = categories[i].name().substring(0, 1)
                + categories[i].name().substring(1).toLowerCase(Locale.ROOT);
            String count = activeInCategory + "/" + modules.size();
            ctx.drawTextWithShadow(textRenderer, Text.literal(categoryName), x + 7, y + 7, 0xFFF2F6FD);
            ctx.drawTextWithShadow(textRenderer, Text.literal(count),
                x + pw - textRenderer.getWidth(count) - 7, y + 7, 0xFF9FB0C7);

            int listTop = y + HEADER + 4;
            int listBottom = y + panelHeight - 4;
            int availableRowsHeight = Math.max(1, listBottom - listTop);
            int maxCategoryScroll = Math.max(0, modules.size() * ROW - availableRowsHeight);
            int categoryOffset = ClickGuiLayout.clampScroll(
                categoryScroll.getOrDefault(categories[i], 0), maxCategoryScroll);
            categoryScroll.put(categories[i], categoryOffset);
            int itemY = listTop - categoryOffset;

            for (ModuleManager.Module module : modules) {
                if (itemY + ROW > listBottom || itemY < listTop
                    || itemY + ROW > contentBottom || itemY < contentTop) {
                    itemY += ROW;
                    continue;
                }
                boolean active = module.enabled;
                boolean focused = module.name.equals(selected);
                int bg = focused ? 0xFF354A67 : active ? 0xFF183B32 : 0xFF222D3C;
                ctx.fill(x + 3, itemY, x + pw - 3, itemY + ROW - 2, bg);
                if (active) ctx.fill(x + 3, itemY, x + 6, itemY + ROW - 2, 0xFF4EE0A0);

                String label = fit(module.name, Math.max(4, (pw - 62) / 6));
                ctx.drawTextWithShadow(textRenderer, Text.literal(label),
                    x + 9, itemY + 6, 0xFFF2F6FC);

                int settingsX = x + pw - 48;
                ctx.fill(settingsX, itemY + 3, settingsX + 13, itemY + ROW - 4, 0xFF35445A);
                ctx.drawTextWithShadow(textRenderer, Text.literal(">"), settingsX + 4, itemY + 6, 0xFFB8CDE4);

                int toggleX = x + pw - 31;
                ctx.fill(toggleX, itemY + 3, x + pw - 6, itemY + ROW - 4,
                    active ? 0xFF1D7957 : 0xFF354052);
                ctx.drawTextWithShadow(textRenderer, Text.literal(active ? "ON" : "OFF"),
                    toggleX + 4, itemY + 6, active ? 0xFFFFFFFF : 0xFFB8C2D2);
                itemY += ROW;
            }
        }

        String footer = fit("Right Shift or /gtp gui: open  •  Tap >: settings  •  Tap ON/OFF: toggle  •  Scroll: browse",
            Math.max(12, (width - 40) / 6));
        ctx.drawTextWithShadow(textRenderer, Text.literal(footer),
            OUTER + 7, height - 20, 0xFFB8C7D9);

        if (selected != null) renderSettings(ctx);
    }

    private void renderSettings(DrawContext ctx) {
        int w = Math.max(1, Math.min(310, width - 24));
        int h = Math.max(1, Math.min(270, height - 40));
        int x = (width - w) / 2;
        int y = (height - h) / 2;
        ctx.fill(x - 3, y - 3, x + w + 3, y + h + 3, 0xCC000000);
        ctx.fill(x, y, x + w, y + h, 0xFF171D29);
        ctx.fill(x, y, x + w, y + 25, 0xFF35435B);
        ModuleManager.Module module = ModuleManager.find(selected);
        ctx.drawTextWithShadow(textRenderer, Text.literal(selected + " SETTINGS"), x + 9, y + 9, 0xFFFFFFFF);
        ctx.drawTextWithShadow(textRenderer, Text.literal("Enabled: " + (module != null && module.enabled)), x + 10, y + 38, 0xFF9BE8B7);
        ctx.drawTextWithShadow(textRenderer, Text.literal("Module information"), x + 10, y + 61, 0xFFE5EAF3);
        if (module != null) {
            drawWrapped(ctx, module.description, x + 10, y + 78, w - 20, 3);
        }
        int lineY = y + 132;
        if ("AutoTotem".equals(selected)) {
            adjustableLine(ctx, x, lineY, "Delay ticks: " + AutoTotem.delayTicks, w);
        } else if ("BaseFinder".equals(selected)) {
            adjustableLine(ctx, x, lineY, "Radius: " + BaseFinder.radius + " chunks", w); lineY += 22;
            adjustableLine(ctx, x, lineY, "Min quartz: " + BaseFinder.minQuartz, w); lineY += 22;
            adjustableLine(ctx, x, lineY, "Min storage: " + BaseFinder.minStorage, w);
        } else if ("KillAura".equals(selected)) {
            adjustableLine(ctx, x, lineY, "Range: " + SimpleFeatures.auraRange, w); lineY += 22;
            adjustableLine(ctx, x, lineY, "Delay: " + SimpleFeatures.auraDelay + " ticks", w);
        } else if ("AutoClicker".equals(selected)) {
            adjustableLine(ctx, x, lineY, "Delay: " + SimpleFeatures.clickDelayTicks + " ticks", w);
        } else if ("Timer".equals(selected)) {
            adjustableLine(ctx, x, lineY, "Tick rate: " + ModuleManager.timerRate, w);
        } else if ("AutoEat".equals(selected)) {
            adjustableLine(ctx, x, lineY, "Hunger threshold: " + PlayerFeatures.hungerThreshold, w);
        } else if ("ItemOptimizer".equals(selected)) {
            adjustableLine(ctx, x, lineY, "Scan range: " + PerformanceSettings.itemRange + " blocks", w); lineY += 22;
            adjustableLine(ctx, x, lineY, "Group radius: " + PerformanceSettings.itemClusterRadius + " blocks", w); lineY += 22;
            settingLine(ctx, x, lineY, "HUD counts: ON", w); lineY += 22;
            settingLine(ctx, x, lineY, "Client-side aggregation only", w);
        } else if ("NoRender".equals(selected)) {
            settingLine(ctx, x, lineY, "Hide particles: " + (PerformanceSettings.hideParticles ? "ON" : "OFF"), w); lineY += 22;
            settingLine(ctx, x, lineY, "Click row to toggle", w);
        } else if ("PlayerESP".equals(selected)) {
            settingLine(ctx, x, lineY, "Through-wall models: " + (PerformanceSettings.throughWallPlayers ? "ON" : "OFF"), w); lineY += 22;
            settingLine(ctx, x, lineY, "Click row to toggle", w);
        } else if ("StorageESP".equals(selected)) {
            settingLine(ctx, x, lineY, "Through-wall storage models: " + (PerformanceSettings.throughWallStorage ? "ON" : "OFF"), w); lineY += 22;
            settingLine(ctx, x, lineY, "Tap row to toggle", w);
        } else if ("DynamicRenderDistance".equals(selected)) {
            adjustableLine(ctx, x, lineY, "Target FPS: " + PerformanceSettings.targetFps, w); lineY += 22;
            adjustableLine(ctx, x, lineY, "Minimum view distance: " + PerformanceSettings.minViewDistance, w); lineY += 22;
            adjustableLine(ctx, x, lineY, "Maximum view distance: " + PerformanceSettings.maxViewDistance, w);
        } else if ("HoleESP".equals(selected)) {
            adjustableLine(ctx, x, lineY, "Scan radius: " + WorldFeatures.holeRadius + " blocks", w);
        } else if ("Waypoints".equals(selected)) {
            settingLine(ctx, x, lineY, "Saved points: " + WaypointManager.all().size(), w); lineY += 22;
            settingLine(ctx, x, lineY, "/gtp waypoint add <name>", w); lineY += 22;
            settingLine(ctx, x, lineY, "/gtp waypoint list / remove <name>", w);
        } else if ("Zoom".equals(selected)) {
            adjustableLine(ctx, x, lineY, "Zoom factor: 1/" + ModuleSettings.zoomDivisor, w);
        } else if ("AimAssist".equals(selected)) {
            adjustableLine(ctx, x, lineY, "Target range: " + ModuleSettings.aimRange, w); lineY += 22;
            adjustableLine(ctx, x, lineY, "Turn strength: " + ModuleSettings.aimStrength + "%", w);
        } else if ("TriggerBot".equals(selected)) {
            adjustableLine(ctx, x, lineY, "Attack range: " + ModuleSettings.triggerRange, w);
        } else if ("Speed".equals(selected)) {
            adjustableLine(ctx, x, lineY, "Movement boost: " + ModuleSettings.speedBoost, w);
        } else if ("ElytraFly".equals(selected)) {
            adjustableLine(ctx, x, lineY, "Glide boost: " + ModuleSettings.elytraBoost, w);
        } else if ("AutoShield".equals(selected)) {
            adjustableLine(ctx, x, lineY, "Threat range: " + ModuleSettings.autoShieldRange, w);
        } else if ("EntityESP".equals(selected) || "ItemESP".equals(selected) || "Tracers".equals(selected) || "TargetESP".equals(selected)) {
            adjustableLine(ctx, x, lineY, "Render distance: " + ModuleSettings.espRange + " blocks", w);
        } else if ("ChunkBorders".equals(selected)) {
            adjustableLine(ctx, x, lineY, "Chunk radius: " + ModuleSettings.chunkBorderRadius, w);
        } else if ("DurabilityAlert".equals(selected)) {
            adjustableLine(ctx, x, lineY, "Warn below: " + ModuleSettings.durabilityPercent + "%", w);
        } else if ("AutoMine".equals(selected)) {
            adjustableLine(ctx, x, lineY, "Delay ticks: " + ModuleSettings.autoMineDelay, w); lineY += 22;
            adjustableLine(ctx, x, lineY, "Max blocks/min: " + ModuleSettings.autoMineMaxPerMinute, w);
        } else if ("NukerArea".equals(selected)) {
            adjustableLine(ctx, x, lineY, "Radius: " + ModuleSettings.nukerRadius, w); lineY += 22;
            adjustableLine(ctx, x, lineY, "Delay ticks: " + ModuleSettings.nukerDelay, w); lineY += 22;
            adjustableLine(ctx, x, lineY, "Max blocks/min: " + ModuleSettings.nukerMaxPerMinute, w);
        } else if ("InventorySorter".equals(selected)) {
            settingLine(ctx, x, lineY, "Include hotbar: " + (ModuleSettings.inventorySortHotbar ? "ON" : "OFF"), w); lineY += 22;
            adjustableLine(ctx, x, lineY, "Delay ticks: " + ModuleSettings.inventorySortDelay, w);
        } else if ("AutoFirework".equals(selected)) {
            adjustableLine(ctx, x, lineY, "Min speed x100: " + (int)(ModuleSettings.autoFireworkMinSpeed * 100), w); lineY += 22;
            adjustableLine(ctx, x, lineY, "Cooldown ticks: " + ModuleSettings.autoFireworkCooldown, w); lineY += 22;
            adjustableLine(ctx, x, lineY, "Max uses/min: " + ModuleSettings.autoFireworkMaxPerMinute, w);
        } else if ("AutoTPA".equals(selected)) {
            settingLine(ctx, x, lineY, "Whitelist: /gtp tpa whitelist <names>", w); lineY += 22;
            settingLine(ctx, x, lineY, "Comma-separated exact player names", w);
        } else if ("AutoSellMacro".equals(selected)) {
            settingLine(ctx, x, lineY, "Command: /gtp sell set <command>", w); lineY += 22;
            settingLine(ctx, x, lineY, "Sends once when enabled", w);
        } else if ("AntiTrap".equals(selected)) {
            adjustableLine(ctx, x, lineY, "Blocked sides: " + ModuleSettings.antiTrapThreshold, w); lineY += 22;
            settingLine(ctx, x, lineY, "Auto pearl: " + (ModuleSettings.antiTrapAutoPearl ? "ON" : "OFF"), w);
        } else if ("NoRenderParticles".equals(selected)) {
            settingLine(ctx, x, lineY, "Set particle quality to Minimal: " + (ModuleSettings.noRenderParticlesMinimal ? "ON" : "OFF"), w);
        } else if ("EntityCullHint".equals(selected)) {
            adjustableLine(ctx, x, lineY, "Entity render scale: " + ModuleSettings.entityCullPercent + "%", w);
        } else {
            settingLine(ctx, x, lineY, "No custom values exposed yet.", w); lineY += 20;
            settingLine(ctx, x, lineY, "More module settings will be added per feature.", w);
        }
        ctx.drawTextWithShadow(textRenderer, Text.literal("Tap - / + to adjust  •  Tap row to toggle  •  ESC: back"), x + 10, y + h - 17, 0xFF9DAAC0);
    }

    private void settingLine(DrawContext ctx, int x, int y, String text, int width) {
        ctx.fill(x + 7, y - 3, x + width - 7, y + 15, 0xFF252E3D);
        ctx.drawTextWithShadow(textRenderer, Text.literal(text), x + 13, y + 2, 0xFFE2E8F0);
    }

    private void adjustableLine(DrawContext ctx, int x, int y, String text, int width) {
        ctx.fill(x + 7, y - 3, x + width - 7, y + 15, 0xFF252E3D);
        String label = fit(text, Math.max(8, (width - 75) / 6));
        ctx.drawTextWithShadow(textRenderer, Text.literal(label), x + 13, y + 2, 0xFFE2E8F0);
        int minusX = x + width - 53;
        int plusX = x + width - 29;
        ctx.fill(minusX, y - 1, minusX + 20, y + 13, 0xFF3C4A60);
        ctx.fill(plusX, y - 1, plusX + 20, y + 13, 0xFF1D7957);
        ctx.drawTextWithShadow(textRenderer, Text.literal("-"), minusX + 7, y + 2, 0xFFFFFFFF);
        ctx.drawTextWithShadow(textRenderer, Text.literal("+"), plusX + 7, y + 2, 0xFFFFFFFF);
    }

    private void drawWrapped(DrawContext ctx, String text, int x, int y, int maxWidth, int maxLines) {
        StringBuilder line = new StringBuilder();
        int lines = 0;
        for (String word : text.split("\\s+")) {
            String candidate = line.isEmpty() ? word : line + " " + word;
            if (textRenderer.getWidth(candidate) > maxWidth && !line.isEmpty()) {
                ctx.drawTextWithShadow(textRenderer, Text.literal(line.toString()), x, y + lines * 11, 0xFFB9C4D5);
                lines++;
                line.setLength(0);
                if (lines >= maxLines) return;
                line.append(word);
            } else {
                if (!line.isEmpty()) line.append(' ');
                line.append(word);
            }
        }
        if (!line.isEmpty() && lines < maxLines)
            ctx.drawTextWithShadow(textRenderer, Text.literal(line.toString()), x, y + lines * 11, 0xFFB9C4D5);
    }

    private String fit(String value, int maxChars) {
        if (value.length() <= maxChars) return value;
        return value.substring(0, Math.max(1, maxChars - 1)) + "…";
    }

    @Override
    public boolean mouseClicked(double mouseX, double mouseY, int button) {
        if (selected != null) {
            int w = Math.max(1, Math.min(310, width - 24));
            int h = Math.max(1, Math.min(270, height - 40));
            int x = (width - w) / 2;
            int y = (height - h) / 2;
            if (mouseX < x || mouseX > x + w || mouseY < y || mouseY > y + h) {
                selected = null;
                return true;
            }
            if (mouseY < y + 129 || mouseY > y + h - 24) return true;
            int line = (int) ((mouseY - (y + 129)) / 22);
            int direction = ClickGuiLayout.settingDirection(button, mouseX, x, w);
            if (direction == 0) return true;
            if ("AutoTotem".equals(selected)) AutoTotem.delayTicks = clamp(AutoTotem.delayTicks + direction, 1, 40);
            else if ("BaseFinder".equals(selected)) {
                if (line == 0) BaseFinder.radius = clamp(BaseFinder.radius + direction, 1, 12);
                else if (line == 1) BaseFinder.minQuartz = clamp(BaseFinder.minQuartz + direction * 2, 4, 128);
                else if (line == 2) BaseFinder.minStorage = clamp(BaseFinder.minStorage + direction, 1, 20);
            } else if ("KillAura".equals(selected)) {
                if (line == 0) SimpleFeatures.auraRange = clamp(SimpleFeatures.auraRange + direction, 2, 6);
                else if (line == 1) SimpleFeatures.auraDelay = clamp(SimpleFeatures.auraDelay + direction, 1, 30);
            } else if ("AutoEat".equals(selected)) PlayerFeatures.hungerThreshold = clamp(PlayerFeatures.hungerThreshold + direction, 1, 20);
            else if ("AutoClicker".equals(selected)) SimpleFeatures.clickDelayTicks = clamp(SimpleFeatures.clickDelayTicks + direction, 1, 20);
            else if ("Timer".equals(selected)) ModuleManager.timerRate = clamp(ModuleManager.timerRate + direction, 15, 60);
            else if ("AimAssist".equals(selected)) {
                if (line == 0) ModuleSettings.aimRange = clamp(ModuleSettings.aimRange + direction, 2, 12);
                else if (line == 1) ModuleSettings.aimStrength = clamp(ModuleSettings.aimStrength + direction, 1, 50);
            } else if ("TriggerBot".equals(selected)) ModuleSettings.triggerRange = clamp(ModuleSettings.triggerRange + direction, 2, 8);
            else if ("Speed".equals(selected)) ModuleSettings.speedBoost = clamp(ModuleSettings.speedBoost + direction * 5, 5, 80);
            else if ("ElytraFly".equals(selected)) ModuleSettings.elytraBoost = clamp(ModuleSettings.elytraBoost + direction * 5, 5, 100);
            else if ("AutoShield".equals(selected)) ModuleSettings.autoShieldRange = clamp(ModuleSettings.autoShieldRange + direction, 2, 10);
            else if ("Zoom".equals(selected)) ModuleSettings.zoomDivisor = clamp(ModuleSettings.zoomDivisor + direction, 2, 8);
            else if ("EntityESP".equals(selected) || "ItemESP".equals(selected) || "Tracers".equals(selected) || "TargetESP".equals(selected)) ModuleSettings.espRange = clamp(ModuleSettings.espRange + direction * 8, 8, 128);
            else if ("ChunkBorders".equals(selected)) ModuleSettings.chunkBorderRadius = clamp(ModuleSettings.chunkBorderRadius + direction, 0, 4);
            else if ("DurabilityAlert".equals(selected)) ModuleSettings.durabilityPercent = clamp(ModuleSettings.durabilityPercent + direction * 5, 5, 60);
            else if ("AutoMine".equals(selected)) {
                if (line == 0) ModuleSettings.autoMineDelay = clamp(ModuleSettings.autoMineDelay + direction, 1, 10);
                else if (line == 1) ModuleSettings.autoMineMaxPerMinute = clamp(ModuleSettings.autoMineMaxPerMinute + direction * 5, 1, 300);
            } else if ("NukerArea".equals(selected)) {
                if (line == 0) ModuleSettings.nukerRadius = clamp(ModuleSettings.nukerRadius + direction, 1, 2);
                else if (line == 1) ModuleSettings.nukerDelay = clamp(ModuleSettings.nukerDelay + direction, 1, 20);
                else if (line == 2) ModuleSettings.nukerMaxPerMinute = clamp(ModuleSettings.nukerMaxPerMinute + direction * 5, 1, 180);
            } else if ("InventorySorter".equals(selected)) {
                if (line == 0) ModuleSettings.inventorySortHotbar = !ModuleSettings.inventorySortHotbar;
                else if (line == 1) ModuleSettings.inventorySortDelay = clamp(ModuleSettings.inventorySortDelay + direction, 1, 20);
            } else if ("AutoFirework".equals(selected)) {
                if (line == 0) ModuleSettings.autoFireworkMinSpeed = Math.max(0.1, Math.min(2.5, ModuleSettings.autoFireworkMinSpeed + direction * 0.1));
                else if (line == 1) ModuleSettings.autoFireworkCooldown = clamp(ModuleSettings.autoFireworkCooldown + direction * 5, 5, 200);
                else if (line == 2) ModuleSettings.autoFireworkMaxPerMinute = clamp(ModuleSettings.autoFireworkMaxPerMinute + direction, 1, 40);
            } else if ("AntiTrap".equals(selected)) {
                if (line == 0) ModuleSettings.antiTrapThreshold = clamp(ModuleSettings.antiTrapThreshold + direction, 2, 4);
                else if (line == 1) ModuleSettings.antiTrapAutoPearl = !ModuleSettings.antiTrapAutoPearl;
            } else if ("NoRenderParticles".equals(selected) && line == 0) {
                ModuleSettings.noRenderParticlesMinimal = !ModuleSettings.noRenderParticlesMinimal;
            } else if ("EntityCullHint".equals(selected) && line == 0) {
                ModuleSettings.entityCullPercent = clamp(ModuleSettings.entityCullPercent + direction * 5, 20, 100);
            } else if ("ItemOptimizer".equals(selected)) {
                if (line == 0) PerformanceSettings.itemRange = clamp(PerformanceSettings.itemRange + direction, 4, 48);
                else if (line == 1) PerformanceSettings.itemClusterRadius = clamp(PerformanceSettings.itemClusterRadius + direction, 1, 12);
            } else if ("NoRender".equals(selected) && line == 0) {
                PerformanceSettings.hideParticles = !PerformanceSettings.hideParticles;
            } else if ("PlayerESP".equals(selected) && line == 0) {
                PerformanceSettings.throughWallPlayers = !PerformanceSettings.throughWallPlayers;
            } else if ("StorageESP".equals(selected) && line == 0) {
                PerformanceSettings.throughWallStorage = !PerformanceSettings.throughWallStorage;
            } else if ("HoleESP".equals(selected) && line == 0) {
                WorldFeatures.holeRadius = clamp(WorldFeatures.holeRadius + direction, 2, 16);
            } else if ("DynamicRenderDistance".equals(selected)) {
                if (line == 0) PerformanceSettings.targetFps = clamp(PerformanceSettings.targetFps + direction * 5, 20, 120);
                else if (line == 1) PerformanceSettings.minViewDistance = clamp(PerformanceSettings.minViewDistance + direction, 2, PerformanceSettings.maxViewDistance);
                else if (line == 2) PerformanceSettings.maxViewDistance = clamp(PerformanceSettings.maxViewDistance + direction, PerformanceSettings.minViewDistance, 32);
            }
            ConfigManager.save();
            return true;
        }

        if (mouseY < TOP + 55 || mouseY > height - 34) return super.mouseClicked(mouseX, mouseY, button);
        int cols = columns();
        int pw = panelWidth();
        int contentTop = TOP + 55;
        int contentBottom = height - 34;
        int groupCount = (categoriesCount() + cols - 1) / cols;
        int panelHeight = Math.max(84, (contentBottom - contentTop - GAP * (groupCount - 1)) / groupCount);
        ModuleManager.Category[] categories = ModuleManager.Category.values();
        for (int i = 0; i < categories.length; i++) {
            int col = i % cols;
            int rowGroup = i / cols;
            int x = OUTER + col * (pw + GAP);
            int y = contentTop + rowGroup * (panelHeight + GAP) - scroll;
            int listTop = y + HEADER + 4;
            if (mouseX < x || mouseX >= x + pw || mouseY < listTop || mouseY >= y + panelHeight - 4) continue;
            int index = (int) ((mouseY - listTop + categoryScroll.getOrDefault(categories[i], 0)) / ROW);
            List<ModuleManager.Module> list = filtered(categories[i]);
            if (index < 0 || index >= list.size()) continue;
            ModuleManager.Module module = list.get(index);
            if (button == 0 && mouseX >= x + pw - 48 && mouseX < x + pw - 34) {
                selected = module.name;
                return true;
            }
            if (button == 0) {
                ModuleManager.toggle(module.name);
                if (module.name.equals("AutoTotem")) AutoTotem.enabled = module.enabled;
                if (module.name.equals("BaseFinder")) {
                    BaseFinder.enabled = module.enabled;
                    if (!module.enabled) BaseFinder.clear();
                }
                ConfigManager.save();
                return true;
            }
            if (button == 1) {
                selected = module.name;
                return true;
            }
        }
        return super.mouseClicked(mouseX, mouseY, button);
    }

    @Override
    public boolean mouseScrolled(double x, double y, double horizontal, double vertical) {
        if (selected != null) return true;
        int cols = columns();
        int pw = panelWidth();
        int contentTop = TOP + 55;
        int contentBottom = height - 34;
        int groupCount = (categoriesCount() + cols - 1) / cols;
        int panelHeight = Math.max(84, (contentBottom - contentTop - GAP * (groupCount - 1)) / groupCount);
        ModuleManager.Category[] categories = ModuleManager.Category.values();
        for (int i = 0; i < categories.length; i++) {
            int col = i % cols;
            int rowGroup = i / cols;
            int px = OUTER + col * (pw + GAP);
            int py = contentTop + rowGroup * (panelHeight + GAP) - scroll;
            if (x >= px && x < px + pw && y >= py + HEADER && y <= py + panelHeight) {
                int available = Math.max(1, panelHeight - HEADER - 8);
                int max = Math.max(0, filtered(categories[i]).size() * ROW - available);
                int next = Math.max(0, Math.min(max, categoryScroll.getOrDefault(categories[i], 0) - (int) (vertical * ROW * 3)));
                categoryScroll.put(categories[i], next);
                return true;
            }
        }
        int rows = (categories.length + cols - 1) / cols;
        int max = Math.max(0, rows * (panelHeight + GAP) - (contentBottom - contentTop + GAP));
        scroll = ClickGuiLayout.clampScroll(scroll - (int) (vertical * ROW * 3), max);
        return true;
    }

    @Override
    public boolean keyPressed(int key, int scan, int modifiers) {
        if (key == GLFW.GLFW_KEY_ESCAPE) {
            if (selected != null) { selected = null; return true; }
            close();
            return true;
        }
        if (key == GLFW.GLFW_KEY_RIGHT_SHIFT) { close(); return true; }
        return super.keyPressed(key, scan, modifiers);
    }

    private static int clamp(int value, int min, int max) {
        return Math.max(min, Math.min(max, value));
    }

    @Override
    public boolean shouldPause() { return false; }
}
