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
    private static final int ROW = 17;
    private static final int GAP = 5;

    private TextFieldWidget search;
    private int scroll;
    private String selected;
    private int settingsScroll;
    private boolean awaitingKeybind;
    private final Map<ModuleManager.Category, Integer> categoryScroll = new EnumMap<>(ModuleManager.Category.class);

    public ClickGuiScreen() {
        super(Text.literal("BảoPlusClient"));
    }

    @Override
    protected void init() {
        int fieldWidth = Math.min(260, Math.max(130, width / 3));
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
        return Math.max(2, Math.min(7, (width - OUTER * 2 + GAP) / 118));
    }

    private int categoriesCount() { return ModuleManager.Category.values().length; }

    private int panelWidth() {
        return (width - OUTER * 2 - GAP * (columns() - 1)) / columns();
    }

    @Override
    public void render(DrawContext ctx, int mouseX, int mouseY, float delta) {
        ctx.fill(0, 0, width, height, 0x99070A10);
        ctx.fill(OUTER, TOP, width - OUTER, height - OUTER, 0xFF151923);
        ctx.fill(OUTER, TOP, width - OUTER, TOP + 21, 0xFF293348);
        ctx.drawTextWithShadow(textRenderer, Text.literal("BAOPLUS CLIENT  •  1.21.1"), OUTER + 8, TOP + 7, 0xFFFFFFFF);
        ctx.drawTextWithShadow(textRenderer, Text.literal("LMB: TOGGLE     RMB: SETTINGS"), OUTER + 150, TOP + 7, 0xFFD6DEEF);
        super.render(ctx, mouseX, mouseY, delta);

        int cols = columns();
        int pw = panelWidth();
        int contentTop = TOP + 66;
        int contentBottom = height - 34;
        int groupCount = (categoriesCount() + cols - 1) / cols;
        int panelHeight = Math.max(110, (contentBottom - contentTop - GAP * (groupCount - 1)) / groupCount);
        ModuleManager.Category[] categories = ModuleManager.Category.values();

        for (int i = 0; i < categories.length; i++) {
            int col = i % cols;
            int rowGroup = i / cols;
            int x = OUTER + col * (pw + GAP);
            int y = contentTop + rowGroup * (panelHeight + GAP) - scroll;
            if (y > contentBottom || y + panelHeight < contentTop) continue;

            ctx.fill(x, y, x + pw, y + panelHeight, 0xFF202633);
            ctx.fill(x, y, x + pw, y + HEADER, 0xFF344158);
            ctx.drawTextWithShadow(textRenderer, Text.literal(categories[i].name()), x + 6, y + 7, 0xFFFFFFFF);

            int panelListTop = y + HEADER + 4;
            int panelListBottom = y + panelHeight - 4;
            int itemY = panelListTop - categoryScroll.getOrDefault(categories[i], 0);
            for (ModuleManager.Module module : filtered(categories[i])) {
                if (itemY + ROW > panelListBottom || itemY < panelListTop || itemY + ROW > contentBottom || itemY < contentTop) {
                    itemY += ROW;
                    continue;
                }
                boolean active = module.enabled;
                boolean focused = module.name.equals(selected);
                int bg = focused ? 0xFF45536D : active ? 0xFF214638 : 0xFF292F3B;
                ctx.fill(x + 3, itemY, x + pw - 3, itemY + ROW - 1, bg);
                String label = fit(module.name, Math.max(5, (pw - 34) / 6));
                ctx.drawTextWithShadow(textRenderer, Text.literal(label), x + 7, itemY + 5, 0xFFF1F4FA);
                ctx.drawTextWithShadow(textRenderer, Text.literal(active ? "●" : "○"), x + pw - 17, itemY + 5,
                    active ? 0xFF76F0A6 : 0xFF8993A5);
                itemY += ROW;
            }
        }

        ctx.drawTextWithShadow(textRenderer,
            Text.literal("Right Shift: close  •  Left click: toggle  •  Right click: settings  •  Wheel: scroll"),
            OUTER + 7, height - 20, 0xFFBFC9D9);

        if (selected != null) renderSettings(ctx);
    }

    private void renderSettings(DrawContext ctx) {
        int w = Math.min(310, width - 28);
        int h = Math.min(270, height - 50);
        int x = (width - w) / 2;
        int y = (height - h) / 2;
        ctx.fill(x - 3, y - 3, x + w + 3, y + h + 3, 0xCC000000);
        ctx.fill(x, y, x + w, y + h, 0xFF171D29);
        ctx.fill(x, y, x + w, y + 25, 0xFF35435B);
        ModuleManager.Module module = ModuleManager.find(selected);
        ctx.drawTextWithShadow(textRenderer, Text.literal(selected + " SETTINGS"), x + 9, y + 9, 0xFFFFFFFF);
        ctx.drawTextWithShadow(textRenderer, Text.literal("Enabled: " + (module != null && module.enabled)), x + 10, y + 38, 0xFF9BE8B7);
        ctx.drawTextWithShadow(textRenderer, Text.literal("Module information"), x + 10, y + 61, 0xFFE5EAF3);
        if (module != null && !module.lastError.isEmpty()) ctx.drawTextWithShadow(textRenderer, Text.literal("Error: " + module.lastError), x + 10, y + 100, 0xFFFF9A76);
        if (module != null) {
            drawWrapped(ctx, module.description, x + 10, y + 78, w - 20, 3);
        }
        ctx.drawTextWithShadow(textRenderer, Text.literal("Module Keybind: " + (module == null || module.keybindCode == 0 ? "None" : module.keybindCode) + (awaitingKeybind ? " — press a key (ESC clears)" : " — click to edit")), x + 10, y + 111, awaitingKeybind ? 0xFFFFD080 : 0xFFB9C4D5);
        int lineY = y + 132;
        if (module != null && !module.settings.isEmpty()) {
            List<ModuleSetting<?>> visible = module.settings.stream().filter(ModuleSetting::visible).toList();
            int maxRows = Math.max(1, (h - 170) / 22);
            int from = Math.min(settingsScroll, Math.max(0, visible.size() - maxRows));
            int to = Math.min(visible.size(), from + maxRows);
            for (int i = from; i < to; i++) {
                ModuleSetting<?> setting = visible.get(i);
                settingLine(ctx, x, lineY, setting.label() + ": " + setting.displayValue(), w);
                lineY += 22;
            }
            if (visible.size() > maxRows) settingLine(ctx, x, y + h - 42, "Scroll settings • " + (from + 1) + "-" + to + "/" + visible.size(), w);
        } else {
        if ("AutoTotem".equals(selected)) {
            settingLine(ctx, x, lineY, "Delay ticks: " + AutoTotem.delayTicks, w); lineY += 22;
            settingLine(ctx, x, lineY, "Left +1 / Right -1", w);
        } else if ("BaseFinder".equals(selected)) {
            settingLine(ctx, x, lineY, "Radius: " + BaseFinder.radius + " chunks", w); lineY += 22;
            settingLine(ctx, x, lineY, "Min quartz: " + BaseFinder.minQuartz, w); lineY += 22;
            settingLine(ctx, x, lineY, "Min storage: " + BaseFinder.minStorage, w); lineY += 22;
            settingLine(ctx, x, lineY, "Click a row to adjust", w);
        } else if ("KillAura".equals(selected)) {
            settingLine(ctx, x, lineY, "Range: " + SimpleFeatures.auraRange, w); lineY += 22;
            settingLine(ctx, x, lineY, "Delay: " + SimpleFeatures.auraDelay + " ticks", w); lineY += 22;
            settingLine(ctx, x, lineY, "Click a row to adjust", w);
        } else if ("AutoClicker".equals(selected)) {
            settingLine(ctx, x, lineY, "Delay: " + SimpleFeatures.clickDelayTicks + " ticks", w); lineY += 22;
            settingLine(ctx, x, lineY, "Left +1 / Right -1", w);
        } else if ("Timer".equals(selected)) {
            settingLine(ctx, x, lineY, "Tick rate: " + ModuleManager.timerRate, w); lineY += 22;
            settingLine(ctx, x, lineY, "Left +1 / Right -1", w);
        } else if ("AutoEat".equals(selected)) {
            settingLine(ctx, x, lineY, "Hunger threshold: " + PlayerFeatures.hungerThreshold, w); lineY += 22;
            settingLine(ctx, x, lineY, "Left +1 / Right -1", w);
        } else if ("ItemOptimizer".equals(selected)) {
            settingLine(ctx, x, lineY, "Scan range: " + PerformanceSettings.itemRange + " blocks", w); lineY += 22;
            settingLine(ctx, x, lineY, "Group radius: " + PerformanceSettings.itemClusterRadius + " blocks", w); lineY += 22;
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
            settingLine(ctx, x, lineY, "Requires StorageESP enabled", w);
        } else if ("DynamicRenderDistance".equals(selected)) {
            settingLine(ctx, x, lineY, "Target FPS: " + PerformanceSettings.targetFps, w); lineY += 22;
            settingLine(ctx, x, lineY, "Minimum view distance: " + PerformanceSettings.minViewDistance, w); lineY += 22;
            settingLine(ctx, x, lineY, "Maximum view distance: " + PerformanceSettings.maxViewDistance, w);
        } else if ("HoleESP".equals(selected)) {
            settingLine(ctx, x, lineY, "Scan radius: " + WorldFeatures.holeRadius + " blocks", w); lineY += 22;
            settingLine(ctx, x, lineY, "Left +1 / Right -1", w);
        } else if ("Waypoints".equals(selected)) {
            settingLine(ctx, x, lineY, "Saved points: " + WaypointManager.all().size(), w); lineY += 22;
            settingLine(ctx, x, lineY, "/gtp waypoint add <name>", w); lineY += 22;
            settingLine(ctx, x, lineY, "/gtp waypoint list / remove <name>", w);
        } else if ("Zoom".equals(selected)) {
            settingLine(ctx, x, lineY, "Zoom factor: 1/" + ModuleSettings.zoomDivisor, w); lineY += 22;
            settingLine(ctx, x, lineY, "Left +1 / Right -1", w);
        } else if ("AimAssist".equals(selected)) {
            settingLine(ctx, x, lineY, "Target range: " + ModuleSettings.aimRange, w); lineY += 22;
            settingLine(ctx, x, lineY, "Turn strength: " + ModuleSettings.aimStrength + "%", w);
        } else if ("TriggerBot".equals(selected)) {
            settingLine(ctx, x, lineY, "Attack range: " + ModuleSettings.triggerRange, w);
        } else if ("Speed".equals(selected)) {
            settingLine(ctx, x, lineY, "Movement boost: " + ModuleSettings.speedBoost, w);
        } else if ("ElytraFly".equals(selected)) {
            settingLine(ctx, x, lineY, "Glide boost: " + ModuleSettings.elytraBoost, w);
        } else if ("AutoShield".equals(selected)) {
            settingLine(ctx, x, lineY, "Threat range: " + ModuleSettings.autoShieldRange, w);
        } else if ("EntityESP".equals(selected) || "ItemESP".equals(selected) || "Tracers".equals(selected) || "TargetESP".equals(selected)) {
            settingLine(ctx, x, lineY, "Render distance: " + ModuleSettings.espRange + " blocks", w);
        } else if ("ChunkBorders".equals(selected)) {
            settingLine(ctx, x, lineY, "Chunk radius: " + ModuleSettings.chunkBorderRadius, w);
        } else if ("DurabilityAlert".equals(selected)) {
            settingLine(ctx, x, lineY, "Warn below: " + ModuleSettings.durabilityPercent + "%", w);
        } else {
            settingLine(ctx, x, lineY, "No custom values exposed yet.", w); lineY += 20;
            settingLine(ctx, x, lineY, "More module settings will be added per feature.", w);
        }
        }
        ctx.drawTextWithShadow(textRenderer, Text.literal("Right-click outside / ESC: back"), x + 10, y + h - 17, 0xFF9DAAC0);
    }

    private void settingLine(DrawContext ctx, int x, int y, String text, int width) {
        ctx.fill(x + 7, y - 3, x + width - 7, y + 15, 0xFF252E3D);
        ctx.drawTextWithShadow(textRenderer, Text.literal(text), x + 13, y + 2, 0xFFE2E8F0);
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
            int w = Math.min(310, width - 28);
            int h = Math.min(270, height - 50);
            int x = (width - w) / 2;
            int y = (height - h) / 2;
            if (mouseX < x || mouseX > x + w || mouseY < y || mouseY > y + h) {
                selected = null;
                return true;
            }
            ModuleManager.Module keyModule = ModuleManager.find(selected);
            if (button == 0 && mouseY >= y + 101 && mouseY < y + 126 && keyModule != null) { awaitingKeybind = true; return true; }
            if (mouseY < y + 129 || mouseY > y + h - 44) return true;
            ModuleManager.Module keyModule = ModuleManager.find(selected);
            if (button == 0 && mouseY >= y + 101 && mouseY < y + 126 && keyModule != null) { awaitingKeybind = true; return true; }
            if (mouseY < y + 129 || mouseY > y + h - 44) return true;
            int line = (int) ((mouseY - (y + 129)) / 22);
            int direction = button == 0 ? 1 : button == 1 ? -1 : 0;
            if (direction == 0) return true;
            ModuleManager.Module selectedModule = ModuleManager.find(selected);
            if (selectedModule != null && !selectedModule.settings.isEmpty()) {
                List<ModuleSetting<?>> visible = selectedModule.settings.stream().filter(ModuleSetting::visible).toList();
                int index = settingsScroll + line;
                if (index >= 0 && index < visible.size()) { visible.get(index).cycle(direction); ConfigManager.save(); }
                return true;
            }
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
            ConfigManager.save();
            return true;
        }

        if (mouseY < TOP + 66 || mouseY > height - 34) return super.mouseClicked(mouseX, mouseY, button);
        int cols = columns();
        int pw = panelWidth();
        int contentTop = TOP + 66;
        int contentBottom = height - 34;
        int groupCount = (categoriesCount() + cols - 1) / cols;
        int panelHeight = Math.max(110, (contentBottom - contentTop - GAP * (groupCount - 1)) / groupCount);
        ModuleManager.Category[] categories = ModuleManager.Category.values();
        for (int i = 0; i < categories.length; i++) {
            int col = i % cols;
            int rowGroup = i / cols;
            int x = OUTER + col * (pw + GAP);
            int y = contentTop + rowGroup * (panelHeight + GAP) - scroll;
            if (mouseX < x || mouseX >= x + pw || mouseY < y + HEADER + 4) continue;
            int index = (int) ((mouseY - (y + HEADER + 4) + categoryScroll.getOrDefault(categories[i], 0)) / ROW);
            List<ModuleManager.Module> list = filtered(categories[i]);
            if (index < 0 || index >= list.size()) continue;
            ModuleManager.Module module = list.get(index);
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
        if (selected != null) { ModuleManager.Module m=ModuleManager.find(selected); if(m!=null&&!m.settings.isEmpty()){int count=(int)m.settings.stream().filter(ModuleSetting::visible).count();int maxRows=Math.max(1,(Math.min(270,height-50)-170)/22);settingsScroll=Math.max(0,Math.min(Math.max(0,count-maxRows),settingsScroll-(int)Math.signum(vertical)));} return true; }
        int cols = columns();
        int pw = panelWidth();
        int contentTop = TOP + 66;
        int contentBottom = height - 34;
        int groupCount = (categoriesCount() + cols - 1) / cols;
        int panelHeight = Math.max(110, (contentBottom - contentTop - GAP * (groupCount - 1)) / groupCount);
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
        scroll = Math.max(0, Math.min(max, scroll - (int) (vertical * ROW * 3)));
        return true;
    }

    @Override
    public boolean keyPressed(int key, int scan, int modifiers) {
        if (awaitingKeybind && selected != null) { ModuleManager.Module m=ModuleManager.find(selected); if(m!=null)ModuleKeybindManager.assign(m,(key==GLFW.GLFW_KEY_ESCAPE?0:key)); awaitingKeybind=false; ConfigManager.save(); return true; }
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
