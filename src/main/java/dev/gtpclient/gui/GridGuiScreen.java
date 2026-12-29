package dev.gtpclient.gui;

import dev.gtpclient.modules.*;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.TextFieldWidget;
import net.minecraft.text.Text;
import org.lwjgl.glfw.GLFW;
import java.util.*;
import java.util.stream.Collectors;

/** Responsive, touch-friendly module dashboard with editable settings. */
public final class GridGuiScreen extends Screen {
    private static final int PAD=14, TILE_H=42, GAP=7;
    private static final int BG=0xF5081020, PANEL=0xFF111D31, PANEL_ALT=0xFF192943;
    private static final int CYAN=0xFF42D9F5, PURPLE=0xFF9B7BFF, MUTED=0xFF9CB0CC;
    private TextFieldWidget search;
    private int categoryIndex=-1, scroll, categoryScroll, detailScroll;
    private String selected;

    public GridGuiScreen(){super(Text.literal("BảoPlusClient"));}

    @Override protected void init(){
        int fieldWidth=Math.min(300,Math.max(130,width-2*PAD-20));
        search=new TextFieldWidget(textRenderer,PAD+8,53,fieldWidth,19,Text.literal("Search"));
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
    private List<ModuleSetting<?>> visibleSettings(ModuleManager.Module module){
        List<ModuleSetting<?>> result=new ArrayList<>();
        for(ModuleSetting<?> setting:module.settings)collectVisible(result,setting);
        return result;
    }
    private void collectVisible(List<ModuleSetting<?>> out,ModuleSetting<?> setting){
        if(!setting.visible())return;out.add(setting);
        for(ModuleSetting<?> child:setting.children())collectVisible(out,child);
    }
    private int tabsY(){return 79;}
    private int gridTop(){return 107;}
    private boolean showPortrait(){return width>=760;}

    @Override public void render(DrawContext ctx,int mx,int my,float delta){
        ctx.fill(0,0,width,height,BG);
        int x=PAD,y=12,w=width-PAD*2;
        ctx.fill(x,y,x+w,y+31,0xFF1A2A46);
        ctx.fill(x,y,x+4,y+31,CYAN);
        ctx.drawTextWithShadow(textRenderer,Text.literal("BẢOPLUS  /  CLIENT"),x+13,y+7,0xFFFFFFFF);
        ctx.drawTextWithShadow(textRenderer,Text.literal("FABRIC 1.21.1  •  "+ModuleManager.all().size()+" MODULES"),x+w-170,y+8,0xFFB9C9E4);
        ctx.fill(x+5,48,x+w-5,73,PANEL);
        ctx.drawTextWithShadow(textRenderer,Text.literal("⌕"),x+12,59,CYAN);
        super.render(ctx,mx,my,delta);

        String[] tabs={"ALL","COMBAT","MOVEMENT","PLAYER","RENDER","WORLD","EXPLOIT","MISC","AUTOMATION","HUD","UTILITY"};
        int tx=x+5, tabY=tabsY();
        for(int i=categoryScroll;i<tabs.length;i++){
            int tw=textRenderer.getWidth(tabs[i])+18;
            if(tx+tw>x+w-5)break;
            boolean active=(i==0?categoryIndex<0:categoryIndex==i-1);
            ctx.fill(tx,tabY,tx+tw,tabY+20,active?0xFF315B7D:PANEL_ALT);
            if(active)ctx.fill(tx,tabY+18,tx+tw,tabY+20,CYAN);
            ctx.drawTextWithShadow(textRenderer,Text.literal(tabs[i]),tx+9,tabY+6,active?0xFFFFFFFF:MUTED);
            tx+=tw+4;
        }

        int bottom=height-25;
        int gridW=showPortrait()?w-150:w-10;
        int cols=Math.max(1,Math.min(width<520?2:6,(gridW-18)/(150+GAP)));
        int tileW=Math.max(110,(gridW-18-(cols-1)*GAP)/cols);
        List<ModuleManager.Module> list=modules();
        int rows=Math.max(1,(bottom-gridTop())/(TILE_H+GAP));
        int maxScroll=Math.max(0,(int)Math.ceil(list.size()/(double)cols)-rows);
        scroll=Math.max(0,Math.min(scroll,maxScroll));
        for(int i=scroll*cols;i<Math.min(list.size(),(scroll+rows)*cols);i++){
            ModuleManager.Module m=list.get(i);
            int col=i%cols,row=i/cols-scroll,cx=x+7+col*(tileW+GAP),cy=gridTop()+row*(TILE_H+GAP);
            boolean hover=mx>=cx&&mx<cx+tileW&&my>=cy&&my<cy+TILE_H;
            boolean planned=ModuleManager.isRegistryOnly(m.name);
            ctx.fill(cx,cy,cx+tileW,cy+TILE_H,planned?0xFF252B37:m.enabled?0xFF153D3A:hover?0xFF263D5B:PANEL);
            ctx.fill(cx,cy,cx+3,cy+TILE_H,planned?0xFF697386:m.enabled?0xFF45E0B0:0xFF405A7B);
            ctx.drawTextWithShadow(textRenderer,Text.literal(fit(m.name,Math.max(8,(tileW-48)/6))),cx+10,cy+8,0xFFF4F7FF);
            ctx.drawTextWithShadow(textRenderer,Text.literal(planned?"SOON":m.enabled?"ON":"OFF"),cx+tileW-(planned?40:29),cy+8,planned?0xFFFFC27A:m.enabled?0xFF6FFFC4:0xFF8497B3);
            ctx.drawTextWithShadow(textRenderer,Text.literal(m.category.name()),cx+10,cy+25,0xFF9DB4D2);
            if(!m.settings.isEmpty())ctx.fill(cx+tileW-7,cy+25,cx+tileW-4,cy+28,PURPLE);
        }

        if(showPortrait()){
            int px=x+w-126,py=gridTop()+10;
            ctx.fill(px-8,py-10,px+112,py+184,0xFF17243A);
            ctx.fill(px-8,py-10,px+112,py-8,PURPLE);
            ctx.drawTextWithShadow(textRenderer,Text.literal("COMPANION"),px+15,py-2,MUTED);
            GirlPortraitRenderer.render(ctx,px+16,py+19,4);
            ctx.drawTextWithShadow(textRenderer,Text.literal("LUNA"),px+43,py+158,0xFFFFB7D4);
            ctx.drawTextWithShadow(textRenderer,Text.literal("BETA / 01"),px+34,py+172,MUTED);
        }
        ctx.drawTextWithShadow(textRenderer,Text.literal("LMB: toggle  •  RMB: settings  •  Scroll: modules  •  ESC: close"),x+7,height-14,MUTED);
        if(selected!=null)renderDetails(ctx);
    }

    private String fit(String s,int n){return s.length()<=n?s:s.substring(0,Math.max(1,n-1))+"…";}
    private void renderDetails(DrawContext ctx){
        ModuleManager.Module m=ModuleManager.find(selected);if(m==null){selected=null;return;}
        int w=Math.min(390,width-28),h=Math.min(330,height-36),x=(width-w)/2,y=(height-h)/2;
        ctx.fill(0,0,width,height,0x99030A14);
        ctx.fill(x-3,y-3,x+w+3,y+h+3,0xCC050B15);
        ctx.fill(x,y,x+w,y+h,PANEL);
        ctx.fill(x,y,x+w,y+31,0xFF263D62);
        ctx.fill(x,y,x+4,y+31,CYAN);
        boolean planned=ModuleManager.isRegistryOnly(m.name);
        ctx.drawTextWithShadow(textRenderer,Text.literal(m.name+"  /  SETTINGS"),x+12,y+10,0xFFFFFFFF);
        int bx=x+w-83;
        ctx.fill(bx,y+6,x+w-8,y+25,planned?0xFF5B4933:m.enabled?0xFF155A4A:0xFF34435B);
        ctx.drawTextWithShadow(textRenderer,Text.literal(planned?"SOON":m.enabled?"● ON":"○ OFF"),bx+9,y+13,planned?0xFFFFC27A:m.enabled?0xFF75FFD0:0xFFD2DCEC);
        ctx.drawTextWithShadow(textRenderer,Text.literal(m.description),x+12,y+43,0xFFB8C8DF);
        List<ModuleSetting<?>> settings=visibleSettings(m);
        int maxRows=Math.max(1,(h-105)/34);
        int from=Math.min(detailScroll,Math.max(0,settings.size()-maxRows));
        int to=Math.min(settings.size(),from+maxRows);
        int yy=y+67;
        for(int i=from;i<to;i++){
            ModuleSetting<?> s=settings.get(i);
            ctx.fill(x+9,yy,x+w-9,yy+29,0xFF1B2A41);
            ctx.drawTextWithShadow(textRenderer,Text.literal(s.label()),x+16,yy+5,0xFFE8F1FF);
            ctx.drawTextWithShadow(textRenderer,Text.literal(s.displayValue()),x+w-120,yy+5,CYAN);
            if(s.numeric()){
                int sx=x+16,sw=w-32;
                ctx.fill(sx,yy+22,sx+sw,yy+25,0xFF40516B);
                ctx.fill(sx,yy+22,sx+(int)(sw*s.progress()),yy+25,PURPLE);
            }
            yy+=34;
        }
        ctx.drawTextWithShadow(textRenderer,Text.literal("Tap a setting to change it • Scroll settings • RMB / ESC: back"),x+12,y+h-14,MUTED);
    }

    @Override public boolean mouseClicked(double mx,double my,int button){
        if(selected!=null){
            int w=Math.min(390,width-28),h=Math.min(330,height-36),x=(width-w)/2,y=(height-h)/2;
            if(mx<x||mx>x+w||my<y||my>y+h||button==1){selected=null;return true;}
            ModuleManager.Module m=ModuleManager.find(selected);if(m==null){selected=null;return true;}
            if(my>=y+4&&my<y+31&&mx>=x+w-90){ModuleManager.toggle(m.name);ConfigManager.save();return true;}
            List<ModuleSetting<?>> settings=visibleSettings(m);
            int maxRows=Math.max(1,(h-105)/34),from=Math.min(detailScroll,Math.max(0,settings.size()-maxRows));
            int index=from+(int)((my-(y+67))/34);
            if(index>=from&&index<Math.min(settings.size(),from+maxRows)&&my>=y+67){
                ModuleSetting<?> s=settings.get(index);
                if(s.numeric()){
                    double ratio=(mx-(x+16))/(double)Math.max(1,w-32);
                    s.setFromRatio(ratio);
                }else s.cycle(button==1?-1:1);
                ConfigManager.save();return true;
            }
            return true;
        }
        int x=PAD,y=12,w=width-PAD*2;
        if(my>=tabsY()&&my<tabsY()+22){
            String[] tabs={"ALL","COMBAT","MOVEMENT","PLAYER","RENDER","WORLD","EXPLOIT","MISC","AUTOMATION","HUD","UTILITY"};
            int tx=x+5;
            for(int i=categoryScroll;i<tabs.length;i++){
                int tw=textRenderer.getWidth(tabs[i])+18;
                if(tx+tw>x+w-5)break;
                if(mx>=tx&&mx<tx+tw){categoryIndex=i==0?-1:i-1;scroll=0;return true;}
                tx+=tw+4;
            }
            return true;
        }
        int bottom=height-25,gridW=showPortrait()?w-150:w-10;
        int cols=Math.max(1,Math.min(width<520?2:6,(gridW-18)/(150+GAP)));
        int tileW=Math.max(110,(gridW-18-(cols-1)*GAP)/cols);
        List<ModuleManager.Module> list=modules();
        int rows=Math.max(1,(bottom-gridTop())/(TILE_H+GAP));
        for(int i=scroll*cols;i<Math.min(list.size(),(scroll+rows)*cols);i++){
            int col=i%cols,row=i/cols-scroll,cx=x+7+col*(tileW+GAP),cy=gridTop()+row*(TILE_H+GAP);
            if(mx>=cx&&mx<cx+tileW&&my>=cy&&my<cy+TILE_H){
                ModuleManager.Module m=list.get(i);
                if(button==1){selected=m.name;detailScroll=0;}else{ModuleManager.toggle(m.name);ConfigManager.save();}
                return true;
            }
        }
        return super.mouseClicked(mx,my,button);
    }

    @Override public boolean mouseScrolled(double x,double y,double horizontal,double vertical){
        if(selected!=null){ModuleManager.Module m=ModuleManager.find(selected);if(m!=null){int max=Math.max(0,visibleSettings(m).size()-Math.max(1,(Math.min(330,height-36)-105)/34));detailScroll=Math.max(0,Math.min(max,detailScroll-(int)Math.signum(vertical)));}return true;}
        if(y>=tabsY()&&y<tabsY()+22){categoryScroll=Math.max(0,Math.min(6,categoryScroll-(int)Math.signum(vertical)));return true;}
        scroll=Math.max(0,scroll-(int)Math.signum(vertical));return true;
    }
    @Override public boolean keyPressed(int key,int scan,int modifiers){
        if(key==GLFW.GLFW_KEY_ESCAPE){if(selected!=null){selected=null;return true;}close();return true;}
        return super.keyPressed(key,scan,modifiers);
    }
    @Override public boolean shouldPause(){return false;}
}
