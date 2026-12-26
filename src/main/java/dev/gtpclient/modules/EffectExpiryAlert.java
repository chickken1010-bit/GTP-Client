package dev.gtpclient.modules;
import net.minecraft.client.MinecraftClient;
import net.minecraft.text.Text;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
/** One-shot, per-effect expiry warnings with bounded state. */
public final class EffectExpiryAlert{
 private static final Map<String,Integer> NOTIFIED=new HashMap<>();private static int lastScan=-1_000_000_000;
 private EffectExpiryAlert(){}
 public static void tick(MinecraftClient mc){if(mc.player==null)return;if(mc.player.age<lastScan)lastScan=-1_000_000_000;if(mc.player.age-lastScan<10)return;lastScan=mc.player.age;int threshold=ModuleManager.settingValue("EffectExpiryAlert","thresholdSeconds",Integer.class,10)*20;boolean ambient=ModuleManager.settingValue("EffectExpiryAlert","includeAmbient",Boolean.class,false);Set<String> active=new HashSet<>();for(var effect:mc.player.getStatusEffects()){String id=effect.getEffectType().getKey().map(k->k.getValue().toString()).orElse(effect.getEffectType().toString());active.add(id);int duration=effect.getDuration();if(duration>=0&&duration<=threshold&&(!effect.isAmbient()||ambient)&&!NOTIFIED.containsKey(id)){mc.player.sendMessage(Text.literal("[BảoPlusClient] Effect expiring: "+id+" in "+(duration/20)+"s"),true);NOTIFIED.put(id,duration);}}NOTIFIED.keySet().retainAll(active);}
}
