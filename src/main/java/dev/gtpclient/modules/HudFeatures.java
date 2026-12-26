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
   if(ModuleManager.on("Watermark"))y=HudLayoutManager.renderElement(draw,mc,"Watermark","core",y,(ctx,client,px,py)->{ctx.drawTextWithShadow(client.textRenderer,Text.literal("BảoPlusClient 1.0"),px,py,0xFFFFFFFF);return 11;});
   if(ModuleManager.on("PotionTimer"))y=HudLayoutManager.renderElement(draw,mc,"PotionTimer","core",y,PotionTimer::render);
   if(ModuleManager.on("ChunkCoordinates"))y=HudLayoutManager.renderElement(draw,mc,"ChunkCoordinates","core",y,ChunkCoordinates::render);
   if(ModuleManager.on("InventoryLedger")&&ModuleManager.settingValue("InventoryLedger","showOnHud",Boolean.class,true))y=HudLayoutManager.renderElement(draw,mc,"InventoryLedger","core",y,(ctx,client,px,py)->{int yy=py;for(String entry:InventoryLedger.recent()){ctx.drawTextWithShadow(client.textRenderer,Text.literal(entry),px,yy,0xFFB9D9FF);yy+=11;}return Math.max(11,yy-py);});
   if(ModuleManager.on("BlockRadar"))y=HudLayoutManager.renderElement(draw,mc,"BlockRadar","core",y,(ctx,client,px,py)->{ctx.drawTextWithShadow(client.textRenderer,Text.literal("BlockRadar: "+BlockRadar.matches().size()+" matches"),px,py,0xFF55D6A5);return 11;});
   if(ModuleManager.on("FPS"))y=HudLayoutManager.renderElement(draw,mc,"FPS","core",y,(ctx,client,px,py)->{ctx.drawTextWithShadow(client.textRenderer,Text.literal("FPS: "+client.getCurrentFps()),px,py,0xFFFFFFFF);return 11;});
   if(ModuleManager.on("Coordinates"))y=HudLayoutManager.renderElement(draw,mc,"Coordinates","core",y,(ctx,client,px,py)->{var p=client.player.getBlockPos();ctx.drawTextWithShadow(client.textRenderer,Text.literal("XYZ: "+p.getX()+" "+p.getY()+" "+p.getZ()),px,py,0xFFFFFFFF);return 11;});
   if(ModuleManager.on("Ping")&&mc.getNetworkHandler()!=null)y=HudLayoutManager.renderElement(draw,mc,"Ping","core",y,(ctx,client,px,py)->{var e=client.getNetworkHandler().getPlayerListEntry(client.player.getUuid());if(e==null)return 0;ctx.drawTextWithShadow(client.textRenderer,Text.literal("Ping: "+e.getLatency()+" ms"),px,py,0xFFFFFFFF);return 11;});
   if(ModuleManager.on("NameTags"))y=HudLayoutManager.renderElement(draw,mc,"NameTags","core",y,(ctx,client,px,py)->{int yy=py;for(var other:client.world.getPlayers()){if(other==client.player||other.squaredDistanceTo(client.player)>128.0*128.0)continue;ctx.drawTextWithShadow(client.textRenderer,Text.literal(other.getGameProfile().getName()+"  "+String.format(java.util.Locale.ROOT,"%.1fm",Math.sqrt(other.squaredDistanceTo(client.player)))),px,yy,0xFFFFD080);yy+=11;}return Math.max(11,yy-py);});
   if(ModuleManager.on("ArmorHUD"))y=HudLayoutManager.renderElement(draw,mc,"ArmorHUD","core",y,(ctx,client,px,py)->{ctx.drawTextWithShadow(client.textRenderer,Text.literal("Armor: "+client.player.getArmor()),px,py,0xFFFFFFFF);return 11;});
   if(ModuleManager.on("DurabilityAlert"))y=HudLayoutManager.renderElement(draw,mc,"DurabilityAlert","core",y,(ctx,client,px,py)->{int yy=py;for(var stack:client.player.getInventory().main){if(!stack.isEmpty()&&stack.isDamageable()){int left=stack.getMaxDamage()-stack.getDamage();if(left<=Math.max(5,stack.getMaxDamage()*ModuleSettings.durabilityPercent/100)){ctx.drawTextWithShadow(client.textRenderer,Text.literal("Low durability: "+stack.getName().getString()+" ("+left+")"),px,yy,0xFFFF7777);yy+=11;}}}return Math.max(11,yy-py);});
   if(ModuleManager.on("SessionStats"))y=HudLayoutManager.renderElement(draw,mc,"SessionStats","core",y,(ctx,client,px,py)->{long seconds=Math.max(0,client.player.age/20L);ctx.drawTextWithShadow(client.textRenderer,Text.literal("Session: "+(seconds/3600)+"h "+((seconds/60)%60)+"m "+(seconds%60)+"s"),px,py,0xFFB5D8FF);return 11;});
   if(ModuleManager.on("PerformanceHUD"))y=HudLayoutManager.renderElement(draw,mc,"PerformanceHUD","core",y,(ctx,client,px,py)->{Runtime runtime=Runtime.getRuntime();long used=(runtime.totalMemory()-runtime.freeMemory())/(1024L*1024L);long max=runtime.maxMemory()/(1024L*1024L);int view=client.options.getViewDistance().getValue();boolean sodium=net.fabricmc.loader.api.FabricLoader.getInstance().isModLoaded("sodium");ctx.drawTextWithShadow(client.textRenderer,Text.literal("Perf: "+client.getCurrentFps()+" FPS | Heap "+used+"/"+max+" MB | VD "+view+" | Sodium "+(sodium?"ON":"OFF")),px,py,0xFF9BE8B7);return 11;});
   ItemStackAggregator.renderHud(draw,mc);
   if(ModuleManager.on("Keystrokes"))HudLayoutManager.renderElement(draw,mc,"Keystrokes","core",mc.getWindow().getScaledHeight()-18,(ctx,client,px,py)->{String keys=(client.options.forwardKey.isPressed()?"W ":"")+(client.options.leftKey.isPressed()?"A ":"")+(client.options.backKey.isPressed()?"S ":"")+(client.options.rightKey.isPressed()?"D ":"")+(client.options.jumpKey.isPressed()?"SPACE ":"")+(client.options.sprintKey.isPressed()?"SPRINT":"");ctx.drawTextWithShadow(client.textRenderer,Text.literal(keys),px,py,0xFFFFFFFF);return 11;});
  });
 }
}