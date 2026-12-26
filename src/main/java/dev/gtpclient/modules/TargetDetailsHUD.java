package dev.gtpclient.modules;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.entity.LivingEntity;
import net.minecraft.text.Text;
import net.minecraft.util.hit.EntityHitResult;
/** Equipment and status-effect inspection for the crosshair target. */
public final class TargetDetailsHUD{
 private TargetDetailsHUD(){}
 public static int equipment(DrawContext d,MinecraftClient mc,int x,int y){if(!(mc.crosshairTarget instanceof EntityHitResult hit)||!(hit.getEntity() instanceof LivingEntity target))return y;if(ModuleManager.settingValue("TargetEquipmentHUD","showHands",Boolean.class,true)){d.drawTextWithShadow(mc.textRenderer,Text.literal("Target main: "+target.getMainHandStack().getName().getString()),x,y,0xFFB9D9FF);y+=11;d.drawTextWithShadow(mc.textRenderer,Text.literal("Target off: "+target.getOffHandStack().getName().getString()),x,y,0xFFB9D9FF);y+=11;}if(ModuleManager.settingValue("TargetEquipmentHUD","showArmor",Boolean.class,true)){for(var stack:target.getArmorItems()){if(stack.isEmpty())continue;d.drawTextWithShadow(mc.textRenderer,Text.literal("Target armor: "+stack.getName().getString()),x,y,0xFFB8E8C4);y+=11;}}return y;}
 public static int effects(DrawContext d,MinecraftClient mc,int x,int y){if(!(mc.crosshairTarget instanceof EntityHitResult hit)||!(hit.getEntity() instanceof LivingEntity target))return y;int max=ModuleManager.settingValue("TargetEffectHUD","maxEffects",Integer.class,5),count=0;for(var effect:target.getStatusEffects()){if(count++>=max)break;String id=effect.getEffectType().getKey().map(k->k.getValue().toString()).orElse("effect");String value="Target effect: "+id;if(ModuleManager.settingValue("TargetEffectHUD","showDuration",Boolean.class,true))value+=" "+(effect.getDuration()/20)+"s";d.drawTextWithShadow(mc.textRenderer,Text.literal(value),x,y,0xFFFFD58A);y+=11;}return y;}
}
