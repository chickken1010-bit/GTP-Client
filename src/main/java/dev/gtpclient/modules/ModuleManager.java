package dev.gtpclient.modules;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.option.SimpleOption;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.Map;
import java.util.HashMap;
public final class ModuleManager {
 public enum Category { COMBAT, PLAYER, MOVEMENT, RENDER, WORLD, MISC, HUD }
 public static final class Module { public final String name,description; public final Category category; public boolean enabled; Module(String n,String d,Category c,boolean e){name=n;description=d;category=c;enabled=e;} }
 private static final List<Module> MODULES=new ArrayList<>();
 private static final Map<String, Module> MODULE_INDEX = new HashMap<>();
 private static final Set<String> MATRIX_SAFE_MODULES = Set.of(
  "Zoom", "ItemOptimizer", "NoRender", "DynamicRenderDistance", "BlockHighlight",
  "ChunkBorders", "Waypoints",
  "FPS", "Ping", "Coordinates", "ArmorHUD", "Keystrokes", "Watermark",
  "PerformanceHUD", "DurabilityAlert", "SessionStats",
  "EffectsHUD", "DirectionHUD", "FoodHUD", "TotemCounter"
 );
private static double oldGamma=-1; private static boolean flightWasEnabled=false; private static float oldTickRate=-1.0f; public static int timerRate=30; private static double oldStepHeight=-1.0,oldEntityReach=-1.0,oldBlockReach=-1.0,oldSafeFall=-1.0;
 static {
  // Matrix-safe build keeps the original registry but exposes only client-side utility modules.
  add("AutoTotem","Equip offhand totem with configurable delay",Category.COMBAT,false);
  add("KillAura","Attack nearby living entities in range",Category.COMBAT,false);
  add("TriggerBot","Attack the entity under the crosshair",Category.COMBAT,false);
  add("AimAssist","Smoothly aim toward the nearest living target",Category.COMBAT,false);
  add("AutoClicker","Repeat normal attacks at a configurable delay",Category.COMBAT,false);
  add("Criticals","Attack during a legitimate falling window",Category.COMBAT,false);
  add("Velocity","Reduce local horizontal knockback; server may correct it",Category.COMBAT,false);
  add("AutoWeapon","Choose a sword or axe for the current target",Category.COMBAT,false);
  add("AutoShield","Raise an offhand shield when a nearby target threatens you",Category.COMBAT,false);

  add("AutoArmor","Automatic armor equip",Category.PLAYER,false);
  add("AutoEat","Eat food automatically below configurable hunger",Category.PLAYER,false);
  add("AutoRespawn","Respawn automatically after death",Category.PLAYER,false);
  add("AutoReplenish","Refill depleted hotbar stacks",Category.PLAYER,false);
  add("AntiHunger","Stop sprinting at critical hunger to conserve food",Category.PLAYER,false);
  add("InventoryMove","Forward movement key states while screens are open",Category.PLAYER,false);
  add("AutoMend","Use experience bottles to repair equipped Mending gear",Category.PLAYER,false);
  add("ChestStealer","Quick-move items from supported open containers",Category.PLAYER,false);
  add("AntiBlindness","Remove local blindness and darkness effects",Category.PLAYER,false);

  add("AutoSprint","Sprint while moving forward",Category.MOVEMENT,false);
  add("AutoJump","Jump while moving on ground",Category.MOVEMENT,false);
  add("AutoWalk","Hold forward while enabled",Category.MOVEMENT,false);
  add("AutoSwim","Jump periodically while swimming",Category.MOVEMENT,false);
  add("AntiAFK","Small periodic yaw movement",Category.MOVEMENT,false);
  add("Speed","Small client-side movement boost (server may correct)",Category.MOVEMENT,false);
  add("AutoSneak","Hold sneak while enabled",Category.MOVEMENT,false);
  add("Jesus","Local surface movement helper; server may correct it",Category.MOVEMENT,false);
  add("ElytraFly","Adjust glide velocity while elytra flying",Category.MOVEMENT,false);
  add("Flight","Use flight only when the server grants flight permission",Category.MOVEMENT,false);
  add("NoFall","Local safe-fall attribute helper; server may override",Category.MOVEMENT,false);
  add("Reach","Adjust local interaction attribute; server remains authoritative",Category.MOVEMENT,false);
  add("Step","Adjust local step-height attribute",Category.MOVEMENT,false);
  add("SafeWalk","Prevent walking off edges while grounded",Category.MOVEMENT,false);
  add("Parkour","Auto-jump across a one-block gap while moving",Category.MOVEMENT,false);
  add("Zoom","Hold the configured zoom key while this module is enabled",Category.MOVEMENT,false);

  add("Fullbright","Raise gamma while enabled",Category.RENDER,false);
  add("NoWeather","Hide rain and thunder on the local client",Category.RENDER,false);
  add("StorageESP","Highlight storage blocks in loaded chunks",Category.RENDER,false);
  add("EntityESP","Highlight loaded entities",Category.RENDER,false);
  add("Tracers","Draw lines to loaded entities",Category.RENDER,false);
  add("NameTags","Show nearby player names and distance in HUD",Category.RENDER,false);
  add("PlayerESP","Render loaded player models through blocks when enabled",Category.RENDER,false);
  add("ItemOptimizer","Group nearby matching dropped stacks and skip duplicate item models",Category.RENDER,false);
  add("NoRender","Suppress local particles and selected visual effects",Category.RENDER,false);
  add("DynamicRenderDistance","Adapt client view distance to maintain a target FPS",Category.RENDER,false);
  add("ItemESP","Highlight dropped item entities known to the client",Category.RENDER,false);
  add("TargetESP","Highlight the entity under the crosshair",Category.RENDER,false);
  add("BlockHighlight","Highlight the block under the crosshair",Category.RENDER,false);

  add("BaseFinder","Scan loaded chunks for suspicious quartz builds and storage",Category.WORLD,false);
  add("StashFinder","Flag loaded chunks with unusually dense storage blocks",Category.WORLD,false);
  add("QuartzDetector","Flag loaded chunks with large quartz-build clusters",Category.WORLD,false);
  add("PortalFinder","Mark portal blocks in loaded chunks",Category.WORLD,false);
  add("NewChunks","Mark chunks first observed during this client session",Category.WORLD,false);
  add("BurrowFinder","Highlight known burrow block positions under nearby players",Category.WORLD,false);
  add("HoleESP","Find bedrock/obsidian 1x1 safe holes near the player",Category.WORLD,false);
  add("ChunkBorders","Draw the boundaries of nearby loaded chunks",Category.WORLD,false);
  add("Waypoints","Show saved waypoints in the current dimension",Category.WORLD,false);

  add("AutoFish","Cast and reel a fishing rod automatically",Category.MISC,false);
  add("AutoTool","Select fastest hotbar tool for targeted block",Category.MISC,false);
  add("AutoReconnect","Reconnect to the last multiplayer server after disconnect",Category.MISC,false);
  add("FastPlace","Repeat normal block-use input; server placement limits still apply",Category.MISC,false);
  add("FastBreak","Repeat normal block-breaking progress input",Category.MISC,false);
  add("Timer","Adjust local world tick rate; multiplayer servers may correct it",Category.MISC,false);
  add("AutoGG","Send gg after common victory messages",Category.MISC,false);

  add("FPS","Display frames per second",Category.HUD,false);
  add("Ping","Display server latency",Category.HUD,false);
  add("Coordinates","Display player coordinates",Category.HUD,false);
  add("ArmorHUD","Display armor points",Category.HUD,false);
  add("Keystrokes","Display pressed movement keys",Category.HUD,false);
  add("Watermark","Display GTP Client watermark",Category.HUD,false);
  add("PerformanceHUD","Display FPS, Java heap, view distance and Sodium status",Category.HUD,false);
  add("DurabilityAlert","Show armor and held-item durability warnings",Category.HUD,false);
  add("SessionStats","Show current player session time and play statistics",Category.HUD,false);
  add("EffectsHUD","Show active potion effects and their remaining duration",Category.HUD,false);
  add("DirectionHUD","Show the current cardinal facing direction",Category.HUD,false);
  add("FoodHUD","Show food and saturation levels",Category.HUD,false);
  add("TotemCounter","Count totems in the player's inventory and offhand",Category.HUD,false);
 }
 private static void add(String n,String d,Category c,boolean e){Module module=new Module(n,d,c,e);MODULES.add(module);MODULE_INDEX.put(n,module);}
 public static List<Module> all(){return MODULES;}
 public static List<Module> visible(){return MODULES.stream().filter(m->MATRIX_SAFE_MODULES.contains(m.name)).toList();}
 public static Category[] visibleCategories(){return java.util.Arrays.stream(Category.values()).filter(c->visible().stream().anyMatch(m->m.category==c)).toArray(Category[]::new);}
 public static boolean isMatrixSafeModule(String name){return MATRIX_SAFE_MODULES.contains(name);}
 public static Module find(String n){return MODULE_INDEX.get(n);}
 public static boolean on(String n){Module m=find(n);return m!=null&&m.enabled&&MATRIX_SAFE_MODULES.contains(n);}
 public static void enforceMatrixProfile(){for(Module m:MODULES)if(!MATRIX_SAFE_MODULES.contains(m.name))m.enabled=false;}
 public static void toggle(String n){Module m=find(n);if(m!=null&&MATRIX_SAFE_MODULES.contains(n)){m.enabled=!m.enabled;ConfigManager.save();}}
 public static void tick(MinecraftClient client){
  PerformanceFeatures.tick(client);
  ItemStackAggregator.tick(client);
  WorldFeatures.tick(client);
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
  if(on("Fullbright")){SimpleOption<Double> o=client.options.getGamma();if(oldGamma<0)oldGamma=o.getValue();if(o.getValue()<15.0)o.setValue(15.0);}
  else if(oldGamma>=0){client.options.getGamma().setValue(oldGamma);oldGamma=-1;}
  if(on("NoWeather")){client.world.setRainGradient(0.0f);client.world.setThunderGradient(0.0f);}
  AutoTotem.enabled=on("AutoTotem");BaseFinder.enabled=on("BaseFinder");
  AutoTotem.tick(client);BaseFinder.tick(client);SimpleFeatures.tick(client);PlayerFeatures.tick(client);
 }
 private ModuleManager(){}
}
