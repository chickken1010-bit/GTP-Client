package dev.gtpclient.gui;
import dev.gtpclient.modules.*;
import net.minecraft.client.gui.DrawContext;import net.minecraft.client.gui.screen.Screen;import net.minecraft.client.gui.widget.TextFieldWidget;import net.minecraft.text.Text;import org.lwjgl.glfw.GLFW;import java.util.List;
public final class ClickGuiScreen extends Screen {
 private static final int X=24,Y=22,W=430,ROW=22;private TextFieldWidget search;private int scroll=0;private String selected=null;
 public ClickGuiScreen(){super(Text.literal("GTP Client"));}
 @Override protected void init(){search=new TextFieldWidget(textRenderer,X+12,Y+35,W-24,20,Text.literal("Search"));search.setPlaceholder(Text.literal("Search modules..."));addDrawableChild(search);}
 private List<ModuleManager.Module> visible(){return ModuleManager.all().stream().filter(m->search==null||search.getText().isBlank()||m.name.toLowerCase().contains(search.getText().toLowerCase())||m.category.name().toLowerCase().contains(search.getText().toLowerCase())).toList();}
 @Override public void render(DrawContext c,int mx,int my,float d){
  c.fill(0,0,width,height,0x55000000);c.fill(X,Y,X+W,Y+height-44,0xFF171B25);c.fill(X,Y,X+W,Y+27,0xFF30394D);
  c.drawTextWithShadow(textRenderer,Text.literal("GTP CLIENT 1.0"),X+12,Y+9,0xFFFFFFFF);c.drawTextWithShadow(textRenderer,Text.literal("LEFT: TOGGLE   RIGHT: SETTINGS"),X+155,Y+9,0xFFD6DEEF);
  super.render(c,mx,my,d);int y=Y+64-scroll;
  for(ModuleManager.Module m:visible()){if(y>=Y+60&&y<height-54){int bg=m.name.equals(selected)?0xFF38445B:(m.enabled?0xFF203F35:0xFF252B38);c.fill(X+10,y-4,X+W-10,y+ROW-4,bg);c.drawTextWithShadow(textRenderer,Text.literal(m.category.name()+" / "+m.name),X+18,y+3,0xFFF2F4FA);c.drawTextWithShadow(textRenderer,Text.literal(m.enabled?"ON":"OFF"),X+W-43,y+3,m.enabled?0xFF6CFFAB:0xFFB4BBC9);}y+=ROW;}
  if(selected!=null){int sx=X+W+10;c.fill(sx,Y,sx+230,Y+190,0xFF171B25);c.fill(sx,Y,sx+230,Y+27,0xFF30394D);c.drawTextWithShadow(textRenderer,Text.literal(selected+" SETTINGS"),sx+10,Y+9,0xFFFFFFFF);int yy=Y+43;
   if(selected.equals("AutoTotem")){c.drawTextWithShadow(textRenderer,Text.literal("Swap delay: "+AutoTotem.delayTicks+" ticks"),sx+10,yy,0xFFFFFFFF);c.drawTextWithShadow(textRenderer,Text.literal("Left click +1 | Right click -1"),sx+10,yy+18,0xFFCDD5E4);c.drawTextWithShadow(textRenderer,Text.literal("10 ticks = 0.5 seconds"),sx+10,yy+42,0xFF9EAAC0);}
   else if(selected.equals("BaseFinder")){c.drawTextWithShadow(textRenderer,Text.literal("Radius: "+BaseFinder.radius+" chunks"),sx+10,yy,0xFFFFFFFF);c.drawTextWithShadow(textRenderer,Text.literal("Min quartz: "+BaseFinder.minQuartz),sx+10,yy+18,0xFFFFFFFF);c.drawTextWithShadow(textRenderer,Text.literal("Min storage: "+BaseFinder.minStorage),sx+10,yy+36,0xFFFFFFFF);c.drawTextWithShadow(textRenderer,Text.literal("Click panel to cycle radius"),sx+10,yy+62,0xFFCDD5E4);}
   else c.drawTextWithShadow(textRenderer,Text.literal("No adjustable settings yet."),sx+10,yy,0xFFCDD5E4);
  }
  c.drawTextWithShadow(textRenderer,Text.literal("Right Shift: close | Scroll: modules"),X+10,height-30,0xFFCFD5E2);
 }
 @Override public boolean mouseClicked(double x,double y,int b){
  int rowY=Y+60;if(x>=X+8&&x<=X+W-8&&y>=rowY&&y<height-50){int i=((int)y-rowY+scroll)/ROW;List<ModuleManager.Module> v=visible();if(i>=0&&i<v.size()){ModuleManager.Module m=v.get(i);if(b==0){ModuleManager.toggle(m.name);if(m.name.equals("AutoTotem"))AutoTotem.enabled=m.enabled;if(m.name.equals("BaseFinder")){BaseFinder.enabled=m.enabled;if(!m.enabled)BaseFinder.clear();}}else if(b==1)selected=m.name;return true;}}
  if(selected!=null&&x>=X+W+10&&x<=X+W+240&&b==0){if(selected.equals("AutoTotem"))AutoTotem.delayTicks=Math.min(40,AutoTotem.delayTicks+1);else if(selected.equals("BaseFinder"))BaseFinder.radius=BaseFinder.radius%10+1;return true;}
  if(selected!=null&&x>=X+W+10&&x<=X+W+240&&b==1&&selected.equals("AutoTotem")){AutoTotem.delayTicks=Math.max(1,AutoTotem.delayTicks-1);return true;}
  return super.mouseClicked(x,y,b);
 }
 @Override public boolean mouseScrolled(double x,double y,double h,double v){scroll=Math.max(0,Math.min(Math.max(0,ModuleManager.all().size()*ROW-(height-120)),scroll-(int)(v*ROW*3)));return true;}
 @Override public boolean keyPressed(int k,int s,int m){if(k==GLFW.GLFW_KEY_RIGHT_SHIFT){close();return true;}return super.keyPressed(k,s,m);}
 @Override public boolean shouldPause(){return false;}
}