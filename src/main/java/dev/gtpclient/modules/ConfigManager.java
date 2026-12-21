package dev.gtpclient.modules;
import net.minecraft.client.MinecraftClient;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Properties;
public final class ConfigManager {
 private ConfigManager(){}
 private static Path file(){return MinecraftClient.getInstance().runDirectory.toPath().resolve("config").resolve("gtpclient.properties");}
 public static void load(){
  try{Path f=file();if(!Files.exists(f))return;Properties p=new Properties();try(var in=Files.newInputStream(f)){p.load(in);}
   for(var m:ModuleManager.all())m.enabled=Boolean.parseBoolean(p.getProperty("module."+m.name,Boolean.toString(m.enabled)));
   AutoTotem.delayTicks=integer(p,"autototem.delay",20,1,40);
   BaseFinder.radius=integer(p,"basefinder.radius",5,1,12);BaseFinder.minQuartz=integer(p,"basefinder.quartz",18,4,128);BaseFinder.minStorage=integer(p,"basefinder.storage",3,1,20);
   ModuleManager.timerRate=integer(p,"timer.rate",30,15,60);
   SimpleFeatures.clickDelayTicks=integer(p,"autoclicker.delay",2,1,20);
   SimpleFeatures.auraRange=integer(p,"killaura.range",4,2,6);SimpleFeatures.auraDelay=integer(p,"killaura.delay",10,1,30);
   PlayerFeatures.hungerThreshold=integer(p,"autoeat.hunger",16,1,20);
  }catch(Exception ignored){}
 }
 public static void save(){
  try{Path f=file();Files.createDirectories(f.getParent());Properties p=new Properties();
   for(var m:ModuleManager.all())p.setProperty("module."+m.name,Boolean.toString(m.enabled));
   p.setProperty("autototem.delay",Integer.toString(AutoTotem.delayTicks));p.setProperty("basefinder.radius",Integer.toString(BaseFinder.radius));p.setProperty("basefinder.quartz",Integer.toString(BaseFinder.minQuartz));p.setProperty("basefinder.storage",Integer.toString(BaseFinder.minStorage));
   p.setProperty("timer.rate",Integer.toString(ModuleManager.timerRate));p.setProperty("autoclicker.delay",Integer.toString(SimpleFeatures.clickDelayTicks));p.setProperty("killaura.range",Integer.toString(SimpleFeatures.auraRange));p.setProperty("killaura.delay",Integer.toString(SimpleFeatures.auraDelay));p.setProperty("autoeat.hunger",Integer.toString(PlayerFeatures.hungerThreshold));
   try(var out=Files.newOutputStream(f)){p.store(out,"GTP Client settings");}
  }catch(Exception ignored){}
 }
 private static int integer(Properties p,String key,int fallback,int min,int max){try{return Math.max(min,Math.min(max,Integer.parseInt(p.getProperty(key,Integer.toString(fallback)))));}catch(Exception e){return fallback;}}
}