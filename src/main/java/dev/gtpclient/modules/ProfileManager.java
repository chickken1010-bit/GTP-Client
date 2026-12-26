package dev.gtpclient.modules;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import net.minecraft.client.MinecraftClient;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.TreeSet;

/** Named JSON profiles for enabled modules, keybinds and typed settings. */
public final class ProfileManager {
    private static final Gson GSON=new GsonBuilder().setPrettyPrinting().create();
    private static String active="default";
    private ProfileManager(){}
    public static String activeProfile(){return active;}
    private static boolean valid(String name){return name!=null&&name.matches("[A-Za-z0-9_-]{1,32}");}
    private static Path root(){return MinecraftClient.getInstance().runDirectory.toPath().resolve("config").resolve("baoplusclient");}
    private static Path profiles(){return root().resolve("profiles");}
    private static Path exports(){return root().resolve("exports");}
    private static Path profile(String name){return profiles().resolve(name+".json");}
    private static Path activeFile(){return root().resolve("active-profile.txt");}

    public static void loadActive(){
        try{Path f=activeFile();if(Files.exists(f)){String n=Files.readString(f).trim();if(valid(n))active=n;}}catch(IOException ignored){}
        if(!loadFile(profile(active)))loadFile(profile("default"));
    }
    public static void saveActive(){saveFile(profile(active));}
    public static boolean saveAs(String name){if(!valid(name))return false;if(!saveFile(profile(name)))return false;active=name;writeActive();return true;}
    public static boolean load(String name){if(!valid(name)||!loadFile(profile(name)))return false;active=name;writeActive();return true;}
    public static List<String> listProfiles(){
        TreeSet<String> names=new TreeSet<>();try{Files.createDirectories(profiles());try(var stream=Files.list(profiles())){stream.filter(p->p.getFileName().toString().endsWith(".json")).forEach(p->names.add(p.getFileName().toString().replaceFirst("\\.json$","")));}}catch(IOException ignored){}
        if(names.isEmpty())names.add("default");return new ArrayList<>(names);
    }
    public static boolean exportProfile(String name){
        if(!valid(name))return false;Path src=profile(name);if(!Files.exists(src)&&name.equals(active))saveActive();if(!Files.exists(src))return false;
        try{Files.createDirectories(exports());Files.copy(src,exports().resolve(name+".json"),java.nio.file.StandardCopyOption.REPLACE_EXISTING);return true;}catch(IOException e){return false;}
    }
    public static boolean importProfile(String name){
        if(!valid(name))return false;Path src=exports().resolve(name+".json");if(!Files.exists(src))return false;
        try{Files.createDirectories(profiles());Files.copy(src,profile(name),java.nio.file.StandardCopyOption.REPLACE_EXISTING);return load(name);}catch(IOException e){return false;}
    }
    private static boolean saveFile(Path file){
        try{Files.createDirectories(file.getParent());JsonObject rootJson=new JsonObject(),modules=new JsonObject();
            for(ModuleManager.Module module:ModuleManager.all()){JsonObject entry=new JsonObject();entry.addProperty("enabled",module.enabled);entry.addProperty("keybind",module.keybindCode);JsonObject settings=new JsonObject();for(ModuleSetting<?> setting:module.settings)settings.addProperty(setting.id(),setting.serialize());entry.add("settings",settings);modules.add(module.name,entry);}
            JsonObject legacy=new JsonObject();
            legacy.addProperty("autototem.delay",AutoTotem.delayTicks);legacy.addProperty("basefinder.radius",BaseFinder.radius);legacy.addProperty("basefinder.quartz",BaseFinder.minQuartz);legacy.addProperty("basefinder.storage",BaseFinder.minStorage);legacy.addProperty("timer.rate",ModuleManager.timerRate);legacy.addProperty("autoclicker.delay",SimpleFeatures.clickDelayTicks);legacy.addProperty("killaura.range",SimpleFeatures.auraRange);legacy.addProperty("killaura.delay",SimpleFeatures.auraDelay);legacy.addProperty("autoeat.hunger",PlayerFeatures.hungerThreshold);
            legacy.addProperty("performance.hideParticles",PerformanceSettings.hideParticles);legacy.addProperty("performance.throughWallPlayers",PerformanceSettings.throughWallPlayers);legacy.addProperty("performance.throughWallStorage",PerformanceSettings.throughWallStorage);legacy.addProperty("performance.itemRange",PerformanceSettings.itemRange);legacy.addProperty("performance.itemClusterRadius",PerformanceSettings.itemClusterRadius);legacy.addProperty("performance.targetFps",PerformanceSettings.targetFps);legacy.addProperty("performance.minViewDistance",PerformanceSettings.minViewDistance);legacy.addProperty("performance.maxViewDistance",PerformanceSettings.maxViewDistance);legacy.addProperty("world.holeRadius",WorldFeatures.holeRadius);
            legacy.addProperty("aim.range",ModuleSettings.aimRange);legacy.addProperty("aim.strength",ModuleSettings.aimStrength);legacy.addProperty("trigger.range",ModuleSettings.triggerRange);legacy.addProperty("speed.boost",ModuleSettings.speedBoost);legacy.addProperty("elytra.boost",ModuleSettings.elytraBoost);legacy.addProperty("zoom.divisor",ModuleSettings.zoomDivisor);legacy.addProperty("shield.range",ModuleSettings.autoShieldRange);legacy.addProperty("esp.range",ModuleSettings.espRange);legacy.addProperty("chunk.radius",ModuleSettings.chunkBorderRadius);legacy.addProperty("durability.percent",ModuleSettings.durabilityPercent);
            rootJson.addProperty("formatVersion",1);rootJson.add("modules",modules);rootJson.add("legacy",legacy);Files.writeString(file,GSON.toJson(rootJson));return true;
        }catch(IOException e){return false;}
    }
    private static boolean loadFile(Path file){
        if(!Files.exists(file))return false;
        try{JsonElement parsed=JsonParser.parseString(Files.readString(file));if(!parsed.isJsonObject())return false;JsonObject rootJson=parsed.getAsJsonObject();for(ModuleManager.Module module:ModuleManager.all())ModuleRuntime.transition(module,false);if(rootJson.has("formatVersion")&&rootJson.get("formatVersion").getAsInt()>1)return false;JsonObject modules=rootJson.getAsJsonObject("modules");if(modules==null)return false;
            for(ModuleManager.Module module:ModuleManager.all()){JsonElement node=modules.get(module.name);if(node==null||!node.isJsonObject())continue;JsonObject entry=node.getAsJsonObject();if(entry.has("enabled")&&entry.get("enabled").isJsonPrimitive()){boolean desired=entry.get("enabled").getAsBoolean();String conflict=desired?ModuleDependencyManager.conflictFor(module.name):null;if(conflict==null)ModuleRuntime.transition(module,desired);else{module.enabled=false;module.lastError=conflict;}}if(entry.has("keybind")){try{module.keybindCode=Math.max(0,Math.min(400,entry.get("keybind").getAsInt()));}catch(RuntimeException ignored){}}
                JsonObject settings=entry.has("settings")&&entry.get("settings").isJsonObject()?entry.getAsJsonObject("settings"):new JsonObject();for(ModuleSetting<?> setting:module.settings){JsonElement value=settings.get(setting.id());if(value!=null&&value.isJsonPrimitive())setting.deserialize(value.getAsString());}
            }
            JsonObject legacy=rootJson.has("legacy")&&rootJson.get("legacy").isJsonObject()?rootJson.getAsJsonObject("legacy"):new JsonObject();
            AutoTotem.delayTicks=integer(legacy,"autototem.delay",AutoTotem.delayTicks,1,40);BaseFinder.radius=integer(legacy,"basefinder.radius",BaseFinder.radius,1,12);BaseFinder.minQuartz=integer(legacy,"basefinder.quartz",BaseFinder.minQuartz,4,128);BaseFinder.minStorage=integer(legacy,"basefinder.storage",BaseFinder.minStorage,1,20);ModuleManager.timerRate=integer(legacy,"timer.rate",ModuleManager.timerRate,15,60);SimpleFeatures.clickDelayTicks=integer(legacy,"autoclicker.delay",SimpleFeatures.clickDelayTicks,1,20);SimpleFeatures.auraRange=integer(legacy,"killaura.range",SimpleFeatures.auraRange,2,6);SimpleFeatures.auraDelay=integer(legacy,"killaura.delay",SimpleFeatures.auraDelay,1,30);PlayerFeatures.hungerThreshold=integer(legacy,"autoeat.hunger",PlayerFeatures.hungerThreshold,1,20);
            PerformanceSettings.hideParticles=bool(legacy,"performance.hideParticles",PerformanceSettings.hideParticles);PerformanceSettings.throughWallPlayers=bool(legacy,"performance.throughWallPlayers",PerformanceSettings.throughWallPlayers);PerformanceSettings.throughWallStorage=bool(legacy,"performance.throughWallStorage",PerformanceSettings.throughWallStorage);PerformanceSettings.itemRange=integer(legacy,"performance.itemRange",PerformanceSettings.itemRange,4,48);PerformanceSettings.itemClusterRadius=integer(legacy,"performance.itemClusterRadius",PerformanceSettings.itemClusterRadius,1,12);PerformanceSettings.targetFps=integer(legacy,"performance.targetFps",PerformanceSettings.targetFps,20,120);PerformanceSettings.minViewDistance=integer(legacy,"performance.minViewDistance",PerformanceSettings.minViewDistance,2,16);PerformanceSettings.maxViewDistance=integer(legacy,"performance.maxViewDistance",PerformanceSettings.maxViewDistance,4,32);WorldFeatures.holeRadius=integer(legacy,"world.holeRadius",WorldFeatures.holeRadius,2,16);
            ModuleSettings.aimRange=integer(legacy,"aim.range",ModuleSettings.aimRange,2,12);ModuleSettings.aimStrength=integer(legacy,"aim.strength",ModuleSettings.aimStrength,1,50);ModuleSettings.triggerRange=integer(legacy,"trigger.range",ModuleSettings.triggerRange,2,8);ModuleSettings.speedBoost=integer(legacy,"speed.boost",ModuleSettings.speedBoost,5,80);ModuleSettings.elytraBoost=integer(legacy,"elytra.boost",ModuleSettings.elytraBoost,5,100);ModuleSettings.zoomDivisor=integer(legacy,"zoom.divisor",ModuleSettings.zoomDivisor,2,8);ModuleSettings.autoShieldRange=integer(legacy,"shield.range",ModuleSettings.autoShieldRange,2,10);ModuleSettings.espRange=integer(legacy,"esp.range",ModuleSettings.espRange,8,128);ModuleSettings.chunkBorderRadius=integer(legacy,"chunk.radius",ModuleSettings.chunkBorderRadius,0,4);ModuleSettings.durabilityPercent=integer(legacy,"durability.percent",ModuleSettings.durabilityPercent,5,60);
            return true;
        }catch(RuntimeException|IOException e){return false;}
    }
    private static boolean bool(JsonObject o,String k,boolean d){try{return o.has(k)?o.get(k).getAsBoolean():d;}catch(RuntimeException e){return d;}}
    private static int integer(JsonObject o,String k,int d,int min,int max){try{return o.has(k)?Math.max(min,Math.min(max,o.get(k).getAsInt())):d;}catch(RuntimeException e){return d;}}
    private static void writeActive(){try{Files.createDirectories(root());Files.writeString(activeFile(),active);}catch(IOException ignored){}}
}
