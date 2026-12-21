package dev.gtpclient.modules;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.option.SimpleOption;
import java.util.ArrayList;
import java.util.List;
public final class ModuleManager {
 public enum Category { COMBAT, PLAYER, MOVEMENT, RENDER, WORLD, MISC, HUD }
 public static final class Module { public final String name,description; public final Category category; public boolean enabled; Module(String n,String d,Category c,boolean e){name=n;description=d;category=c;enabled=e;} }
 private static final List<Module> MODULES=new ArrayList<>(); private static double oldGamma=-1; private static boolean flightWasEnabled=false; private static float oldTickRate=-1.0f; public static int timerRate=30; private static double oldStepHeight=-1.0,oldEntityReach=-1.0,oldBlockReach=-1.0,oldSafeFall=-1.0;
 static {
  add("AutoTotem","Equip offhand totem with configurable delay",Category.COMBAT,true);
  add("KillAura","Attack nearby living entities in range",Category.COMBAT,false); add("TriggerBot","Attack the entity under the crosshair",Category.COMBAT,false); add("AutoClicker","Repeat attacks while targeting an entity",Category.COMBAT,false);
  add("AimAssist","Smoothly aim toward the nearest living target",Category.COMBAT,false); add("Criticals","Only attack while naturally falling for critical hits",Category.COMBAT,false); add("Velocity","Client-side horizontal knockback damping (server may correct)",Category.COMBAT,false); add("Reach","Increase local interaction reach; server may reject extra distance",Category.COMBAT,false);
  add("AutoArmor","Automatic armor equip",Category.PLAYER,false); add("AutoEat","Eat food automatically below configurable hunger",Category.PLAYER,false); add("AutoMend","Use XP bottles to repair damaged Mending armor",Category.PLAYER,false); add("ChestStealer","Quick-move items from chest barrel and shulker screens",Category.MISC,false); add("AutoRespawn","Respawn automatically after death",Category.PLAYER,false);
  add("AutoReplenish","Refill depleted hotbar stacks",Category.PLAYER,false); add("AntiHunger","Stop sprinting at critical hunger to conserve food",Category.PLAYER,false); add("InventoryMove","Forward movement key states while screens are open",Category.PLAYER,false); add("AntiBlindness","Remove blindness and darkness effects locally",Category.PLAYER,false);
  add("AutoSprint","Sprint while moving forward",Category.MOVEMENT,false); add("AutoJump","Jump while moving on ground",Category.MOVEMENT,false); add("AutoWalk","Hold forward while enabled",Category.MOVEMENT,false); add("AutoSwim","Jump periodically while swimming",Category.MOVEMENT,false); add("AntiAFK","Small periodic yaw movement",Category.MOVEMENT,false); add("AutoSneak","Hold sneak while enabled",Category.MOVEMENT,false); add("Speed","Small client-side movement boost (server may correct)",Category.MOVEMENT,false);
  add("Flight","Enable flight only when the server/game mode grants permission",Category.MOVEMENT,false); add("NoFall","Raise local safe-fall attribute; multiplayer server may ignore it",Category.MOVEMENT,false); add("Step","Increase local step-height attribute (server may correct)",Category.MOVEMENT,false); add("Jesus","Client-side surface buoyancy assist (server may correct)",Category.MOVEMENT,false);
  add("ElytraFly","Small client-side gliding steering boost (server may correct)",Category.MOVEMENT,false); 
  add("Fullbright","Raise gamma while enabled",Category.RENDER,false); add("NoWeather","Hide rain and thunder on the local client",Category.RENDER,false); add("StorageESP","Outline storage blocks found in loaded chunks",Category.RENDER,false); add("EntityESP","Outline loaded entities within 64 blocks",Category.RENDER,false);
  add("Tracers","Draw lines from camera to loaded entities",Category.RENDER,false); add("ItemESP","Outline dropped item entities",Category.RENDER,false); add("XRay","Local block visibility (not implemented; no anti-xray bypass)",Category.RENDER,false);
  add("NameTags","Show nearby player names and distance in HUD",Category.RENDER,false); add("FullbrightGamma","Alias reserved for gamma control",Category.RENDER,false); add("AntiBlindnessRender","Local darkness removal",Category.RENDER,false);
  add("BaseFinder","Scan loaded chunks for suspicious quartz builds and storage",Category.WORLD,false); add("StashFinder","Find chunks with clusters of storage blocks",Category.WORLD,false); add("QuartzDetector","Quartz structure scan is part of BaseFinder",Category.WORLD,false);
  add("PortalFinder","Outline loaded Nether and End portal blocks",Category.WORLD,false); add("NewChunks","Outline chunks first seen by this client session (not proof of generation)",Category.WORLD,false); add("BurrowFinder","Highlight likely burrow blocks beneath loaded players",Category.WORLD,false);
  add("AutoFish","Cast and reel a fishing rod automatically",Category.MISC,false); add("AutoTool","Select fastest hotbar tool for targeted block",Category.MISC,false); add("FastPlace","Repeat block interaction while holding use",Category.MISC,false);
  add("FastBreak","Repeat block-break progress while holding attack",Category.MISC,false);  add("AutoGG","Send gg when server announces victory or match end",Category.MISC,false);
  add("AutoReconnect","Reconnect to the last multiplayer server after disconnect",Category.MISC,false); add("ChatCommands","Register the /gtp client status command",Category.MISC,false); add("Timer","Set a local client-world tick rate (server may correct)",Category.MISC,false);
  add("FPS","Display frames per second",Category.HUD,false); add("Ping","Display server latency",Category.HUD,false); add("Coordinates","Display player coordinates",Category.HUD,false);
  add("ArmorHUD","Display armor points",Category.HUD,false); add("Keystrokes","Display pressed movement keys",Category.HUD,false); add("Watermark","Display GTP Client watermark",Category.HUD,false);
 }
 private static void add(String n,String d,Category c,boolean e){MODULES.add(new Module(n,d,c,e));}
 public static List<Module> all(){return MODULES;} public static Module find(String n){return MODULES.stream().filter(m->m.name.equals(n)).findFirst().orElse(null);}
 public static boolean on(String n){Module m=find(n);return m!=null&&m.enabled;}
 public static void toggle(String n){Module m=find(n);if(m!=null){m.enabled=!m.enabled;ConfigManager.save();}}
 public static void tick(MinecraftClient client){
  if(client.player==null||client.world==null)return;
  var safeFall=client.player.getAttributeInstance(net.minecraft.entity.attribute.EntityAttributes.GENERIC_SAFE_FALL_DISTANCE);
  if(safeFall!=null&&on("NoFall")){if(oldSafeFall<0)oldSafeFall=safeFall.getBaseValue();safeFall.setBaseValue(100.0);}
  else if(safeFall!=null&&oldSafeFall>=0){safeFall.setBaseValue(oldSafeFall);oldSafeFall=-1.0;}
  var entityReach=client.player.getAttributeInstance(net.minecraft.entity.attribute.EntityAttributes.PLAYER_ENTITY_INTERACTION_RANGE);
  var blockReach=client.player.getAttributeInstance(net.minecraft.entity.attribute.EntityAttributes.PLAYER_BLOCK_INTERACTION_RANGE);
  if(on("Reach")){if(entityReach!=null){if(oldEntityReach<0)oldEntityReach=entityReach.getBaseValue();entityReach.setBaseValue(6.0);}if(blockReach!=null){if(oldBlockReach<0)oldBlockReach=blockReach.getBaseValue();blockReach.setBaseValue(6.0);}}
  else{if(entityReach!=null&&oldEntityReach>=0){entityReach.setBaseValue(oldEntityReach);oldEntityReach=-1.0;}if(blockReach!=null&&oldBlockReach>=0){blockReach.setBaseValue(oldBlockReach);oldBlockReach=-1.0;}}
  var stepAttribute=client.player.getAttributeInstance(net.minecraft.entity.attribute.EntityAttributes.GENERIC_STEP_HEIGHT);
  if(stepAttribute!=null&&on("Step")){if(oldStepHeight<0)oldStepHeight=stepAttribute.getBaseValue();stepAttribute.setBaseValue(1.0);}
  else if(stepAttribute!=null&&oldStepHeight>=0){stepAttribute.setBaseValue(oldStepHeight);oldStepHeight=-1.0;}
  if(on("Timer")){if(oldTickRate<0)oldTickRate=client.world.getTickManager().getTickRate();client.world.getTickManager().setTickRate(timerRate);}else if(oldTickRate>=0){client.world.getTickManager().setTickRate(oldTickRate);oldTickRate=-1.0f;}
  if(on("Flight")&&client.player.getAbilities().allowFlying){client.player.getAbilities().flying=true;flightWasEnabled=true;}else if(flightWasEnabled){client.player.getAbilities().flying=false;flightWasEnabled=false;}
  if(on("AntiHunger")&&client.player.getHungerManager().getFoodLevel()<=6)client.player.setSprinting(false);
  if(on("AutoSprint")&&client.player.forwardSpeed>0&&!client.player.isSneaking()&&!client.player.isTouchingWater())client.player.setSprinting(true);
  if(on("AutoRespawn")&&client.player.isDead())client.player.requestRespawn();
  if(on("Fullbright")||on("FullbrightGamma")){SimpleOption<Double> o=client.options.getGamma();if(oldGamma<0)oldGamma=o.getValue();if(o.getValue()<15.0)o.setValue(15.0);}
  else if(oldGamma>=0){client.options.getGamma().setValue(oldGamma);oldGamma=-1;}
  if(on("AntiBlindnessRender")){client.player.removeStatusEffect(net.minecraft.entity.effect.StatusEffects.BLINDNESS);client.player.removeStatusEffect(net.minecraft.entity.effect.StatusEffects.DARKNESS);}
  if(on("NoWeather")){client.world.setRainGradient(0.0f);client.world.setThunderGradient(0.0f);}
  AutoTotem.enabled=on("AutoTotem");BaseFinder.enabled=on("BaseFinder");
  AutoTotem.tick(client);BaseFinder.tick(client);SimpleFeatures.tick(client);PlayerFeatures.tick(client);
 }
 private ModuleManager(){}
}