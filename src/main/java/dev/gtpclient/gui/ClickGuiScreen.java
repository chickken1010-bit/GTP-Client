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
    private ModuleManager.Category activeCategory = ModuleManager.Category.values()[0];
    private final Map<ModuleManager.Category, Integer> categoryScroll = new EnumMap<>(ModuleManager.Category.class);

    public ClickGuiScreen() {
        super(Text.literal("GTP Client"));
    }

    @Override
    protected void init() {
        int fieldWidth = Math.max(1, width - mainLeft() - OUTER);
        search = new TextFieldWidget(textRenderer, mainLeft(), TOP + 60, fieldWidth, 18, Text.literal("Search"));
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

    private int sidebarWidth() { return width < 420 ? 76 : 112; }
    private int mainLeft() { return OUTER + sidebarWidth() + 10; }
    private int listTop() { return TOP + 84; }
    private int listBottom() { return height - 24; }

    @Override
    public void render(DrawContext ctx, int mouseX, int mouseY, float delta) {
        // Deep navy canvas with layered panels and bright cyan / violet accents.
        ctx.fill(0, 0, width, height, 0xE908101B);
        ctx.fill(OUTER, TOP, width - OUTER, height - OUTER, 0xFF101B2A);
        ctx.fill(OUTER, TOP, width - OUTER, TOP + 28, 0xFF1B2B42);
        ctx.fill(OUTER, TOP, width - OUTER, TOP + 2, 0xFF61D7FF);
        ctx.fill(OUTER + 1, TOP + 1, OUTER + 3, height - OUTER - 1, 0xFF8C6BFF);

        ctx.drawTextWithShadow(textRenderer, Text.literal("✦ GTP CLIENT"),
            OUTER + 9, TOP + 9, 0xFF8DE5FF);
        String version = "1.21.1";
        ctx.drawTextWithShadow(textRenderer, Text.literal(version),
            width - OUTER - textRenderer.getWidth(version) - 10, TOP + 9, 0xFFC7D4E8);

        int sx = OUTER + 5;
        int sw = sidebarWidth();
        int sy = TOP + 36;
        int sb = height - OUTER - 8;
        ctx.fill(sx, sy, sx + sw, sb, 0xFF172438);
        ctx.fill(sx, sy, sx + sw, sy + 2, 0xFF8C6BFF);
        ctx.drawTextWithShadow(textRenderer, Text.literal("CATEGORIES"),
            sx + 7, sy + 10, 0xFF9EADC4);

        ModuleManager.Category[] categories = ModuleManager.Category.values();
        int catY = sy + 25;
        for (int i = 0; i < categories.length; i++) {
            ModuleManager.Category category = categories[i];
            boolean active = category == activeCategory;
            int y = catY + i * 29;
            if (y + 25 > sb - 38) break;
            int bg = active ? 0xFF30496B : 0xFF1D2D43;
            ctx.fill(sx + 4, y, sx + sw - 4, y + 24, bg);
            if (active) ctx.fill(sx + 4, y, sx + 7, y + 24, 0xFF5EDBFF);
            String label = category.name().substring(0, 1) + category.name().substring(1).toLowerCase(Locale.ROOT);
            ctx.drawTextWithShadow(textRenderer, Text.literal(label),
                sx + 10, y + 8, active ? 0xFFFFFFFF : 0xFFB8C7DC);
        }
        // Compact creator/profile tile as a decorative footer.
        int profileY = sb - 34;
        ctx.fill(sx + 4, profileY, sx + sw - 4, sb - 5, 0xFF273951);
        ctx.fill(sx + 8, profileY + 5, sx + 25, profileY + 22, 0xFF8C6BFF);
        ctx.drawTextWithShadow(textRenderer, Text.literal("G"), sx + 13, profileY + 10, 0xFFFFFFFF);
        ctx.drawTextWithShadow(textRenderer, Text.literal("GTP"),
            sx + Math.min(31, sw - 29), profileY + 10, 0xFFDDEBFF);

        int mx = mainLeft();
        int mw = Math.max(1, width - mx - OUTER - 5);
        int contentTop = listTop();
        int contentBottom = listBottom();
        ctx.fill(mx, TOP + 34, mx + mw, TOP + 56, 0xFF1B2B40);
        ctx.fill(mx, TOP + 58, mx + mw, TOP + 80, 0xFF1B2B40);
        ctx.fill(mx, TOP + 34, mx + 3, TOP + 56, 0xFF42C7F5);
        String section = activeCategory.name().substring(0, 1)
            + activeCategory.name().substring(1).toLowerCase(Locale.ROOT);
        ctx.drawTextWithShadow(textRenderer, Text.literal(section + " MODULES"),
            mx + 8, TOP + 41, 0xFFEAF5FF);
        super.render(ctx, mouseX, mouseY, delta);

        List<ModuleManager.Module> modules = filtered(activeCategory);
        long enabled = modules.stream().filter(m -> m.enabled).count();
        String activeText = enabled + " / " + modules.size() + " ACTIVE";
        ctx.drawTextWithShadow(textRenderer, Text.literal(activeText),
            mx + mw - textRenderer.getWidth(activeText) - 5, TOP + 41, 0xFF75E6B4);

        int rowHeight = 31;
        int maxScroll = Math.max(0, modules.size() * rowHeight - (contentBottom - contentTop));
        scroll = ClickGuiLayout.clampScroll(scroll, maxScroll);
        for (int i = 0; i < modules.size(); i++) {
            int y = contentTop + i * rowHeight - scroll;
            if (y + rowHeight < contentTop || y > contentBottom) continue;
            ModuleManager.Module module = modules.get(i);
            boolean active = module.enabled;
            boolean focused = module.name.equals(selected);
            int rowBg = focused ? 0xFF344D70 : active ? 0xFF1B3D3A : 0xFF1C2A3D;
            ctx.fill(mx, y, mx + mw, y + 27, rowBg);
            ctx.fill(mx, y, mx + 3, y + 27, active ? 0xFF54E0AD : 0xFF3B506B);
            ctx.fill(mx + 8, y + 5, mx + 24, y + 21, active ? 0xFF246B59 : 0xFF344760);
            String initial = module.name.substring(0, 1);
            ctx.drawTextWithShadow(textRenderer, Text.literal(initial), mx + 13, y + 10,
                active ? 0xFFFFFFFF : 0xFFBFD2E8);
            int labelWidth = Math.max(1, mw - 82);
            String label = module.name;
            while (textRenderer.getWidth(label) > labelWidth && label.length() > 2)
                label = label.substring(0, label.length() - 2) + "…";
            ctx.drawTextWithShadow(textRenderer, Text.literal(label), mx + 31, y + 10, 0xFFF0F6FF);
            int gearX = mx + mw - 49;
            ctx.fill(gearX, y + 5, gearX + 17, y + 22, 0xFF344A65);
            ctx.drawTextWithShadow(textRenderer, Text.literal("⚙"), gearX + 4, y + 10, 0xFFBFD8F4);
            int toggleX = mx + mw - 28;
            ctx.fill(toggleX, y + 5, mx + mw - 5, y + 22,
                active ? 0xFF168B68 : 0xFF40516A);
            ctx.drawTextWithShadow(textRenderer, Text.literal(active ? "✓" : "·"),
                toggleX + 8, y + 10, 0xFFFFFFFF);
        }
        if (modules.isEmpty()) {
            ctx.drawTextWithShadow(textRenderer, Text.literal("No modules found"),
                mx + 10, contentTop + 12, 0xFF9EADC4);
        }
        ctx.drawTextWithShadow(textRenderer,
            Text.literal("Tap a row to toggle  •  ⚙ settings  •  ESC close"),
            mx + 3, height - 17, 0xFF91A6C2);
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
            } else if ("NoRenderParticles".equals(selected) && line == 0) ModuleSettings.noRenderParticlesMinimal = !ModuleSettings.noRenderParticlesMinimal;
            else if ("EntityCullHint".equals(selected) && line == 0) ModuleSettings.entityCullPercent = clamp(ModuleSettings.entityCullPercent + direction * 5, 20, 100);
            else if ("ItemOptimizer".equals(selected)) {
                if (line == 0) PerformanceSettings.itemRange = clamp(PerformanceSettings.itemRange + direction, 4, 48);
                else if (line == 1) PerformanceSettings.itemClusterRadius = clamp(PerformanceSettings.itemClusterRadius + direction, 1, 12);
            } else if ("NoRender".equals(selected) && line == 0) PerformanceSettings.hideParticles = !PerformanceSettings.hideParticles;
            else if ("PlayerESP".equals(selected) && line == 0) PerformanceSettings.throughWallPlayers = !PerformanceSettings.throughWallPlayers;
            else if ("StorageESP".equals(selected) && line == 0) PerformanceSettings.throughWallStorage = !PerformanceSettings.throughWallStorage;
            else if ("HoleESP".equals(selected) && line == 0) WorldFeatures.holeRadius = clamp(WorldFeatures.holeRadius + direction, 2, 16);
            else if ("DynamicRenderDistance".equals(selected)) {
                if (line == 0) PerformanceSettings.targetFps = clamp(PerformanceSettings.targetFps + direction * 5, 20, 120);
                else if (line == 1) PerformanceSettings.minViewDistance = clamp(PerformanceSettings.minViewDistance + direction, 2, PerformanceSettings.maxViewDistance);
                else if (line == 2) PerformanceSettings.maxViewDistance = clamp(PerformanceSettings.maxViewDistance + direction, PerformanceSettings.minViewDistance, 32);
            }
            ConfigManager.save();
            return true;
        }

        int sx = OUTER + 5;
        int sw = sidebarWidth();
        int sy = TOP + 61;
        if (mouseX >= sx && mouseX <= sx + sw && mouseY >= sy && mouseY < height - OUTER - 42) {
            int index = (int) ((mouseY - sy) / 29);
            ModuleManager.Category[] categories = ModuleManager.Category.values();
            if (index >= 0 && index < categories.length) {
                activeCategory = categories[index];
                scroll = 0;
                return true;
            }
        }

        int mx = mainLeft();
        if (mouseX >= mx && mouseY >= TOP + 58 && mouseY <= TOP + 80) {
            return super.mouseClicked(mouseX, mouseY, button);
        }
        if (mouseX < mx || mouseY < listTop() || mouseY > listBottom()) {
            if (mouseY < TOP + 60) return super.mouseClicked(mouseX, mouseY, button);
            return true;
        }
        List<ModuleManager.Module> modules = filtered(activeCategory);
        int rowHeight = 31;
        int index = (int) ((mouseY - listTop() + scroll) / rowHeight);
        if (index < 0 || index >= modules.size()) return true;
        ModuleManager.Module module = modules.get(index);
        if (button == 1 || (button == 0 && mouseX >= mx + Math.max(1, width - mx - OUTER - 5) - 49
            && mouseX < mx + Math.max(1, width - mx - OUTER - 5) - 31)) {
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
        return super.mouseClicked(mouseX, mouseY, button);
    }

    @Override
    public boolean mouseScrolled(double x, double y, double horizontal, double vertical) {
        if (selected != null) return true;
        if (x < mainLeft()) return true;
        int rowHeight = 31;
        int max = Math.max(0, filtered(activeCategory).size() * rowHeight - (listBottom() - listTop()));
        scroll = ClickGuiLayout.clampScroll(scroll - (int) (vertical * rowHeight * 3), max);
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
