package dev.gtpclient.gui;

import dev.gtpclient.modules.ConfigManager;
import dev.gtpclient.modules.ModuleKeybindManager;
import dev.gtpclient.modules.ModuleManager;
import dev.gtpclient.modules.ModuleSetting;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.text.Text;
import org.lwjgl.glfw.GLFW;

import java.util.ArrayList;
import java.util.List;

/**
 * Dedicated Meteor-style module settings window backed only by BảoPlus modules/settings.
 * Keeping settings on their own screen prevents the module list and settings widgets
 * from being drawn over one another on small displays.
 */
public final class ModuleSettingsScreen extends Screen {
    private static final int HEADER = 27;
    private static final int ROW = 25;

    private final String moduleName;
    private final Screen parent;
    private int scroll;
    private boolean awaitingKeybind;
    private String draggingSettingId;

    public ModuleSettingsScreen(String moduleName, Screen parent) {
        super(Text.literal(moduleName + " Settings"));
        this.moduleName = moduleName;
        this.parent = parent;
    }

    private ModuleManager.Module module() {
        return ModuleManager.find(moduleName);
    }

    private int[] bounds() {
        int w = Math.max(180, Math.min(420, width - 24));
        int h = Math.max(150, Math.min(380, height - 24));
        return new int[]{(width - w) / 2, (height - h) / 2, w, h};
    }

    private static void collectVisible(List<ModuleSetting<?>> out, ModuleSetting<?> setting) {
        if (!setting.visible()) return;
        out.add(setting);
        for (ModuleSetting<?> child : setting.children()) collectVisible(out, child);
    }

    private static List<ModuleSetting<?>> visibleSettings(ModuleManager.Module module) {
        List<ModuleSetting<?>> result = new ArrayList<>();
        if (module != null) for (ModuleSetting<?> setting : module.settings) collectVisible(result, setting);
        return result;
    }

