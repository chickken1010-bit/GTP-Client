package dev.gtpclient.gui;

import dev.gtpclient.modules.*;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.TextFieldWidget;
import net.minecraft.text.Text;
import org.lwjgl.glfw.GLFW;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/**
 * Original Meteor-inspired ClickGUI: category rail, module browser and live settings panel.
 * No Meteor source, assets, branding or runtime dependency are included.
 */
public final class GridGuiScreen extends Screen {
    private static final int BG=0xF5080D18, PANEL=0xFF111A2B, PANEL2=0xFF17243A;
    private static final int LINE=0xFF263A56, ACCENT=0xFF9B72F2, CYAN=0xFF45D7E8;
    private static final int TEXT=0xFFF1F5FF, MUTED=0xFF91A4C2, GREEN=0xFF58D6A2;
    private static final int TOP=48, ROW=29, GAP=4;
    private ModuleManager.Category category=ModuleManager.Category.COMBAT;
    private String selected;
    private TextFieldWidget search;
    private int moduleScroll, settingScroll;
    private boolean draggingSlider;
    private String draggingSetting;
    private boolean awaitingKeybind;
    private TextFieldWidget valueEditor;
    private ModuleSetting<?> editingSetting;

    public GridGuiScreen(){super(Text.literal("BảoPlusClient"));}

    @Override protected void init(){
        int side=sidebarWidth(), listX=side+18, listW=listWidth();
        search=new TextFieldWidget(textRenderer,listX+8,TOP+7,listW-16,19,Text.literal("Search"));
        search.setPlaceholder(Text.literal("Search modules..."));
        addDrawableChild(search);
    }

    private int sidebarWidth(){return width<520?76:104;}
    private int listWidth(){return width<520?Math.max(132,width/2-46):width<760?210:245;}
    private int listX(){return sidebarWidth()+18;}
    private int detailX(){return listX()+listWidth()+10;}
    private boolean compact(){return width<690;}
    private int contentBottom(){return height-18;}

    private List<ModuleManager.Category> categories(){
        List<ModuleManager.Category> result=new ArrayList<>();
        for(ModuleManager.Category c:ModuleManager.Category.values())
            if(ModuleManager.all().stream().anyMatch(m->m.category==c))result.add(c);
        return result;
    }
    private List<ModuleManager.Module> filtered(){
        String q=search==null?"":search.getText().trim().toLowerCase(Locale.ROOT);
        return ModuleManager.all().stream().filter(m->m.category==category)
            .filter(m->q.isEmpty()||m.name.toLowerCase(Locale.ROOT).contains(q)||m.description.toLowerCase(Locale.ROOT).contains(q)).toList();
    }
    private List<ModuleSetting<?>> settings(ModuleManager.Module m){
        List<ModuleSetting<?>> out=new ArrayList<>();
        for(ModuleSetting<?> s:m.settings)collect(out,s);
        return out;
    }
    private void collect(List<ModuleSetting<?>> out,ModuleSetting<?> s){
        if(!s.visible())return;out.add(s);
        for(ModuleSetting<?> child:s.children())collect(out,child);
    }
    private String fit(String value,int max){
        if(value.length()<=max)return value;
        return value.substring(0,Math.max(1,max-1))+"…";
    }

    @Override public void render(DrawContext ctx,int mx,int my,float delta){
        ctx.fill(0,0,width,height,BG);
        ctx.fill(10,9,width-10,39,PANEL);
        ctx.fill(10,9,14,39,ACCENT);
        ctx.drawTextWithShadow(textRenderer,Text.literal("BẢOPLUS CLIENT"),22,16,TEXT);
        ctx.drawTextWithShadow(textRenderer,Text.literal("1.21.1  /  FABRIC"),width-119,17,MUTED);
        renderSidebar(ctx,mx,my);
        renderModuleBrowser(ctx,mx,my);
        if(selected!=null&&!compact())renderDetails(ctx,mx,my,detailX(),TOP,width-detailX()-12,contentBottom()-TOP);
        if(selected!=null&&compact())renderDetails(ctx,mx,my,14,58,width-28,height-76);
        super.render(ctx,mx,my,delta);

        ctx.drawTextWithShadow(textRenderer,Text.literal("RIGHT SHIFT  CLOSE     •     LMB  TOGGLE     •     RMB  SETTINGS"),16,height-11,MUTED);
    }

