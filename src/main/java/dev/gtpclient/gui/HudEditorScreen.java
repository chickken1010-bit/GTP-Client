package dev.gtpclient.gui;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.text.Text;
import org.lwjgl.glfw.GLFW;

/** Basic HUD canvas editor for the Core and Telemetry HUD groups. */
public final class HudEditorScreen extends Screen{
 private final Screen parent;
 private String dragging,resizing;private int dx,dy,sx,sy,sw,sh;
 public HudEditorScreen(){super(Text.literal("BảoPlusClient HUD Editor"));parent=MinecraftClient.getInstance().currentScreen;}
 @Override public void render(DrawContext d,int mx,int my,float delta){
  d.fill(0,0,width,height,0x66000000);
  d.drawTextWithShadow(textRenderer,Text.literal("HUD EDITOR — drag header, resize corner, right-click header to hide/show"),12,12,0xFFFFFFFF);
  drawGroup(d,"core","Core HUD",mx,my);drawGroup(d,"telemetry","Telemetry HUD",mx,my);
  d.drawTextWithShadow(textRenderer,Text.literal("ESC: return to ClickGUI"),12,height-18,0xFFBFC9D9);
 }
 private void drawGroup(DrawContext d,String id,String label,int mx,int my){
  var g=HudLayoutManager.group(id);int color=g.visible?0xCC285C78:0xCC555555;
  d.fill(g.x-2,g.y-2,g.x+g.width+2,g.y+g.height+2,0xAA000000);
  d.fill(g.x,g.y,g.x+g.width,g.y+g.height,0x33202020);
  d.fill(g.x,g.y,g.x+g.width,g.y+22,color);
  d.drawTextWithShadow(textRenderer,Text.literal(label+(g.visible?"":" [HIDDEN]")),g.x+7,g.y+7,0xFFFFFFFF);
  d.drawTextWithShadow(textRenderer,Text.literal("x:"+g.x+" y:"+g.y+"  "+g.width+"x"+g.height),g.x+7,g.y+32,0xFFE5EAF3);
  d.fill(g.x+g.width-10,g.y+g.height-10,g.x+g.width-3,g.y+g.height-3,0xFFBFC9D9);
 }
 @Override public boolean mouseClicked(double x,double y,int button){
  for(String id:new String[]{"telemetry","core"}){var g=HudLayoutManager.group(id);if(x<g.x||x>=g.x+g.width||y<g.y||y>=g.y+g.height)continue;
   if(button==1&&y<g.y+22){g.visible=!g.visible;HudLayoutManager.save();return true;}
   if(button==0&&x>=g.x+g.width-14&&y>=g.y+g.height-14){resizing=id;sx=(int)x;sy=(int)y;sw=g.width;sh=g.height;return true;}
   if(button==0&&y<g.y+22){dragging=id;dx=(int)x-g.x;dy=(int)y-g.y;return true;}
   return true;
  }
  return super.mouseClicked(x,y,button);
 }
 @Override public boolean mouseDragged(double x,double y,int button,double deltaX,double deltaY){
  if(button==0&&dragging!=null){var g=HudLayoutManager.group(dragging);g.x=(int)x-dx;g.y=(int)y-dy;HudLayoutManager.clamp(g,width,height);return true;}
  if(button==0&&resizing!=null){var g=HudLayoutManager.group(resizing);g.width=Math.max(100,Math.min(width-g.x,sw+(int)x-sx));g.height=Math.max(60,Math.min(height-g.y,sh+(int)y-sy));return true;}
  return super.mouseDragged(x,y,button,deltaX,deltaY);
 }
 @Override public boolean mouseReleased(double x,double y,int button){if(button==0&&(dragging!=null||resizing!=null)){dragging=null;resizing=null;HudLayoutManager.save();return true;}return super.mouseReleased(x,y,button);}
 @Override public boolean keyPressed(int key,int scan,int modifiers){if(key==GLFW.GLFW_KEY_ESCAPE){MinecraftClient.getInstance().setScreen(parent);return true;}return super.keyPressed(key,scan,modifiers);}
 @Override public boolean shouldPause(){return false;}
}
