package dev.gtpclient.gui;
import dev.gtpclient.modules.ModuleManager;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.TextFieldWidget;
import net.minecraft.text.Text;
import org.lwjgl.glfw.GLFW;
import java.util.List;
public final class ClickGuiScreen extends Screen {
 private static final int LEFT=22,TOP=24,WIDTH=330,ROW=19; private TextFieldWidget search; private int scroll=0;
 public ClickGuiScreen(){super(Text.literal("GTP Client"));}
 @Override protected void init(){search=new TextFieldWidget(textRenderer,LEFT+9,TOP+27,WIDTH-18,18,Text.literal("Search modules"));search.setPlaceholder(Text.literal("Search modules..."));addDrawableChild(search);}
 private List<ModuleManager.Module> visible(){return ModuleManager.all().stream().filter(m->search==null||search.getText().isBlank()||m.name.toLowerCase().contains(search.getText().toLowerCase())||m.category.name().toLowerCase().contains(search.getText().toLowerCase())).toList();}
 @Override public void render(DrawContext c,int mx,int my,float d){
  renderBackground(c,mx,my,d);c.fill(LEFT,TOP,LEFT+WIDTH,TOP+height-48,0xE91B1E2A);c.fill(LEFT,TOP,LEFT+WIDTH,TOP+22,0xFF343B55);
  c.drawTextWithShadow(textRenderer,Text.literal("GTP CLIENT 1.0  •  RIGHT SHIFT TO CLOSE"),LEFT+9,TOP+7,0xFFFFFFFF);super.render(c,mx,my,d);
  int y=TOP+51-scroll;for(ModuleManager.Module m:visible()){if(y>=TOP+48&&y<TOP+height-55){c.fill(LEFT+8,y-3,LEFT+WIDTH-8,y+ROW-3,m.enabled?0xFF244B3A:0xFF292D3B);c.drawTextWithShadow(textRenderer,Text.literal("["+m.category.name()+"]  "+m.name),LEFT+14,y+2,m.enabled?0xFF77FFAA:0xFFE2E5EF);c.drawTextWithShadow(textRenderer,Text.literal(m.enabled?"ON":"OFF"),LEFT+WIDTH-38,y+2,m.enabled?0xFF77FFAA:0xFFAAAAAA);}y+=ROW;}
  c.drawTextWithShadow(textRenderer,Text.literal("Click a row to toggle  •  Mouse wheel to scroll"),LEFT+9,height-34,0xFFB8BED0);
 }
 @Override public boolean mouseClicked(double x,double y,int b){if(b==0&&x>=LEFT+8&&x<=LEFT+WIDTH-8&&y>=TOP+48&&y<height-45){int i=((int)y-(TOP+48)+scroll)/ROW;List<ModuleManager.Module> v=visible();if(i>=0&&i<v.size())ModuleManager.toggle(v.get(i).name);}return super.mouseClicked(x,y,b);}
 @Override public boolean mouseScrolled(double x,double y,double h,double v){scroll=Math.max(0,Math.min(Math.max(0,ModuleManager.all().size()*ROW-(height-115)),scroll-(int)(v*ROW*3)));return true;}
 @Override public boolean keyPressed(int k,int s,int m){if(k==GLFW.GLFW_KEY_RIGHT_SHIFT){close();return true;}return super.keyPressed(k,s,m);}
 @Override public boolean shouldPause(){return false;}
}