    private void renderSidebar(DrawContext ctx,int mx,int my){
        int x=10,y=TOP,w=sidebarWidth(),bottom=contentBottom();
        ctx.fill(x,y,x+w,bottom,PANEL);
        ctx.fill(x,y,x+2,bottom,LINE);
        ctx.drawTextWithShadow(textRenderer,Text.literal("CATEGORIES"),x+9,y+9,MUTED);
        int yy=y+30;
        for(ModuleManager.Category c:categories()){
            int count=(int)ModuleManager.all().stream().filter(m->m.category==c).count();
            boolean active=c==category,hover=mx>=x+5&&mx<x+w-5&&my>=yy&&my<yy+27;
            ctx.fill(x+5,yy,x+w-5,yy+25,active?0xFF30254B:hover?PANEL2:PANEL);
            if(active)ctx.fill(x+5,yy,x+8,yy+25,ACCENT);
            String name=c.name().replace('_',' ');
            ctx.drawTextWithShadow(textRenderer,Text.literal(fit(name,w<90?10:13)),x+12,yy+9,active?TEXT:MUTED);
            ctx.drawTextWithShadow(textRenderer,Text.literal(Integer.toString(count)),x+w-19,yy+9,active?CYAN:MUTED);
            yy+=29;
        }
        if(width>=760){
            int py=bottom-86;
            ctx.fill(x+7,py,x+w-7,bottom-8,PANEL2);
            GirlPortraitRenderer.render(ctx,x+16,py+8,Math.max(2,Math.min(3,(w-36)/18)));
            ctx.drawTextWithShadow(textRenderer,Text.literal("LUNA"),x+12,py+66,0xFFFFB7D4);
        }
    }

    private void renderModuleBrowser(DrawContext ctx,int mx,int my){
        int x=listX(),y=TOP,w=listWidth(),bottom=contentBottom();
        ctx.fill(x,y,x+w,bottom,PANEL);
        ctx.fill(x,y,x+w,y+2,CYAN);
        ctx.drawTextWithShadow(textRenderer,Text.literal(category.name().replace('_',' ')),x+9,y+34,TEXT);
        List<ModuleManager.Module> list=filtered();
        ctx.drawTextWithShadow(textRenderer,Text.literal(list.size()+" MODULES"),x+w-77,y+35,MUTED);
        int listTop=y+58,available=bottom-listTop-8,rows=Math.max(1,available/(ROW+GAP));
        int maxScroll=Math.max(0,list.size()-rows);
        moduleScroll=Math.max(0,Math.min(moduleScroll,maxScroll));
        for(int i=moduleScroll;i<Math.min(list.size(),moduleScroll+rows);i++){
            ModuleManager.Module m=list.get(i);
            int yy=listTop+(i-moduleScroll)*(ROW+GAP);
            boolean hover=mx>=x+5&&mx<x+w-5&&my>=yy&&my<yy+ROW;
            boolean active=m.enabled,chosen=m.name.equals(selected);
            ctx.fill(x+5,yy,x+w-5,yy+ROW,chosen?0xFF33264E:active?0xFF153A36:hover?PANEL2:0xFF0E1726);
            ctx.fill(x+5,yy,x+8,yy+ROW,active?GREEN:chosen?ACCENT:LINE);
            ctx.drawTextWithShadow(textRenderer,Text.literal(fit(m.name,Math.max(9,(w-48)/6))),x+14,yy+6,active?TEXT:0xFFDCE5F5);
            ctx.drawTextWithShadow(textRenderer,Text.literal(active?"ON":"OFF"),x+w-37,yy+6,active?GREEN:MUTED);
            if(!m.lastError.isEmpty())ctx.fill(x+w-9,yy+5,x+w-6,yy+8,0xFFFF8C75);
        }
        if(list.isEmpty())ctx.drawTextWithShadow(textRenderer,Text.literal("No modules found"),x+12,listTop+10,MUTED);
        if(list.size()>rows){
            int track=available,thumb=Math.max(14,track*rows/list.size());
            int sy=listTop+(track-thumb)*moduleScroll/Math.max(1,maxScroll);
            ctx.fill(x+w-4,listTop,x+w-2,bottom-8,LINE);
            ctx.fill(x+w-4,sy,x+w-2,sy+thumb,ACCENT);
        }
    }