    @Override
    public void render(DrawContext ctx, int mouseX, int mouseY, float delta) {
        int[] b = bounds();
        int x = b[0], y = b[1], w = b[2], h = b[3];
        ModuleManager.Module module = module();

        ctx.fill(0, 0, width, height, 0x99000000);
        ctx.fill(x - 3, y - 3, x + w + 3, y + h + 3, 0xAA000000);
        ctx.fill(x, y, x + w, y + h, 0xFF171717);
        ctx.fill(x, y, x + w, y + HEADER, 0xFFFFA24A);
        ctx.drawTextWithShadow(textRenderer, Text.literal(moduleName.toUpperCase() + "  /  SETTINGS"), x + 10, y + 9, 0xFFFFFFFF);
        ctx.drawTextWithShadow(textRenderer, Text.literal("ESC  ←"), x + w - 48, y + 9, 0xFF2A1A10);

        if (module == null) {
            ctx.drawTextWithShadow(textRenderer, Text.literal("Module not found."), x + 12, y + 42, 0xFFFF7777);
            super.render(ctx, mouseX, mouseY, delta);
            return;
        }

        boolean active = module.enabled;
        int statusColor = active ? 0xFF8FE0A6 : 0xFFAAAAAA;
        ctx.fill(x + 8, y + 34, x + w - 8, y + 57, 0xFF242424);
        ctx.drawTextWithShadow(textRenderer, Text.literal("Enabled"), x + 14, y + 42, 0xFFE5E5E5);
        ctx.drawTextWithShadow(textRenderer, Text.literal(active ? "ON" : "OFF"), x + w - 38, y + 42, statusColor);

        drawWrapped(ctx, module.description, x + 12, y + 64, w - 24, 2);
        int keyY = y + 88;
        ctx.fill(x + 8, keyY, x + w - 8, keyY + 22, 0xFF242424);
        String keyText = module.keybindCode == 0 ? "None" : Integer.toString(module.keybindCode);
        ctx.drawTextWithShadow(textRenderer, Text.literal("Keybind"), x + 14, keyY + 7, 0xFFE5E5E5);
        ctx.drawTextWithShadow(textRenderer, Text.literal(awaitingKeybind ? "Press a key..." : keyText + "  (click to edit)"),
            x + Math.max(100, w - 160), keyY + 7, awaitingKeybind ? 0xFFFFC18A : 0xFFB8B8B8);

        List<ModuleSetting<?>> settings = visibleSettings(module);
        int listY = y + 116;
        int maxRows = Math.max(1, (h - 150) / ROW);
        int from = Math.min(scroll, Math.max(0, settings.size() - maxRows));
        int to = Math.min(settings.size(), from + maxRows);
        for (int i = from; i < to; i++) {
            ModuleSetting<?> setting = settings.get(i);
            int rowY = listY + (i - from) * ROW;
            ctx.fill(x + 8, rowY, x + w - 8, rowY + ROW - 2, 0xFF242424);
            ctx.drawTextWithShadow(textRenderer, Text.literal(fit(setting.label(), 24)), x + 14, rowY + 5, 0xFFE5E5E5);

            if (setting.kind() == ModuleSetting.Kind.BOOLEAN) {
                boolean enabled = Boolean.TRUE.equals(setting.value());
                int bx = x + w - 29;
                ctx.fill(bx, rowY + 5, bx + 14, rowY + 17, enabled ? 0xFFFFA24A : 0xFF555555);
                ctx.drawTextWithShadow(textRenderer, Text.literal(enabled ? "✓" : ""), bx + 3, rowY + 5, 0xFFFFFFFF);
            } else {
                String value = fit(setting.displayValue(), Math.max(4, (w - 160) / 6));
                int valueX = x + w - 14 - textRenderer.getWidth(value);
                ctx.drawTextWithShadow(textRenderer, Text.literal(value), Math.max(x + 130, valueX), rowY + 5, 0xFFFFC18A);
            }

            if (setting.numeric()) {
                int sx = x + 130, sw = Math.max(20, w - 150), sy = rowY + 20;
                ctx.fill(sx, sy, sx + sw, sy + 3, 0xFF414141);
                ctx.fill(sx, sy, sx + (int) (sw * setting.progress()), sy + 3, 0xFFFFA24A);
            }
        }

        if (settings.size() > maxRows) {
            ctx.drawTextWithShadow(textRenderer,
                Text.literal("Scroll settings  •  " + (from + 1) + "-" + to + "/" + settings.size()),
                x + 12, y + h - 17, 0xFFAAAAAA);
        } else {
            ctx.drawTextWithShadow(textRenderer, Text.literal("Left click: change  •  Right click: reverse  •  ESC: back"),
                x + 12, y + h - 17, 0xFFAAAAAA);
        }
        if (!module.lastError.isEmpty()) {
            ctx.drawTextWithShadow(textRenderer, Text.literal("Last error: " + fit(module.lastError, 55)),
                x + 12, y + h - 31, 0xFFFF8A70);
        }
        super.render(ctx, mouseX, mouseY, delta);
    }

    private void drawWrapped(DrawContext ctx, String text, int x, int y, int maxWidth, int maxLines) {
        StringBuilder line = new StringBuilder();
        int lines = 0;
        for (String word : text.split("\\s+")) {
            String candidate = line.isEmpty() ? word : line + " " + word;
            if (textRenderer.getWidth(candidate) > maxWidth && !line.isEmpty()) {
                ctx.drawTextWithShadow(textRenderer, Text.literal(line.toString()), x, y + lines * 10, 0xFFB8B8B8);
                if (++lines >= maxLines) return;
                line.setLength(0);
                line.append(word);
            } else {
                if (!line.isEmpty()) line.append(' ');
                line.append(word);
            }
        }
        if (!line.isEmpty() && lines < maxLines)
            ctx.drawTextWithShadow(textRenderer, Text.literal(line.toString()), x, y + lines * 10, 0xFFB8B8B8);
    }

    private String fit(String value, int maxChars) {
        if (value == null) return "";
        if (value.length() <= maxChars) return value;
        return value.substring(0, Math.max(1, maxChars - 1)) + "…";
    }

