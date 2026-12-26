package dev.gtpclient.modules;
import java.util.List;
import java.util.Set;
/** Defaults for modules currently migrated to the typed setting API. */
public final class ModuleSettingsCatalog {
 private ModuleSettingsCatalog(){}
 public static void attach(ModuleManager.Module m){switch(m.name){
 case "BlockRadar"->{m.addSetting(ModuleSetting.integer("radius","Horizontal Radius","Loaded chunk scan radius.",8,2,16));m.addSetting(ModuleSetting.integer("verticalRange","Vertical Range","Blocks above and below the player.",4,1,16));m.addSetting(ModuleSetting.integer("refreshTicks","Refresh Interval","Ticks between scans.",20,5,100));m.addSetting(ModuleSetting.integer("maxResults","Maximum Markers","Maximum stored block markers.",128,8,512));m.addSetting(ModuleSetting.multiSelect("targets","Target Blocks","Block registry IDs to highlight.",Set.of("minecraft:diamond_ore","minecraft:ancient_debris"),List.of("minecraft:diamond_ore","minecraft:deepslate_diamond_ore","minecraft:ancient_debris","minecraft:chest","minecraft:ender_chest","minecraft:spawner","minecraft:trial_spawner")));m.addSetting(ModuleSetting.color("color","Marker Color","ARGB marker color.",0xFF55D6A5));}
 case "AutoSprint"->{m.addSetting(ModuleSetting.choice("mode","Mode","Sprint activation policy.","SMART",List.of("SMART","ALWAYS","FORWARD_ONLY")));m.addSetting(ModuleSetting.bool("onlyForward","Only Forward","Require forward movement.",true));m.addSetting(ModuleSetting.bool("onlyOnGround","Only On Ground","Do not activate while airborne.",false));m.addSetting(ModuleSetting.bool("requireMovement","Require Movement","Require directional input.",true));m.addSetting(ModuleSetting.bool("stopWhenColliding","Stop When Colliding","Stop while horizontally colliding.",true));m.addSetting(ModuleSetting.bool("pauseInWater","Pause In Water","Do not sprint in water.",true));m.addSetting(ModuleSetting.bool("pauseWhileSneaking","Pause While Sneaking","Respect sneak state.",true));m.addSetting(ModuleSetting.integer("activationDelay","Activation Delay","Eligible ticks before sprinting.",0,0,40));}
 default->{}
 }}
}