    private void renderDetails(DrawContext ctx,int mx,int my,int x,int y,int w,int h){
        ModuleManager.Module m=ModuleManager.find(selected);
        if(m==null){selected=null;return;}
        ctx.fill(x,y,x+w,y+h,PANEL);
        ctx.fill(x,y,x+w,y+2,ACCENT);
        ctx.drawTextWithShadow(textRenderer,Text.literal(m.name.toUpperCase(Locale.ROOT)),x+12,y+13,TEXT);
        int toggleW=55,tx=x+w-toggleW-10;
        ctx.fill(tx,y+7,tx+toggleW,y+25,m.enabled?0xFF174A3D:0xFF28364D);
        ctx.drawTextWithShadow(textRenderer,Text.literal(m.enabled?"ON":"OFF"),tx+18,y+15,m.enabled?GREEN:MUTED);
        drawWrapped(ctx,m.description,x+12,y+36,w-24,2);
        ctx.drawTextWithShadow(textRenderer,Text.literal("KEYBIND: "+(m.keybindCode==0?"NONE":m.keybindCode)+(awaitingKeybind?"  •  PRESS A KEY":"  •  CLICK TO CHANGE")),x+12,y+58,awaitingKeybind?0xFFFFD080:CYAN);
        if(!m.lastError.isEmpty())ctx.drawTextWithShadow(textRenderer,Text.literal("STATUS: "+fit(m.lastError,Math.max(12,(w-24)/6))),x+12,y+76,0xFFFF987C);
        ctx.fill(x+10,y+91,x+w-10,y+92,LINE);
        ctx.drawTextWithShadow(textRenderer,Text.literal("SETTINGS"),x+12,y+101,MUTED);
        List<ModuleSetting<?>> list=settings(m);
        int top=y+120,available=h-132,rows=Math.max(1,available/37);
        int maxScroll=Math.max(0,list.size()-rows);
        settingScroll=Math.max(0,Math.min(settingScroll,maxScroll));
        int end=Math.min(list.size(),settingScroll+rows);
        for(int i=settingScroll;i<end;i++){
            ModuleSetting<?> s=list.get(i);
            int yy=top+(i-settingScroll)*37;
            ctx.fill(x+8,yy,x+w-8,yy+32,PANEL2);
            ctx.drawTextWithShadow(textRenderer,Text.literal(fit(s.label(),Math.max(10,(w-145)/6))),x+15,yy+6,TEXT);
            String value=s.displayValue();
            ctx.drawTextWithShadow(textRenderer,Text.literal(fit(value,Math.max(8,(w-155)/6))),x+w-125,yy+6,CYAN);
            if(s.numeric()){
                int sx=x+15,sw=w-30;
                ctx.fill(sx,yy+24,sx+sw,yy+27,LINE);
                ctx.fill(sx,yy+24,sx+(int)(sw*s.progress()),yy+27,ACCENT);
            }
        }
        if(list.isEmpty())ctx.drawTextWithShadow(textRenderer,Text.literal("No custom settings for this module."),x+14,top+9,MUTED);
        if(valueEditor!=null&&editingSetting!=null){
            ctx.fill(x+7,y+h-48,x+w-7,y+h-7,0xFF0C1422);
            ctx.drawTextWithShadow(textRenderer,Text.literal("EDIT "+editingSetting.label()+"  •  ENTER SAVE  /  ESC CANCEL"),x+12,y+h-43,0xFFFFD080);
        }else ctx.drawTextWithShadow(textRenderer,Text.literal("Click setting to cycle • drag bar to adjust"),x+12,y+h-12,MUTED);
    }

