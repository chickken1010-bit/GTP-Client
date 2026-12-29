package dev.gtpclient.gui;

import dev.gtpclient.modules.*;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.TextFieldWidget;
import net.minecraft.text.Text;
import org.lwjgl.glfw.GLFW;
import java.util.*;

/**
 * Compact multi-column ClickGUI based on the classic hacked-client layout:
 * translucent world backdrop, category columns, tiny state toggles and a portrait rail.
 */
public final class GridGuiScreen extends Screen {
    private static final int LEFT=12, TOP=52, BOTTOM=38, COL_W=116, COL_GAP=4, ROW_H=15;
    private static final int PANEL=0xA90A0D16, HEADER=0xE0182031, ROW=0x7D111827;
    private static final int TEXT=0xFFE5EAF4, MUTED=0xFF8D9BB1, ON=0xFF57E6A7, ACCENT=0xFFB78CFF;
    private TextFieldWidget search;
    private int categoryOffset;
    private final int[] moduleScroll=new int[ModuleManager.Category.values().length];
    private String selected;
    private int settingsScroll;

    public GridGuiScreen(){super(Text.literal("BảoPlusClient"));}

    @Override protected void init(){
        int searchWidth=Math.min(190,Math.max(100,width/5));
        search=new TextFieldWidget(textRenderer,width-searchWidth-28,16,searchWidth,18,Text.literal("Search"));
        search.setPlaceholder(Text.literal("Search / all: experimental"));
        addDrawableChild(search);
    }

    private List<ModuleManager.Module> modules(ModuleManager.Category category){
        String q=search==null?"":search.getText().trim().toLowerCase(Locale.ROOT);
        boolean showAll=q.startsWith("all:");if(showAll)q=q.substring(4).trim();
        List<ModuleManager.Module> result=new ArrayList<>();
        for(ModuleManager.Module m:ModuleManager.all())
            if(m.category==category&&(showAll||ModuleManager.isCurated(m.name))&&(q.isEmpty()||m.name.toLowerCase(Locale.ROOT).contains(q)||m.description.toLowerCase(Locale.ROOT).contains(q)))
                result.add(m);
        return result;
    }
    private List<ModuleSetting<?>> visibleSettings(ModuleManager.Module module){
        List<ModuleSetting<?>> out=new ArrayList<>();
        for(ModuleSetting<?> setting:module.settings)collectVisible(out,setting);
        return out;
    }
    private void collectVisible(List<ModuleSetting<?>> out,ModuleSetting<?> setting){
        if(!setting.visible())return;out.add(setting);
        for(ModuleSetting<?> child:setting.children())collectVisible(out,child);
    }
    private int portraitWidth(){return width>=650?142:0;}
    private int columnsStart(){return LEFT;}
    private int availableWidth(){return width-LEFT-LEFT-portraitWidth()-8;}
    private int visibleColumns(){return Math.max(1,availableWidth()/(COL_W+COL_GAP));}
    private List<ModuleManager.Category> displayCategories(){List<ModuleManager.Category> out=new ArrayList<>();for(ModuleManager.Category c:ModuleManager.Category.values())if(!modules(c).isEmpty())out.add(c);return out;}
    private int bodyBottom(){return height-BOTTOM;}

