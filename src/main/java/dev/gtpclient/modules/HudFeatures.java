package dev.gtpclient.modules;
import dev.gtpclient.gui.HudLayoutManager;
import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.minecraft.client.MinecraftClient;
import net.minecraft.text.Text;
public final class HudFeatures {
 private HudFeatures(){}
 public static void register(){
  HudLayoutManager.load();
  HudRenderCallback.EVENT.register((draw,tick)->{
   MinecraftClient mc=MinecraftClient.getInstance();if(mc.player==null)return;
   HudLayoutManager.GroupState core=HudLayoutManager.group("core");
   HudLayoutManager.GroupState telemetry=HudLayoutManager.group("telemetry");
   if(!core.visible&&!telemetry.visible)return;
   int x=core.x,y=core.y;
   if(telemetry.visible)HudTelemetry.renderEnabled(draw,mc,telemetry.x,telemetry.y);
   if(!core.visible)return;
   if(ModuleManager.on("Watermark")){draw.drawTextWithShadow(mc.textRenderer,Text.literal("BảoPlusClient 1.0"),x,y,0xFFFFFFFF);y+=11;}
   if(ModuleManager.on("PotionTimer"))y=PotionTimer.render(draw,mc,x,y);
   if(ModuleManager.on("ChunkCoordinates"))y=ChunkCoordinates.render(draw,mc,x,y);\n   y=ChunkMapFeatures.renderHud(draw,mc,x,y);
   if(ModuleManager.on("InventoryLedger")&&ModuleManager.settingValue("InventoryLedger","showOnHud",Boolean.class,true)){for(String entry:InventoryLedger.recent()){draw.drawTextWithShadow(mc.textRenderer,Text.literal(entry),x,y,0xFFB9D9FF);y+=11;}}
   if(ModuleManager.on("BlockRadar")){draw.drawTextWithShadow(mc.textRenderer,Text.literal("BlockRadar: "+BlockRadar.matches().size()+" matches"),x,y,0xFF55D6A5);y+=11;}
   if(ModuleManager.on("FPS")){draw.drawTextWithShadow(mc.textRenderer,Text.literal("FPS: "+mc.getCurrentFps()),x,y,0xFFFFFFFF);y+=11;}
   if(ModuleManager.on("Coordinates")){var p=mc.player.getBlockPos();draw.drawTextWithShadow(mc.textRenderer,Text.literal("XYZ: "+p.getX()+" "+p.getY()+" "+p.getZ()),x,y,0xFFFFFFFF);y+=11;}
   if(ModuleManager.on("Ping")&&mc.getNetworkHandler()!=null){var e=mc.getNetworkHandler().getPlayerListEntry(mc.player.getUuid());if(e!=null){draw.drawTextWithShadow(mc.textRenderer,Text.literal("Ping: "+e.getLatency()+" ms"),x,y,0xFFFFFFFF);y+=11;}}
   if(ModuleManager.on("NameTags")){
    int range=ModuleManager.settingValue("NameTags","range",Integer.class,64);
    int maxPlayers=ModuleManager.settingValue("NameTags","maxPlayers",Integer.class,12);
    boolean showDistance=ModuleManager.settingValue("NameTags","showDistance",Boolean.class,true);
    boolean showHealth=ModuleManager.settingValue("NameTags","showHealth",Boolean.class,true);
    int shown=0;
    for(var other:mc.world.getPlayers()){
     if(other==mc.player||other.squaredDistanceTo(mc.player)>range*range||shown>=maxPlayers)continue;
     String label=other.getGameProfile().getName();
     if(showHealth)label+="  "+String.format(java.util.Locale.ROOT,"%.0f❤",other.getHealth());
     if(showDistance)label+="  "+String.format(java.util.Locale.ROOT,"%.1fm",Math.sqrt(other.squaredDistanceTo(mc.player)));
     draw.drawTextWithShadow(mc.textRenderer,Text.literal(label),mc.getWindow().getScaledWidth()-150,y,0xFFFFD080);y+=11;shown++;
    }
   }
   if(ModuleManager.on("ArmorHUD")){draw.drawTextWithShadow(mc.textRenderer,Text.literal("Armor: "+mc.player.getArmor()),x,y,0xFFFFFFFF);y+=11;}
   if(ModuleManager.on("DurabilityAlert")){
    for(var stack:mc.player.getInventory().main){if(!stack.isEmpty()&&stack.isDamageable()){int left=stack.getMaxDamage()-stack.getDamage();if(left<=Math.max(5,stack.getMaxDamage()*ModuleSettings.durabilityPercent/100)){draw.drawTextWithShadow(mc.textRenderer,Text.literal("Low durability: "+stack.getName().getString()+" ("+left+")"),x,y,0xFFFF7777);y+=11;}}}
   }
   if(ModuleManager.on("SessionStats")){long seconds=Math.max(0,mc.player.age/20L);draw.drawTextWithShadow(mc.textRenderer,Text.literal("Session: "+(seconds/3600)+"h "+((seconds/60)%60)+"m "+(seconds%60)+"s"),x,y,0xFFB5D8FF);y+=11;}
   if(ModuleManager.on("PerformanceHUD")){
    Runtime runtime=Runtime.getRuntime();long used=(runtime.totalMemory()-runtime.freeMemory())/(1024L*1024L);long max=runtime.maxMemory()/(1024L*1024L);
    int view=mc.options.getViewDistance().getValue();
    boolean sodium=net.fabricmc.loader.api.FabricLoader.getInstance().isModLoaded("sodium");
    draw.drawTextWithShadow(mc.textRenderer,Text.literal("Perf: "+mc.getCurrentFps()+" FPS | Heap "+used+"/"+max+" MB | VD "+view+" | Sodium "+(sodium?"ON":"OFF")),x,y,0xFF9BE8B7);y+=11;
   }
   if(ModuleManager.on("RealTimeHUD")){
    boolean use24=ModuleManager.settingValue("RealTimeHUD","use24Hour",Boolean.class,true);
    boolean showDate=ModuleManager.settingValue("RealTimeHUD","showDate",Boolean.class,false);
    java.time.LocalDateTime now=java.time.LocalDateTime.now();
    String pattern=use24?"HH:mm:ss":"hh:mm:ss a";
    draw.drawTextWithShadow(mc.textRenderer,Text.literal("Local time: "+now.format(java.time.format.DateTimeFormatter.ofPattern(pattern))),x,y,0xFFB7DFFF);y+=11;
    if(showDate){draw.drawTextWithShadow(mc.textRenderer,Text.literal(now.format(java.time.format.DateTimeFormatter.ofPattern("yyyy-MM-dd"))),x,y,0xFFB7DFFF);y+=11;}
   }
   ItemStackAggregator.renderHud(draw,mc);
   if(ModuleManager.on("Keystrokes")){String keys=(mc.options.forwardKey.isPressed()?"W ":"")+(mc.options.leftKey.isPressed()?"A ":"")+(mc.options.backKey.isPressed()?"S ":"")+(mc.options.rightKey.isPressed()?"D ":"")+(mc.options.jumpKey.isPressed()?"SPACE ":"")+(mc.options.sprintKey.isPressed()?"SPRINT":"");draw.drawTextWithShadow(mc.textRenderer,Text.literal(keys),8,mc.getWindow().getScaledHeight()-18,0xFFFFFFFF);}
  });
 }
}