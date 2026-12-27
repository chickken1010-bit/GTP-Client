package dev.gtpclient.gui;
import dev.gtpclient.modules.ModuleManager;
import net.minecraft.client.MinecraftClient;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.EnumMap;
import java.util.Map;
import java.util.Properties;
/** Persistent position, size and scroll state for independent category windows. */
public final class GuiLayoutManager{
 public static final class WindowState{public int x,y,width,height,scroll;private WindowState(int x,int y,int width,int height){this.x=x;this.y=y;this.width=width;this.height=height;}}
 private static final Map<ModuleManager.Category,WindowState> WINDOWS=new EnumMap<>(ModuleManager.Category.class);private static boolean loaded;
 private GuiLayoutManager(){}
 public static void load(){WINDOWS.clear();loaded=true;try{Path f=file();if(!Files.exists(f))return;Properties p=new Properties();try(var in=Files.newInputStream(f)){p.load(in);}for(var c:ModuleManager.Category.values()){String k=c.name().toLowerCase();if(!p.containsKey(k+".x"))continue;WindowState w=new WindowState(num(p,k+".x",12),num(p,k+".y",58),num(p,k+".width",136),num(p,k+".height",145));w.scroll=num(p,k+".scroll",0);WINDOWS.put(c,w);}}catch(IOException ignored){}}
 public static void ensure(ModuleManager.Category[] cats,int sw,int sh){if(!loaded)load();for(int i=0;i<cats.length;i++){WindowState w=window(cats[i],i,sw,sh);clamp(w,sw,sh);}}
 public static WindowState window(ModuleManager.Category c,int index,int sw,int sh){if(!loaded)load();return WINDOWS.computeIfAbsent(c,k->{int scale=GuiTheme.scalePercent(),spacing=GuiTheme.windowSpacing(),baseWidth=136*scale/100,baseHeight=145*scale/100;int cols=Math.max(1,(sw-24)/(baseWidth+spacing)),w=Math.max(118,Math.min(baseWidth,sw-24)),h=Math.max(100,Math.min(baseHeight,sh-75));return new WindowState(12+(index%cols)*(w+spacing),58+(index/cols)*(h+5),w,h);});}
 public static void clamp(WindowState w,int sw,int sh){w.width=Math.max(80,Math.min(w.width,Math.max(80,sw-16)));w.height=Math.max(60,Math.min(w.height,Math.max(60,sh-55)));w.x=Math.max(0,Math.min(Math.max(0,sw-w.width),w.x));w.y=Math.max(45,Math.min(Math.max(45,sh-w.height),w.y));}
 public static void save(){try{Path f=file();Files.createDirectories(f.getParent());Properties p=new Properties();for(var e:WINDOWS.entrySet()){String k=e.getKey().name().toLowerCase();WindowState w=e.getValue();p.setProperty(k+".x",Integer.toString(w.x));p.setProperty(k+".y",Integer.toString(w.y));p.setProperty(k+".width",Integer.toString(w.width));p.setProperty(k+".height",Integer.toString(w.height));p.setProperty(k+".scroll",Integer.toString(w.scroll));}try(var out=Files.newOutputStream(f)){p.store(out,"BảoPlusClient GUI layout");}}catch(IOException ignored){}}
 private static int num(Properties p,String k,int d){try{return Integer.parseInt(p.getProperty(k,Integer.toString(d)));}catch(NumberFormatException e){return d;}}
 private static Path file(){return MinecraftClient.getInstance().runDirectory.toPath().resolve("config").resolve("baoplusclient-gui.properties");}
}
