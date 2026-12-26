package dev.gtpclient.modules;
import net.minecraft.client.MinecraftClient;import net.minecraft.client.util.InputUtil;import java.util.HashSet;import java.util.Set;
/** Rising-edge keyboard dispatcher for module keybinds. */
public final class ModuleKeybindManager{
 private static final Set<Integer> LAST_DOWN=new HashSet<>();private ModuleKeybindManager(){}
 public static void assign(ModuleManager.Module module,int keyCode){if(module==null)return;for(ModuleManager.Module other:ModuleManager.all())if(other!=module&&keyCode>0&&other.keybindCode==keyCode)other.keybindCode=0;module.keybindCode=Math.max(0,Math.min(400,keyCode));ConfigManager.save();}
 public static void tick(MinecraftClient client){if(client==null||client.getWindow()==null)return;if(client.currentScreen!=null){LAST_DOWN.clear();return;}long window=client.getWindow().getHandle();Set<Integer> down=new HashSet<>();for(ModuleManager.Module m:ModuleManager.all()){int key=m.keybindCode;if(key<=0)continue;if(InputUtil.isKeyPressed(window,key)){down.add(key);if(!LAST_DOWN.contains(key))ModuleManager.toggle(m.name);}}LAST_DOWN.clear();LAST_DOWN.addAll(down);}
}