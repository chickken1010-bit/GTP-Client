package dev.gtpclient.modules;

import net.minecraft.client.MinecraftClient;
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
 private static int auraWait=0,clickWait=0,triggerWait=0,afkWait=0,parkourWait=0; private static boolean autoWalkWasOn=false,autoWalkOriginalForward=false,safeWalkForced=false,safeWalkOriginalSneaking=false,inventoryMoveWasApplied=false; private static boolean[] inventoryMoveOriginal=null;
 private static double originalFov=-1.0;
 private SimpleFeatures(){}
 public static void tick(MinecraftClient mc){
  if(mc.player==null||mc.world==null){cleanup(mc);return;}
  var p=mc.player;
  ModuleSettings.aimRange=ModuleManager.settingValue("AimAssist","range",Integer.class,ModuleSettings.aimRange);
  ModuleSettings.aimStrength=ModuleManager.settingValue("AimAssist","strength",Integer.class,ModuleSettings.aimStrength);
  int aimFov=ModuleManager.settingValue("AimAssist","fov",Integer.class,90);
  boolean aimPlayersOnly=ModuleManager.settingValue("AimAssist","playersOnly",Boolean.class,true);
  boolean aimLineOfSight=ModuleManager.settingValue("AimAssist","requireLineOfSight",Boolean.class,true);
  auraRange=(int)Math.round(ModuleManager.settingValue("KillAura","range",Double.class,(double)auraRange));
  auraDelay=ModuleManager.settingValue("KillAura","delayTicks",Integer.class,0);
  boolean auraPlayersOnly=ModuleManager.settingValue("KillAura","playersOnly",Boolean.class,true);
  boolean auraLineOfSight=ModuleManager.settingValue("KillAura","requireLineOfSight",Boolean.class,true);
  int auraFov=ModuleManager.settingValue("KillAura","maxFov",Integer.class,120);
  int auraRotation=ModuleManager.settingValue("KillAura","rotationStrength",Integer.class,65);
  ModuleSettings.triggerRange=(int)Math.round(ModuleManager.settingValue("TriggerBot","range",Double.class,(double)ModuleSettings.triggerRange));
  clickDelayTicks=ModuleManager.settingValue("AutoClicker","delayTicks",Integer.class,clickDelayTicks);
  boolean triggerPlayersOnly=ModuleManager.settingValue("TriggerBot","playersOnly",Boolean.class,true);
  int triggerDelay=ModuleManager.settingValue("TriggerBot","delayTicks",Integer.class,0);
  boolean clickPlayersOnly=ModuleManager.settingValue("AutoClicker","playersOnly",Boolean.class,true);
  boolean clickWeaponOnly=ModuleManager.settingValue("AutoClicker","weaponOnly",Boolean.class,true);
  if(ModuleManager.on("Zoom")&&zoomHeld){if(originalFov<0)originalFov=mc.options.getFov().getValue();mc.options.getFov().setValue((int)Math.max(25,originalFov/(double)ModuleSettings.zoomDivisor));}
  else if(originalFov>=0){mc.options.getFov().setValue((int)originalFov);originalFov=-1.0;}
  if(ModuleManager.on("SafeWalk")&&p.isOnGround()&&p.forwardSpeed!=0){var v=p.getRotationVector();var edge=net.minecraft.util.math.BlockPos.ofFloored(p.getX()+v.x*0.55,p.getY()-0.1,p.getZ()+v.z*0.55);boolean shouldSneak=mc.world.getBlockState(edge).isAir();if(shouldSneak){if(!safeWalkForced)safeWalkOriginalSneaking=p.isSneaking();safeWalkForced=true;p.setSneaking(true);}else restoreSafeWalk(mc);}
  else restoreSafeWalk(mc);
  if(ModuleManager.on("Parkour")&&p.isOnGround()&&p.forwardSpeed>0.05f){if(parkourWait>0)parkourWait--;else{var v=p.getRotationVector();var edge=net.minecraft.util.math.BlockPos.ofFloored(p.getX()+v.x*0.8,p.getY()-0.1,p.getZ()+v.z*0.8);if(mc.world.getBlockState(edge).isAir()){p.jump();parkourWait=6;}}}else if(parkourWait>0)parkourWait--;
  if(ModuleManager.on("Jesus")&&p.isTouchingWater()&&!p.isSubmergedInWater()){var waterVelocity=p.getVelocity();if(waterVelocity.y<0.0)p.setVelocity(waterVelocity.x,0.08,waterVelocity.z);}
  if(ModuleManager.on("ElytraFly")&&p.isFallFlying()){var look=p.getRotationVector();var glide=p.getVelocity();p.setVelocity(glide.x*0.99+look.x*(ModuleSettings.elytraBoost/1000.0),glide.y*0.99+look.y*(ModuleSettings.elytraBoost/1400.0),glide.z*0.99+look.z*(ModuleSettings.elytraBoost/1000.0));}
  if(ModuleManager.on("Speed")&&p.forwardSpeed!=0&&p.isOnGround()){var look=p.getRotationVector();p.addVelocity(look.x*(ModuleSettings.speedBoost/1000.0),0.0,look.z*(ModuleSettings.speedBoost/1000.0));}
  if(ModuleManager.on("Velocity")&&p.hurtTime>0){var v=p.getVelocity();int horizontal=ModuleManager.settingValue("Velocity","horizontal",Integer.class,45),vertical=ModuleManager.settingValue("Velocity","vertical",Integer.class,100);p.setVelocity(v.x*(horizontal/100.0),v.y*(vertical/100.0),v.z*(horizontal/100.0));}
  if(mc.currentScreen!=null&&ModuleManager.on("InventoryMove")){
   if(!inventoryMoveWasApplied){inventoryMoveOriginal=new boolean[]{mc.options.forwardKey.isPressed(),mc.options.leftKey.isPressed(),mc.options.backKey.isPressed(),mc.options.rightKey.isPressed(),mc.options.jumpKey.isPressed(),mc.options.sneakKey.isPressed()};inventoryMoveWasApplied=true;}
   long window=mc.getWindow().getHandle();
   mc.options.forwardKey.setPressed(InputUtil.isKeyPressed(window,GLFW.GLFW_KEY_W));
   mc.options.leftKey.setPressed(InputUtil.isKeyPressed(window,GLFW.GLFW_KEY_A));
   mc.options.backKey.setPressed(InputUtil.isKeyPressed(window,GLFW.GLFW_KEY_S));
   mc.options.rightKey.setPressed(InputUtil.isKeyPressed(window,GLFW.GLFW_KEY_D));
   mc.options.jumpKey.setPressed(InputUtil.isKeyPressed(window,GLFW.GLFW_KEY_SPACE));
   mc.options.sneakKey.setPressed(InputUtil.isKeyPressed(window,GLFW.GLFW_KEY_LEFT_SHIFT));
  }else restoreInventoryMove(mc);
  if(mc.currentScreen==null&&ModuleManager.on("FastPlace")&&mc.options.useKey.isPressed()&&mc.crosshairTarget instanceof net.minecraft.util.hit.BlockHitResult placeHit&&p.getMainHandStack().getItem() instanceof BlockItem&&p.age%2==0){mc.interactionManager.interactBlock(p,Hand.MAIN_HAND,placeHit);p.swingHand(Hand.MAIN_HAND);}
  if(mc.currentScreen==null&&ModuleManager.on("FastBreak")&&mc.options.attackKey.isPressed()&&mc.crosshairTarget instanceof net.minecraft.util.hit.BlockHitResult breakHit){mc.interactionManager.updateBlockBreakingProgress(breakHit.getBlockPos(),breakHit.getSide());}
  if(ModuleManager.on("AutoWalk")){if(!autoWalkWasOn){autoWalkOriginalForward=mc.options.forwardKey.isPressed();autoWalkWasOn=true;}mc.options.forwardKey.setPressed(true);}else restoreAutoWalk(mc);
  if(ModuleManager.on("AutoSwim")&&p.isTouchingWater()&&p.forwardSpeed!=0&&p.age%8==0)p.jump();
  if(ModuleManager.on("AntiAFK")){if(afkWait>0)afkWait--;else{p.setYaw(p.getYaw()+2.0f);afkWait=80;}}
  if(ModuleManager.on("AutoJump")&&p.isOnGround()&&p.forwardSpeed!=0)p.jump();
  if(ModuleManager.on("AutoSneak"))p.setSneaking(true);else if(p.isSneaking()&&!mc.options.sneakKey.isPressed()&&!safeWalkForced)p.setSneaking(false);
  if(ModuleManager.on("AntiBlindness")){p.removeStatusEffect(net.minecraft.entity.effect.StatusEffects.BLINDNESS);p.removeStatusEffect(net.minecraft.entity.effect.StatusEffects.DARKNESS);}
  if(triggerWait>0)triggerWait--;
  if(ModuleManager.on("Criticals")&&mc.crosshairTarget instanceof EntityHitResult critHit&&critHit.getEntity() instanceof LivingEntity critTarget&&valid(p,critTarget,ModuleSettings.triggerRange)&&p.fallDistance>0.0f&&!p.isOnGround()&&!p.isTouchingWater()&&p.getAttackCooldownProgress(0.0f)>=0.9f){p.attack(critTarget);p.swingHand(Hand.MAIN_HAND);}
  if(ModuleManager.on("TriggerBot")&&mc.crosshairTarget instanceof EntityHitResult hit&&hit.getEntity() instanceof LivingEntity target&&valid(p,target,ModuleSettings.triggerRange)&&(!triggerPlayersOnly||target instanceof PlayerEntity)){
   if(triggerWait==0&&p.getAttackCooldownProgress(0.0f)>=0.9f){p.attack(target);p.swingHand(Hand.MAIN_HAND);triggerWait=Math.max(0,triggerDelay);}
  }else triggerWait=0;
  if(ModuleManager.on("AutoClicker")&&mc.crosshairTarget instanceof EntityHitResult hit&&hit.getEntity() instanceof LivingEntity target&&valid(p,target,4.2)&&(!clickPlayersOnly||target instanceof PlayerEntity)&&(!clickWeaponOnly||p.getMainHandStack().getItem() instanceof net.minecraft.item.SwordItem||p.getMainHandStack().getItem() instanceof net.minecraft.item.AxeItem)){
   if(clickWait>0)clickWait--;else if(p.getAttackCooldownProgress(0.0f)>=0.9f){p.attack(target);p.swingHand(Hand.MAIN_HAND);clickWait=Math.max(1,clickDelayTicks);}
  }else clickWait=0;
  if(ModuleManager.on("AimAssist")){
   LivingEntity aim=mc.world.getEntitiesByClass(LivingEntity.class,p.getBoundingBox().expand(ModuleSettings.aimRange),e->valid(p,e,ModuleSettings.aimRange)&&(!aimPlayersOnly||e instanceof PlayerEntity)&&(!aimLineOfSight||p.canSee(e))&&yawDifference(p,e)<=aimFov/2.0f)
    .stream().min((a,b)->Double.compare(targetScore(p,a),targetScore(p,b))).orElse(null);
   if(aim!=null)rotateToward(p,aim,ModuleSettings.aimStrength/100.0f);
  }
  if(ModuleManager.on("KillAura")){
   if(auraWait>0)auraWait--;else{
    LivingEntity target=mc.world.getEntitiesByClass(LivingEntity.class,p.getBoundingBox().expand(auraRange),e->valid(p,e,auraRange)&&(!auraPlayersOnly||e instanceof PlayerEntity)&&(!auraLineOfSight||p.canSee(e))&&yawDifference(p,e)<=auraFov/2.0f).stream()
      .filter(e->!(e instanceof PlayerEntity pl&&(pl.isCreative()||pl.isSpectator())))
      .min((a,b)->Double.compare(targetScore(p,a),targetScore(p,b))).orElse(null);
    if(target!=null){
     rotateToward(p,target,auraRotation/100.0f);
     if(p.getAttackCooldownProgress(0.0f)>=0.9f){p.attack(target);p.swingHand(Hand.MAIN_HAND);auraWait=Math.max(0,auraDelay);}
    }
   }
  }else auraWait=0;
 }
 public static void cleanup(MinecraftClient mc){restoreInventoryMove(mc);restoreAutoWalk(mc);restoreSafeWalk(mc);if(originalFov>=0){mc.options.getFov().setValue((int)originalFov);originalFov=-1.0;}}
 private static void restoreSafeWalk(MinecraftClient mc){if(!safeWalkForced)return;if(mc.player!=null)mc.player.setSneaking(safeWalkOriginalSneaking||mc.options.sneakKey.isPressed()||ModuleManager.on("AutoSneak"));safeWalkForced=false;safeWalkOriginalSneaking=false;}
 private static void restoreInventoryMove(MinecraftClient mc){if(!inventoryMoveWasApplied||inventoryMoveOriginal==null)return;mc.options.forwardKey.setPressed(inventoryMoveOriginal[0]);mc.options.leftKey.setPressed(inventoryMoveOriginal[1]);mc.options.backKey.setPressed(inventoryMoveOriginal[2]);mc.options.rightKey.setPressed(inventoryMoveOriginal[3]);mc.options.jumpKey.setPressed(inventoryMoveOriginal[4]);mc.options.sneakKey.setPressed(inventoryMoveOriginal[5]);inventoryMoveWasApplied=false;inventoryMoveOriginal=null;}
 private static void restoreAutoWalk(MinecraftClient mc){if(!autoWalkWasOn)return;mc.options.forwardKey.setPressed(autoWalkOriginalForward);autoWalkWasOn=false;}
 private static float yawDifference(PlayerEntity p,LivingEntity e){return Math.abs(net.minecraft.util.math.MathHelper.wrapDegrees(yawTo(p,e)-p.getYaw()));}
 private static double targetScore(PlayerEntity p,LivingEntity e){return yawDifference(p,e)*2.0+p.distanceTo(e);}
 private static float yawTo(PlayerEntity p,LivingEntity e){double dx=e.getX()-p.getX(),dz=e.getZ()-p.getZ();return (float)(Math.toDegrees(Math.atan2(dz,dx))-90.0);}
 private static float pitchTo(PlayerEntity p,LivingEntity e){double dx=e.getX()-p.getX(),dz=e.getZ()-p.getZ(),dy=e.getEyeY()-p.getEyeY();return (float)-Math.toDegrees(Math.atan2(dy,Math.sqrt(dx*dx+dz*dz)));}
 private static void rotateToward(PlayerEntity p,LivingEntity e,float strength){float f=Math.max(0.01f,Math.min(1.0f,strength));float yaw=net.minecraft.util.math.MathHelper.wrapDegrees(yawTo(p,e)-p.getYaw());float pitch=pitchTo(p,e)-p.getPitch();p.setYaw(p.getYaw()+yaw*f);p.setPitch(Math.max(-90.0f,Math.min(90.0f,p.getPitch()+pitch*f)));}
 private static boolean valid(PlayerEntity p,LivingEntity e,double range){return e!=p&&e.isAlive()&&!e.isRemoved()&&p.squaredDistanceTo(e)<=range*range;}
}