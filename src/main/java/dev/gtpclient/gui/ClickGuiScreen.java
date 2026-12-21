package dev.gtpclient.gui;

import dev.gtpclient.modules.AutoTotem;
import dev.gtpclient.modules.BaseFinder;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.text.Text;

public final class ClickGuiScreen extends Screen {
    private static final int LEFT=20, TOP=30, WIDTH=190, ROW=24;
    public ClickGuiScreen() { super(Text.literal("GTP Client")); }
    @Override public void render(DrawContext context,int mouseX,int mouseY,float delta) {
        renderBackground(context,mouseX,mouseY,delta);
        context.fill(LEFT,TOP,LEFT+WIDTH,TOP+104,0xE8202028);
        context.drawTextWithShadow(textRenderer,Text.literal("GTP Client 0.1.0"),LEFT+8,TOP+7,0xFFFFFFFF);
        drawModule(context,0,"AutoTotem",AutoTotem.enabled);
        drawModule(context,1,"BaseFinder",BaseFinder.enabled);
        context.drawTextWithShadow(textRenderer,Text.literal("Right Shift: close"),LEFT+8,TOP+82,0xFFAAAAAA);
        super.render(context,mouseX,mouseY,delta);
    }
    private void drawModule(DrawContext c,int i,String name,boolean enabled) {
        int y=TOP+27+i*ROW;
        c.drawTextWithShadow(textRenderer,Text.literal((enabled?"[ON] ":"[OFF] ")+name),LEFT+8,y,enabled?0xFF55FF55:0xFFFF7777);
    }
    @Override public boolean mouseClicked(double x,double y,int button) {
        if(button==0 && x>=LEFT && x<=LEFT+WIDTH) {
            int first=TOP+27;
            if(y>=first && y<first+ROW) AutoTotem.enabled=!AutoTotem.enabled;
            else if(y>=first+ROW && y<first+ROW*2) BaseFinder.enabled=!BaseFinder.enabled;
        }
        return super.mouseClicked(x,y,button);
    }
    @Override public boolean shouldPause() { return false; }
}
