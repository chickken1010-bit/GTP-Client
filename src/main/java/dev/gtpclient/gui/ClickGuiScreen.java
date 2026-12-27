package dev.gtpclient.gui;

import dev.gtpclient.modules.*;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.TextFieldWidget;
import net.minecraft.text.Text;
import org.lwjgl.glfw.GLFW;

import java.util.*;

/**
 * Meteor-inspired floating-window ClickGUI.
 * Left click toggles; right click opens the selected module's settings.
 */
public final class ClickGuiScreen extends Screen {
    private static final int OUTER = 12;
    private static final int TOP = 18;
    private static final int HEADER = 22;
    private static final int ROW = 17;
    private static final int GAP = 5;

    private TextFieldWidget search;
    private String selected;
    private int settingsScroll;
    private String draggingSettingId;
    private boolean editingSetting;
    private String editingSettingId,searchBeforeEdit;
    private int searchX,searchY,searchWidth;
    private boolean awaitingKeybind;
    private ModuleManager.Category draggingWindow,resizingWindow;
    private int dragOffsetX,dragOffsetY,resizeStartX,resizeStartY,resizeStartWidth,resizeStartHeight;

    public ClickGuiScreen() {
        super(Text.literal("BảoPlusClient"));
    }

    @Override
    protected void init() {
        int fieldWidth = Math.min(260, Math.max(130, width / 3));
        search = new TextFieldWidget(textRenderer, OUTER, TOP + 25, fieldWidth, 18, Text.literal("Search"));
        search.setPlaceholder(Text.literal("Search modules..."));
        addDrawableChild(search);
        GuiTheme.load();
        GuiLayoutManager.ensure(ModuleManager.Category.values(),width,height);
    }

    private List<ModuleManager.Module> filtered(ModuleManager.Category category) {
        String q=search==null?"":search.getText().trim().toLowerCase();
        return ModuleManager.all().stream().filter(m->m.category==category)
            .filter(m->q.isEmpty()||m.name.toLowerCase().contains(q)||m.description.toLowerCase().contains(q)).toList();
    }

