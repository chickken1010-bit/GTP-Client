package dev.gtpclient.modules;
import net.minecraft.client.MinecraftClient;
import net.minecraft.text.Text;
/** Independent, cooldown-limited player alerts. */
public final class PlayerAlerts{
 private static int lastHealth=-1_000_000_000,lastFood=-1_000_000_000,lastInventory=-1_000_000_000;
 private PlayerAlerts(){}
 public static void health(MinecraftClient mc){if(mc.player==null)return;int now=mc.player.age;if(now<lastHealth)lastHealth=-1_000_000_000;double threshold=ModuleManager.settingValue("HealthAlert","threshold",Double.class,8.0);int cooldown=ModuleManager.settingValue("HealthAlert","cooldownSeconds",Integer.class,10)*20;if(mc.player.getHealth()<=threshold&&now-lastHealth>=cooldown){mc.player.sendMessage(Text.literal("[BảoPlusClient] Low health: "+String.format(java.util.Locale.ROOT,"%.1f",mc.player.getHealth())+" HP"),true);lastHealth=now;}}
 public static void food(MinecraftClient mc){if(mc.player==null)return;int now=mc.player.age;if(now<lastFood)lastFood=-1_000_000_000;int threshold=ModuleManager.settingValue("FoodAlert","threshold",Integer.class,8);int cooldown=ModuleManager.settingValue("FoodAlert","cooldownSeconds",Integer.class,10)*20;if(mc.player.getHungerManager().getFoodLevel()<=threshold&&now-lastFood>=cooldown){mc.player.sendMessage(Text.literal("[BảoPlusClient] Low hunger: "+mc.player.getHungerManager().getFoodLevel()+"/20"),true);lastFood=now;}}
 public static void inventoryFull(MinecraftClient mc){if(mc.player==null)return;int now=mc.player.age;if(now<lastInventory)lastInventory=-1_000_000_000;int threshold=ModuleManager.settingValue("InventoryFullAlert","freeSlotThreshold",Integer.class,2);int cooldown=ModuleManager.settingValue("InventoryFullAlert","cooldownSeconds",Integer.class,15)*20;long free=mc.player.getInventory().main.stream().filter(net.minecraft.item.ItemStack::isEmpty).count();if(free<=threshold&&now-lastInventory>=cooldown){mc.player.sendMessage(Text.literal("[BảoPlusClient] Inventory nearly full: "+free+" free slots"),true);lastInventory=now;}}
}
