package dev.gtpclient.modules;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.option.SimpleOption;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
public final class ModuleManager {
 public enum Category { COMBAT, MOVEMENT, PLAYER, RENDER, WORLD, EXPLOIT, MISC, AUTOMATION, HUD, UTILITY }
 public static final class Module { public final String name,description; public final Category category; public boolean enabled; public int keybindCode; public String lastError=""; public final List<ModuleSetting<?>> settings=new ArrayList<>(); Module(String n,String d,Category c,boolean e){name=n;description=d;category=c;enabled=e;} public void addSetting(ModuleSetting<?> setting){settings.add(setting);} public ModuleSetting<?> setting(String id){return settings.stream().filter(s->s.id().equals(id)).findFirst().orElse(null);} }
 private static final List<Module> MODULES=new ArrayList<>();
 // Small default set shown in the main GUI. Experimental/catalog modules remain accessible with the search prefix "all:".
 private static final Set<String> CURATED_MODULES=Set.of(
  "AutoTotem","AutoArmor","AutoEat","AutoRespawn","InventoryMove",
  "AutoSprint","SafeWalk","Zoom","Fullbright","NoWeather",
  "FPS","Ping","Coordinates","ArmorHUD","Keystrokes","Watermark",
  "PerformanceHUD","DurabilityAlert","SessionStats","Waypoints","BlockHighlight"
 );
 public static boolean isCurated(String name){return CURATED_MODULES.contains(name)&&!isRegistryOnly(name);}
 private static final Set<String> REGISTRY_ONLY_MODULES=Set.of("WaypointDistanceHUD","WaypointBeam","WaypointArrivalAlert","WaypointDimensionFilter","WaypointColorTags","WaypointRoutePlanner","WaypointExport","WaypointImport","WaypointFolder","WaypointSearch");
 public static boolean isRegistryOnly(String name){return REGISTRY_ONLY_MODULES.contains(name);}
 private static final Set<String> SERVER_SAFE_EXCEPTIONS=Set.of("ServerSafe","InventoryLedger","ChatMentionAlert","ChatKeywordAlert"); private static final Set<String> SERVER_SAFE_HUD_ALLOWLIST=Set.of("FPS","Ping","Coordinates","ArmorHUD","Keystrokes","Watermark","PerformanceHUD","DurabilityAlert","SessionStats","BiomeTracker","WorldClock","LightLevelHUD","InventoryCapacity","FoodStats","WeatherHUD","PingTrend","ServerSession","TotemCounter","WorldBorderHUD","FallDistanceHUD","VelocityHUD","BlockStateInspector","ContainerInfo","BiomeHistory","SpawnMarker","TimeSinceDamage","DirectionHUD","MovementModeHUD","VehicleInfoHUD","BlockFaceHUD","ItemCooldownHUD","EntityCountHUD","OffhandInfoHUD","FPSGraph","ChunkEntityCount","InventoryItemCounter","ArmorSetHUD","ModListHUD","PerformanceAdvisor","MemoryUsageHUD","BlockReachHUD","ServerConnectionHUD","ContainerLootSummary","HotbarSummaryHUD","InventorySlotMap","SurfaceHeightHUD","BiomeTemperatureHUD","PlayerPoseHUD","WorldLightHUD","BlockBreakEstimator","ClientTickRateHUD","PotionTimer","ChunkCoordinates","RealTimeHUD"); private static int sprintDelayTicks=0; private static double oldGamma=-1; private static boolean flightWasEnabled=false,flightOriginalFlying=false; private static float oldTickRate=-1.0f; private static net.minecraft.world.World oldTickWorld=null,oldWeatherWorld=null; private static float oldRainGradient=-1.0f,oldThunderGradient=-1.0f; public static int timerRate=30; private static double oldStepHeight=-1.0,oldEntityReach=-1.0,oldBlockReach=-1.0,oldSafeFall=-1.0; private static net.minecraft.client.network.ClientPlayerEntity attributeOwner=null;
 static {
  // Independent client catalogue. Add new features here or through isolated feature packs.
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
  add("BlockRadar","Scan nearby loaded blocks for a configurable target list",Category.WORLD,false);

  add("AutoFish","Cast and reel a fishing rod automatically",Category.AUTOMATION,false);
  add("AutoTool","Select fastest hotbar tool for targeted block",Category.AUTOMATION,false);
  add("AutoReconnect","Reconnect to the last multiplayer server after disconnect",Category.AUTOMATION,false);
  add("FastPlace","Repeat normal block-use input; server placement limits still apply",Category.MISC,false);
  add("FastBreak","Repeat normal block-breaking progress input",Category.MISC,false);
  add("Timer","Adjust local world tick rate; multiplayer servers may correct it",Category.MISC,false);
  add("AutoGG","Send gg after common victory messages",Category.AUTOMATION,false);
  add("ServerSafe","Suppress automation, movement modifiers and through-wall/scanner modules for strict multiplayer servers",Category.UTILITY,false);
  add("InventoryLedger","Track item gains and losses in your own inventory",Category.UTILITY,false);

  add("FPS","Display frames per second",Category.HUD,false);
  add("Ping","Display server latency",Category.HUD,false);
  add("Coordinates","Display player coordinates",Category.HUD,false);
  add("ArmorHUD","Display armor points",Category.HUD,false);
  add("Keystrokes","Display pressed movement keys",Category.HUD,false);
  add("Watermark","Display GTP Client watermark",Category.HUD,false);
  add("PerformanceHUD","Display FPS, Java heap, view distance and Sodium status",Category.HUD,false);
  add("DurabilityAlert","Show armor and held-item durability warnings",Category.HUD,false);
  add("SessionStats","Show current player session time and play statistics",Category.HUD,false);
  add("BiomeTracker","Display the current biome and optional player coordinates",Category.HUD,false);
  add("WorldClock","Display Minecraft day and in-game time",Category.HUD,false);
  add("LightLevelHUD","Display light level at the targeted block",Category.HUD,false);
  add("TargetInspector","Inspect the entity under the crosshair",Category.HUD,false);
  add("InventoryCapacity","Display free inventory slots",Category.HUD,false);
  add("FoodStats","Display hunger and saturation values",Category.HUD,false);
  add("WeatherHUD","Display current rain and thunder state",Category.HUD,false);
  add("PingTrend","Track recent server latency samples",Category.HUD,false);
  add("ServerSession","Display time elapsed in the current world session",Category.HUD,false);
  add("HealthAlert","Notify when player health falls below a threshold",Category.PLAYER,false);
  add("FoodAlert","Notify when hunger falls below a threshold",Category.PLAYER,false);
  add("InventoryFullAlert","Notify when inventory space is nearly exhausted",Category.PLAYER,false);
  add("TotemCounter","Display total totems in player inventory",Category.HUD,false);
  add("NearbyPlayerCount","Count other loaded players within a radius",Category.HUD,false);
  add("NearbyMobCount","Count loaded mobs within a radius",Category.HUD,false);
  add("PortalCoordinate","Convert current coordinates between Overworld and Nether scales",Category.UTILITY,false);
  add("WorldBorderHUD","Display distance to the world border",Category.HUD,false);
  add("FallDistanceHUD","Display current fall distance",Category.HUD,false);
  add("VelocityHUD","Display player velocity and horizontal speed",Category.HUD,false);
  add("BlockStateInspector","Inspect targeted block registry ID and state properties",Category.HUD,false);
  add("ContainerInfo","Display information about the open container screen",Category.HUD,false);
  add("BiomeHistory","Track the most recently visited biomes",Category.HUD,false);
  add("SpawnMarker","Display distance and coordinates to world spawn",Category.HUD,false);
  add("TimeSinceDamage","Display time since the last damage event",Category.HUD,false);
  add("DirectionHUD","Display compass direction and heading",Category.HUD,false);
  add("MovementModeHUD","Display current movement state",Category.HUD,false);
  add("VehicleInfoHUD","Display information about the ridden vehicle",Category.HUD,false);
  add("BlockFaceHUD","Display the face of the targeted block",Category.HUD,false);
  add("ItemCooldownHUD","Display attack cooldown and held item",Category.HUD,false);
  add("EntityCountHUD","Display total loaded entity count",Category.HUD,false);
  add("OffhandInfoHUD","Display offhand item and stack count",Category.HUD,false);
  add("DeathMarker","Record and display the most recent death location",Category.WORLD,false);
  add("FPSGraph","Plot recent client FPS samples",Category.HUD,false);
  add("ChunkEntityCount","Count entities in the player current chunk",Category.HUD,false);
  add("InventoryItemCounter","Count a selected item in player inventory",Category.HUD,false);
  add("ArmorSetHUD","Display durability for equipped armor pieces",Category.HUD,false);
  add("ModListHUD","Display number of loaded Fabric mods",Category.HUD,false);
  add("PerformanceAdvisor","Summarize FPS and memory pressure",Category.HUD,false);
  add("MemoryUsageHUD","Display JVM heap usage",Category.HUD,false);
  add("WaypointCompass","Point toward the nearest saved waypoint",Category.HUD,false);
  add("BlockReachHUD","Display distance to the targeted block",Category.HUD,false);
  add("ServerConnectionHUD","Display current server name and latency",Category.HUD,false);
  add("EffectExpiryAlert","Notify when active status effects are about to expire",Category.PLAYER,false);
  add("AirAlert","Notify when underwater air supply becomes low",Category.PLAYER,false);
  add("HighLatencyAlert","Notify when server latency exceeds a threshold",Category.PLAYER,false);
  add("WeatherAlert","Notify when rain or thunder conditions begin",Category.PLAYER,false);
  add("RouteRecorder","Record a bounded local movement route for later review",Category.WORLD,false);
  add("ChunkVisitLog","Record explored chunk coordinates by dimension",Category.WORLD,false);
  add("ContainerLootSummary","Summarize items in the current open handler",Category.HUD,false);
  add("HotbarSummaryHUD","Summarize hotbar occupancy and selected item",Category.HUD,false);
  add("InventorySlotMap","Display a compact hotbar occupancy map",Category.HUD,false);
  add("SurfaceHeightHUD","Display terrain surface height and player depth",Category.HUD,false);
  add("BiomeTemperatureHUD","Display temperature of the current biome",Category.HUD,false);
  add("BlockTargetHistory","Track recently inspected targeted blocks",Category.HUD,false);
  add("EntityTargetHistory","Track recently inspected targeted entities",Category.HUD,false);
  add("TargetMotionHUD","Display velocity of the entity under the crosshair",Category.HUD,false);
  add("ServerPlayerCountHUD","Display online player count from the server tab list",Category.HUD,false);
  add("TargetEquipmentHUD","Display equipment carried by the crosshair target",Category.HUD,false);
  add("TargetEffectHUD","Display active effects on the crosshair target",Category.HUD,false);
  add("ChatMentionAlert","Notify when incoming chat mentions the local player",Category.MISC,false);
  add("ChatKeywordAlert","Notify when incoming chat contains a configured keyword",Category.MISC,false);
  add("PlayerPoseHUD","Display the local player movement and stance state",Category.HUD,false);
  add("WorldLightHUD","Display sky and block light at the player position",Category.HUD,false);
  add("NearbyHostileCountHUD","Count loaded hostile entities within a radius",Category.HUD,false);
  add("NearbyPassiveCountHUD","Count loaded passive entities within a radius",Category.HUD,false);
  add("ProjectileRadar","Count nearby loaded projectiles and nearest distance",Category.HUD,false);
  add("DroppedItemScanner","Count nearby dropped item entities and stack totals",Category.HUD,false);
  add("ProjectileWarning","Warn when a nearby projectile is moving toward the player",Category.PLAYER,false);
  add("BlockBreakEstimator","Estimate break time for the targeted block",Category.HUD,false);
  add("ClientTickRateHUD","Display measured client tick rate",Category.HUD,false);
  add("PlayerProximityAlert","Notify when another loaded player enters a radius",Category.PLAYER,false);
  add("WorldBorderWarning","Notify when approaching the world border",Category.PLAYER,false);
  add("PotionTimer","Display active potion effects and remaining duration",Category.HUD,false);
  add("ChunkCoordinates","Display chunk, region and local block coordinates",Category.HUD,false);
  add("RealTimeHUD","Display your local system time and optional date on the HUD",Category.HUD,false);
  add("OreDensityAnalyzer","Analyze ore density in loaded chunks",Category.WORLD,false);
  add("AncientDebrisFinder","Find ancient debris in already-loaded Nether chunks",Category.WORLD,false);
  add("DiamondVeinFinder","Find diamond ore clusters in loaded chunks",Category.WORLD,false);
  add("SpawnerFinder","Find spawners in loaded chunks",Category.WORLD,false);
  add("TrialChamberFinder","Find trial spawners and related trial chamber blocks in loaded chunks",Category.WORLD,false);
  add("VaultFinder","Find vault blocks in loaded chunks",Category.WORLD,false);
  add("ChestClusterFinder","Locate chest and trapped-chest blocks in loaded chunks",Category.WORLD,false);
  add("ShulkerClusterFinder","Locate shulker boxes in loaded chunks",Category.WORLD,false);
  add("BarrelClusterFinder","Locate barrels in loaded chunks",Category.WORLD,false);
  add("HopperClusterFinder","Locate hopper networks in loaded chunks",Category.WORLD,false);
  add("FurnaceClusterFinder","Locate furnace, blast furnace and smoker blocks in loaded chunks",Category.WORLD,false);
  add("BlockESP","Highlight configurable target blocks in loaded chunks",Category.RENDER,false);
  add("OreESP","Highlight ore blocks in loaded chunks",Category.RENDER,false);
  add("SpawnerESP","Highlight mob spawners in loaded chunks",Category.RENDER,false);
  add("PortalESP","Highlight Nether and End portal blocks in loaded chunks",Category.RENDER,false);
  add("BedrockESP","Highlight bedrock in loaded chunks",Category.RENDER,false);
  add("ObsidianESP","Highlight obsidian and crying obsidian in loaded chunks",Category.RENDER,false);
  add("RedstoneESP","Highlight redstone components and ores in loaded chunks",Category.RENDER,false);
  add("ChestESP","Highlight chest, trapped chest and ender chest blocks in loaded chunks",Category.RENDER,false);
  add("ShulkerESP","Highlight shulker boxes in loaded chunks",Category.RENDER,false);
  add("MobESP","Outline loaded mob entities",Category.RENDER,false);
  add("HostileESP","Outline loaded hostile mobs",Category.RENDER,false);
  add("PassiveESP","Outline loaded passive animals and villagers",Category.RENDER,false);
  add("AnimalESP","Outline loaded animal entities",Category.RENDER,false);
  add("VillagerESP","Outline loaded villagers",Category.RENDER,false);
  add("ProjectileESP","Outline loaded projectile entities",Category.RENDER,false);
  add("VehicleESP","Outline loaded boats and minecarts",Category.RENDER,false);
  add("BoatESP","Outline loaded boats",Category.RENDER,false);
  add("MinecartESP","Outline loaded minecarts",Category.RENDER,false);
  add("DroppedItemESP","Outline loaded dropped item entities",Category.RENDER,false);
  add("WorldOverlay","Outline currently loaded chunks around the player",Category.RENDER,false);
  add("ChunkHeatmap","Visualize recently observed loaded chunk activity",Category.RENDER,false);
  add("ChunkAgeMap","Show how long this client has observed each loaded chunk",Category.RENDER,false);
  add("ChunkEntityHeatmap","Visualize entity counts in loaded chunks",Category.RENDER,false);
  add("ChunkBlockHeatmap","Sample surface blocks in loaded chunks for a lightweight density overlay",Category.RENDER,false);
  add("ChunkClaimOverlay","Mark manually configured claimed chunk coordinates",Category.RENDER,false);
  add("RegionFileOverlay","Draw local 32-by-32 chunk region boundaries",Category.RENDER,false);
  add("WorldSeedNotes","Keep a manual note for the current world; does not reveal server seed",Category.UTILITY,false);
  add("BiomeOverlay","Color loaded chunks by sampled biome temperature",Category.RENDER,false);
  add("HeightmapOverlay","Draw sampled surface height for loaded chunks",Category.RENDER,false);
  add("WaypointDistanceHUD","Display distance and direction to the nearest saved waypoint",Category.HUD,false);
  add("WaypointBeam","Render a vertical marker at the selected saved waypoint",Category.RENDER,false);
  add("WaypointArrivalAlert","Notify when approaching a saved waypoint",Category.PLAYER,false);
  add("WaypointDimensionFilter","Filter waypoint list by dimension",Category.WORLD,false);
  add("WaypointColorTags","Assign visual color tags to saved waypoints",Category.WORLD,false);
  add("WaypointRoutePlanner","Create an ordered local route between saved waypoints",Category.WORLD,false);
  add("WaypointExport","Export saved waypoint coordinates to a local text file",Category.UTILITY,false);
  add("WaypointImport","Import validated waypoint coordinates from a local text file",Category.UTILITY,false);
  add("WaypointFolder","Group saved waypoints into named local folders",Category.WORLD,false);
  add("WaypointSearch","Search saved waypoints by name and dimension",Category.WORLD,false);
  ModuleRuntime.register("BlockRadar",BlockRadar::tick);
  ModuleRuntime.register("InventoryLedger",InventoryLedger::tick);
  ModuleRuntime.register("HealthAlert",PlayerAlerts::health);
  ModuleRuntime.register("FoodAlert",PlayerAlerts::food);
  ModuleRuntime.register("InventoryFullAlert",PlayerAlerts::inventoryFull);
  ModuleRuntime.register("WorldBorderWarning",PlayerAlerts::worldBorder);
  ModuleRuntime.register("EffectExpiryAlert",EffectExpiryAlert::tick);
  ModuleRuntime.register("RouteRecorder",RouteRecorder::tick);
  ModuleRuntime.register("ProjectileWarning",EntitySensors::projectileWarning);
  ModuleRuntime.register("PlayerProximityAlert",EntitySensors::playerProximity);
  ModuleRuntime.registerLifecycle("RouteRecorder",RouteRecorder::start,RouteRecorder::save);
  ModuleRuntime.register("ChunkVisitLog",ChunkVisitLog::tick);
  ModuleRuntime.registerLifecycle("ChunkVisitLog",ChunkVisitLog::start,ChunkVisitLog::save);
  ModuleRuntime.register("AirAlert",PlayerAlerts::air);
  ModuleRuntime.register("HighLatencyAlert",PlayerAlerts::latency);
  ModuleRuntime.register("WeatherAlert",PlayerAlerts::weather);
  ModuleRuntime.register("DeathMarker",DeathMarker::tick);
  ModuleRuntime.registerLifecycle("BlockRadar",null,BlockRadar::clear);
  ModuleRuntime.registerLifecycle("InventoryLedger",null,InventoryLedger::resetBaseline);
  ModuleDependencyManager.registerConflict("Flight","ElytraFly");
  ModuleDependencyManager.registerConflict("AutoTotem","AutoShield");
 }
 private static void add(String n,String d,Category c,boolean e){Module module=new Module(n,d,c,e);ModuleSettingsCatalog.attach(module);MODULES.add(module);}
 public static List<Module> all(){return MODULES;} public static Module find(String n){return MODULES.stream().filter(m->m.name.equals(n)).findFirst().orElse(null);}
 public static boolean on(String n){Module m=find(n);if(m==null||!m.enabled)return false;return !onRaw("ServerSafe")||isServerSafeAllowed(m);}
 private static boolean isServerSafeAllowed(Module m){return SERVER_SAFE_HUD_ALLOWLIST.contains(m.name)||SERVER_SAFE_EXCEPTIONS.contains(m.name);}
 public static boolean isServerSafeAllowed(String name){Module m=find(name);return m!=null&&isServerSafeAllowed(m);}
 private static boolean onRaw(String n){Module m=find(n);return m!=null&&m.enabled;}
 public static void toggle(String n){Module m=find(n);if(m==null)return;if(!m.enabled&&isRegistryOnly(n)){m.lastError="Not implemented yet: this entry is catalog-only.";MinecraftClient client=MinecraftClient.getInstance();if(client.player!=null)client.player.sendMessage(net.minecraft.text.Text.literal("[BảoPlusClient] "+m.name+" is not implemented yet."),false);return;}
  if(!m.enabled&&onRaw("ServerSafe")&&!isServerSafeAllowed(m)){m.lastError="Blocked by ServerSafe: this module is not in the passive HUD/local-utility allowlist.";MinecraftClient client=MinecraftClient.getInstance();if(client.player!=null)client.player.sendMessage(net.minecraft.text.Text.literal("[BảoPlusClient] "+m.lastError),false);return;}
  if(!m.enabled){String conflict=ModuleDependencyManager.conflictFor(n);if(conflict!=null){m.lastError=conflict;MinecraftClient client=MinecraftClient.getInstance();if(client.player!=null)client.player.sendMessage(net.minecraft.text.Text.literal("[BảoPlusClient] "+conflict),false);return;}}
  ModuleRuntime.transition(m,!m.enabled);
  if(m.name.equals("ServerSafe")&&m.enabled){for(Module active:MODULES)if(active.enabled&&!isServerSafeAllowed(active))ModuleRuntime.transition(active,false);}
  ConfigManager.save();
 }
 public static <T> T settingValue(String module,String id,Class<T> type,T fallback){Module m=find(module);if(m==null)return fallback;ModuleSetting<?> raw=m.setting(id);if(raw==null)return fallback;Object value=raw.value();return type.isInstance(value)?type.cast(value):fallback;}
 public static void tick(MinecraftClient client){
  PerformanceFeatures.tick(client);
  ItemStackAggregator.tick(client);
  WorldFeatures.tick(client);
  WorldScanFeatures.tick(client);
  ChunkMapFeatures.tick(client);
  if(!on("InventoryLedger"))InventoryLedger.resetBaseline();
  ModuleRuntime.tick(client);
  if(attributeOwner!=null&&attributeOwner!=client.player){restorePlayerAttributes(attributeOwner);attributeOwner=null;}
  if(client.player==null||client.world==null){
   AutoTotem.cleanup();SimpleFeatures.cleanup(client);PlayerFeatures.cleanup();
   if(flightWasEnabled&&client.player!=null)client.player.getAbilities().flying=flightOriginalFlying;
   if(oldGamma>=0){client.options.getGamma().setValue(oldGamma);oldGamma=-1;}
   if(oldTickWorld!=null&&oldTickRate>=0){oldTickWorld.getTickManager().setTickRate(oldTickRate);}
   oldTickWorld=null;oldTickRate=-1.0f;
   if(oldWeatherWorld!=null&&oldRainGradient>=0.0f){oldWeatherWorld.setRainGradient(oldRainGradient);oldWeatherWorld.setThunderGradient(oldThunderGradient);}
   oldWeatherWorld=null;oldRainGradient=-1.0f;oldThunderGradient=-1.0f;flightWasEnabled=false;flightOriginalFlying=false;
   oldSafeFall=-1.0;oldEntityReach=-1.0;oldBlockReach=-1.0;oldStepHeight=-1.0;
   return;
  }
  if(attributeOwner==null&&(on("NoFall")||on("Reach")||on("Step")))attributeOwner=client.player;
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
  if(on("Timer")){if(oldTickWorld!=client.world){if(oldTickWorld!=null&&oldTickRate>=0)oldTickWorld.getTickManager().setTickRate(oldTickRate);oldTickWorld=client.world;oldTickRate=client.world.getTickManager().getTickRate();}client.world.getTickManager().setTickRate(timerRate);}else if(oldTickWorld!=null&&oldTickRate>=0){oldTickWorld.getTickManager().setTickRate(oldTickRate);oldTickWorld=null;oldTickRate=-1.0f;}
  if(on("Flight")&&client.player.getAbilities().allowFlying){if(!flightWasEnabled){flightOriginalFlying=client.player.getAbilities().flying;flightWasEnabled=true;}client.player.getAbilities().flying=true;}else if(flightWasEnabled){client.player.getAbilities().flying=flightOriginalFlying;flightWasEnabled=false;flightOriginalFlying=false;}
  if(on("AntiHunger")&&client.player.getHungerManager().getFoodLevel()<=6)client.player.setSprinting(false);
  if(on("AutoSprint")){
   String mode=settingValue("AutoSprint","mode",String.class,"SMART");
   boolean onlyForward=settingValue("AutoSprint","onlyForward",Boolean.class,true);
   boolean onlyGround=settingValue("AutoSprint","onlyOnGround",Boolean.class,false);
   boolean requireMovement=settingValue("AutoSprint","requireMovement",Boolean.class,true);
   boolean stopCollision=settingValue("AutoSprint","stopWhenColliding",Boolean.class,true);
   boolean pauseWater=settingValue("AutoSprint","pauseInWater",Boolean.class,true);
   boolean pauseSneak=settingValue("AutoSprint","pauseWhileSneaking",Boolean.class,true);
   int delay=settingValue("AutoSprint","activationDelay",Integer.class,0);
   boolean forwardOnly=mode.equals("FORWARD_ONLY")||(mode.equals("SMART")&&onlyForward);
   boolean eligible=(!forwardOnly||client.player.forwardSpeed>0.01f)&&(!requireMovement||client.player.forwardSpeed!=0||client.player.sidewaysSpeed!=0)&&(!onlyGround||client.player.isOnGround())&&(!stopCollision||!client.player.horizontalCollision)&&(!pauseWater||!client.player.isTouchingWater())&&(!pauseSneak||!client.player.isSneaking());
   if(eligible){if(sprintDelayTicks>=delay)client.player.setSprinting(true);else sprintDelayTicks++;}else{client.player.setSprinting(false);sprintDelayTicks=0;}
  }else sprintDelayTicks=0;
  if(on("AutoRespawn")&&client.player.isDead())client.player.requestRespawn();
  if(on("Fullbright")){SimpleOption<Double> o=client.options.getGamma();if(oldGamma<0)oldGamma=o.getValue();if(o.getValue()<15.0)o.setValue(15.0);}
  else if(oldGamma>=0){client.options.getGamma().setValue(oldGamma);oldGamma=-1;}
  if(on("NoWeather")){
   if(oldWeatherWorld!=client.world){if(oldWeatherWorld!=null&&oldRainGradient>=0.0f){oldWeatherWorld.setRainGradient(oldRainGradient);oldWeatherWorld.setThunderGradient(oldThunderGradient);}oldWeatherWorld=client.world;oldRainGradient=client.world.getRainGradient(1.0f);oldThunderGradient=client.world.getThunderGradient(1.0f);}
   client.world.setRainGradient(0.0f);client.world.setThunderGradient(0.0f);
  }else if(oldWeatherWorld!=null){oldWeatherWorld.setRainGradient(oldRainGradient);oldWeatherWorld.setThunderGradient(oldThunderGradient);oldWeatherWorld=null;oldRainGradient=-1.0f;oldThunderGradient=-1.0f;}
  AutoTotem.enabled=on("AutoTotem");BaseFinder.enabled=on("BaseFinder");
  AutoTotem.tick(client);BaseFinder.tick(client);SimpleFeatures.tick(client);PlayerFeatures.tick(client);
 }
 private static void restorePlayerAttributes(net.minecraft.client.network.ClientPlayerEntity player){
  var safeFall=player.getAttributeInstance(net.minecraft.entity.attribute.EntityAttributes.GENERIC_SAFE_FALL_DISTANCE);
  if(safeFall!=null&&oldSafeFall>=0)safeFall.setBaseValue(oldSafeFall);
  var entityReach=player.getAttributeInstance(net.minecraft.entity.attribute.EntityAttributes.PLAYER_ENTITY_INTERACTION_RANGE);
  if(entityReach!=null&&oldEntityReach>=0)entityReach.setBaseValue(oldEntityReach);
  var blockReach=player.getAttributeInstance(net.minecraft.entity.attribute.EntityAttributes.PLAYER_BLOCK_INTERACTION_RANGE);
  if(blockReach!=null&&oldBlockReach>=0)blockReach.setBaseValue(oldBlockReach);
  var step=player.getAttributeInstance(net.minecraft.entity.attribute.EntityAttributes.GENERIC_STEP_HEIGHT);
  if(step!=null&&oldStepHeight>=0)step.setBaseValue(oldStepHeight);
  oldSafeFall=-1.0;oldEntityReach=-1.0;oldBlockReach=-1.0;oldStepHeight=-1.0;
 }
 private ModuleManager(){}
}