    @Override public void render(DrawContext ctx,int mx,int my,float delta){
        // Keep the game world visible behind the client panel like the reference screenshot.
        ctx.fill(0,0,width,height,0x88000000);
        ctx.fill(LEFT,12,width-LEFT,43,0xC9080C15);
        ctx.fill(LEFT,12,LEFT+3,43,ACCENT);
        ctx.drawTextWithShadow(textRenderer,Text.literal("BAOPLUS CLIENT"),LEFT+11,20,0xFFFFFFFF);
        ctx.drawTextWithShadow(textRenderer,Text.literal("1.21.1  /  "+ModuleManager.all().size()+" MODULES"),LEFT+11,32,MUTED);
        ctx.drawTextWithShadow(textRenderer,Text.literal("‹"),width-220,20,MUTED);
        ctx.drawTextWithShadow(textRenderer,Text.literal("›"),width-205,20,MUTED);
        super.render(ctx,mx,my,delta);

        List<ModuleManager.Category> categories=displayCategories();
        int count=visibleColumns(),colX=columnsStart();
        categoryOffset=Math.max(0,Math.min(categoryOffset,Math.max(0,categories.size()-count)));
        for(int slot=0;slot<count&&categoryOffset+slot<categories.size();slot++){
            ModuleManager.Category category=categories.get(categoryOffset+slot);
            int x=colX+slot*(COL_W+COL_GAP),y=TOP;
            int right=x+COL_W,bottom=bodyBottom();
            ctx.fill(x,y,right,bottom,PANEL);
            ctx.fill(x,y,right,y+19,HEADER);
            ctx.fill(x,y,right,y+1,ACCENT);
            String title=category.name().replace('_',' ');
            ctx.drawTextWithShadow(textRenderer,Text.literal(fit(title,COL_W-26)),x+5,y+6,0xFFFFFFFF);
            ctx.drawTextWithShadow(textRenderer,Text.literal(Integer.toString(modules(category).size())),right-15,y+6,MUTED);
            List<ModuleManager.Module> list=modules(category);
            int listTop=y+22,maxRows=Math.max(1,(bottom-listTop-4)/ROW_H);
            int maxScroll=Math.max(0,list.size()-maxRows);
            int index=category.ordinal();
            moduleScroll[index]=Math.max(0,Math.min(moduleScroll[index],maxScroll));
            int from=moduleScroll[index],to=Math.min(list.size(),from+maxRows);
            for(int i=from;i<to;i++){
                ModuleManager.Module module=list.get(i);
                int rowY=listTop+(i-from)*ROW_H;
                boolean hover=mx>=x+2&&mx<right-2&&my>=rowY&&my<rowY+ROW_H;
                boolean planned=ModuleManager.isRegistryOnly(module.name);
                if(hover)ctx.fill(x+2,rowY,right-2,rowY+ROW_H-1,0xB52A3044);
                else if((i-from)%2==0)ctx.fill(x+2,rowY,right-2,rowY+ROW_H-1,ROW);
                ctx.drawTextWithShadow(textRenderer,Text.literal(fit(module.name,COL_W-31)),x+5,rowY+4,planned?0xFF777F8D:TEXT);
                String state=planned?"·":module.enabled?"●":"○";
                int stateColor=planned?0xFF737B8B:module.enabled?ON:0xFF8994A6;
                ctx.drawTextWithShadow(textRenderer,Text.literal(state),right-13,rowY+4,stateColor);
                if(module.name.equals(selected))ctx.fill(x+2,rowY,right-2,rowY+1,ACCENT);
            }
            if(list.size()>maxRows){
                ctx.fill(right-3,listTop,right-2,bottom-3,0x664A5266);
                int thumb=Math.max(8,(bottom-listTop-4)*maxRows/list.size());
                int ty=listTop+(bottom-listTop-4-thumb)*from/Math.max(1,maxScroll);
                ctx.fill(right-3,ty,right-2,ty+thumb,0xFFB78CFF);
            }
        }

        int pw=portraitWidth();
        if(pw>0){
            int px=width-pw-LEFT+3,py=TOP;
            ctx.fill(px,py,px+pw-3,bodyBottom(),0xB90A0D18);
            ctx.fill(px,py,px+pw-3,py+19,HEADER);
            ctx.fill(px,py,px+pw-3,py+1,0xFFFF83C8);
            ctx.drawTextWithShadow(textRenderer,Text.literal("COMPANION"),px+7,py+6,0xFFFFC5E4);
            int iw=pw-19,ih=Math.min(bodyBottom()-py-78,(int)(iw*1.78));
            ih=Math.max(90,ih);
            AnimePortraitRenderer.render(ctx,px+8,py+26,iw,ih);
            ctx.drawCenteredTextWithShadow(textRenderer,Text.literal("LUNA"),px+pw/2-2,py+31+ih,0xFFFFB6DA);
            ctx.drawCenteredTextWithShadow(textRenderer,Text.literal("ANIME COMPANION"),px+pw/2-2,py+44+ih,MUTED);
            ctx.drawCenteredTextWithShadow(textRenderer,Text.literal("RIGHT CLICK MODULE"),px+pw/2-2,bodyBottom()-25,MUTED);
            ctx.drawCenteredTextWithShadow(textRenderer,Text.literal("FOR SETTINGS"),px+pw/2-2,bodyBottom()-14,MUTED);
        }
        ctx.fill(LEFT,height-27,width-LEFT,height-12,0xA9080C15);
        ctx.drawTextWithShadow(textRenderer,Text.literal("LEFT CLICK: TOGGLE     RIGHT CLICK: SETTINGS     SCROLL: COLUMN     SHIFT+SCROLL: CATEGORIES     ESC: CLOSE"),LEFT+6,height-23,MUTED);
        if(selected!=null)renderSettings(ctx);
    }

