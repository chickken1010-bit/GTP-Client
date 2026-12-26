package dev.gtpclient.gui;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.text.Text;
import org.lwjgl.glfw.GLFW;

/** HUD editor with independent element selection, movement, visibility and scale controls. */
public final class HudEditorScreen extends Screen {
    private final Screen parent;
    private String draggingGroup, resizingGroup, draggingElement;
    private String selectedElement = "Watermark";
    private int dragOffsetX, dragOffsetY, startX, startY, startWidth, startHeight;
    private int elementOffsetX, elementOffsetY, elementScroll;

    public HudEditorScreen() {
        super(Text.literal("BảoPlusClient HUD Editor"));
        parent = MinecraftClient.getInstance().currentScreen;
        HudLayoutManager.load();
    }

    @Override
    public void render(DrawContext draw, int mouseX, int mouseY, float delta) {
        draw.fill(0, 0, width, height, 0x99000000);
        draw.drawTextWithShadow(textRenderer, Text.literal("HUD EDITOR"), 12, 12, 0xFFFFFFFF);
        draw.drawTextWithShadow(textRenderer, Text.literal("Select an element at right • drag its preview • right-click to hide"), 12, 27, 0xFFCFD8E3);
        drawGroup(draw, "core", "Core HUD");
        drawGroup(draw, "telemetry", "Telemetry HUD");
        drawElementList(draw);
        draw.drawTextWithShadow(textRenderer, Text.literal("Mouse wheel on selected element: scale • ESC: return"), 12, height - 18, 0xFFBFC9D9);
    }

    private void drawGroup(DrawContext draw, String id, String label) {
        HudLayoutManager.GroupState group = HudLayoutManager.group(id);
        int color = group.visible ? 0xCC285C78 : 0xCC555555;
        draw.fill(group.x - 2, group.y - 2, group.x + group.width + 2, group.y + group.height + 2, 0xAA000000);
        draw.fill(group.x, group.y, group.x + group.width, group.y + group.height, 0x33202020);
        draw.fill(group.x, group.y, group.x + group.width, group.y + 22, color);
        draw.drawTextWithShadow(textRenderer, Text.literal(label + (group.visible ? "" : " [HIDDEN]")), group.x + 7, group.y + 7, 0xFFFFFFFF);
        draw.drawTextWithShadow(textRenderer, Text.literal("x:" + group.x + " y:" + group.y + "  " + group.width + "x" + group.height), group.x + 7, group.y + 31, 0xFFE5EAF3);
        draw.fill(group.x + group.width - 10, group.y + group.height - 10, group.x + group.width - 3, group.y + group.height - 3, 0xFFBFC9D9);
        HudLayoutManager.ElementState selected = selectedState();
        if (selected != null && selected.group.equals(id)) {
            int x = group.x + selected.x, y = group.y + selected.y;
            int w = Math.max(72, textRenderer.getWidth(selected.id) + 12), h = 15;
            draw.fill(x - 2, y - 2, x + w + 2, y + h + 2, selected.visible ? 0xCC55D6A5 : 0xCC777777);
            draw.fill(x, y, x + w, y + h, 0xDD101820);
            draw.drawTextWithShadow(textRenderer, Text.literal(selected.id + (selected.visible ? "" : " [OFF]")), x + 4, y + 4, 0xFFFFFFFF);
        }
    }

    private void drawElementList(DrawContext draw) {
        int panelX = Math.max(12, width - 218), panelY = 48, panelW = Math.min(206, width - 24), panelH = Math.max(100, height - 82);
        draw.fill(panelX - 2, panelY - 2, panelX + panelW + 2, panelY + panelH + 2, 0xDD101820);
        draw.fill(panelX, panelY, panelX + panelW, panelY + 22, 0xFF285C78);
        draw.drawTextWithShadow(textRenderer, Text.literal("HUD ELEMENTS"), panelX + 7, panelY + 7, 0xFFFFFFFF);
        var elements = HudLayoutManager.elements();
        int rowY = panelY + 26, rowH = 17, visibleRows = Math.max(1, (panelH - 30) / rowH);
        elementScroll = Math.max(0, Math.min(elementScroll, Math.max(0, elements.size() - visibleRows)));
        for (int i = 0; i < visibleRows && elementScroll + i < elements.size(); i++) {
            HudLayoutManager.ElementState element = elements.get(elementScroll + i);
            int y = rowY + i * rowH;
            boolean selected = element.id.equals(selectedElement);
            draw.fill(panelX + 2, y, panelX + panelW - 2, y + rowH - 1, selected ? 0xCC28634F : 0x88333333);
            String label = element.id + (element.visible ? "" : " [OFF]");
            draw.drawTextWithShadow(textRenderer, Text.literal(label), panelX + 7, y + 4, element.visible ? 0xFFFFFFFF : 0xFF9A9A9A);
        }
        HudLayoutManager.ElementState selected = selectedState();
        if (selected != null) {
            draw.drawTextWithShadow(textRenderer, Text.literal("Selected: " + selected.id + "  scale " + String.format(java.util.Locale.ROOT, "%.2f", selected.scale)), panelX + 4, panelY + panelH - 16, 0xFFB9D9FF);
        }
    }

    private HudLayoutManager.ElementState selectedState() {
        for (HudLayoutManager.ElementState element : HudLayoutManager.elements()) {
            if (element.id.equals(selectedElement)) return element;
        }
        return null;
    }