    @Override
    public void render(DrawContext ctx,int mouseX,int mouseY,float delta) {
        ctx.fill(0,0,width,height,0x55000000); // Meteor-style translucent game backdrop
        ctx.fill(OUTER,TOP,width-OUTER,TOP+21,GuiTheme.accentColor());
        ctx.drawTextWithShadow(textRenderer,Text.literal("BAOPLUS CLIENT  •  1.21.1"),OUTER+8,TOP+7,0xFFFFFFFF);
        ctx.drawTextWithShadow(textRenderer,Text.literal("LMB toggle • RMB settings • drag windows"),OUTER+155,TOP+7,0xFFD6DEEF);
        ctx.drawTextWithShadow(textRenderer,Text.literal("CFG"),width-137,TOP+7,GuiTheme.textColor());
        ctx.drawTextWithShadow(textRenderer,Text.literal("HUD"),width-92,TOP+7,GuiTheme.textColor());
        ctx.drawTextWithShadow(textRenderer,Text.literal("THEME"),width-54,TOP+7,GuiTheme.textColor());
        super.render(ctx,mouseX,mouseY,delta);
        ModuleManager.Category[] categories=ModuleManager.Category.values();
        for(int i=0;i<categories.length;i++){
            ModuleManager.Category category=categories[i];
            GuiLayoutManager.WindowState win=GuiLayoutManager.window(category,i,width,height);
            if(win.x+win.width<0||win.y+win.height<TOP+45||win.x>width||win.y>height)continue;
            if(GuiTheme.shadows())ctx.fill(win.x-2,win.y-2,win.x+win.width+2,win.y+win.height+2,0xAA000000);
            ctx.fill(win.x,win.y,win.x+win.width,win.y+win.height,GuiTheme.panelColor());
            if(GuiTheme.borders()){ctx.fill(win.x,win.y,win.x+win.width,win.y+1,GuiTheme.accentColor());ctx.fill(win.x,win.y+win.height-1,win.x+win.width,win.y+win.height,GuiTheme.accentColor());ctx.fill(win.x,win.y,win.x+1,win.y+win.height,GuiTheme.accentColor());ctx.fill(win.x+win.width-1,win.y,win.x+win.width,win.y+win.height,GuiTheme.accentColor());}
            ctx.fill(win.x,win.y,win.x+win.width,win.y+HEADER,GuiTheme.accentColor());
            ctx.drawTextWithShadow(textRenderer,Text.literal(category.name()),win.x+7,win.y+7,0xFFFFFFFF);
            ctx.drawTextWithShadow(textRenderer,Text.literal(Integer.toString(filtered(category).size())),win.x+win.width-18,win.y+7,0xFFBFC9D9);
            int listTop=win.y+HEADER+3,listBottom=win.y+win.height-5;
            int maxRows=Math.max(0,(listBottom-listTop)/ROW);
            List<ModuleManager.Module> list=filtered(category);
            int from=Math.min(win.scroll,Math.max(0,list.size()-maxRows));
            int to=Math.min(list.size(),from+maxRows),rowY=listTop;
            for(int n=from;n<to;n++){
                ModuleManager.Module module=list.get(n);
                boolean active=module.enabled,blocked=active&&!ModuleManager.on(module.name),focused=module.name.equals(selected);
                int bg=focused?GuiTheme.selectedColor():active?GuiTheme.activeColor():GuiTheme.rowColor();
                if(GuiTheme.hoverHighlight()&&mouseX>=win.x+3&&mouseX<win.x+win.width-3&&mouseY>=rowY&&mouseY<rowY+ROW-1)bg=GuiTheme.hoverColor();
                ctx.fill(win.x+3,rowY,win.x+win.width-3,rowY+ROW-1,bg);
                String rowLabel=module.name+(blocked?" [SAFE]":"");
                ctx.drawTextWithShadow(textRenderer,Text.literal(fit(rowLabel,Math.max(5,(win.width-34)/6))),win.x+7,rowY+5,blocked?0xFFFFC16F:GuiTheme.textColor());
                ctx.drawTextWithShadow(textRenderer,Text.literal(active?"●":"○"),win.x+win.width-17,rowY+5,blocked?0xFFFFC16F:active?0xFF76F0A6:0xFF8993A5);
                rowY+=ROW;
            }
            ctx.fill(win.x+win.width-10,win.y+win.height-10,win.x+win.width-3,win.y+win.height-3,0xFF8794AA);
            if(list.size()>maxRows)ctx.drawTextWithShadow(textRenderer,Text.literal("↕ "+list.size()),win.x+win.width-35,win.y+win.height-14,0xFFBFC9D9);
        }
        ctx.drawTextWithShadow(textRenderer,Text.literal("Right Shift: close  •  Scroll each window  •  Right click a module for settings"),OUTER+7,height-12,0xFFBFC9D9);
        if(selected!=null)renderSettings(ctx);
    }

    private static List<ModuleSetting<?>> visibleSettings(ModuleManager.Module module){
        List<ModuleSetting<?>> result=new ArrayList<>();
        for(ModuleSetting<?> setting:module.settings)collectVisible(result,setting);
        return result;
    }
    private static void collectVisible(List<ModuleSetting<?>> out,ModuleSetting<?> setting){
        if(!setting.visible())return;
        out.add(setting);
        for(ModuleSetting<?> child:setting.children())collectVisible(out,child);
    }

    private int[] settingsBounds() {
        int w = Math.max(160, Math.min(270, width - 16));
        int h = Math.max(120, Math.min(320, height - 16));
        int x = (width - w) / 2;
        int y = (height - h) / 2;
        ModuleManager.Module module = ModuleManager.find(selected);
        if (module != null) {
            ModuleManager.Category[] categories = ModuleManager.Category.values();
            int index = Arrays.asList(categories).indexOf(module.category);
            if (index >= 0) {
                GuiLayoutManager.WindowState owner = GuiLayoutManager.window(module.category, index, width, height);
                x = owner.x + owner.width + 6;
                if (x + w > width - 8) x = owner.x - w - 6;
                y = owner.y;
            }
        }
        x = clamp(x, 8, Math.max(8, width - w - 8));
        y = clamp(y, 8, Math.max(8, height - h - 8));
        return new int[]{x, y, w, h};
    }

