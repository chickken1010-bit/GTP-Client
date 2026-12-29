package dev.gtpclient.modules;
import java.util.List;
import java.util.Set;
/** Defaults for modules currently migrated to the typed setting API. */
public final class ModuleSettingsCatalog {
 private ModuleSettingsCatalog(){}
 public static void attach(ModuleManager.Module m){switch(m.name){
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
 case "RealTimeHUD"->{m.addSetting(ModuleSetting.bool("use24Hour","24-hour Clock","Use 24-hour time instead of AM/PM.",true));m.addSetting(ModuleSetting.bool("showDate","Show Date","Display the local date below the clock.",false));}
 case "InventoryLedger"->{m.addSetting(ModuleSetting.integer("historySize","History Size","Maximum inventory change records.",12,4,64));m.addSetting(ModuleSetting.bool("notifyGains","Notify Gains","Show an action-bar message when item counts increase.",true));m.addSetting(ModuleSetting.bool("notifyLosses","Notify Losses","Show an action-bar message when item counts decrease.",true));m.addSetting(ModuleSetting.bool("includeArmor","Include Armor","Include armor and offhand item counts.",true));m.addSetting(ModuleSetting.bool("showOnHud","Show On HUD","Render recent inventory changes on the HUD.",true));}
 case "BaseFinder"->{m.addSetting(ModuleSetting.integer("radius","Scan Radius","Số chunk quét quanh người chơi.",5,2,12));m.addSetting(ModuleSetting.integer("verticalRange","Vertical Range","Độ cao quét quanh vị trí người chơi.",96,16,192));m.addSetting(ModuleSetting.integer("minQuartz","Quartz Threshold","Số block quartz tối thiểu để đánh dấu chunk.",18,1,256));m.addSetting(ModuleSetting.integer("minStorage","Storage Threshold","Số block lưu trữ tối thiểu để đánh dấu chunk.",3,1,64));m.addSetting(ModuleSetting.integer("scanInterval","Scan Interval","Số tick giữa các lượt quét chunk.",8,2,40));}
 case "StashFinder"->{m.addSetting(ModuleSetting.integer("radius","Scan Radius","Bán kính chunk tìm kho đồ.",5,2,12));m.addSetting(ModuleSetting.integer("minStorage","Storage Threshold","Số block lưu trữ tối thiểu.",3,1,64));}
 case "QuartzDetector"->{m.addSetting(ModuleSetting.integer("radius","Scan Radius","Bán kính chunk tìm công trình quartz.",5,2,12));m.addSetting(ModuleSetting.integer("minQuartz","Quartz Threshold","Số block quartz tối thiểu.",18,1,256));}
 case "HoleESP"->{m.addSetting(ModuleSetting.integer("radius","Hole Radius","Bán kính dò safe hole.",8,2,16));m.addSetting(ModuleSetting.integer("scanInterval","Scan Interval","Số tick giữa các lần quét.",10,2,40));m.addSetting(ModuleSetting.integer("maxResults","Maximum Markers","Giới hạn số hole đánh dấu.",256,16,512));}
 case "PlayerESP"->{m.addSetting(ModuleSetting.integer("range","Render Range","Khoảng cách hiển thị người chơi.",64,8,128));m.addSetting(ModuleSetting.bool("throughWalls","Through Walls","Hiển thị model người chơi xuyên block ở client.",true));m.addSetting(ModuleSetting.color("color","ESP Color","Màu đánh dấu người chơi.",0xFF55AAFF));}
 case "EntityESP"->{m.addSetting(ModuleSetting.integer("range","Render Range","Khoảng cách hiển thị entity.",64,8,128));m.addSetting(ModuleSetting.bool("throughWalls","Through Walls","Hiển thị model entity xuyên block ở client.",false));m.addSetting(ModuleSetting.bool("includeItems","Include Items","Bao gồm vật phẩm rơi.",false));m.addSetting(ModuleSetting.color("color","ESP Color","Màu đánh dấu entity.",0xFFFF6655));}
 case "StorageESP"->{m.addSetting(ModuleSetting.bool("throughWalls","Through Walls","Hiển thị block lưu trữ xuyên tường.",true));m.addSetting(ModuleSetting.color("color","ESP Color","Màu đánh dấu kho đồ.",0xFF22DDEE));}
 case "ItemESP"->{m.addSetting(ModuleSetting.integer("range","Render Range","Khoảng cách hiển thị vật phẩm.",64,8,128));m.addSetting(ModuleSetting.color("color","ESP Color","Màu đánh dấu vật phẩm.",0xFF22DDAA));}
 case "Tracers"->{m.addSetting(ModuleSetting.integer("range","Render Range","Khoảng cách vẽ tia.",64,8,128));m.addSetting(ModuleSetting.bool("playersOnly","Players Only","Chỉ vẽ tia tới người chơi.",false));}
 case "NameTags"->{m.addSetting(ModuleSetting.integer("range","Render Range","Khoảng cách tên hiển thị.",64,8,128));m.addSetting(ModuleSetting.bool("showHealth","Show Health","Hiển thị máu nếu dữ liệu client có.",true));m.addSetting(ModuleSetting.bool("showDistance","Show Distance","Hiển thị khoảng cách.",true));}
 case "KillAura"->{m.addSetting(ModuleSetting.decimal("range","Attack Range","Khoảng cách tìm mục tiêu.",4.0,2.0,6.0));m.addSetting(ModuleSetting.integer("delayTicks","Attack Delay","Số tick nghỉ giữa các lần đánh.",10,1,30));m.addSetting(ModuleSetting.bool("playersOnly","Players Only","Chỉ chọn người chơi.",false));}
 case "AimAssist"->{m.addSetting(ModuleSetting.integer("range","Aim Range","Tầm tìm mục tiêu.",5,2,8));m.addSetting(ModuleSetting.integer("strength","Aim Strength","Độ mạnh xoay hỗ trợ.",12,1,50));m.addSetting(ModuleSetting.integer("fov","Field of View","Góc tìm mục tiêu.",90,10,180));}
 case "TriggerBot"->{m.addSetting(ModuleSetting.decimal("range","Trigger Range","Tầm đánh khi crosshair trúng mục tiêu.",4.0,2.0,6.0));m.addSetting(ModuleSetting.integer("delayTicks","Attack Delay","Độ trễ giữa các lần đánh.",2,0,20));m.addSetting(ModuleSetting.bool("playersOnly","Players Only","Chỉ tấn công người chơi.",false));}
 case "AutoClicker"->{m.addSetting(ModuleSetting.integer("delayTicks","Click Delay","Số tick giữa hai lần đánh.",2,1,20));m.addSetting(ModuleSetting.bool("weaponOnly","Weapon Only","Chỉ hoạt động khi cầm vũ khí.",true));}
 case "Criticals"->{m.addSetting(ModuleSetting.bool("naturalFallOnly","Natural Fall Only","Chỉ đánh khi đang rơi tự nhiên; không giả packet.",true));}
 case "Velocity"->{m.addSetting(ModuleSetting.integer("horizontal","Horizontal Scale","Phần trăm knockback ngang giữ lại.",45,0,100));m.addSetting(ModuleSetting.integer("vertical","Vertical Scale","Phần trăm knockback dọc giữ lại.",100,0,100));}
 case "AutoWeapon"->{m.addSetting(ModuleSetting.bool("preferAxe","Prefer Axe","Ưu tiên rìu khi mục tiêu đang dùng khiên.",true));}
 case "AutoShield"->{m.addSetting(ModuleSetting.integer("range","Threat Range","Khoảng cách phát hiện mối đe dọa.",4,2,8));}
 case "BlockRadar"->{m.addSetting(ModuleSetting.integer("radius","Horizontal Radius","Loaded chunk scan radius.",8,2,16));m.addSetting(ModuleSetting.integer("verticalRange","Vertical Range","Blocks above and below the player.",4,1,16));m.addSetting(ModuleSetting.integer("refreshTicks","Refresh Interval","Ticks between scans.",20,5,100));m.addSetting(ModuleSetting.integer("maxResults","Maximum Markers","Maximum stored block markers.",128,8,512));m.addSetting(ModuleSetting.multiSelect("targets","Target Blocks","Block registry IDs to highlight.",Set.of("minecraft:diamond_ore","minecraft:ancient_debris"),List.of("minecraft:diamond_ore","minecraft:deepslate_diamond_ore","minecraft:ancient_debris","minecraft:chest","minecraft:ender_chest","minecraft:spawner","minecraft:trial_spawner")));m.addSetting(ModuleSetting.color("color","Marker Color","ARGB marker color.",0xFF55D6A5));}
 case "AutoSprint"->{m.addSetting(ModuleSetting.choice("mode","Mode","Sprint activation policy.","SMART",List.of("SMART","ALWAYS","FORWARD_ONLY")));m.addSetting(ModuleSetting.bool("onlyForward","Only Forward","Require forward movement.",true));m.addSetting(ModuleSetting.bool("onlyOnGround","Only On Ground","Do not activate while airborne.",false));m.addSetting(ModuleSetting.bool("requireMovement","Require Movement","Require directional input.",true));m.addSetting(ModuleSetting.bool("stopWhenColliding","Stop When Colliding","Stop while horizontally colliding.",true));m.addSetting(ModuleSetting.bool("pauseInWater","Pause In Water","Do not sprint in water.",true));m.addSetting(ModuleSetting.bool("pauseWhileSneaking","Pause While Sneaking","Respect sneak state.",true));m.addSetting(ModuleSetting.integer("activationDelay","Activation Delay","Eligible ticks before sprinting.",0,0,40));}
 default->{}
 }}
}
