package dev.gtpclient.modules;
import java.util.List;
/** Defaults for modules currently migrated to the typed setting API. */
public final class ModuleSettingsCatalog {
 private ModuleSettingsCatalog(){}
 public static void attach(ModuleManager.Module m){switch(m.name){
 case "AutoSprint"->{m.addSetting(ModuleSetting.choice("mode","Mode","Sprint activation policy.","SMART",List.of("SMART","ALWAYS","FORWARD_ONLY")));m.addSetting(ModuleSetting.bool("onlyForward","Only Forward","Require forward movement.",true));m.addSetting(ModuleSetting.bool("onlyOnGround","Only On Ground","Do not activate while airborne.",false));m.addSetting(ModuleSetting.bool("requireMovement","Require Movement","Require directional input.",true));m.addSetting(ModuleSetting.bool("stopWhenColliding","Stop When Colliding","Stop while horizontally colliding.",true));m.addSetting(ModuleSetting.bool("pauseInWater","Pause In Water","Do not sprint in water.",true));m.addSetting(ModuleSetting.bool("pauseWhileSneaking","Pause While Sneaking","Respect sneak state.",true));m.addSetting(ModuleSetting.integer("activationDelay","Activation Delay","Eligible ticks before sprinting.",0,0,40));m.addSetting(ModuleSetting.choice("priority","Sprint Priority","Priority among sprint helpers.","NORMAL",List.of("LOW","NORMAL","HIGH")));}
 default->{}
 }}
}
