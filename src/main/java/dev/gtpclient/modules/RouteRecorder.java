package dev.gtpclient.modules;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.text.Text;
import net.minecraft.util.math.Vec3d;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.Instant;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Locale;
/** Bounded local movement-route recorder with CSV export. */
public final class RouteRecorder{
 private static final Deque<Vec3d> POINTS=new ArrayDeque<>();private static Vec3d last;private static int lastAge=-1_000_000_000;private static double distance;private static String dimension="";
 private RouteRecorder(){}
 public static void start(){POINTS.clear();last=null;lastAge=-1_000_000_000;distance=0;dimension="";}
 public static void tick(MinecraftClient mc){if(mc.player==null||mc.world==null){last=null;return;}String currentDimension=mc.world.getRegistryKey().getValue().toString();if(dimension.isEmpty())dimension=currentDimension;else if(!dimension.equals(currentDimension)){POINTS.clear();distance=0;last=null;dimension=currentDimension;}int interval=ModuleManager.settingValue("RouteRecorder","sampleInterval",Integer.class,5);if(mc.player.age<lastAge)lastAge=-1_000_000_000;if(mc.player.age-lastAge<interval)return;lastAge=mc.player.age;Vec3d current=mc.player.getPos();if(last!=null)distance+=last.distanceTo(current);POINTS.addLast(current);last=current;int max=ModuleManager.settingValue("RouteRecorder","maxPoints",Integer.class,1000);while(POINTS.size()>max)POINTS.removeFirst();}
 public static int render(DrawContext d,MinecraftClient mc,int x,int y){String value="Route: "+POINTS.size()+" points";if(ModuleManager.settingValue("RouteRecorder","showDistance",Boolean.class,true))value+=" | "+String.format(Locale.ROOT,"%.1fm",distance);d.drawTextWithShadow(mc.textRenderer,Text.literal(value),x,y,0xFFB8E8C4);return y+11;}
 public static void save(){if(POINTS.isEmpty())return;try{Path dir=MinecraftClient.getInstance().runDirectory.toPath().resolve("config").resolve("baoplusclient").resolve("routes");Files.createDirectories(dir);String name="route-"+Instant.now().toString().replace(":","-")+".csv";StringBuilder out=new StringBuilder("x,y,z,dimension\n");for(Vec3d p:POINTS)out.append(String.format(Locale.ROOT,"%.3f,%.3f,%.3f,%s%n",p.x,p.y,p.z,dimension));Files.writeString(dir.resolve(name),out.toString());}catch(IOException ignored){}}
}
