package dev.gtpclient.gui;
import net.minecraft.client.MinecraftClient;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Properties;

/** Layout state for the current core and telemetry HUD canvases. */
public final class HudLayoutManager{
 public static final class GroupState{public int x,y,width,height;public boolean visible=true;private GroupState(int x,int y,int w,int h){this.x=x;this.y=y;width=w;height=h;}}
 private static final Map<String,GroupState> GROUPS=new LinkedHashMap<>();private static boolean loaded;
 private HudLayoutManager(){}
 public static void load(){if(loaded)return;loaded=true;GROUPS.put("core",new GroupState(8,8,240,170));GROUPS.put("telemetry",new GroupState(8,190,280,200));try{Path f=file();if(!Files.exists(f))return;Properties p=new Properties();try(var in=Files.newInputStream(f)){p.load(in);}for(String id:GROUPS.keySet()){GroupState g=GROUPS.get(id);g.x=num(p,id+".x",g.x);g.y=num(p,id+".y",g.y);g.width=num(p,id+".width",g.width);g.height=num(p,id+".height",g.height);g.visible=Boolean.parseBoolean(p.getProperty(id+".visible","true"));}}catch(IOException ignored){}}
 public static GroupState group(String id){if(!loaded)load();return GROUPS.get(id);}
 public static void clamp(GroupState g,int sw,int sh){g.x=Math.max(0,Math.min(sw-g.width,g.x));g.y=Math.max(0,Math.min(sh-g.height,g.y));}
 public static void save(){try{Path f=file();Files.createDirectories(f.getParent());Properties p=new Properties();for(var e:GROUPS.entrySet()){String id=e.getKey();GroupState g=e.getValue();p.setProperty(id+".x",Integer.toString(g.x));p.setProperty(id+".y",Integer.toString(g.y));p.setProperty(id+".width",Integer.toString(g.width));p.setProperty(id+".height",Integer.toString(g.height));p.setProperty(id+".visible",Boolean.toString(g.visible));}try(var out=Files.newOutputStream(f)){p.store(out,"BảoPlusClient HUD layout");}}catch(IOException ignored){}}
 private static int num(Properties p,String k,int d){try{return Integer.parseInt(p.getProperty(k,Integer.toString(d)));}catch(NumberFormatException e){return d;}}
 private static Path file(){return MinecraftClient.getInstance().runDirectory.toPath().resolve("config").resolve("baoplusclient-hud.properties");}
}
