package dev.gtpclient.modules;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.option.SimpleOption;
import java.util.ArrayList;
import java.util.List;
public final class ModuleManager {
 public enum Category { COMBAT, PLAYER, MOVEMENT, RENDER, WORLD, MISC, HUD }
 public static final class Module { public final String name,description; public final Category category; public boolean enabled; Module(String n,String d,Category c,boolean e){name=n;description=d;category=c;enabled=e;} }
 private static final List<Module> MODULES=new ArrayList<>(); private static double oldGamma=-1;
 static {
  add("AutoTotem","Automatically equips a totem in offhand",Category.COMBAT,true);
  add("BaseFinder","Scans loaded chunks for suspicious quartz builds and storage",Category.WORLD,false);
  add("AutoSprint","Sprint while moving forward",Category.MOVEMENT,false);
  add("Fullbright","Raises gamma while enabled",Category.RENDER,false);
  add("AutoRespawn","Respawn after death",Category.PLAYER,false);
  add("AutoEat","Planned: food automation",Category.PLAYER,false); add("AutoArmor","Planned: armor management",Category.PLAYER,false);
  add("StorageESP","Planned: visible storage highlighting",Category.RENDER,false); add("EntityESP","Planned: entity highlighting",Category.RENDER,false);
  add("Tracers","Planned: entity tracers",Category.RENDER,false); add("ItemESP","Planned: dropped item highlighting",Category.RENDER,false);
  add("XRay","Planned: local rendering only; no anti-xray bypass",Category.RENDER,false);
  add("StashFinder","Planned: storage cluster analysis",Category.WORLD,false); add("PortalFinder","Planned: portal discovery",Category.WORLD,false);
  add("QuartzDetector","Quartz build scan is part of BaseFinder",Category.WORLD,false);
  add("AutoTool","Planned: tool selection",Category.MISC,false); add("FastPlace","Planned: placement assistance",Category.MISC,false);
  add("FastBreak","Planned: break assistance",Category.MISC,false); add("NoFall","Planned: no packet spoofing",Category.MOVEMENT,false);
  add("Step","Planned: step assistance",Category.MOVEMENT,false); add("Speed","Planned: movement assistance",Category.MOVEMENT,false);
  add("Flight","Planned: flight where permitted",Category.MOVEMENT,false); add("AutoFish","Planned: fishing automation",Category.MISC,false);
  add("FPS","Planned HUD metric",Category.HUD,false); add("Ping","Planned HUD metric",Category.HUD,false);
  add("Coordinates","Planned coordinates HUD",Category.HUD,false); add("ArmorHUD","Planned armor HUD",Category.HUD,false);
  add("Keystrokes","Planned key display",Category.HUD,false);
 }
 private static void add(String n,String d,Category c,boolean e){MODULES.add(new Module(n,d,c,e));}
 public static List<Module> all(){return MODULES;} public static Module find(String n){return MODULES.stream().filter(m->m.name.equals(n)).findFirst().orElse(null);}
 public static void toggle(String n){Module m=find(n);if(m!=null)m.enabled=!m.enabled;}
 public static void tick(MinecraftClient client){
  if(client.player==null||client.world==null)return;
  if(find("AutoSprint").enabled&&client.player.forwardSpeed>0&&!client.player.isSneaking()&&!client.player.isTouchingWater())client.player.setSprinting(true);
  if(find("AutoRespawn").enabled&&client.player.isDead())client.player.requestRespawn();
  if(find("Fullbright").enabled){SimpleOption<Double> o=client.options.getGamma();if(oldGamma<0)oldGamma=o.getValue();if(o.getValue()<15.0)o.setValue(15.0);}
  else if(oldGamma>=0){client.options.getGamma().setValue(oldGamma);oldGamma=-1;}
  AutoTotem.enabled=find("AutoTotem").enabled; BaseFinder.enabled=find("BaseFinder").enabled;
  AutoTotem.tick(client); BaseFinder.tick(client);
 }
 private ModuleManager(){}
}