    private boolean inElementPanel(double x, double y) {
        return x >= Math.max(12, width - 218) && x <= width - 12 && y >= 48 && y <= height - 34;
    }

    @Override
    public boolean mouseClicked(double x, double y, int button) {
        if (inElementPanel(x, y)) {
            int panelY = 48, rowY = panelY + 26, rowH = 17;
            int index = elementScroll + (int) ((y - rowY) / rowH);
            var elements = HudLayoutManager.elements();
            if (index >= 0 && index < elements.size() && y >= rowY) {
                HudLayoutManager.ElementState element = elements.get(index);
                selectedElement = element.id;
                if (button == 1) { element.visible = !element.visible; HudLayoutManager.save(); }
                return true;
            }
        }

        HudLayoutManager.ElementState selected = selectedState();
        if (button == 1 && selected != null) {
            HudLayoutManager.GroupState group = HudLayoutManager.group(selected.group);
            int x0 = group.x + selected.x, y0 = group.y + selected.y;
            int w = Math.max(72, textRenderer.getWidth(selected.id) + 12);
            if (x >= x0 - 3 && x <= x0 + w + 3 && y >= y0 - 3 && y <= y0 + 18) {
                selected.visible = !selected.visible; HudLayoutManager.save(); return true;
            }
        }
        if (button == 0 && selected != null) {
            HudLayoutManager.GroupState group = HudLayoutManager.group(selected.group);
            int x0 = group.x + selected.x, y0 = group.y + selected.y;
            int w = Math.max(72, textRenderer.getWidth(selected.id) + 12);
            if (x >= x0 - 3 && x <= x0 + w + 3 && y >= y0 - 3 && y <= y0 + 18) {
                draggingElement = selected.id; elementOffsetX = (int) x - x0; elementOffsetY = (int) y - y0; return true;
            }
        }

        for (String id : new String[]{"telemetry", "core"}) {
            HudLayoutManager.GroupState group = HudLayoutManager.group(id);
            if (x < group.x || x >= group.x + group.width || y < group.y || y >= group.y + group.height) continue;
            if (button == 1 && y < group.y + 22) { group.visible = !group.visible; HudLayoutManager.save(); return true; }
            if (button == 0 && x >= group.x + group.width - 14 && y >= group.y + group.height - 14) {
                resizingGroup = id; startX = (int) x; startY = (int) y; startWidth = group.width; startHeight = group.height; return true;
            }
            if (button == 0 && y < group.y + 22) { draggingGroup = id; dragOffsetX = (int) x - group.x; dragOffsetY = (int) y - group.y; return true; }
            return true;
        }
        return super.mouseClicked(x, y, button);
    }

    @Override
    public boolean mouseDragged(double x, double y, int button, double deltaX, double deltaY) {
        if (button == 0 && draggingElement != null) {
            HudLayoutManager.ElementState element = selectedState();
            if (element != null) {
                HudLayoutManager.GroupState group = HudLayoutManager.group(element.group);
                element.x = Math.max(-group.x, Math.min(width - group.x - 20, (int) x - elementOffsetX - group.x));
                element.y = Math.max(-group.y, Math.min(height - group.y - 12, (int) y - elementOffsetY - group.y));
            }
            return true;
        }
        if (button == 0 && draggingGroup != null) {
            var group = HudLayoutManager.group(draggingGroup);
            group.x = (int) x - dragOffsetX; group.y = (int) y - dragOffsetY;
            HudLayoutManager.clamp(group, width, height); return true;
        }
        if (button == 0 && resizingGroup != null) {
            var group = HudLayoutManager.group(resizingGroup);
            group.width = Math.max(100, Math.min(width - group.x, startWidth + (int) x - startX));
            group.height = Math.max(60, Math.min(height - group.y, startHeight + (int) y - startY));
            return true;
        }
        return super.mouseDragged(x, y, button, deltaX, deltaY);
    }

    @Override
    public boolean mouseReleased(double x, double y, int button) {
        if (button == 0 && (draggingElement != null || draggingGroup != null || resizingGroup != null)) {
            draggingElement = null; draggingGroup = null; resizingGroup = null;
            HudLayoutManager.save(); return true;
        }
        return super.mouseReleased(x, y, button);
    }

    @Override
    public boolean mouseScrolled(double mouseX, double mouseY, double horizontalAmount, double verticalAmount) {
        if (inElementPanel(mouseX, mouseY)) {
            elementScroll = Math.max(0, elementScroll - (int) Math.signum(verticalAmount) * 3); return true;
        }
        HudLayoutManager.ElementState selected = selectedState();
        if (selected != null) {
            selected.scale = Math.max(0.5, Math.min(2.0, selected.scale + verticalAmount * 0.05));
            HudLayoutManager.save(); return true;
        }
        return super.mouseScrolled(mouseX, mouseY, horizontalAmount, verticalAmount);
    }

    @Override
    public boolean keyPressed(int key, int scanCode, int modifiers) {
        if (key == GLFW.GLFW_KEY_ESCAPE) { MinecraftClient.getInstance().setScreen(parent); return true; }
        if (key == GLFW.GLFW_KEY_HOME) {
            HudLayoutManager.ElementState selected = selectedState();
            if (selected != null) { selected.x = 0; selected.y = 0; selected.scale = 1.0; selected.visible = true; HudLayoutManager.save(); }
            return true;
        }
        return super.keyPressed(key, scanCode, modifiers);
    }

    @Override
    public boolean shouldPause() { return false; }
}
