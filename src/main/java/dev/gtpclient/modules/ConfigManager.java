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
   PerformanceSettings.hideParticles=bool(p,"performance.hideParticles",true);
   PerformanceSettings.throughWallPlayers=bool(p,"performance.throughWallPlayers",true);
   PerformanceSettings.throughWallStorage=bool(p,"performance.throughWallStorage",true);
   PerformanceSettings.itemRange=integer(p,"performance.itemRange",20,4,48);
   PerformanceSettings.itemClusterRadius=integer(p,"performance.itemClusterRadius",4,1,12);
   PerformanceSettings.targetFps=integer(p,"performance.targetFps",45,20,120);
   PerformanceSettings.minViewDistance=integer(p,"performance.minViewDistance",4,2,16);
   PerformanceSettings.maxViewDistance=integer(p,"performance.maxViewDistance",12,4,32);
   WorldFeatures.holeRadius=integer(p,"world.holeRadius",8,2,16);
   ModuleSettings.aimRange=integer(p,"aim.range",5,2,12);
   ModuleSettings.aimStrength=integer(p,"aim.strength",12,1,50);
   ModuleSettings.triggerRange=integer(p,"trigger.range",4,2,8);
   ModuleSettings.speedBoost=integer(p,"speed.boost",25,5,80);
   ModuleSettings.elytraBoost=integer(p,"elytra.boost",35,5,100);
   ModuleSettings.zoomDivisor=integer(p,"zoom.divisor",3,2,8);
   ModuleSettings.autoShieldRange=integer(p,"shield.range",4,2,10);
   ModuleSettings.espRange=integer(p,"esp.range",64,8,128);
   ModuleSettings.chunkBorderRadius=integer(p,"chunk.radius",1,0,4);
   ModuleSettings.durabilityPercent=integer(p,"durability.percent",20,5,60);
   ModuleSettings.autoMineDelay=integer(p,"automine.delay",1,1,10);
   ModuleSettings.autoMineMaxPerMinute=integer(p,"automine.limit",60,1,300);
   ModuleSettings.nukerRadius=integer(p,"nuker.radius",1,1,2);
   ModuleSettings.nukerDelay=integer(p,"nuker.delay",2,1,20);
   ModuleSettings.nukerMaxPerMinute=integer(p,"nuker.limit",30,1,180);
   ModuleSettings.inventorySortDelay=integer(p,"inventorysort.delay",2,1,20);
   ModuleSettings.inventorySortHotbar=bool(p,"inventorysort.hotbar",false);
   ModuleSettings.autoFireworkMinSpeed=decimal(p,"autofirework.speed",0.7,0.1,2.5);
   ModuleSettings.autoFireworkCooldown=integer(p,"autofirework.cooldown",40,5,200);
   ModuleSettings.autoFireworkMaxPerMinute=integer(p,"autofirework.limit",12,1,40);
   ModuleSettings.autoTpaWhitelist=p.getProperty("autotpa.whitelist","");
   if(ModuleSettings.autoTpaWhitelist.length()>256)ModuleSettings.autoTpaWhitelist=ModuleSettings.autoTpaWhitelist.substring(0,256);
   ModuleSettings.autoTpaMaxPerMinute=integer(p,"autotpa.limit",6,1,30);
   ModuleSettings.autoSellCommand=p.getProperty("autosell.command","");
   if(ModuleSettings.autoSellCommand.length()>64)ModuleSettings.autoSellCommand=ModuleSettings.autoSellCommand.substring(0,64);
   ModuleSettings.antiTrapThreshold=integer(p,"antitrap.threshold",3,2,4);
   ModuleSettings.antiTrapAutoPearl=bool(p,"antitrap.autopearl",false);
   ModuleSettings.antiTrapCooldown=integer(p,"antitrap.cooldown",40,10,200);
   ModuleSettings.noRenderParticlesMinimal=bool(p,"norenderparticles.minimal",true);
   ModuleSettings.entityCullPercent=integer(p,"entitycull.percent",70,20,100);
  }catch(Exception ignored){}
 }
 public static void save(){
  try{Path f=file();Files.createDirectories(f.getParent());Properties p=new Properties();
   for(var m:ModuleManager.all())p.setProperty("module."+m.name,Boolean.toString(m.enabled));
   p.setProperty("autototem.delay",Integer.toString(AutoTotem.delayTicks));p.setProperty("basefinder.radius",Integer.toString(BaseFinder.radius));p.setProperty("basefinder.quartz",Integer.toString(BaseFinder.minQuartz));p.setProperty("basefinder.storage",Integer.toString(BaseFinder.minStorage));
   p.setProperty("timer.rate",Integer.toString(ModuleManager.timerRate));p.setProperty("autoclicker.delay",Integer.toString(SimpleFeatures.clickDelayTicks));p.setProperty("killaura.range",Integer.toString(SimpleFeatures.auraRange));p.setProperty("killaura.delay",Integer.toString(SimpleFeatures.auraDelay));p.setProperty("autoeat.hunger",Integer.toString(PlayerFeatures.hungerThreshold));
   p.setProperty("performance.hideParticles",Boolean.toString(PerformanceSettings.hideParticles));
   p.setProperty("performance.throughWallPlayers",Boolean.toString(PerformanceSettings.throughWallPlayers));
   p.setProperty("performance.throughWallStorage",Boolean.toString(PerformanceSettings.throughWallStorage));
   p.setProperty("performance.itemRange",Integer.toString(PerformanceSettings.itemRange));
   p.setProperty("performance.itemClusterRadius",Integer.toString(PerformanceSettings.itemClusterRadius));
   p.setProperty("performance.targetFps",Integer.toString(PerformanceSettings.targetFps));
   p.setProperty("performance.minViewDistance",Integer.toString(PerformanceSettings.minViewDistance));
   p.setProperty("performance.maxViewDistance",Integer.toString(PerformanceSettings.maxViewDistance));
   p.setProperty("world.holeRadius",Integer.toString(WorldFeatures.holeRadius));
   p.setProperty("aim.range",Integer.toString(ModuleSettings.aimRange));
   p.setProperty("aim.strength",Integer.toString(ModuleSettings.aimStrength));
   p.setProperty("trigger.range",Integer.toString(ModuleSettings.triggerRange));
   p.setProperty("speed.boost",Integer.toString(ModuleSettings.speedBoost));
   p.setProperty("elytra.boost",Integer.toString(ModuleSettings.elytraBoost));
   p.setProperty("zoom.divisor",Integer.toString(ModuleSettings.zoomDivisor));
   p.setProperty("shield.range",Integer.toString(ModuleSettings.autoShieldRange));
   p.setProperty("esp.range",Integer.toString(ModuleSettings.espRange));
   p.setProperty("chunk.radius",Integer.toString(ModuleSettings.chunkBorderRadius));
   p.setProperty("durability.percent",Integer.toString(ModuleSettings.durabilityPercent));
   p.setProperty("automine.delay",Integer.toString(ModuleSettings.autoMineDelay));
   p.setProperty("automine.limit",Integer.toString(ModuleSettings.autoMineMaxPerMinute));
   p.setProperty("nuker.radius",Integer.toString(ModuleSettings.nukerRadius));
   p.setProperty("nuker.delay",Integer.toString(ModuleSettings.nukerDelay));
   p.setProperty("nuker.limit",Integer.toString(ModuleSettings.nukerMaxPerMinute));
   p.setProperty("inventorysort.delay",Integer.toString(ModuleSettings.inventorySortDelay));
   p.setProperty("inventorysort.hotbar",Boolean.toString(ModuleSettings.inventorySortHotbar));
   p.setProperty("autofirework.speed",Double.toString(ModuleSettings.autoFireworkMinSpeed));
   p.setProperty("autofirework.cooldown",Integer.toString(ModuleSettings.autoFireworkCooldown));
   p.setProperty("autofirework.limit",Integer.toString(ModuleSettings.autoFireworkMaxPerMinute));
   p.setProperty("autotpa.whitelist",ModuleSettings.autoTpaWhitelist);
   p.setProperty("autotpa.limit",Integer.toString(ModuleSettings.autoTpaMaxPerMinute));
   p.setProperty("autosell.command",ModuleSettings.autoSellCommand);
   p.setProperty("antitrap.threshold",Integer.toString(ModuleSettings.antiTrapThreshold));
   p.setProperty("antitrap.autopearl",Boolean.toString(ModuleSettings.antiTrapAutoPearl));
   p.setProperty("antitrap.cooldown",Integer.toString(ModuleSettings.antiTrapCooldown));
   p.setProperty("norenderparticles.minimal",Boolean.toString(ModuleSettings.noRenderParticlesMinimal));
   p.setProperty("entitycull.percent",Integer.toString(ModuleSettings.entityCullPercent));
   try(var out=Files.newOutputStream(f)){p.store(out,"GTP Client settings");}
  }catch(Exception ignored){}
 }
 private static double decimal(Properties p,String key,double fallback,double min,double max){try{return Math.max(min,Math.min(max,Double.parseDouble(p.getProperty(key,Double.toString(fallback)))));}catch(Exception e){return fallback;}}
 private static boolean bool(Properties p,String key,boolean fallback){return Boolean.parseBoolean(p.getProperty(key,Boolean.toString(fallback)));}
 private static int integer(Properties p,String key,int fallback,int min,int max){try{return Math.max(min,Math.min(max,Integer.parseInt(p.getProperty(key,Integer.toString(fallback)))));}catch(Exception e){return fallback;}}
}