    private void drawWrapped(DrawContext ctx,String value,int x,int y,int maxWidth,int maxLines){
        String remaining=value;
        for(int line=0;line<maxLines&&!remaining.isEmpty();line++){
            int length=Math.min(remaining.length(),Math.max(1,maxWidth/6));
            while(length>1&&textRenderer.getWidth(remaining.substring(0,length))>maxWidth)length--;
            if(length<remaining.length()){
                int space=remaining.lastIndexOf(' ',length);
                if(space>0)length=space;
            }
            ctx.drawTextWithShadow(textRenderer,Text.literal(remaining.substring(0,length)),x,y+line*10,MUTED);
            remaining=remaining.substring(length).trim();
        }
    }

    private boolean needsTextEditor(ModuleSetting<?> setting){
        return switch(setting.kind()){
            case STRING,TEXT_AREA,LIST,POSITION,RANGE,COLOR -> true;
            default -> false;
        };
    }
    private void startValueEditor(ModuleSetting<?> setting,int x,int y,int w,int h){
        editingSetting=setting;
        valueEditor=new TextFieldWidget(textRenderer,x+12,y+h-34,Math.max(80,w-24),18,Text.literal("Edit "+setting.label()));
        valueEditor.setMaxLength(8192);
        valueEditor.setText(setting.displayValue());
        clearChildren();
        addDrawableChild(search);
        addDrawableChild(valueEditor);
        valueEditor.setFocused(true);
    }
    private void finishValueEditor(boolean commit){
        if(commit&&editingSetting!=null&&valueEditor!=null){editingSetting.acceptInput(valueEditor.getText());ConfigManager.save();}
        clearChildren();
        addDrawableChild(search);
        valueEditor=null;editingSetting=null;
    }

    @Override public boolean mouseClicked(double mx,double my,int button){
        if(valueEditor!=null){
            int ex=valueEditor.getX(),ey=valueEditor.getY();
            if(mx>=ex&&mx<ex+valueEditor.getWidth()&&my>=ey&&my<ey+valueEditor.getHeight())return super.mouseClicked(mx,my,button);
            finishValueEditor(true);return true;
        }
        if(selected!=null){
            int x=compact()?14:detailX(),y=compact()?58:TOP,w=compact()?width-28:width-detailX()-12,h=compact()?height-76:contentBottom()-TOP;
            if(mx>=x&&mx<x+w&&my>=y&&my<y+h){
                ModuleManager.Module m=ModuleManager.find(selected);if(m==null)return true;
                int tx=x+w-65;
                if(my>=y+5&&my<y+28&&mx>=tx){ModuleManager.toggle(m.name);ConfigManager.save();return true;}
                List<ModuleSetting<?>> list=settings(m);
                if(my>=y+51&&my<y+68){awaitingKeybind=true;return true;}
                int top=y+120,rows=Math.max(1,(h-132)/37);
                int index=settingScroll+(int)((my-top)/37);
                if(my>=top&&index>=settingScroll&&index<Math.min(list.size(),settingScroll+rows)){
                    ModuleSetting<?> s=list.get(index);
                    if(needsTextEditor(s)){startValueEditor(s,x,y,w,h);return true;}
                    if(s.numeric()){double ratio=(mx-(x+15))/(double)Math.max(1,w-30);s.setFromRatio(ratio);}
                    else s.cycle(button==1?-1:1);
                    ConfigManager.save();return true;
                }
                return true;
            }
            selected=null;return true;
        }
        int sx=10,sy=TOP,sw=sidebarWidth(),yy=sy+30;
        for(ModuleManager.Category c:categories()){
            if(mx>=sx+5&&mx<sx+sw-5&&my>=yy&&my<yy+25){category=c;moduleScroll=0;selected=null;return true;}
            yy+=29;
        }
        int x=listX(),w=listWidth(),listTop=TOP+58;
        if(mx>=x+5&&mx<x+w-5&&my>=listTop){
            List<ModuleManager.Module> list=filtered();
            int rows=Math.max(1,(contentBottom()-(TOP+58)-8)/(ROW+GAP));
            int index=moduleScroll+(int)((my-listTop)/(ROW+GAP));
            if(index>=moduleScroll&&index<Math.min(list.size(),moduleScroll+rows)){
                ModuleManager.Module m=list.get(index);
                if(button==1){selected=m.name;settingScroll=0;}else{ModuleManager.toggle(m.name);ConfigManager.save();}
                return true;
            }
        }
        return super.mouseClicked(mx,my,button);
    }