    private String fit(String value,int maxPixels){
        if(textRenderer.getWidth(value)<=maxPixels)return value;
        String out=value;
        while(!out.isEmpty()&&textRenderer.getWidth(out+"…")>maxPixels)out=out.substring(0,out.length()-1);
        return out+"…";
    }

    private void renderSettings(DrawContext ctx){
        ModuleManager.Module module=ModuleManager.find(selected);
        if(module==null){selected=null;return;}
        int w=Math.min(330,width-30),h=Math.min(310,height-40),x=(width-w)/2,y=(height-h)/2;
        ctx.fill(0,0,width,height,0x99000000);
        ctx.fill(x-2,y-2,x+w+2,y+h+2,0xFF05070D);
        ctx.fill(x,y,x+w,y+h,0xFF101725);
        ctx.fill(x,y,x+w,y+24,0xFF25213A);
        ctx.fill(x,y,x+3,y+24,ACCENT);
        ctx.drawTextWithShadow(textRenderer,Text.literal(module.name+" SETTINGS"),x+9,y+8,TEXT);
        int bx=x+w-69;
        ctx.fill(bx,y+4,x+w-5,y+20,module.enabled?0xFF15583F:0xFF343C4C);
        ctx.drawTextWithShadow(textRenderer,Text.literal(module.enabled?"ON":"OFF"),bx+21,y+9,module.enabled?ON:TEXT);
        ctx.drawTextWithShadow(textRenderer,Text.literal(module.description),x+9,y+34,0xFFB7C2D4);
        List<ModuleSetting<?>> settings=visibleSettings(module);
        int maxRows=Math.max(1,(h-84)/28),from=Math.min(settingsScroll,Math.max(0,settings.size()-maxRows));
        for(int i=from;i<Math.min(settings.size(),from+maxRows);i++){
            ModuleSetting<?> setting=settings.get(i);int sy=y+55+(i-from)*28;
            ctx.fill(x+7,sy,x+w-7,sy+24,0xFF1A2638);
            ctx.drawTextWithShadow(textRenderer,Text.literal(setting.label()),x+13,sy+8,TEXT);
            ctx.drawTextWithShadow(textRenderer,Text.literal(setting.displayValue()),x+w-112,sy+8,0xFF9EE8FF);
            if(setting.numeric()){
                int sx=x+13,sw=w-26;ctx.fill(sx,sy+20,sx+sw,sy+22,0xFF48566C);
                ctx.fill(sx,sy+20,sx+(int)(sw*setting.progress()),sy+22,ACCENT);
            }
        }
        ctx.drawTextWithShadow(textRenderer,Text.literal("CLICK SETTING TO CHANGE  •  ESC / RIGHT CLICK: BACK"),x+9,y+h-13,MUTED);
    }

