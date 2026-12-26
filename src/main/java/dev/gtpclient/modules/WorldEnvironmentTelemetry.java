package dev.gtpclient.modules;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.text.Text;
import net.minecraft.world.Heightmap;
import net.minecraft.client.gui.screen.ingame.HandledScreen;
import java.util.Locale;
/** Local inventory and environment telemetry. */
public final class WorldEnvironmentTelemetry{
 private WorldEnvironmentTelemetry(){}
 public static int container(DrawContext d,MinecraftClient mc,int x,int y){if(mc.player==null||!(mc.currentScreen instanceof HandledScreen<?> screen))return y;int occupied=0,total=0;for(var slot:mc.player.currentScreenHandler.slots){if(slot.hasStack()){occupied++;total+=slot.getStack().getCount();}}String value="Open handler: "+occupied+" occupied slots";if(ModuleManager.settingValue("ContainerLootSummary","showItemTotal",Boolean.class,true))value+=" | "+total+" items";d.drawTextWithShadow(mc.textRenderer,Text.literal(value),x,y,0xFFB9D9FF);return y+11;}
 public static int hotbar(DrawContext d,MinecraftClient mc,int x,int y){if(mc.player==null)return y;int filled=0;for(int i=0;i<9;i++)if(!mc.player.getInventory().getStack(i).isEmpty())filled++;String value="Hotbar: "+filled+"/9 filled";if(ModuleManager.settingValue("HotbarSummaryHUD","showItemName",Boolean.class,true))value+=" | "+mc.player.getMainHandStack().getName().getString();d.drawTextWithShadow(mc.textRenderer,Text.literal(value),x,y,0xFFFFD58A);return y+11;}
 public static int slotMap(DrawContext d,MinecraftClient mc,int x,int y){if(mc.player==null)return y;StringBuilder map=new StringBuilder("Hotbar [");for(int i=0;i<9;i++){boolean filled=!mc.player.getInventory().getStack(i).isEmpty();boolean selected=ModuleManager.settingValue("InventorySlotMap","showSelected",Boolean.class,true)&&i==mc.player.getInventory().selectedSlot;map.append(selected?'[':filled?'#':'.');if(selected)map.append(filled?'#':'.').append(']');}map.append(']');d.drawTextWithShadow(mc.textRenderer,Text.literal(map.toString()),x,y,0xFFB8E8C4);return y+11;}
 public static int surface(DrawContext d,MinecraftClient mc,int x,int y){if(mc.player==null||mc.world==null)return y;int surface=mc.world.getTopY(Heightmap.Type.MOTION_BLOCKING,mc.player.getBlockX(),mc.player.getBlockZ());String value="Surface Y: "+surface;if(ModuleManager.settingValue("SurfaceHeightHUD","showDepth",Boolean.class,true))value+=" | Depth: "+(surface-mc.player.getBlockY());d.drawTextWithShadow(mc.textRenderer,Text.literal(value),x,y,0xFFB9D9FF);return y+11;}
 public static int biomeTemp(DrawContext d,MinecraftClient mc,int x,int y){if(mc.player==null||mc.world==null)return y;var entry=mc.world.getBiome(mc.player.getBlockPos());float temp=entry.value().getTemperature();String value="Biome temp: "+String.format(Locale.ROOT,"%.2f",temp);if(ModuleManager.settingValue("BiomeTemperatureHUD","showBiome",Boolean.class,true))value+=" | "+entry.getKey().map(k->k.getValue().toString()).orElse("unknown");d.drawTextWithShadow(mc.textRenderer,Text.literal(value),x,y,0xFFB9D9FF);return y+11;}
}