    @Override public boolean mouseDragged(double mx,double my,int button,double dx,double dy){
        if(valueEditor!=null)return super.mouseDragged(mx,my,button,dx,dy);
        if(selected!=null&&button==0){
            int x=compact()?14:detailX(),y=compact()?58:TOP,w=compact()?width-28:width-detailX()-12,h=compact()?height-76:contentBottom()-TOP;
            int top=y+120,rows=Math.max(1,(h-132)/37),index=settingScroll+(int)((my-top)/37);
            ModuleManager.Module selectedModule=ModuleManager.find(selected);
            if(selectedModule==null)return true;
            List<ModuleSetting<?>> list=settings(selectedModule);
            if(my>=top&&index>=settingScroll&&index<Math.min(list.size(),settingScroll+rows)){
                ModuleSetting<?> s=list.get(index);
                if(s.numeric()){s.setFromRatio((mx-(x+15))/(double)Math.max(1,w-30));ConfigManager.save();return true;}
            }
        }
        return super.mouseDragged(mx,my,button,dx,dy);
    }

    @Override public boolean mouseScrolled(double mx,double my,double horizontal,double vertical){
        if(valueEditor!=null)return true;
        if(selected!=null){
            ModuleManager.Module m=ModuleManager.find(selected);
            if(m!=null){int h=compact()?height-76:contentBottom()-TOP;int max=Math.max(0,settings(m).size()-Math.max(1,(h-132)/37));settingScroll=Math.max(0,Math.min(max,settingScroll-(int)Math.signum(vertical)));}
            return true;
        }
        int rows=Math.max(1,(contentBottom()-(TOP+58)-8)/(ROW+GAP));
        moduleScroll=Math.max(0,Math.min(Math.max(0,filtered().size()-rows),moduleScroll-(int)Math.signum(vertical)));
        return true;
    }

    @Override public boolean keyPressed(int key,int scan,int modifiers){
        if(valueEditor!=null){
            if(key==GLFW.GLFW_KEY_ENTER||key==GLFW.GLFW_KEY_KP_ENTER){finishValueEditor(true);return true;}
            if(key==GLFW.GLFW_KEY_ESCAPE){finishValueEditor(false);return true;}
            return super.keyPressed(key,scan,modifiers);
        }
        if(awaitingKeybind&&selected!=null){ModuleManager.Module m=ModuleManager.find(selected);if(m!=null){m.keybindCode=key==GLFW.GLFW_KEY_ESCAPE?0:key;ConfigManager.save();}awaitingKeybind=false;return true;}
        if(key==GLFW.GLFW_KEY_ESCAPE||key==GLFW.GLFW_KEY_RIGHT_SHIFT){
            if(selected!=null){selected=null;awaitingKeybind=false;return true;}
            close();return true;
        }
        return super.keyPressed(key,scan,modifiers);
    }
    @Override public boolean shouldPause(){return false;}
}