    @Override public boolean mouseClicked(double mx,double my,int button){
        if(my>=12&&my<=43&&mx>=width-226&&mx<=width-194){
            if(mx<width-210)categoryOffset=Math.max(0,categoryOffset-1);
            else categoryOffset=Math.min(Math.max(0,displayCategories().size()-visibleColumns()),categoryOffset+1);
            return true;
        }
        if(my>=12&&my<=43&&search!=null&&mx>=search.getX()&&mx<=search.getX()+search.getWidth())
            return super.mouseClicked(mx,my,button);
        if(selected!=null){
            int w=Math.min(330,width-30),h=Math.min(310,height-40),x=(width-w)/2,y=(height-h)/2;
            if(button==1||mx<x||mx>x+w||my<y||my>y+h){selected=null;return true;}
            ModuleManager.Module module=ModuleManager.find(selected);if(module==null){selected=null;return true;}
            if(my>=y+3&&my<y+23&&mx>=x+w-75){ModuleManager.toggle(module.name);ConfigManager.save();return true;}
            List<ModuleSetting<?>> settings=visibleSettings(module);
            int maxRows=Math.max(1,(h-84)/28),from=Math.min(settingsScroll,Math.max(0,settings.size()-maxRows));
            int index=from+(int)((my-(y+55))/28);
            if(my>=y+55&&index>=from&&index<Math.min(settings.size(),from+maxRows)){
                ModuleSetting<?> setting=settings.get(index);
                if(setting.numeric())setting.setFromRatio((mx-(x+13))/(double)Math.max(1,w-26));
                else setting.cycle(button==1?-1:1);
                ConfigManager.save();return true;
            }
            return true;
        }
        if(my<TOP||my>=bodyBottom())return super.mouseClicked(mx,my,button);
        int slot=(int)((mx-columnsStart())/(double)(COL_W+COL_GAP));
        if(slot<0||slot>=visibleColumns())return super.mouseClicked(mx,my,button);
        List<ModuleManager.Category> categories=displayCategories();int ci=categoryOffset+slot;if(ci>=categories.size())return true;
        ModuleManager.Category category=categories.get(ci);
        int listTop=TOP+22;
        if(my<listTop)return true;
        int row=(int)((my-listTop)/ROW_H)+moduleScroll[category.ordinal()];
        List<ModuleManager.Module> list=modules(category);
        if(row<0||row>=list.size())return true;
        ModuleManager.Module module=list.get(row);
        if(button==1){selected=module.name;settingsScroll=0;}
        else{ModuleManager.toggle(module.name);ConfigManager.save();}
        return true;
    }

    @Override public boolean mouseScrolled(double mx,double my,double horizontal,double vertical){
        if(selected!=null){
            ModuleManager.Module module=ModuleManager.find(selected);
            if(module!=null){int max=Math.max(0,visibleSettings(module).size()-Math.max(1,(Math.min(310,height-40)-84)/28));settingsScroll=Math.max(0,Math.min(max,settingsScroll-(int)Math.signum(vertical)));}
            return true;
        }
        if((horizontal!=0)||((org.lwjgl.glfw.GLFW.glfwGetKey(net.minecraft.client.MinecraftClient.getInstance().getWindow().getHandle(),GLFW.GLFW_KEY_LEFT_SHIFT)==GLFW.GLFW_PRESS||org.lwjgl.glfw.GLFW.glfwGetKey(net.minecraft.client.MinecraftClient.getInstance().getWindow().getHandle(),GLFW.GLFW_KEY_RIGHT_SHIFT)==GLFW.GLFW_PRESS)&&vertical!=0)){
            categoryOffset=Math.max(0,Math.min(Math.max(0,displayCategories().size()-visibleColumns()),categoryOffset-(int)Math.signum(horizontal!=0?horizontal:vertical)));
            return true;
        }
        if(my>=TOP&&my<bodyBottom()){
            int slot=(int)((mx-columnsStart())/(double)(COL_W+COL_GAP));
            List<ModuleManager.Category> categories=displayCategories();int ci=categoryOffset+slot;
            if(slot>=0&&slot<visibleColumns()&&ci<categories.size()){
                ModuleManager.Category category=categories.get(ci);
                int max=Math.max(0,modules(category).size()-Math.max(1,(bodyBottom()-TOP-26)/ROW_H));
                moduleScroll[category.ordinal()]=Math.max(0,Math.min(max,moduleScroll[category.ordinal()]-(int)Math.signum(vertical)));
                return true;
            }
        }
        return true;
    }

    @Override public boolean keyPressed(int key,int scan,int modifiers){
        if(key==GLFW.GLFW_KEY_ESCAPE){if(selected!=null){selected=null;return true;}close();return true;}
        
        return super.keyPressed(key,scan,modifiers);
    }
    @Override public boolean shouldPause(){return false;}
}
