package dev.gtpclient.modules;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.entity.projectile.ProjectileEntity;
import net.minecraft.entity.ItemEntity;
import net.minecraft.text.Text;
import java.util.Locale;
/** Bounded sensors for projectiles and dropped items already known to the client. */
public final class EntitySensors{
 private static int lastWarning=-1_000_000_000;private EntitySensors(){}
 public static int projectileRadar(DrawContext d,MinecraftClient mc,int x,int y){if(mc.player==null||mc.world==null)return y;int range=ModuleManager.settingValue("ProjectileRadar","range",Integer.class,32);var box=mc.player.getBoundingBox().expand(range);var found=mc.world.getEntitiesByClass(ProjectileEntity.class,box,e->true);double nearest=Double.MAX_VALUE;for(var p:found)nearest=Math.min(nearest,mc.player.squaredDistanceTo(p));String value="Projectiles: "+found.size();if(nearest<Double.MAX_VALUE)value+=" | nearest "+String.format(Locale.ROOT,"%.1fm",Math.sqrt(nearest));d.drawTextWithShadow(mc.textRenderer,Text.literal(value),x,y,0xFFFFB0A0);return y+11;}
 public static int droppedItems(DrawContext d,MinecraftClient mc,int x,int y){if(mc.player==null||mc.world==null)return y;int range=ModuleManager.settingValue("DroppedItemScanner","range",Integer.class,24);var found=mc.world.getEntitiesByClass(ItemEntity.class,mc.player.getBoundingBox().expand(range),e->true);int stacks=0;for(var item:found)stacks+=item.getStack().getCount();d.drawTextWithShadow(mc.textRenderer,Text.literal("Dropped items: "+found.size()+" entities / "+stacks+" items"),x,y,0xFFFFD58A);return y+11;}
 public static void projectileWarning(MinecraftClient mc){if(mc.player==null||mc.world==null)return;int now=mc.player.age;if(now<lastWarning)lastWarning=-1_000_000_000;int range=ModuleManager.settingValue("ProjectileWarning","range",Integer.class,16),cooldown=ModuleManager.settingValue("ProjectileWarning","cooldownSeconds",Integer.class,3)*20;var playerPos=mc.player.getPos();var box=mc.player.getBoundingBox().expand(range);for(var p:mc.world.getEntitiesByClass(ProjectileEntity.class,box,e->true)){var toward=playerPos.subtract(p.getPos());if(p.getVelocity().dotProduct(toward)>0&&mc.player.squaredDistanceTo(p)<=range*(double)range&&now-lastWarning>=cooldown){mc.player.sendMessage(Text.literal("[BảoPlusClient] Incoming projectile nearby ("+String.format(Locale.ROOT,"%.1f",Math.sqrt(mc.player.squaredDistanceTo(p)))+"m)"),true);lastWarning=now;break;}}}
}