    private void renderSettings(DrawContext ctx) {
        int[] bounds = settingsBounds();
        int x = bounds[0], y = bounds[1], w = bounds[2], h = bounds[3];
        if(GuiTheme.shadows())ctx.fill(x - 3, y - 3, x + w + 3, y + h + 3, 0xCC000000);
        ctx.fill(x, y, x + w, y + h, GuiTheme.panelColor());
        ctx.fill(x, y, x + w, y + 25, GuiTheme.accentColor());
        if ("__theme__".equals(selected)) {
            ctx.drawTextWithShadow(textRenderer,Text.literal("THEME SETTINGS"),x+9,y+9,GuiTheme.textColor());
            ctx.drawTextWithShadow(textRenderer,Text.literal("GUI THEME EDITOR"),x+10,y+39,GuiTheme.textColor());
            int count=GuiTheme.settingCount(),maxRows=Math.max(1,(h-95)/22),from=Math.min(settingsScroll,Math.max(0,count-maxRows)),to=Math.min(count,from+maxRows),lineY=y+62;
            for(int i=from;i<to;i++){settingLine(ctx,x,lineY,GuiTheme.label(i)+": "+GuiTheme.value(i),w);lineY+=22;}
            ctx.drawTextWithShadow(textRenderer,Text.literal("Left/Right click to adjust • ESC to return"),x+10,y+h-17,0xFF9DAAC0);
            return;
        }
        ModuleManager.Module module = ModuleManager.find(selected);
        ctx.drawTextWithShadow(textRenderer, Text.literal(selected + " SETTINGS"), x + 9, y + 9, 0xFFFFFFFF);
        boolean effectivelyEnabled = module != null && ModuleManager.on(module.name);
        String enabledLabel = "Enabled: " + (module != null && module.enabled) + (module != null && module.enabled && !effectivelyEnabled ? " (blocked by ServerSafe)" : "");
        ctx.drawTextWithShadow(textRenderer, Text.literal(enabledLabel), x + 10, y + 38, module != null && module.enabled && !effectivelyEnabled ? 0xFFFFC16F : 0xFF9BE8B7);
        ctx.drawTextWithShadow(textRenderer, Text.literal("Module information"), x + 10, y + 61, 0xFFE5EAF3);
        if (module != null && !module.lastError.isEmpty()) ctx.drawTextWithShadow(textRenderer, Text.literal("Error: " + module.lastError), x + 10, y + 100, 0xFFFF9A76);
        if (module != null) {
            drawWrapped(ctx, module.description, x + 10, y + 78, w - 20, 3);
        }
        ctx.drawTextWithShadow(textRenderer, Text.literal("Module Keybind: " + (module == null || module.keybindCode == 0 ? "None" : module.keybindCode) + (awaitingKeybind ? " — press a key (ESC clears)" : " — click to edit")), x + 10, y + 111, awaitingKeybind ? 0xFFFFD080 : 0xFFB9C4D5);
        int lineY = y + 132;
        if (module != null && !module.settings.isEmpty()) {
            List<ModuleSetting<?>> visible = visibleSettings(module);
            int maxRows = Math.max(1, (h - 170) / 22);
            int from = Math.min(settingsScroll, Math.max(0, visible.size() - maxRows));
            int to = Math.min(visible.size(), from + maxRows);
            for (int i = from; i < to; i++) {
                ModuleSetting<?> setting = visible.get(i);
                renderSettingRow(ctx, x, lineY, setting, w);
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
            settingLine(ctx, x, lineY, "/bao waypoint add <name>", w); lineY += 22;
            settingLine(ctx, x, lineY, "/bao waypoint list / remove <name>", w);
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

    private void renderSettingRow(DrawContext ctx, int x, int y, ModuleSetting<?> setting, int width) {
        ctx.fill(x + 7, y - 3, x + width - 7, y + 19, 0xFF242424);
        ctx.drawTextWithShadow(textRenderer, Text.literal(fit(setting.label(), 20)), x + 13, y + 2, 0xFFE2E8F0);
        if (setting.kind() == ModuleSetting.Kind.BOOLEAN) {
            boolean enabled = Boolean.TRUE.equals(setting.value());
            int bx = x + width - 29;
            ctx.fill(bx, y + 1, bx + 14, y + 13, enabled ? GuiTheme.accentColor() : 0xFF555555);
            ctx.drawTextWithShadow(textRenderer, Text.literal(enabled ? "✓" : ""), bx + 3, y + 2, 0xFFFFFFFF);
        } else {
            String value = setting.displayValue();
            int maxChars = Math.max(4, (width - 155) / 6);
            value = fit(value, maxChars);
            int valueX = x + width - 13 - textRenderer.getWidth(value);
            ctx.drawTextWithShadow(textRenderer, Text.literal(value), Math.max(x + 142, valueX), y + 2, 0xFFFFC18A);
        }
        if (setting.numeric()) {
            int sx = x + 138, sw = Math.max(20, width - 150), sy = y + 17;
            ctx.fill(sx, sy, sx + sw, sy + 3, 0xFF414141);
            ctx.fill(sx, sy, sx + (int) (sw * setting.progress()), sy + 3, GuiTheme.accentColor());
        }
    }

    private void settingLine(DrawContext ctx, int x, int y, String text, int width) {
        ctx.fill(x + 7, y - 3, x + width - 7, y + 15, 0xFF242424);
        ctx.drawTextWithShadow(textRenderer, Text.literal(text), x + 13, y + 2, 0xFFE2E8E8);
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
    public boolean mouseClicked(double mouseX,double mouseY,int button) {
        if(selected!=null){
            int[] bounds=settingsBounds();int x=bounds[0],y=bounds[1],w=bounds[2],h=bounds[3];
            if(editingSetting)return super.mouseClicked(mouseX,mouseY,button);
            if(mouseX<x||mouseX>x+w||mouseY<y||mouseY>y+h){selected=null;awaitingKeybind=false;return true;}
            if("__theme__".equals(selected)){
                int line=(int)((mouseY-(y+59))/22),direction=button==0?1:button==1?-1:0;
                if(direction!=0&&line>=0){GuiTheme.cycle(settingsScroll+line,direction);return true;}
                return true;
            }
            ModuleManager.Module keyModule=ModuleManager.find(selected);
            if(button==0&&mouseY>=y+101&&mouseY<y+126&&keyModule!=null){awaitingKeybind=true;return true;}
            if(mouseY<y+129||mouseY>y+h-44)return true;
            int line=(int)((mouseY-(y+129))/22),direction=button==0?1:button==1?-1:0;
            if(direction==0)return true;
            ModuleManager.Module selectedModule=ModuleManager.find(selected);
            if(selectedModule!=null&&!selectedModule.settings.isEmpty()){
                List<ModuleSetting<?>> visible=visibleSettings(selectedModule);
                int index=settingsScroll+line;
                if(index>=0&&index<visible.size()){ModuleSetting<?> setting=visible.get(index);
                    if(setting.numeric()&&mouseX>=x+138){setting.setFromRatio((mouseX-(x+138.0))/Math.max(1,w-150));draggingSettingId=setting.id();}
                    else if(setting.kind()==ModuleSetting.Kind.STRING||setting.kind()==ModuleSetting.Kind.TEXT_AREA||setting.kind()==ModuleSetting.Kind.LIST||setting.kind()==ModuleSetting.Kind.POSITION||setting.kind()==ModuleSetting.Kind.RANGE||setting.kind()==ModuleSetting.Kind.COLOR||setting.kind()==ModuleSetting.Kind.KEYBIND||setting.kind()==ModuleSetting.Kind.ITEM||setting.kind()==ModuleSetting.Kind.BLOCK||setting.kind()==ModuleSetting.Kind.ENTITY){
                        editingSetting=true;editingSettingId=setting.id();searchBeforeEdit=search.getText();search.setText(setting.displayValue());search.setX(x+10);search.setY(y+h-42);search.setWidth(w-20);search.setFocused(true);
                    }else setting.cycle(direction);ConfigManager.save();}
                return true;
            }
            if("AutoTotem".equals(selected))AutoTotem.delayTicks=clamp(AutoTotem.delayTicks+direction,1,40);
            else if("BaseFinder".equals(selected)){if(line==0)BaseFinder.radius=clamp(BaseFinder.radius+direction,1,12);else if(line==1)BaseFinder.minQuartz=clamp(BaseFinder.minQuartz+direction*2,4,128);else if(line==2)BaseFinder.minStorage=clamp(BaseFinder.minStorage+direction,1,20);}
            else if("KillAura".equals(selected)){if(line==0)SimpleFeatures.auraRange=clamp(SimpleFeatures.auraRange+direction,2,6);else if(line==1)SimpleFeatures.auraDelay=clamp(SimpleFeatures.auraDelay+direction,1,30);}
            else if("AutoEat".equals(selected))PlayerFeatures.hungerThreshold=clamp(PlayerFeatures.hungerThreshold+direction,1,20);
            else if("AutoClicker".equals(selected))SimpleFeatures.clickDelayTicks=clamp(SimpleFeatures.clickDelayTicks+direction,1,20);
            else if("Timer".equals(selected))ModuleManager.timerRate=clamp(ModuleManager.timerRate+direction,15,60);
            else if("AimAssist".equals(selected)){if(line==0)ModuleSettings.aimRange=clamp(ModuleSettings.aimRange+direction,2,12);else if(line==1)ModuleSettings.aimStrength=clamp(ModuleSettings.aimStrength+direction,1,50);}
            else if("TriggerBot".equals(selected))ModuleSettings.triggerRange=clamp(ModuleSettings.triggerRange+direction,2,8);
            else if("Speed".equals(selected))ModuleSettings.speedBoost=clamp(ModuleSettings.speedBoost+direction*5,5,80);
            else if("ElytraFly".equals(selected))ModuleSettings.elytraBoost=clamp(ModuleSettings.elytraBoost+direction*5,5,100);
            else if("AutoShield".equals(selected))ModuleSettings.autoShieldRange=clamp(ModuleSettings.autoShieldRange+direction,2,10);
            else if("Zoom".equals(selected))ModuleSettings.zoomDivisor=clamp(ModuleSettings.zoomDivisor+direction,2,8);
            else if("EntityESP".equals(selected)||"ItemESP".equals(selected)||"Tracers".equals(selected)||"TargetESP".equals(selected))ModuleSettings.espRange=clamp(ModuleSettings.espRange+direction*8,8,128);
            else if("ChunkBorders".equals(selected))ModuleSettings.chunkBorderRadius=clamp(ModuleSettings.chunkBorderRadius+direction,0,4);
            else if("DurabilityAlert".equals(selected))ModuleSettings.durabilityPercent=clamp(ModuleSettings.durabilityPercent+direction*5,5,60);
            ConfigManager.save();return true;
        }
        if(mouseY>=TOP&&mouseY<TOP+22&&button==0&&mouseX>=width-150&&mouseX<width-105){MinecraftClient.getInstance().setScreen(new ProfileManagerScreen());return true;}
        if(mouseY>=TOP&&mouseY<TOP+22&&button==0&&mouseX>=width-105&&mouseX<width-70){MinecraftClient.getInstance().setScreen(new HudEditorScreen());return true;}
        if(mouseY>=TOP&&mouseY<TOP+22&&mouseX>=width-70&&button==0){selected="__theme__";settingsScroll=0;return true;}
        if(mouseY<TOP+45)return super.mouseClicked(mouseX,mouseY,button);
        ModuleManager.Category[] categories=ModuleManager.Category.values();
        for(int i=categories.length-1;i>=0;i--){
            ModuleManager.Category category=categories[i];
            GuiLayoutManager.WindowState win=GuiLayoutManager.window(category,i,width,height);
            if(mouseX<win.x||mouseX>=win.x+win.width||mouseY<win.y||mouseY>=win.y+win.height)continue;
            if(button==0&&mouseX>=win.x+win.width-14&&mouseY>=win.y+win.height-14){resizingWindow=category;resizeStartX=(int)mouseX;resizeStartY=(int)mouseY;resizeStartWidth=win.width;resizeStartHeight=win.height;return true;}
            if(mouseY<win.y+HEADER){if(button==0){draggingWindow=category;dragOffsetX=(int)mouseX-win.x;dragOffsetY=(int)mouseY-win.y;}return true;}
            int index=win.scroll+(int)((mouseY-(win.y+HEADER+3))/ROW);
            List<ModuleManager.Module> list=filtered(category);
            if(index<0||index>=list.size())return true;
            ModuleManager.Module module=list.get(index);
            if(button==0){ModuleManager.toggle(module.name);if(module.name.equals("AutoTotem"))AutoTotem.enabled=module.enabled;if(module.name.equals("BaseFinder")){BaseFinder.enabled=module.enabled;if(!module.enabled)BaseFinder.clear();}ConfigManager.save();return true;}
            if(button==1){MinecraftClient.getInstance().setScreen(new ModuleSettingsScreen(module.name,this));return true;}
            return true;
        }
        return super.mouseClicked(mouseX,mouseY,button);
    }

    @Override
    public boolean mouseDragged(double mouseX,double mouseY,int button,double deltaX,double deltaY){
        if(button==0&&draggingWindow!=null){int i=Arrays.asList(ModuleManager.Category.values()).indexOf(draggingWindow);GuiLayoutManager.WindowState win=GuiLayoutManager.window(draggingWindow,i,width,height);win.x=(int)mouseX-dragOffsetX;win.y=(int)mouseY-dragOffsetY;GuiLayoutManager.clamp(win,width,height);return true;}
        if(button==0&&resizingWindow!=null){int i=Arrays.asList(ModuleManager.Category.values()).indexOf(resizingWindow);GuiLayoutManager.WindowState win=GuiLayoutManager.window(resizingWindow,i,width,height);win.width=Math.max(118,Math.min(width-12,resizeStartWidth+(int)mouseX-resizeStartX));win.height=Math.max(100,Math.min(height-60,resizeStartHeight+(int)mouseY-resizeStartY));GuiLayoutManager.clamp(win,width,height);return true;}
        return super.mouseDragged(mouseX,mouseY,button,deltaX,deltaY);
    }

    @Override
    public boolean mouseReleased(double mouseX,double mouseY,int button){
        if(button==0&&(draggingWindow!=null||resizingWindow!=null)){draggingWindow=null;resizingWindow=null;GuiLayoutManager.save();return true;}
        return super.mouseReleased(mouseX,mouseY,button);
    }

    @Override
    public boolean mouseScrolled(double x,double y,double horizontal,double vertical){
        if("__theme__".equals(selected)){settingsScroll=Math.max(0,Math.min(Math.max(0,GuiTheme.settingCount()-Math.max(1,(Math.min(320,height-16)-95)/22)),settingsScroll-(int)Math.signum(vertical)));return true;}
        if(selected!=null){ModuleManager.Module m=ModuleManager.find(selected);if(m!=null&&!m.settings.isEmpty()){int count=(int)visibleSettings(m).size();int maxRows=Math.max(1,(Math.min(320,height-16)-170)/22);settingsScroll=Math.max(0,Math.min(Math.max(0,count-maxRows),settingsScroll-(int)Math.signum(vertical)));}return true;}
        ModuleManager.Category[] categories=ModuleManager.Category.values();
        for(int i=categories.length-1;i>=0;i--){GuiLayoutManager.WindowState win=GuiLayoutManager.window(categories[i],i,width,height);if(x>=win.x&&x<win.x+win.width&&y>=win.y+HEADER&&y<win.y+win.height){int maxRows=Math.max(0,(win.height-HEADER-8)/ROW);int max=Math.max(0,filtered(categories[i]).size()-maxRows);win.scroll=Math.max(0,Math.min(max,win.scroll-(int)Math.signum(vertical)*3));GuiLayoutManager.save();return true;}}
        return super.mouseScrolled(x,y,horizontal,vertical);
    }

    @Override
    public boolean keyPressed(int key, int scan, int modifiers) {
        if(editingSetting){
            if(key==GLFW.GLFW_KEY_ENTER||key==GLFW.GLFW_KEY_KP_ENTER){
                ModuleManager.Module m=ModuleManager.find(selected);
                if(m!=null){ModuleSetting<?> setting=m.setting(editingSettingId);if(setting!=null)setting.acceptInput(search.getText());}
                finishSettingEdit(true);return true;
            }
            if(key==GLFW.GLFW_KEY_ESCAPE){finishSettingEdit(false);return true;}
            return super.keyPressed(key,scan,modifiers);
        }
        if (awaitingKeybind && selected != null) { ModuleManager.Module m=ModuleManager.find(selected); if(m!=null)ModuleKeybindManager.assign(m,(key==GLFW.GLFW_KEY_ESCAPE?0:key)); awaitingKeybind=false; ConfigManager.save(); return true; }
        if (key == GLFW.GLFW_KEY_ESCAPE) {
            if (selected != null) { selected = null; return true; }
            close();
            return true;
        }
        if (key == GLFW.GLFW_KEY_RIGHT_SHIFT) { close(); return true; }
        return super.keyPressed(key, scan, modifiers);
    }

    private void finishSettingEdit(boolean commit){if(commit)ConfigManager.save();editingSetting=false;editingSettingId=null;search.setText(searchBeforeEdit==null?"":searchBeforeEdit);search.setX(searchX);search.setY(searchY);search.setWidth(searchWidth);search.setFocused(false);searchBeforeEdit=null;}
    private static int clamp(int value, int min, int max) {
        return Math.max(min, Math.min(max, value));
    }

    @Override
    public boolean shouldPause() { return false; }
}
