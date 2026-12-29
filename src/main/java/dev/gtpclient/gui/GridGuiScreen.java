package dev.gtpclient.gui;

import dev.gtpclient.modules.*;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.TextFieldWidget;
import net.minecraft.text.Text;
import org.lwjgl.glfw.GLFW;
import java.util.*;
import java.util.stream.Collectors;

/** Dense card-grid ClickGUI matching the requested dashboard sketch. */
public final class GridGuiScreen extends Screen {
    private static final int PAD=18, HEADER=25, TILE_H=43, GAP=7;
    private TextFieldWidget search;
    private int categoryIndex=-1, scroll;
    private String selected;
    private static final int[] PALETTE={0xFF101722,0xFF172231,0xFF202D3D,0xFF27364A};
    public GridGuiScreen(){super(Text.literal("BảoPlusClient"));}
    @Override protected void init(){
        search=new TextFieldWidget(textRenderer, PAD+8, 52, Math.min(220,width/3), 18, Text.literal("Search"));
        search.setPlaceholder(Text.literal("Search modules..."));
        addDrawableChild(search);
    }
    private List<ModuleManager.Module> modules(){
        String q=search==null?"":search.getText().trim().toLowerCase(Locale.ROOT);
        return ModuleManager.all().stream()
            .filter(m->categoryIndex<0||m.category.ordinal()==categoryIndex)
            .filter(m->q.isEmpty()||m.name.toLowerCase(Locale.ROOT).contains(q)||m.description.toLowerCase(Locale.ROOT).contains(q))
            .collect(Collectors.toList());
    }
    @Override public void render(DrawContext ctx,int mx,int my,float delta){
        ctx.fill(0,0,width,height,0xE9090E16);
        int x=PAD,y=20,w=width-PAD*2,h=height-40;
        ctx.fill(x,y,x+w,y+h,0xFF0E1520);
        ctx.fill(x,y,x+w,y+HEADER,0xFF26374D);
        ctx.drawTextWithShadow(textRenderer,Text.literal("BAOPLUS CLIENT  /  MODULE MATRIX"),x+10,y+8,0xFFFFFFFF);
        ctx.drawTextWithShadow(textRenderer,Text.literal("1.21.1  •  "+ModuleManager.all().size()+" MODULES"),x+w-155,y+8,0xFFB9C9DC);
        ctx.fill(x+1,y+HEADER,x+w-1,y+HEADER+25,0xFF141F2D);
        String[] tabs={"ALL","COMBAT","MOVEMENT","PLAYER","RENDER","WORLD","EXPLOIT","MISC","AUTOMATION","HUD","UTILITY"};
        int tx=x+8;
        for(int i=0;i<tabs.length;i++){
            int tw=textRenderer.getWidth(tabs[i])+14;
            int color=(i==0?categoryIndex<0:categoryIndex==i-1)?0xFF42658B:0xFF202D3D;
            ctx.fill(tx,y+HEADER+4,tx+tw,y+HEADER+21,color);
            ctx.drawTextWithShadow(textRenderer,Text.literal(tabs[i]),tx+7,y+HEADER+9,0xFFEAF1FA);
            tx+=tw+4;
            if(tx>x+w-75)break;
        }
        super.render(ctx,mx,my,delta);
        int top=y+HEADER+31, bottom=y+h-18;
        int gridW=Math.max(150,w-142);
        List<ModuleManager.Module> list=modules();
        int cols=Math.max(1,Math.min(6,(gridW-24)/(150+GAP)));
        int tileW=(gridW-24-(cols-1)*GAP)/cols;
        int portraitX=x+w-116,portraitY=top+12;
        ctx.fill(portraitX-9,portraitY-18,portraitX+103,portraitY+160,0xFF172333);
        ctx.drawTextWithShadow(textRenderer,Text.literal("YOUR COMPANION"),portraitX-1,portraitY-10,0xFFB9C9DC);
        GirlPortraitRenderer.render(ctx,portraitX+4,portraitY+5,5);
        ctx.drawTextWithShadow(textRenderer,Text.literal("GUI MASCOT"),portraitX+8,portraitY+145,0xFFFFB7D4);
        ctx.drawTextWithShadow(textRenderer,Text.literal("LUNA  /  v1"),portraitX+17,portraitY+158,0xFF9EADC1);
        int rows=Math.max(1,(bottom-top)/(TILE_H+GAP));
        int maxScroll=Math.max(0,(int)Math.ceil(list.size()/(double)cols)-rows);
        scroll=Math.max(0,Math.min(scroll,maxScroll));
        for(int i=scroll*cols;i<Math.min(list.size(),(scroll+rows)*cols);i++){
            ModuleManager.Module m=list.get(i);
            int col=i%cols,row=i/cols-scroll;
            int cx=x+12+col*(tileW+GAP),cy=top+row*(TILE_H+GAP);
            boolean hover=mx>=cx&&mx<cx+tileW&&my>=cy&&my<cy+TILE_H;
            int bg=m.enabled?0xFF1C493C:hover?0xFF30445B:PALETTE[1];
            ctx.fill(cx,cy,cx+tileW,cy+TILE_H,bg);
            ctx.fill(cx,cy,cx+3,cy+TILE_H,m.enabled?0xFF55E0A0:0xFF52657D);
            ctx.drawTextWithShadow(textRenderer,Text.literal(fit(m.name,tileW/6-3)),cx+9,cy+8,0xFFFFFFFF);
            ctx.drawTextWithShadow(textRenderer,Text.literal(m.enabled?"ON":"OFF"),cx+tileW-28,cy+8,m.enabled?0xFF76F0A6:0xFF9AA8BA);
            ctx.drawTextWithShadow(textRenderer,Text.literal(m.category.name()),cx+9,cy+25,0xFF9EADC1);
        }
        ctx.drawTextWithShadow(textRenderer,Text.literal("LMB: toggle  •  RMB: details  •  Scroll: grid  •  ESC: close"),x+9,y+h-11,0xFF9EADC1);
        if(selected!=null)renderDetails(ctx);
    }
    private String fit(String s,int n){return s.length()<=n?s:s.substring(0,Math.max(1,n-1))+"…";}
    private void renderDetails(DrawContext ctx){
        ModuleManager.Module m=ModuleManager.find(selected);if(m==null){selected=null;return;}
        int w=Math.min(360,width-36),h=Math.min(260,height-60),x=(width-w)/2,y=(height-h)/2;
        ctx.fill(x-3,y-3,x+w+3,y+h+3,0xCC000000);ctx.fill(x,y,x+w,y+h,0xFF172333);ctx.fill(x,y,x+w,y+25,0xFF34577C);
        ctx.drawTextWithShadow(textRenderer,Text.literal(m.name+"  /  "+(m.enabled?"ENABLED":"DISABLED")),x+10,y+9,0xFFFFFFFF);
        ctx.drawTextWithShadow(textRenderer,Text.literal(m.category.name()),x+10,y+40,0xFF83B8E8);
        drawWrapped(ctx,m.description,x+10,y+62,w-20,4);
        int yy=y+120;
        for(ModuleSetting<?> s:m.settings){if(yy>y+h-28)break;if(s.visible()){ctx.fill(x+8,yy-3,x+w-8,yy+16,0xFF253448);ctx.drawTextWithShadow(textRenderer,Text.literal(s.label()+": "+s.displayValue()),x+14,yy+2,0xFFE2EAF4);yy+=21;}}
        ctx.drawTextWithShadow(textRenderer,Text.literal("LMB/RMB: change setting  •  Header: toggle  •  ESC: back"),x+10,y+h-15,0xFF9EADC1);
    }
    private void drawWrapped(DrawContext ctx,String value,int x,int y,int max,int maxLines){
        StringBuilder line=new StringBuilder();int row=0;
        for(String word:value.split("\\s+")){String next=line.isEmpty()?word:line+" "+word;if(textRenderer.getWidth(next)>max&&!line.isEmpty()){ctx.drawTextWithShadow(textRenderer,Text.literal(line.toString()),x,y+row*11,0xFFCBD6E4);if(++row>=maxLines)return;line.setLength(0);}if(!line.isEmpty())line.append(' ');line.append(word);}
        if(!line.isEmpty()&&row<maxLines)ctx.drawTextWithShadow(textRenderer,Text.literal(line.toString()),x,y+row*11,0xFFCBD6E4);
    }
    @Override public boolean mouseClicked(double mx,double my,int button){
        if(selected!=null){
            ModuleManager.Module detail=ModuleManager.find(selected);
            if(detail!=null){
                int panelW=Math.min(360,width-36),panelH=Math.min(260,height-60),panelX=(width-panelW)/2,panelY=(height-panelH)/2;
                int rowY=panelY+120;
                for(ModuleSetting<?> setting:detail.settings){
                    if(!setting.visible())continue;
                    if(rowY>panelY+panelH-28)break;
                    if(mx>=panelX+8&&mx<panelX+panelW-8&&my>=rowY-3&&my<rowY+16){
                        if(button==0)setting.cycle(1);
                        else if(button==1)setting.cycle(-1);
                        ConfigManager.save();
                        return true;
                    }
                    rowY+=21;
                }
                if(button==0&&mx>=panelX&&mx<=panelX+panelW&&my>=panelY&&my<panelY+28){ModuleManager.toggle(selected);ConfigManager.save();return true;}
            }
            selected=null;return true;
        }
        int x=PAD,y=20,w=width-PAD*2;
        if(my>=y+HEADER&&my<y+HEADER+25){String[] tabs={"ALL","COMBAT","MOVEMENT","PLAYER","RENDER","WORLD","EXPLOIT","MISC","AUTOMATION","HUD","UTILITY"};int tx=x+8;for(int i=0;i<tabs.length;i++){int tw=textRenderer.getWidth(tabs[i])+14;if(mx>=tx&&mx<tx+tw){categoryIndex=i-1;scroll=0;return true;}tx+=tw+4;if(tx>x+w-75)break;}}
        int top=y+HEADER+31,bottom=y+height-40,listW=Math.max(150,w-142),cols=Math.max(1,Math.min(6,(listW-24)/(150+GAP))),tileW=(listW-24-(cols-1)*GAP)/cols;
        List<ModuleManager.Module> list=modules();int rows=Math.max(1,(bottom-top)/(TILE_H+GAP));
        for(int i=scroll*cols;i<Math.min(list.size(),(scroll+rows)*cols);i++){int col=i%cols,row=i/cols-scroll,cx=x+12+col*(tileW+GAP),cy=top+row*(TILE_H+GAP);if(mx>=cx&&mx<cx+tileW&&my>=cy&&my<cy+TILE_H){ModuleManager.Module m=list.get(i);if(button==1)selected=m.name;else if(button==0){ModuleManager.toggle(m.name);ConfigManager.save();}return true;}}
        return super.mouseClicked(mx,my,button);
    }
    @Override public boolean mouseScrolled(double x,double y,double horizontal,double vertical){scroll=Math.max(0,scroll-(int)Math.signum(vertical));return true;}
    @Override public boolean keyPressed(int key,int scan,int modifiers){if(key==GLFW.GLFW_KEY_ESCAPE){if(selected!=null){selected=null;return true;}close();return true;}return super.keyPressed(key,scan,modifiers);}
    @Override public boolean shouldPause(){return false;}
}