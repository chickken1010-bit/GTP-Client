package dev.gtpclient.gui;
import dev.gtpclient.modules.*;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.TextFieldWidget;
import net.minecraft.text.Text;
import org.lwjgl.glfw.GLFW;
import java.util.List;
public final class ClickGuiScreen extends Screen {
 private static final int LEFT=22,TOP=20,WIDTH=340,ROW=20,SETTINGS=220;
 private TextFieldWidget search;private int scroll=0;private String selected=null;
 public ClickGuiScreen(){super(Text.literal("GTP Client"));}
 @Override protected void init(){search=new TextFieldWidget(textRenderer,LEFT+10,TOP+31,WIDTH-20,20,Text.literal("Search"));search.setPlaceholder(Text.literal("Search modules by name/category"));addDrawableChild(search);}
 private List<ModuleManager.Module> visible(){return ModuleManager.all().stream().filter(m->search==null||search.getText().isBlank()||m.name.toLowerCase().contains(search.getText().toLowerCase())||m.category.name().toLowerCase().contains(search.getText().toLowerCase())).toList();}
 @Override public void render(DrawContext c,int mx,int my,float delta){
  // Solid dark panels: deliberately no blur shader.
  c.fill(0,0,width,height,0x55000000);
  c.fill(LEFT,TOP,LEFT+WIDTH, height-28,0xFF171B25);
  c.fill(LEFT,TOP,LEFT+WIDTH,TOP+25,0xFF30394D);
  c.drawTextWithShadow(textRenderer,Text.literal("GTP CLIENT 1.0"),LEFT+10,TOP+8,0xFFFFFFFF);
  c.drawTextWithShadow(textRenderer,Text.literal("LEFT: TOGGLE  |  RIGHT: SETTINGS"),LEFT+145,TOP+8,0xFFD6DEEF);
  super.render(c,mx,my,delta);
  int y=TOP+59-scroll;
  for(ModuleManager.Module m:visible()){
   if(y>=TOP+55&&y<height-40){
    int bg=m.name.equals(selected)?0xFF38445B:(m.enabled?0xFF203F35:0xFF252B38);
    c.fill(LEFT+8,y-3,LEFT+WIDTH-8,y+ROW-3,bg);
    boolean planned=m.description.contains("not yet implemented")||m.description.contains("not implemented")||m.description.contains("server-limited");
    c.drawTextWithShadow(textRenderer,Text.literal(m.category.name()+" / "+m.name+(planned?"  [WIP]":"")),LEFT+14,y+3,0xFFF2F4FA);
    c.drawTextWithShadow(textRenderer,Text.literal(m.enabled?"ON":"OFF"),LEFT+WIDTH-42,y+3,m.enabled?0xFF77FFAA:0xFFB4BBC9);
   }
   y+=ROW;
  }
  if(selected!=null){
   int sx=LEFT+WIDTH+10,sy=TOP+31;
   c.fill(sx,sy,sx+SETTINGS,sy+210,0xFF171B25);c.fill(sx,sy,sx+SETTINGS,sy+25,0xFF30394D);
   c.drawTextWithShadow(textRenderer,Text.literal(selected+" SETTINGS"),sx+9,sy+8,0xFFFFFFFF);
   int yy=sy+39;
   if(selected.equals("AutoTotem")){
    c.drawTextWithShadow(textRenderer,Text.literal("Refill delay: "+AutoTotem.delayTicks+" ticks"),sx+10,yy,0xFFFFFFFF);
    c.drawTextWithShadow(textRenderer,Text.literal("1 tick = 0.05 sec"),sx+10,yy+20,0xFFCDD5E4);
    c.drawTextWithShadow(textRenderer,Text.literal("Left +1 / Right -1"),sx+10,yy+42,0xFF9EAAC0);
   }else if(selected.equals("BaseFinder")){
    c.drawTextWithShadow(textRenderer,Text.literal("Scan radius: "+BaseFinder.radius+" chunks"),sx+10,yy,0xFFFFFFFF);
    c.drawTextWithShadow(textRenderer,Text.literal("Minimum quartz: "+BaseFinder.minQuartz),sx+10,yy+20,0xFFFFFFFF);
    c.drawTextWithShadow(textRenderer,Text.literal("Minimum storage: "+BaseFinder.minStorage),sx+10,yy+40,0xFFFFFFFF);
    c.drawTextWithShadow(textRenderer,Text.literal("Click a line: + / Right: -"),sx+10,yy+65,0xFFCDD5E4);
   }else if(selected.equals("KillAura")){
    c.drawTextWithShadow(textRenderer,Text.literal("Range: "+SimpleFeatures.auraRange+" blocks"),sx+10,yy,0xFFFFFFFF);
    c.drawTextWithShadow(textRenderer,Text.literal("Attack delay: "+SimpleFeatures.auraDelay+" ticks"),sx+10,yy+20,0xFFFFFFFF);
    c.drawTextWithShadow(textRenderer,Text.literal("Click a line: + / Right: -"),sx+10,yy+45,0xFFCDD5E4);
   }else if(selected.equals("AutoClicker")){c.drawTextWithShadow(textRenderer,Text.literal("Attack delay: "+SimpleFeatures.clickDelayTicks+" ticks"),sx+10,yy,0xFFFFFFFF);c.drawTextWithShadow(textRenderer,Text.literal("Left +1 / Right -1"),sx+10,yy+22,0xFFCDD5E4);
   }else if(selected.equals("Timer")){c.drawTextWithShadow(textRenderer,Text.literal("Local tick rate: "+ModuleManager.timerRate+" TPS"),sx+10,yy,0xFFFFFFFF);c.drawTextWithShadow(textRenderer,Text.literal("Left +1 / Right -1"),sx+10,yy+22,0xFFCDD5E4);
   }else if(selected.equals("AutoEat")){
    c.drawTextWithShadow(textRenderer,Text.literal("Eat at hunger: "+PlayerFeatures.hungerThreshold),sx+10,yy,0xFFFFFFFF);
    c.drawTextWithShadow(textRenderer,Text.literal("Left +1 / Right -1"),sx+10,yy+22,0xFFCDD5E4);
   }else{
    ModuleManager.Module m=ModuleManager.find(selected);
    c.drawTextWithShadow(textRenderer,Text.literal(m==null?"No description":m.description),sx+10,yy,0xFFCDD5E4);
    c.drawTextWithShadow(textRenderer,Text.literal("No extra settings for this module."),sx+10,yy+35,0xFF9EAAC0);
   }
  }
  c.drawTextWithShadow(textRenderer,Text.literal("Right Shift: close  |  Mouse wheel: scroll"),LEFT+10,height-18,0xFFCFD5E2);
 }
 @Override public boolean mouseClicked(double x,double y,int button){
  int rowTop=TOP+55;
  if(x>=LEFT+8&&x<=LEFT+WIDTH-8&&y>=rowTop&&y<height-40){
   int index=((int)y-rowTop+scroll)/ROW;List<ModuleManager.Module> list=visible();
   if(index>=0&&index<list.size()){
    ModuleManager.Module module=list.get(index);
    if(button==0){ModuleManager.toggle(module.name);if(module.name.equals("AutoTotem"))AutoTotem.enabled=module.enabled;if(module.name.equals("BaseFinder")){BaseFinder.enabled=module.enabled;if(!module.enabled)BaseFinder.clear();}ConfigManager.save();return true;}
    if(button==1){selected=module.name;return true;}
   }
  }
  int sx=LEFT+WIDTH+10,sy=TOP+31;
  if(selected!=null&&x>=sx&&x<=sx+SETTINGS&&y>=sy+30&&y<=sy+190){
   int line=(int)(y-(sy+39))/20;
   int direction=button==0?1:(button==1?-1:0);
   if(direction==0)return super.mouseClicked(x,y,button);
   if(selected.equals("AutoTotem"))AutoTotem.delayTicks=clamp(AutoTotem.delayTicks+direction,1,40);
   else if(selected.equals("BaseFinder")){
    if(line<=0)BaseFinder.radius=clamp(BaseFinder.radius+direction,1,12);
    else if(line==1)BaseFinder.minQuartz=clamp(BaseFinder.minQuartz+direction*2,4,128);
    else BaseFinder.minStorage=clamp(BaseFinder.minStorage+direction,1,20);
   }else if(selected.equals("KillAura")){
    if(line<=0)SimpleFeatures.auraRange=clamp(SimpleFeatures.auraRange+direction,2,6);
    else SimpleFeatures.auraDelay=clamp(SimpleFeatures.auraDelay+direction,1,30);
   }else if(selected.equals("AutoEat"))PlayerFeatures.hungerThreshold=clamp(PlayerFeatures.hungerThreshold+direction,1,20);else if(selected.equals("AutoClicker"))SimpleFeatures.clickDelayTicks=clamp(SimpleFeatures.clickDelayTicks+direction,1,20);else if(selected.equals("Timer"))ModuleManager.timerRate=clamp(ModuleManager.timerRate+direction,15,60);
   ConfigManager.save();return true;
  }
  return super.mouseClicked(x,y,button);
 }
 private static int clamp(int v,int min,int max){return Math.max(min,Math.min(max,v));}
 @Override public boolean mouseScrolled(double x,double y,double horizontal,double vertical){scroll=Math.max(0,Math.min(Math.max(0,visible().size()*ROW-(height-120)),scroll-(int)(vertical*ROW*3)));return true;}
 @Override public boolean keyPressed(int key,int scan,int modifiers){if(key==GLFW.GLFW_KEY_RIGHT_SHIFT){close();return true;}return super.keyPressed(key,scan,modifiers);}
 @Override public boolean shouldPause(){return false;}
}