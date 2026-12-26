package dev.gtpclient.modules;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.ChatScreen;
import net.minecraft.client.gui.screen.ingame.HandledScreen;
import net.minecraft.client.gui.screen.ingame.InventoryScreen;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.Hand;
import net.minecraft.client.util.InputUtil;
import org.lwjgl.glfw.GLFW;
import net.minecraft.item.BlockItem;
import net.minecraft.util.hit.EntityHitResult;
import net.minecraft.util.math.Box;

public final class SimpleFeatures {
 public static int clickDelayTicks=2;
 public static int auraRange=4;
 public static int auraDelay=10;
 public static boolean zoomHeld=false;
 private static int auraWait=0,clickWait=0,afkWait=0,parkourWait=0; private static boolean autoWalkWasOn=false,safeWalkForced=false,inventoryMoveWasActive=false;
 private static double originalFov=-1.0;
 private SimpleFeatures(){}
 private static void applyInventoryMoveKeys(MinecraftClient mc){long window=mc.getWindow().getHandle();mc.options.forwardKey.setPressed(InputUtil.isKeyPressed(window,GLFW.GLFW_KEY_W));mc.options.leftKey.setPressed(InputUtil.isKeyPressed(window,GLFW.GLFW_KEY_A));mc.options.backKey.setPressed(InputUtil.isKeyPressed(window,GLFW.GLFW_KEY_S));mc.options.rightKey.setPressed(InputUtil.isKeyPressed(window,GLFW.GLFW_KEY_D));mc.options.jumpKey.setPressed(InputUtil.isKeyPressed(window,GLFW.GLFW_KEY_SPACE));mc.options.sneakKey.setPressed(InputUtil.isKeyPressed(window,GLFW.GLFW_KEY_LEFT_SHIFT));}
 private static void syncInventoryMoveKeys(MinecraftClient mc){long window=mc.getWindow().getHandle();mc.options.forwardKey.setPressed(InputUtil.isKeyPressed(window,GLFW.GLFW_KEY_W));mc.options.leftKey.setPressed(InputUtil.isKeyPressed(window,GLFW.GLFW_KEY_A));mc.options.backKey.setPressed(InputUtil.isKeyPressed(window,GLFW.GLFW_KEY_S));mc.options.rightKey.setPressed(InputUtil.isKeyPressed(window,GLFW.GLFW_KEY_D));mc.options.jumpKey.setPressed(InputUtil.isKeyPressed(window,GLFW.GLFW_KEY_SPACE));mc.options.sneakKey.setPressed(InputUtil.isKeyPressed(window,GLFW.GLFW_KEY_LEFT_SHIFT));}

