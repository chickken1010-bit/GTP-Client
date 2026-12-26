package dev.gtpclient.modules;
import java.util.List;
import java.util.Set;
/** Defaults for modules currently migrated to the typed setting API. */
public final class ModuleSettingsCatalog {
 private ModuleSettingsCatalog(){}
 public static void attach(ModuleManager.Module m){switch(m.name){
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
 default->{}
 }}
}