    private void returnToParent() {
        if (client != null) client.setScreen(parent);
    }

    @Override
    public boolean mouseClicked(double mouseX, double mouseY, int button) {
        int[] b = bounds();
        int x = b[0], y = b[1], w = b[2], h = b[3];
        if (mouseX < x || mouseX >= x + w || mouseY < y || mouseY >= y + h) {
            returnToParent();
            return true;
        }
        ModuleManager.Module module = module();
        if (module == null) return true;

        if (mouseY >= y + 34 && mouseY < y + 57) {
            ModuleManager.toggle(module.name);
            ConfigManager.save();
            return true;
        }
        int keyY = y + 88;
        if (mouseY >= keyY && mouseY < keyY + 22) {
            awaitingKeybind = true;
            return true;
        }

        int listY = y + 116;
        int maxRows = Math.max(1, (h - 150) / ROW);
        List<ModuleSetting<?>> settings = visibleSettings(module);
        int from = Math.min(scroll, Math.max(0, settings.size() - maxRows));
        int index = from + (int) ((mouseY - listY) / ROW);
        if (mouseY >= listY && index >= from && index < Math.min(settings.size(), from + maxRows)) {
            ModuleSetting<?> setting = settings.get(index);
            int direction = button == 1 ? -1 : 1;
            if (setting.numeric() && mouseX >= x + 130) {
                setting.setFromRatio((mouseX - (x + 130.0)) / Math.max(1, w - 150));
                draggingSettingId = setting.id();
            } else {
                setting.cycle(direction);
            }
            ConfigManager.save();
            return true;
        }
        return true;
    }

    @Override
    public boolean mouseDragged(double mouseX, double mouseY, int button, double deltaX, double deltaY) {
        if (draggingSettingId != null) {
            ModuleManager.Module module = module();
            if (module != null) {
                ModuleSetting<?> setting = module.setting(draggingSettingId);
                int[] b = bounds();
                if (setting != null && setting.numeric())
                    setting.setFromRatio((mouseX - (b[0] + 130.0)) / Math.max(1, b[2] - 150));
            }
            return true;
        }
        return super.mouseDragged(mouseX, mouseY, button, deltaX, deltaY);
    }

    @Override
    public boolean mouseReleased(double mouseX, double mouseY, int button) {
        if (draggingSettingId != null) {
            draggingSettingId = null;
            ConfigManager.save();
            return true;
        }
        return super.mouseReleased(mouseX, mouseY, button);
    }

    @Override
    public boolean mouseScrolled(double mouseX, double mouseY, double horizontalAmount, double verticalAmount) {
        int[] b = bounds();
        if (mouseX < b[0] || mouseX > b[0] + b[2] || mouseY < b[1] || mouseY > b[1] + b[3])
            return super.mouseScrolled(mouseX, mouseY, horizontalAmount, verticalAmount);
        ModuleManager.Module module = module();
        if (module != null) {
            int maxRows = Math.max(1, (b[3] - 150) / ROW);
            int count = visibleSettings(module).size();
            scroll = Math.max(0, Math.min(Math.max(0, count - maxRows), scroll - (int) Math.signum(verticalAmount)));
        }
        return true;
    }

    @Override
    public boolean keyPressed(int keyCode, int scanCode, int modifiers) {
        if (awaitingKeybind) {
            ModuleManager.Module module = module();
            if (module != null) ModuleKeybindManager.assign(module, keyCode == GLFW.GLFW_KEY_ESCAPE ? 0 : keyCode);
            awaitingKeybind = false;
            ConfigManager.save();
            return true;
        }
        if (keyCode == GLFW.GLFW_KEY_ESCAPE || keyCode == GLFW.GLFW_KEY_RIGHT_SHIFT) {
            returnToParent();
            return true;
        }
        return super.keyPressed(keyCode, scanCode, modifiers);
    }

    @Override
    public boolean shouldPause() {
        return false;
    }
}