 public static void tick(MinecraftClient mc){
  if(mc.player==null||mc.world==null)return;
  var p=mc.player;
  if(ModuleManager.on("Zoom")&&zoomHeld){if(originalFov<0)originalFov=mc.options.getFov().getValue();mc.options.getFov().setValue((int)Math.max(25,originalFov/(double)ModuleManager.settingValue("Zoom","fovDivisor",Integer.class,ModuleSettings.zoomDivisor)));}
  else if(originalFov>=0){mc.options.getFov().setValue((int)originalFov);originalFov=-1.0;}
  if(ModuleManager.on("SafeWalk")&&p.isOnGround()&&p.forwardSpeed!=0){var v=p.getRotationVector();double edgeDistance=ModuleManager.settingValue("SafeWalk","edgeDistance",Double.class,0.55);var edge=net.minecraft.util.math.BlockPos.ofFloored(p.getX()+v.x*edgeDistance,p.getY()-0.1,p.getZ()+v.z*edgeDistance);safeWalkForced=mc.world.getBlockState(edge).isAir();if(safeWalkForced)p.setSneaking(true);}
  else if(safeWalkForced){if(!mc.options.sneakKey.isPressed()&&!ModuleManager.on("AutoSneak"))p.setSneaking(false);safeWalkForced=false;}
  if(ModuleManager.on("Parkour")&&p.isOnGround()&&p.forwardSpeed>0.05f){if(parkourWait>0)parkourWait--;else{var v=p.getRotationVector();double edgeDistance=ModuleManager.settingValue("Parkour","edgeDistance",Double.class,0.8);var edge=net.minecraft.util.math.BlockPos.ofFloored(p.getX()+v.x*edgeDistance,p.getY()-0.1,p.getZ()+v.z*edgeDistance);if(mc.world.getBlockState(edge).isAir()){p.jump();parkourWait=ModuleManager.settingValue("Parkour","cooldownTicks",Integer.class,6);}}}else if(parkourWait>0)parkourWait--;
  if(ModuleManager.on("Jesus")&&p.isTouchingWater()&&(!ModuleManager.settingValue("Jesus","requireSurface",Boolean.class,true)||!p.isSubmergedInWater())){var waterVelocity=p.getVelocity();double surfaceVelocity=ModuleManager.settingValue("Jesus","surfaceVelocity",Double.class,0.08);if(waterVelocity.y<surfaceVelocity)p.setVelocity(waterVelocity.x,surfaceVelocity,waterVelocity.z);}
  if(ModuleManager.on("ElytraFly")&&p.isFallFlying()){var look=p.getRotationVector();var glide=p.getVelocity();p.setVelocity(glide.x*0.99+look.x*(ModuleManager.settingValue("ElytraFly","boost",Double.class,ModuleSettings.elytraBoost/1000.0)),glide.y*0.99+look.y*((ModuleManager.settingValue("ElytraFly","boost",Double.class,ModuleSettings.elytraBoost/1000.0)/1.4)),glide.z*0.99+look.z*(ModuleSettings.elytraBoost/1000.0));}
  if(ModuleManager.on("Speed")&&p.forwardSpeed!=0&&p.isOnGround()){var look=p.getRotationVector();p.addVelocity(look.x*(ModuleManager.settingValue("Speed","boost",Double.class,ModuleSettings.speedBoost/1000.0)),0.0,look.z*(ModuleSettings.speedBoost/1000.0));}
  if(ModuleManager.on("Velocity")&&p.hurtTime>0){var v=p.getVelocity();p.setVelocity(v.x*ModuleManager.settingValue("Velocity","horizontalScale",Double.class,0.45),v.y,v.z*ModuleManager.settingValue("Velocity","horizontalScale",Double.class,0.45));}
  if(ModuleManager.on("InventoryMove")&&mc.currentScreen!=null){
   boolean allowed;
   if(mc.currentScreen instanceof InventoryScreen)allowed=ModuleManager.settingValue("InventoryMove","allowInventory",Boolean.class,true);
   else if(mc.currentScreen instanceof ChatScreen)allowed=ModuleManager.settingValue("InventoryMove","allowChat",Boolean.class,false);
   else if(mc.currentScreen instanceof HandledScreen<?>)allowed=ModuleManager.settingValue("InventoryMove","allowContainers",Boolean.class,true);
   else allowed=ModuleManager.settingValue("InventoryMove","allowOtherScreens",Boolean.class,false);
   if(allowed){applyInventoryMoveKeys(mc);inventoryMoveWasActive=true;}
   else if(inventoryMoveWasActive){syncInventoryMoveKeys(mc);inventoryMoveWasActive=false;}
  }else if(inventoryMoveWasActive){syncInventoryMoveKeys(mc);inventoryMoveWasActive=false;}
  if(mc.currentScreen==null&&ModuleManager.on("FastPlace")&&mc.options.useKey.isPressed()&&mc.crosshairTarget instanceof net.minecraft.util.hit.BlockHitResult placeHit&&(!ModuleManager.settingValue("FastPlace","onlyBlocks",Boolean.class,true)||p.getMainHandStack().getItem() instanceof BlockItem)&&p.age%ModuleManager.settingValue("FastPlace","intervalTicks",Integer.class,2)==0){mc.interactionManager.interactBlock(p,Hand.MAIN_HAND,placeHit);p.swingHand(Hand.MAIN_HAND);}
  if(mc.currentScreen==null&&ModuleManager.on("FastBreak")&&mc.options.attackKey.isPressed()&&mc.crosshairTarget instanceof net.minecraft.util.hit.BlockHitResult breakHit&&(!ModuleManager.settingValue("FastBreak","onlyOnGround",Boolean.class,false)||p.isOnGround())&&p.age%ModuleManager.settingValue("FastBreak","intervalTicks",Integer.class,1)==0){mc.interactionManager.updateBlockBreakingProgress(breakHit.getBlockPos(),breakHit.getSide());}
  if(ModuleManager.on("AutoWalk")&&(mc.currentScreen==null||ModuleManager.settingValue("AutoWalk","whileScreenOpen",Boolean.class,false))){mc.options.forwardKey.setPressed(true);autoWalkWasOn=true;}else if(autoWalkWasOn){mc.options.forwardKey.setPressed(false);autoWalkWasOn=false;}
  if(ModuleManager.on("AutoSwim")&&p.isTouchingWater()&&p.forwardSpeed!=0&&p.age%ModuleManager.settingValue("AutoSwim","intervalTicks",Integer.class,8)==0)p.jump();
  if(ModuleManager.on("AntiAFK")){if(afkWait>0)afkWait--;else{p.setYaw(p.getYaw()+ModuleManager.settingValue("AntiAFK","yawDegrees",Double.class,2.0).floatValue());afkWait=ModuleManager.settingValue("AntiAFK","intervalTicks",Integer.class,80);}}
  if(ModuleManager.on("AutoJump")&&p.isOnGround()&&(!ModuleManager.settingValue("AutoJump","forwardOnly",Boolean.class,true)||p.forwardSpeed>0.01f)&&p.age%ModuleManager.settingValue("AutoJump","intervalTicks",Integer.class,4)==0)p.jump();
  if(ModuleManager.on("AutoSneak")&&(!ModuleManager.settingValue("AutoSneak","onlyWhileMoving",Boolean.class,false)||p.forwardSpeed!=0||p.sidewaysSpeed!=0))p.setSneaking(true);else if(p.isSneaking()&&!mc.options.sneakKey.isPressed()&&!safeWalkForced)p.setSneaking(false);
  if(ModuleManager.on("AntiBlindness")){if(ModuleManager.settingValue("AntiBlindness","removeBlindness",Boolean.class,true))p.removeStatusEffect(net.minecraft.entity.effect.StatusEffects.BLINDNESS);if(ModuleManager.settingValue("AntiBlindness","removeDarkness",Boolean.class,true))p.removeStatusEffect(net.minecraft.entity.effect.StatusEffects.DARKNESS);}
  if(ModuleManager.on("Criticals")&&mc.crosshairTarget instanceof EntityHitResult critHit&&critHit.getEntity() instanceof LivingEntity critTarget&&valid(p,critTarget,ModuleManager.settingValue("Criticals","range",Double.class,(double)ModuleSettings.triggerRange))&&p.fallDistance>0.0f&&!p.isOnGround()&&!p.isTouchingWater()&&p.getAttackCooldownProgress(0.0f)>=1.0f){p.attack(critTarget);p.swingHand(Hand.MAIN_HAND);}
  if(ModuleManager.on("TriggerBot")&&mc.crosshairTarget instanceof EntityHitResult hit && hit.getEntity() instanceof LivingEntity target && valid(p,target,ModuleManager.settingValue("TriggerBot","range",Double.class,(double)ModuleSettings.triggerRange))){
   if(p.getAttackCooldownProgress(0.0f)>=1.0f){p.attack(target);p.swingHand(Hand.MAIN_HAND);}
  }
  if(ModuleManager.on("AutoClicker")&&mc.crosshairTarget instanceof EntityHitResult hit && hit.getEntity() instanceof LivingEntity target && valid(p,target,ModuleManager.settingValue("AutoClicker","range",Double.class,4.2))){
   if(clickWait>0)clickWait--;else if(p.getAttackCooldownProgress(0.0f)>=1.0f){p.attack(target);p.swingHand(Hand.MAIN_HAND);clickWait=Math.max(1,ModuleManager.settingValue("AutoClicker","delayTicks",Integer.class,clickDelayTicks));}
  }else clickWait=0;
  if(ModuleManager.on("AimAssist")){
   LivingEntity aim=mc.world.getEntitiesByClass(LivingEntity.class,p.getBoundingBox().expand(ModuleManager.settingValue("AimAssist","range",Double.class,(double)ModuleSettings.aimRange)),e->valid(p,e,ModuleManager.settingValue("AimAssist","range",Double.class,(double)ModuleSettings.aimRange))).stream().min((a,b)->Double.compare(p.squaredDistanceTo(a),p.squaredDistanceTo(b))).orElse(null);
   if(aim!=null){double dx=aim.getX()-p.getX(),dy=aim.getEyeY()-p.getEyeY(),dz=aim.getZ()-p.getZ();double horizontal=Math.sqrt(dx*dx+dz*dz);float yaw=(float)(Math.toDegrees(Math.atan2(dz,dx))-90.0);float pitch=(float)-Math.toDegrees(Math.atan2(dy,horizontal));p.setYaw(p.getYaw()+(yaw-p.getYaw())*(ModuleManager.settingValue("AimAssist","strength",Double.class,(double)ModuleSettings.aimStrength).floatValue()/100.0f));p.setPitch(p.getPitch()+(pitch-p.getPitch())*0.12f);}
  }
  if(ModuleManager.on("KillAura")){
   if(auraWait>0)auraWait--;else{
    LivingEntity target=mc.world.getEntitiesByClass(LivingEntity.class,p.getBoundingBox().expand(ModuleManager.settingValue("KillAura","range",Double.class,(double)auraRange)),e->valid(p,e,ModuleManager.settingValue("KillAura","range",Double.class,(double)auraRange))).stream()
      .filter(e->!(e instanceof PlayerEntity pl && (pl.isCreative()||pl.isSpectator())))
      .min((a,b)->Double.compare(p.squaredDistanceTo(a),p.squaredDistanceTo(b))).orElse(null);
    if(target!=null&&p.getAttackCooldownProgress(0.0f)>=1.0f){p.attack(target);p.swingHand(Hand.MAIN_HAND);auraWait=Math.max(1,ModuleManager.settingValue("KillAura","delayTicks",Integer.class,auraDelay));}
   }
  }else auraWait=0;
 }
 private static boolean valid(PlayerEntity p,LivingEntity e,double range){return e!=p&&e.isAlive()&&!e.isRemoved()&&p.squaredDistanceTo(e)<=range*range;}
}