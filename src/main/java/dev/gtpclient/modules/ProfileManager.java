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
            rootJson.addProperty("formatVersion",1);rootJson.add("modules",modules);Files.writeString(file,GSON.toJson(rootJson));return true;
        }catch(IOException e){return false;}
    }
    private static boolean loadFile(Path file){
        if(!Files.exists(file))return false;
        try{JsonElement parsed=JsonParser.parseString(Files.readString(file));if(!parsed.isJsonObject())return false;JsonObject rootJson=parsed.getAsJsonObject();JsonObject modules=rootJson.getAsJsonObject("modules");if(modules==null)return false;
            for(ModuleManager.Module module:ModuleManager.all()){JsonElement node=modules.get(module.name);if(node==null||!node.isJsonObject())continue;JsonObject entry=node.getAsJsonObject();if(entry.has("enabled")&&entry.get("enabled").isJsonPrimitive())module.enabled=entry.get("enabled").getAsBoolean();if(entry.has("keybind")){try{module.keybindCode=Math.max(0,Math.min(400,entry.get("keybind").getAsInt()));}catch(RuntimeException ignored){}}
                JsonObject settings=entry.has("settings")&&entry.get("settings").isJsonObject()?entry.getAsJsonObject("settings"):new JsonObject();for(ModuleSetting<?> setting:module.settings){JsonElement value=settings.get(setting.id());if(value!=null&&value.isJsonPrimitive())setting.deserialize(value.getAsString());}
            }
            return true;
        }catch(RuntimeException|IOException e){return false;}
    }
    private static void writeActive(){try{Files.createDirectories(root());Files.writeString(activeFile(),active);}catch(IOException ignored){}}
}
