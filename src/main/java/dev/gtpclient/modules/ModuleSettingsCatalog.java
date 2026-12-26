package dev.gtpclient.modules;
import java.util.List;
import java.util.Set;
/** Defaults for modules currently migrated to the typed setting API. */
public final class ModuleSettingsCatalog {
 private ModuleSettingsCatalog(){}
 public static void attach(ModuleManager.Module m){switch(m.name){
 case "KillAura"->{m.addSetting(ModuleSetting.decimal("range","Attack Range","Maximum target distance in blocks.",4.0,2.0,6.0));m.addSetting(ModuleSetting.integer("delayTicks","Attack Delay","Ticks between successful attacks.",10,1,30));}
 case "TriggerBot"->{m.addSetting(ModuleSetting.decimal("range","Trigger Range","Maximum crosshair target distance.",4.0,2.0,8.0));}
 case "Criticals"->{m.addSetting(ModuleSetting.decimal("range","Critical Range","Maximum target distance.",4.0,2.0,8.0));}
 case "AimAssist"->{m.addSetting(ModuleSetting.decimal("range","Aim Range","Target acquisition radius.",5.0,2.0,12.0));m.addSetting(ModuleSetting.decimal("strength","Aim Strength","Yaw correction strength percentage.",12.0,1.0,50.0));}
 case "AutoClicker"->{m.addSetting(ModuleSetting.decimal("range","Attack Range","Maximum target distance.",4.2,2.0,6.0));m.addSetting(ModuleSetting.integer("delayTicks","Click Delay","Minimum ticks between attacks.",2,1,20));}
 case "Speed"->{m.addSetting(ModuleSetting.decimal("boost","Movement Boost","Local ground movement boost.",0.025,0.005,0.08));}
 case "ElytraFly"->{m.addSetting(ModuleSetting.decimal("boost","Glide Boost","Directional glide assistance.",0.035,0.005,0.1));}
 case "Zoom"->{m.addSetting(ModuleSetting.integer("fovDivisor","FOV Divisor","Divide the current FOV by this value.",3,2,8));}
 case "Velocity"->{m.addSetting(ModuleSetting.decimal("horizontalScale","Horizontal Scale","Horizontal knockback multiplier.",0.45,0.0,1.0));}
 case "AutoShield"->{m.addSetting(ModuleSetting.decimal("range","Threat Range","Nearby threat detection radius.",4.0,2.0,10.0));}
 case "AutoEat"->{m.addSetting(ModuleSetting.integer("hungerThreshold","Hunger Threshold","Eat at or below this hunger level.",16,1,20));}
 case "AutoTotem"->{m.addSetting(ModuleSetting.integer("delayTicks","Swap Delay","Ticks between offhand totem swaps.",20,1,40));}
 case "Timer"->{m.addSetting(ModuleSetting.decimal("tickRate","Tick Rate","Requested local world tick rate.",30.0,15.0,60.0));}
 case "Reach"->{m.addSetting(ModuleSetting.decimal("entityReach","Entity Reach","Requested entity interaction range.",6.0,3.0,6.0));m.addSetting(ModuleSetting.decimal("blockReach","Block Reach","Requested block interaction range.",6.0,3.0,6.0));}
 case "Step"->{m.addSetting(ModuleSetting.decimal("height","Step Height","Requested step height.",1.0,0.6,2.5));}
 case "AntiAFK"->{m.addSetting(ModuleSetting.integer("intervalTicks","Turn Interval","Ticks between small idle turns.",80,20,600));m.addSetting(ModuleSetting.decimal("yawDegrees","Yaw Step","Degrees turned at each interval.",2.0,0.5,15.0));}
 case "AutoJump"->{m.addSetting(ModuleSetting.integer("intervalTicks","Jump Interval","Minimum ticks between automatic jumps.",4,1,40));m.addSetting(ModuleSetting.bool("forwardOnly","Forward Only","Jump only while moving forward.",true));}
 case "AutoSwim"->{m.addSetting(ModuleSetting.integer("intervalTicks","Swim Interval","Ticks between swim strokes.",8,2,40));}
 case "AutoWalk"->{m.addSetting(ModuleSetting.bool("whileScreenOpen","While Screen Open","Allow forward input while a GUI is open.",false));}
 case "AutoSneak"->{m.addSetting(ModuleSetting.bool("onlyWhileMoving","Only While Moving","Sneak only when directional input is active.",false));}
 case "SafeWalk"->{m.addSetting(ModuleSetting.decimal("edgeDistance","Edge Probe Distance","Distance ahead used for edge detection.",0.55,0.25,1.0));}
 case "Parkour"->{m.addSetting(ModuleSetting.decimal("edgeDistance","Gap Probe Distance","Distance ahead used to detect a one-block gap.",0.8,0.5,1.4));m.addSetting(ModuleSetting.integer("cooldownTicks","Jump Cooldown","Minimum ticks between parkour jumps.",6,1,20));}
 case "AutoFish"->{m.addSetting(ModuleSetting.integer("castDelayTicks","Cast Delay","Ticks to wait after casting.",40,10,100));m.addSetting(ModuleSetting.integer("reelDelayTicks","Reel Delay","Ticks to wait after reeling.",30,5,100));m.addSetting(ModuleSetting.decimal("biteVelocity","Bite Velocity","Vertical bobber velocity threshold.",-0.08,-0.5,0.0));}
 case "ChestStealer"->{m.addSetting(ModuleSetting.integer("delayTicks","Transfer Delay","Ticks between quick-move transfers.",3,1,20));}
 case "AutoReplenish"->{m.addSetting(ModuleSetting.integer("minimumCount","Minimum Stack Count","Refill hotbar stacks at or below this count.",2,1,8));}
 case "AutoArmor"->{m.addSetting(ModuleSetting.bool("onlyUpgrade","Only Upgrade","Never replace an equal or better equipped piece.",true));m.addSetting(ModuleSetting.integer("minimumProtection","Minimum Protection","Ignore armor pieces below this protection value.",1,0,20));}
 case "DynamicRenderDistance"->{m.addSetting(ModuleSetting.integer("targetFps","Target FPS","FPS target for adaptive view distance.",45,20,120));m.addSetting(ModuleSetting.integer("minViewDistance","Minimum View Distance","Lowest allowed client view distance.",4,2,16));m.addSetting(ModuleSetting.integer("maxViewDistance","Maximum View Distance","Highest allowed client view distance.",12,4,32));m.addSetting(ModuleSetting.integer("sampleIntervalTicks","Sample Interval","Ticks between FPS decisions.",40,20,200));m.addSetting(ModuleSetting.integer("lowFpsMargin","Low FPS Margin","Reduce distance below target minus this margin.",8,1,30));m.addSetting(ModuleSetting.integer("highFpsMargin","High FPS Margin","Increase distance above target plus this margin.",12,1,40));}
 case "HoleESP"->{m.addSetting(ModuleSetting.integer("radius","Search Radius","Horizontal radius in blocks.",8,2,16));m.addSetting(ModuleSetting.integer("scanIntervalTicks","Scan Interval","Ticks between hole scans.",10,5,40));m.addSetting(ModuleSetting.integer("maxResults","Maximum Holes","Maximum safe-hole markers stored.",256,16,512));}
 case "ChunkBorders"->{m.addSetting(ModuleSetting.integer("radius","Chunk Radius","Chunk border radius around the player.",1,0,4));}
 case "EntityESP"->{m.addSetting(ModuleSetting.integer("range","Render Range","Maximum entity render range.",64,8,128));}
 case "ItemESP"->{m.addSetting(ModuleSetting.integer("range","Render Range","Maximum dropped-item render range.",48,8,128));}
 case "Tracers"->{m.addSetting(ModuleSetting.integer("range","Render Range","Maximum tracer range.",64,8,128));}
 case "TargetESP"->{m.addSetting(ModuleSetting.integer("range","Target Range","Maximum target highlight range.",64,8,128));}
 case "Fullbright"->{m.addSetting(ModuleSetting.decimal("brightness","Brightness","Client gamma while enabled.",15.0,1.0,15.0));}
 case "BaseFinder"->{m.addSetting(ModuleSetting.integer("scanRadius","Scan Radius","Loaded chunk radius.",5,1,12));m.addSetting(ModuleSetting.integer("minQuartz","Minimum Quartz Cluster","Minimum connected quartz blocks to flag a chunk.",18,4,128));m.addSetting(ModuleSetting.integer("minStorage","Minimum Storage Blocks","Minimum storage blocks to flag a chunk.",3,1,20));m.addSetting(ModuleSetting.integer("scanIntervalTicks","Scan Interval","Ticks between chunk scans.",8,4,40));m.addSetting(ModuleSetting.integer("maxTrackedBlocks","Maximum Markers","Maximum storage/portal positions retained.",4096,256,16384));}
 case "StashFinder"->{m.addSetting(ModuleSetting.integer("scanRadius","Scan Radius","Loaded chunk radius.",5,1,12));m.addSetting(ModuleSetting.integer("minStorage","Minimum Storage Blocks","Minimum storage blocks to flag a chunk.",3,1,20));m.addSetting(ModuleSetting.integer("scanIntervalTicks","Scan Interval","Ticks between chunk scans.",8,1,40));m.addSetting(ModuleSetting.integer("maxTrackedBlocks","Maximum Markers","Maximum storage positions retained.",4096,256,16384));}
 case "QuartzDetector"->{m.addSetting(ModuleSetting.integer("scanRadius","Scan Radius","Loaded chunk radius.",5,1,12));m.addSetting(ModuleSetting.integer("minQuartz","Minimum Quartz Cluster","Minimum connected quartz blocks to flag a chunk.",18,4,128));m.addSetting(ModuleSetting.integer("scanIntervalTicks","Scan Interval","Ticks between chunk scans.",8,1,40));}
 case "StorageESP"->{m.addSetting(ModuleSetting.integer("scanRadius","Scan Radius","Loaded chunk radius for storage highlights.",5,1,12));m.addSetting(ModuleSetting.integer("maxTrackedBlocks","Maximum Tracked Blocks","Cap for local storage positions.",4096,256,16384));}
 case "PortalFinder"->{m.addSetting(ModuleSetting.integer("scanRadius","Scan Radius","Loaded chunk radius for portal markers.",5,1,12));m.addSetting(ModuleSetting.integer("maxTrackedBlocks","Maximum Tracked Blocks","Cap for local portal positions.",4096,256,16384));}
 case "NewChunks"->{m.addSetting(ModuleSetting.integer("scanRadius","Scan Radius","Loaded chunk radius for first-seen tracking.",5,1,12));m.addSetting(ModuleSetting.integer("maxChunks","Maximum Remembered Chunks","Cap for first-seen chunk markers.",8192,256,16384));}
 case "AutoMend"->{m.addSetting(ModuleSetting.integer("repairBelowPercent","Repair Threshold","Use XP bottles when Mending armor has at most this much durability remaining.",100,1,100));m.addSetting(ModuleSetting.integer("delayTicks","Bottle Delay","Ticks between experience bottle uses.",15,5,60));}
 case "AntiHunger"->{m.addSetting(ModuleSetting.integer("hungerThreshold","Hunger Threshold","Stop sprinting at or below this hunger level.",6,1,20));}
 case "NoWeather"->{m.addSetting(ModuleSetting.bool("hideRain","Hide Rain","Suppress local rain rendering.",true));m.addSetting(ModuleSetting.bool("hideThunder","Hide Thunder","Suppress local thunder rendering.",true));}
 case "AutoWeapon"->{m.addSetting(ModuleSetting.bool("preferAxeAgainstShield","Prefer Axe Against Shield","Choose an axe when the target is actively blocking.",true));m.addSetting(ModuleSetting.bool("preferSword","Prefer Sword","Choose a sword against unshielded targets.",true));}
 case "AutoTool"->{m.addSetting(ModuleSetting.bool("onlyWhenBreaking","Only While Breaking","Switch tools only while the attack key is held.",true));}
 case "AutoReconnect"->{m.addSetting(ModuleSetting.integer("retryDelayTicks","Retry Delay","Ticks between connection attempts.",100,20,600));m.addSetting(ModuleSetting.integer("maxAttempts","Maximum Attempts","Maximum reconnect attempts per disconnect.",5,1,20));}
 case "AutoGG"->{m.addSetting(ModuleSetting.text("message","Chat Message","Message sent after a detected victory.", "gg",false));m.addSetting(ModuleSetting.integer("cooldownSeconds","Cooldown","Minimum seconds between automatic messages.",30,5,300));m.addSetting(ModuleSetting.bool("onlyMultiplayer","Multiplayer Only","Only send when connected to a multiplayer server.",true));}
 case "BlockBreakEstimator"->{m.addSetting(ModuleSetting.bool("showHardness","Show Hardness","Display block hardness.",true));m.addSetting(ModuleSetting.bool("showTool","Show Tool Speed","Display current tool mining speed.",true));}
 case "ClientTickRateHUD"->{m.addSetting(ModuleSetting.bool("showAverage","Show Average","Display a rolling average.",true));}
 case "PlayerProximityAlert"->{m.addSetting(ModuleSetting.integer("range","Detection Range","Alert radius in blocks.",32,8,128));m.addSetting(ModuleSetting.integer("cooldownSeconds","Cooldown","Minimum seconds between alerts per player.",15,5,120));}
 case "ProjectileRadar"->{m.addSetting(ModuleSetting.integer("range","Range","Projectile scan radius.",32,8,96));}
 case "DroppedItemScanner"->{m.addSetting(ModuleSetting.integer("range","Range","Dropped item scan radius.",24,4,64));}
 case "ProjectileWarning"->{m.addSetting(ModuleSetting.integer("range","Warning Range","Maximum distance for incoming projectile alerts.",16,4,48));m.addSetting(ModuleSetting.integer("cooldownSeconds","Cooldown","Minimum seconds between warnings.",3,1,30));}
 case "PlayerPoseHUD"->{m.addSetting(ModuleSetting.bool("showVehicle","Show Vehicle","Display current vehicle state.",true));}
 case "WorldLightHUD"->{m.addSetting(ModuleSetting.bool("showSky","Show Sky Light","Display sky light level.",true));m.addSetting(ModuleSetting.bool("showBlock","Show Block Light","Display block light level.",true));}
 case "NearbyHostileCountHUD"->{m.addSetting(ModuleSetting.integer("range","Range","Hostile entity count radius.",32,8,96));}
 case "NearbyPassiveCountHUD"->{m.addSetting(ModuleSetting.integer("range","Range","Passive entity count radius.",32,8,96));}
 case "ChatMentionAlert"->{m.addSetting(ModuleSetting.bool("ignoreOverlay","Ignore Overlay Messages","Ignore actionbar/system overlay messages.",true));}
 case "ChatKeywordAlert"->{m.addSetting(ModuleSetting.text("keyword","Keyword","Incoming chat keyword to watch.", "base",false));m.addSetting(ModuleSetting.bool("matchCase","Match Case","Use case-sensitive matching.",false));}
 case "TargetEquipmentHUD"->{m.addSetting(ModuleSetting.bool("showArmor","Show Armor","Display target armor pieces.",true));m.addSetting(ModuleSetting.bool("showHands","Show Hand Items","Display target main/offhand items.",true));}
 case "TargetEffectHUD"->{m.addSetting(ModuleSetting.integer("maxEffects","Maximum Effects","Maximum effect rows to display.",5,1,12));m.addSetting(ModuleSetting.bool("showDuration","Show Duration","Display remaining effect duration.",true));}
 case "TargetMotionHUD"->{m.addSetting(ModuleSetting.bool("showVertical","Show Vertical Velocity","Display vertical target velocity.",true));}
 case "ServerPlayerCountHUD"->{m.addSetting(ModuleSetting.bool("showMaxPlayers","Show Max Players","Display configured server player capacity when available.",false));}
 case "BlockTargetHistory"->{m.addSetting(ModuleSetting.integer("historySize","History Size","Number of targeted blocks to retain.",5,2,12));}
 case "EntityTargetHistory"->{m.addSetting(ModuleSetting.integer("historySize","History Size","Number of targeted entities to retain.",5,2,12));}
 case "ContainerLootSummary"->{m.addSetting(ModuleSetting.bool("showItemTotal","Show Item Total","Display total item count in current handler.",true));}
 case "HotbarSummaryHUD"->{m.addSetting(ModuleSetting.bool("showItemName","Show Selected Item","Display the selected hotbar item name.",true));}
 case "InventorySlotMap"->{m.addSetting(ModuleSetting.bool("showSelected","Highlight Selected Slot","Mark the currently selected hotbar slot.",true));}
 case "SurfaceHeightHUD"->{m.addSetting(ModuleSetting.bool("showDepth","Show Depth","Display difference from surface height.",true));}
 case "BiomeTemperatureHUD"->{m.addSetting(ModuleSetting.bool("showBiome","Show Biome Name","Display the current biome ID.",true));}
 case "ChunkVisitLog"->{m.addSetting(ModuleSetting.integer("maxChunks","Maximum Chunks","Maximum unique chunks stored.",2048,128,8192));m.addSetting(ModuleSetting.bool("showCount","Show Count","Display total explored chunks.",true));}
 case "RouteRecorder"->{m.addSetting(ModuleSetting.integer("sampleInterval","Sample Interval","Ticks between route samples.",5,1,40));m.addSetting(ModuleSetting.integer("maxPoints","Maximum Points","Maximum points kept in memory.",1000,100,5000));m.addSetting(ModuleSetting.bool("showDistance","Show Distance","Display cumulative route distance.",true));}
 case "AirAlert"->{m.addSetting(ModuleSetting.integer("airThreshold","Air Threshold","Alert at or below this air value.",80,20,280));m.addSetting(ModuleSetting.integer("cooldownSeconds","Cooldown","Minimum seconds between alerts.",8,5,120));}
 case "HighLatencyAlert"->{m.addSetting(ModuleSetting.integer("latencyThreshold","Latency Threshold","Alert at or above this ping.",250,100,2000));m.addSetting(ModuleSetting.integer("cooldownSeconds","Cooldown","Minimum seconds between alerts.",15,5,120));}
 case "WeatherAlert"->{m.addSetting(ModuleSetting.bool("notifyRain","Notify Rain","Notify when rain starts.",true));m.addSetting(ModuleSetting.bool("notifyThunder","Notify Thunder","Notify when thunder starts.",true));}
 case "WaypointCompass"->{m.addSetting(ModuleSetting.bool("showCoordinates","Show Coordinates","Display waypoint coordinates.",false));m.addSetting(ModuleSetting.bool("currentDimensionOnly","Current Dimension Only","Ignore waypoints in other dimensions.",true));}
 case "BlockReachHUD"->{m.addSetting(ModuleSetting.bool("showCoordinates","Show Coordinates","Display targeted block coordinates.",false));}
 case "ServerConnectionHUD"->{m.addSetting(ModuleSetting.bool("showPing","Show Ping","Display current player latency.",true));}
 case "EffectExpiryAlert"->{m.addSetting(ModuleSetting.integer("thresholdSeconds","Expiry Threshold","Notify when an effect has this many seconds or less remaining.",10,2,60));m.addSetting(ModuleSetting.bool("includeAmbient","Include Ambient","Include ambient effects.",false));}
 case "WorldBorderWarning"->{m.addSetting(ModuleSetting.decimal("threshold","Warning Distance","Alert within this distance from the border.",32.0,4.0,128.0));m.addSetting(ModuleSetting.integer("cooldownSeconds","Cooldown","Minimum seconds between warnings.",15,5,120));}
 case "FPSGraph"->{m.addSetting(ModuleSetting.integer("sampleCount","Sample Count","Number of FPS samples retained.",30,10,120));}
 case "ChunkEntityCount"->{m.addSetting(ModuleSetting.bool("includeItems","Include Dropped Items","Include item entities in the count.",true));}
 case "InventoryItemCounter"->{m.addSetting(ModuleSetting.selector("itemId","Item","Item registry ID to count.",ModuleSetting.Kind.ITEM,"minecraft:ender_pearl",List.of("minecraft:ender_pearl","minecraft:totem_of_undying","minecraft:golden_apple","minecraft:experience_bottle","minecraft:diamond","minecraft:netherite_ingot")));m.addSetting(ModuleSetting.bool("includeOffhand","Include Offhand","Count the offhand slot.",true));}
 case "ArmorSetHUD"->{m.addSetting(ModuleSetting.bool("showPercent","Show Percent","Display remaining durability percentage.",true));}
 case "ModListHUD"->{m.addSetting(ModuleSetting.bool("showVersion","Show Version","Display the Minecraft version beside the mod count.",true));}
 case "PerformanceAdvisor"->{m.addSetting(ModuleSetting.integer("fpsThreshold","FPS Threshold","Warn below this FPS.",35,10,120));m.addSetting(ModuleSetting.integer("memoryThreshold","Memory Threshold","Warn above this heap usage percentage.",85,50,99));}
 case "MemoryUsageHUD"->{m.addSetting(ModuleSetting.bool("showMax","Show Maximum Heap","Display maximum heap alongside used memory.",true));}
 case "DirectionHUD"->{m.addSetting(ModuleSetting.bool("showDegrees","Show Degrees","Display numeric yaw.",true));}
 case "MovementModeHUD"->{m.addSetting(ModuleSetting.bool("showSneak","Show Sneak","Include sneaking state.",true));}
 case "VehicleInfoHUD"->{m.addSetting(ModuleSetting.bool("showSpeed","Show Speed","Display vehicle horizontal speed.",true));}
 case "BlockFaceHUD"->{m.addSetting(ModuleSetting.bool("showCoordinates","Show Coordinates","Display targeted block coordinates.",false));}
 case "ItemCooldownHUD"->{m.addSetting(ModuleSetting.bool("showHeldItem","Show Held Item","Display held item name.",true));}
 case "EntityCountHUD"->{m.addSetting(ModuleSetting.bool("showPlayersOnly","Players Only","Count only player entities.",false));}
 case "OffhandInfoHUD"->{m.addSetting(ModuleSetting.bool("showEmpty","Show Empty","Show a row when offhand is empty.",false));}
 case "DeathMarker"->{m.addSetting(ModuleSetting.bool("showCoordinates","Show Coordinates","Display saved death coordinates.",true));m.addSetting(ModuleSetting.bool("showDistance","Show Distance","Display distance when in the same dimension.",true));}
 case "HealthAlert"->{m.addSetting(ModuleSetting.decimal("threshold","Health Threshold","Alert at or below this health.",8.0,1.0,20.0));m.addSetting(ModuleSetting.integer("cooldownSeconds","Cooldown","Minimum seconds between alerts.",10,5,120));}
 case "FoodAlert"->{m.addSetting(ModuleSetting.integer("threshold","Hunger Threshold","Alert at or below this hunger level.",8,1,20));m.addSetting(ModuleSetting.integer("cooldownSeconds","Cooldown","Minimum seconds between alerts.",10,5,120));}
 case "InventoryFullAlert"->{m.addSetting(ModuleSetting.integer("freeSlotThreshold","Free Slot Threshold","Alert when free main inventory slots are at or below this number.",2,0,9));m.addSetting(ModuleSetting.integer("cooldownSeconds","Cooldown","Minimum seconds between alerts.",15,5,180));}
 case "TotemCounter"->{m.addSetting(ModuleSetting.bool("includeOffhand","Include Offhand","Count the offhand slot.",true));}
 case "NearbyPlayerCount"->{m.addSetting(ModuleSetting.integer("range","Range","Radius for loaded player counting.",64,8,128));}
 case "NearbyMobCount"->{m.addSetting(ModuleSetting.integer("range","Range","Radius for loaded mob counting.",48,8,128));}
 case "PortalCoordinate"->{m.addSetting(ModuleSetting.bool("showY","Show Y Coordinate","Include current Y coordinate.",true));}
 case "WorldBorderHUD"->{m.addSetting(ModuleSetting.bool("showCenter","Show Border Center","Display the border center coordinates.",false));}
 case "FallDistanceHUD"->{m.addSetting(ModuleSetting.bool("showOnGround","Show On Ground","Keep the display visible while grounded.",false));}
 case "VelocityHUD"->{m.addSetting(ModuleSetting.bool("showVertical","Show Vertical Velocity","Include vertical motion.",true));}
 case "BlockStateInspector"->{m.addSetting(ModuleSetting.bool("showProperties","Show State Properties","Include block state properties.",true));m.addSetting(ModuleSetting.bool("showCoordinates","Show Coordinates","Include targeted block coordinates.",true));}
 case "ContainerInfo"->{m.addSetting(ModuleSetting.bool("showSlots","Show Slot Count","Display handler slot count.",true));}
 case "BiomeHistory"->{m.addSetting(ModuleSetting.integer("historySize","History Size","Number of recent biomes to remember.",5,2,12));}
 case "SpawnMarker"->{m.addSetting(ModuleSetting.bool("showCoordinates","Show Coordinates","Display world spawn coordinates.",true));}
 case "TimeSinceDamage"->{m.addSetting(ModuleSetting.bool("showTicks","Show Ticks","Display elapsed ticks rather than seconds.",false));}
 case "BiomeTracker"->{m.addSetting(ModuleSetting.bool("showCoordinates","Show Coordinates","Append player coordinates.",false));}
 case "WorldClock"->{m.addSetting(ModuleSetting.bool("showDay","Show Day Count","Display the current world day.",true));}
 case "LightLevelHUD"->{m.addSetting(ModuleSetting.bool("showCoordinates","Show Coordinates","Append the targeted block coordinates.",true));}
 case "TargetInspector"->{m.addSetting(ModuleSetting.bool("showHealth","Show Health","Display health for living targets.",true));m.addSetting(ModuleSetting.bool("showDistance","Show Distance","Display target distance.",true));}
 case "InventoryCapacity"->{m.addSetting(ModuleSetting.bool("includeArmor","Include Armor Slots","Count empty armor and offhand slots.",false));}
 case "FoodStats"->{m.addSetting(ModuleSetting.bool("showSaturation","Show Saturation","Display saturation alongside hunger.",true));}
 case "WeatherHUD"->{m.addSetting(ModuleSetting.bool("showThunder","Show Thunder","Display thunder state.",true));}
 case "PingTrend"->{m.addSetting(ModuleSetting.integer("sampleCount","Sample Count","Maximum latency samples in the trend.",30,10,120));m.addSetting(ModuleSetting.bool("showMinMax","Show Min/Max","Display minimum and maximum latency.",true));}
 case "ServerSession"->{m.addSetting(ModuleSetting.bool("showTicks","Show Tick Count","Display elapsed client ticks in this world.",false));}
 case "PotionTimer"->{m.addSetting(ModuleSetting.bool("showAmbient","Show Ambient","Include ambient status effects.",false));m.addSetting(ModuleSetting.bool("showSeconds","Show Seconds","Show remaining time in seconds.",true));m.addSetting(ModuleSetting.integer("maxRows","Maximum Rows","Maximum effects shown.",8,1,32));}
 case "ChunkCoordinates"->{m.addSetting(ModuleSetting.bool("showRegion","Show Region","Display region file coordinates.",true));m.addSetting(ModuleSetting.bool("showLocal","Show Local Coordinates","Display local 0-15 coordinates.",true));}
 case "InventoryLedger"->{m.addSetting(ModuleSetting.integer("historySize","History Size","Maximum inventory change records.",12,4,64));m.addSetting(ModuleSetting.bool("notifyGains","Notify Gains","Show an action-bar message when item counts increase.",true));m.addSetting(ModuleSetting.bool("notifyLosses","Notify Losses","Show an action-bar message when item counts decrease.",true));m.addSetting(ModuleSetting.bool("includeArmor","Include Armor","Include armor and offhand item counts.",true));m.addSetting(ModuleSetting.bool("showOnHud","Show On HUD","Render recent inventory changes on the HUD.",true));}
 case "BlockRadar"->{m.addSetting(ModuleSetting.integer("radius","Horizontal Radius","Loaded chunk scan radius.",8,2,16));m.addSetting(ModuleSetting.integer("verticalRange","Vertical Range","Blocks above and below the player.",4,1,16));m.addSetting(ModuleSetting.integer("refreshTicks","Refresh Interval","Ticks between scans.",20,5,100));m.addSetting(ModuleSetting.integer("maxResults","Maximum Markers","Maximum stored block markers.",128,8,512));m.addSetting(ModuleSetting.multiSelect("targets","Target Blocks","Block registry IDs to highlight.",Set.of("minecraft:diamond_ore","minecraft:ancient_debris"),List.of("minecraft:diamond_ore","minecraft:deepslate_diamond_ore","minecraft:ancient_debris","minecraft:chest","minecraft:ender_chest","minecraft:spawner","minecraft:trial_spawner")));m.addSetting(ModuleSetting.color("color","Marker Color","ARGB marker color.",0xFF55D6A5));}
 case "AutoSprint"->{m.addSetting(ModuleSetting.choice("mode","Mode","Sprint activation policy.","SMART",List.of("SMART","ALWAYS","FORWARD_ONLY")));m.addSetting(ModuleSetting.bool("onlyForward","Only Forward","Require forward movement.",true));m.addSetting(ModuleSetting.bool("onlyOnGround","Only On Ground","Do not activate while airborne.",false));m.addSetting(ModuleSetting.bool("requireMovement","Require Movement","Require directional input.",true));m.addSetting(ModuleSetting.bool("stopWhenColliding","Stop When Colliding","Stop while horizontally colliding.",true));m.addSetting(ModuleSetting.bool("pauseInWater","Pause In Water","Do not sprint in water.",true));m.addSetting(ModuleSetting.bool("pauseWhileSneaking","Pause While Sneaking","Respect sneak state.",true));m.addSetting(ModuleSetting.integer("activationDelay","Activation Delay","Eligible ticks before sprinting.",0,0,40));}
 case "AutoRespawn"->{m.addSetting(ModuleSetting.integer("delayTicks","Respawn Delay","Ticks to wait after death before requesting respawn.",20,0,200));}
 case "InventoryMove"->{m.addSetting(ModuleSetting.bool("allowInventory","Allow Inventory","Allow movement while the player inventory is open.",true));m.addSetting(ModuleSetting.bool("allowContainers","Allow Containers","Allow movement in chest and other container screens.",true));m.addSetting(ModuleSetting.bool("allowChat","Allow Chat","Allow movement while chat is open.",false));m.addSetting(ModuleSetting.bool("allowOtherScreens","Allow Other Screens","Allow movement in other non-pausing screens.",false));}
 case "AntiBlindness"->{m.addSetting(ModuleSetting.bool("removeBlindness","Remove Blindness","Remove the blindness status effect.",true));m.addSetting(ModuleSetting.bool("removeDarkness","Remove Darkness","Remove the darkness status effect.",true));}
 case "Jesus"->{m.addSetting(ModuleSetting.decimal("surfaceVelocity","Surface Velocity","Minimum upward velocity while at the water surface.",0.08,0.01,0.2));m.addSetting(ModuleSetting.bool("requireSurface","Require Surface","Only apply while not submerged.",true));}
 case "Flight"->{m.addSetting(ModuleSetting.decimal("flySpeed","Fly Speed","Client fly speed while server flight permission is present.",0.05,0.01,0.2));}
 case "NoFall"->{m.addSetting(ModuleSetting.decimal("safeFallDistance","Safe Fall Distance","Local safe-fall distance attribute while enabled.",100.0,4.0,100.0));}
 default->{}
 }}
}
