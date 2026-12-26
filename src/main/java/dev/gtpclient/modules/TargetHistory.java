package dev.gtpclient.modules;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.text.Text;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.EntityHitResult;
import java.util.ArrayDeque;
import java.util.Deque;
/** Bounded, local crosshair inspection histories. */
public final class TargetHistory{
 private static final Deque<String> BLOCKS=new ArrayDeque<>(),ENTITIES=new ArrayDeque<>();private static String lastBlock="",lastEntity="";
 private TargetHistory(){}
 public static int renderBlocks(DrawContext d,MinecraftClient mc,int x,int y){if(mc.world==null||!(mc.crosshairTarget instanceof BlockHitResult hit))return y;var pos=hit.getBlockPos();String id=net.minecraft.registry.Registries.BLOCK.getId(mc.world.getBlockState(pos).getBlock())+" @ "+pos.getX()+","+pos.getY()+","+pos.getZ();if(!id.equals(lastBlock)){lastBlock=id;BLOCKS.addFirst(id);trim(BLOCKS,ModuleManager.settingValue("BlockTargetHistory","historySize",Integer.class,5));}d.drawTextWithShadow(mc.textRenderer,Text.literal("Block history: "+String.join(" | ",BLOCKS)),x,y,0xFFFFE7A0);return y+11;}
 public static int renderEntities(DrawContext d,MinecraftClient mc,int x,int y){if(!(mc.crosshairTarget instanceof EntityHitResult hit))return y;var e=hit.getEntity();String id=e.getName().getString()+" @ "+e.getBlockX()+","+e.getBlockY()+","+e.getBlockZ();if(!id.equals(lastEntity)){lastEntity=id;ENTITIES.addFirst(id);trim(ENTITIES,ModuleManager.settingValue("EntityTargetHistory","historySize",Integer.class,5));}d.drawTextWithShadow(mc.textRenderer,Text.literal("Entity history: "+String.join(" | ",ENTITIES)),x,y,0xFFB9D9FF);return y+11;}
 public static int renderMotion(DrawContext d,MinecraftClient mc,int x,int y){if(!(mc.crosshairTarget instanceof EntityHitResult hit))return y;var v=hit.getEntity().getVelocity();double speed=Math.sqrt(v.x*v.x+v.z*v.z)*20.0;String value="Target speed: "+String.format(java.util.Locale.ROOT,"%.2f b/s",speed);if(ModuleManager.settingValue("TargetMotionHUD","showVertical",Boolean.class,true))value+=" | Y "+String.format(java.util.Locale.ROOT,"%.3f",v.y);d.drawTextWithShadow(mc.textRenderer,Text.literal(value),x,y,0xFFB8E8C4);return y+11;}
 public static int renderServerPlayers(DrawContext d,MinecraftClient mc,int x,int y){if(mc.getNetworkHandler()==null)return y;int count=mc.getNetworkHandler().getPlayerList().size();String value="Online players: "+count;if(ModuleManager.settingValue("ServerPlayerCountHUD","showMaxPlayers",Boolean.class,false)&&mc.getCurrentServerEntry()!=null&&mc.getCurrentServerEntry().players!=null)value+=" / "+mc.getCurrentServerEntry().players.max();d.drawTextWithShadow(mc.textRenderer,Text.literal(value),x,y,0xFFB9D9FF);return y+11;}
 private static void trim(Deque<String> values,int max){while(values.size()>max)values.removeLast();}
}
