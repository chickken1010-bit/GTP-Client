package dev.gtpclient.render;
import dev.gtpclient.modules.BaseFinder;
import dev.gtpclient.modules.BlockRadar;
import dev.gtpclient.modules.ModuleManager;
import dev.gtpclient.modules.ModuleSettings;
import net.fabricmc.fabric.api.client.rendering.v1.WorldRenderContext;
import net.fabricmc.fabric.api.client.rendering.v1.WorldRenderEvents;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.WorldRenderer;
import net.minecraft.entity.Entity;
import net.minecraft.entity.ItemEntity;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.EntityHitResult;
import dev.gtpclient.modules.WorldFeatures;
import dev.gtpclient.modules.WaypointManager;
import net.minecraft.util.math.Vec3d;
public final class BaseFinderRenderer {
 private BaseFinderRenderer(){}
 public static void register(){WorldRenderEvents.AFTER_ENTITIES.register(BaseFinderRenderer::render);}
 private static void render(WorldRenderContext context){
  if(context.matrixStack()==null||context.consumers()==null||context.world()==null)return;
  boolean chunks=BaseFinder.enabled||ModuleManager.on("StashFinder")||ModuleManager.on("QuartzDetector"),newChunks=ModuleManager.on("NewChunks");
  boolean storage=ModuleManager.on("StorageESP"),portals=ModuleManager.on("PortalFinder");
  boolean entities=ModuleManager.on("EntityESP"),items=ModuleManager.on("ItemESP"),tracers=ModuleManager.on("Tracers"),burrow=ModuleManager.on("BurrowFinder");
  boolean holes=ModuleManager.on("HoleESP"),borders=ModuleManager.on("ChunkBorders"),waypoints=ModuleManager.on("Waypoints");
  boolean target=ModuleManager.on("TargetESP"),blockHighlight=ModuleManager.on("BlockHighlight"),blockRadar=ModuleManager.on("BlockRadar");
  if(!chunks&&!newChunks&&!storage&&!portals&&!entities&&!items&&!tracers&&!burrow&&!holes&&!borders&&!waypoints&&!target&&!blockHighlight&&!blockRadar)return;
  Vec3d camera=context.camera().getPos();VertexConsumer lines=context.consumers().getBuffer(RenderLayer.getLines());
  var matrices=context.matrixStack();matrices.push();matrices.translate(-camera.x,-camera.y,-camera.z);
  if(chunks)for(long key:BaseFinder.findings()){
   int cx=(int)key,cz=(int)(key>>32);double x=cx*16.0,z=cz*16.0;
   WorldRenderer.drawBox(matrices,lines,x,context.world().getBottomY(),z,x+16.0,context.world().getTopY(),z+16.0,1.0f,0.35f,0.08f,0.95f);var entry=matrices.peek();lines.vertex(entry,(float)camera.x,(float)camera.y,(float)camera.z).color(1.0f,0.55f,0.1f,0.95f).normal(entry,0.0f,1.0f,0.0f);lines.vertex(entry,(float)(x+8.0),(float)camera.y,(float)(z+8.0)).color(1.0f,0.55f,0.1f,0.95f).normal(entry,0.0f,1.0f,0.0f);
  }
  if(newChunks)for(long key:BaseFinder.firstSeenChunks()){int cx=(int)key,cz=(int)(key>>32);double x=cx*16.0,z=cz*16.0;WorldRenderer.drawBox(matrices,lines,x,context.world().getBottomY(),z,x+16.0,context.world().getTopY(),z+16.0,0.15f,0.55f,1.0f,0.55f);}
  if(blockRadar){int argb=ModuleManager.settingValue("BlockRadar","color",Integer.class,0xFF55D6A5);float red=((argb>>16)&255)/255.0f,green=((argb>>8)&255)/255.0f,blue=(argb&255)/255.0f,alpha=((argb>>>24)&255)/255.0f;for(var pos:BlockRadar.matches())WorldRenderer.drawBox(matrices,lines,pos.getX(),pos.getY(),pos.getZ(),pos.getX()+1.0,pos.getY()+1.0,pos.getZ()+1.0,red,green,blue,alpha);}
  if(storage)for(var pos:BaseFinder.storagePositions())WorldRenderer.drawBox(matrices,lines,pos.getX(),pos.getY(),pos.getZ(),pos.getX()+1.0,pos.getY()+1.0,pos.getZ()+1.0,0.15f,0.9f,1.0f,1.0f);
  if(holes)for(var pos:WorldFeatures.holes())WorldRenderer.drawBox(matrices,lines,pos.getX(),pos.getY(),pos.getZ(),pos.getX()+1.0,pos.getY()+2.0,pos.getZ()+1.0,0.2f,1.0f,0.45f,1.0f);
  if(borders&&MinecraftClient.getInstance().player!=null){var cp=MinecraftClient.getInstance().player.getChunkPos();for(int dx=-ModuleSettings.chunkBorderRadius;dx<=ModuleSettings.chunkBorderRadius;dx++)for(int dz=-ModuleSettings.chunkBorderRadius;dz<=ModuleSettings.chunkBorderRadius;dz++){double bx=(cp.x+dx)*16.0,bz=(cp.z+dz)*16.0;WorldRenderer.drawBox(matrices,lines,bx,context.world().getBottomY(),bz,bx+16.0,context.world().getTopY(),bz+16.0,0.3f,0.7f,1.0f,0.45f);}}
  if(waypoints)for(var wp:WaypointManager.all())if(wp.dimension().equals(context.world().getRegistryKey().getValue().toString())){double wx=wp.x()+0.5,wz=wp.z()+0.5;WorldRenderer.drawBox(matrices,lines,wx-0.3,wp.y(),wz-0.3,wx+0.3,wp.y()+2.0,wz+0.3,1.0f,0.8f,0.15f,1.0f);var entry=matrices.peek();lines.vertex(entry,(float)camera.x,(float)camera.y,(float)camera.z).color(1.0f,0.8f,0.15f,0.9f).normal(entry,0.0f,1.0f,0.0f);lines.vertex(entry,(float)wx,(float)(wp.y()+1.0),(float)wz).color(1.0f,0.8f,0.15f,0.9f).normal(entry,0.0f,1.0f,0.0f);}
  if(portals)for(var pos:BaseFinder.portalPositions())WorldRenderer.drawBox(matrices,lines,pos.getX(),pos.getY(),pos.getZ(),pos.getX()+1.0,pos.getY()+1.0,pos.getZ()+1.0,0.7f,0.15f,1.0f,1.0f);
  if(burrow)for(var player:context.world().getPlayers()){if(player==MinecraftClient.getInstance().player)continue;var pos=player.getBlockPos();var block=context.world().getBlockState(pos).getBlock();if(block==net.minecraft.block.Blocks.OBSIDIAN||block==net.minecraft.block.Blocks.ENDER_CHEST||block==net.minecraft.block.Blocks.ANVIL||block==net.minecraft.block.Blocks.CHIPPED_ANVIL||block==net.minecraft.block.Blocks.DAMAGED_ANVIL)WorldRenderer.drawBox(matrices,lines,pos.getX(),pos.getY(),pos.getZ(),pos.getX()+1.0,pos.getY()+1.0,pos.getZ()+1.0,1.0f,0.1f,0.1f,1.0f);}
  if(target&&MinecraftClient.getInstance().crosshairTarget instanceof EntityHitResult hit&&hit.getEntity()!=MinecraftClient.getInstance().player)WorldRenderer.drawBox(matrices,lines,hit.getEntity().getBoundingBox(),1.0f,0.75f,0.05f,1.0f);
  if(blockHighlight&&MinecraftClient.getInstance().crosshairTarget instanceof BlockHitResult blockHit){var pos=blockHit.getBlockPos();WorldRenderer.drawBox(matrices,lines,pos.getX(),pos.getY(),pos.getZ(),pos.getX()+1.0,pos.getY()+1.0,pos.getZ()+1.0,0.95f,0.95f,0.95f,1.0f);}
  if(entities||items||tracers)for(Entity entity:context.world().getEntities()){
   int entityRange=ModuleManager.settingValue(entity instanceof ItemEntity?"ItemESP":"EntityESP","range",Integer.class,ModuleSettings.espRange);
   int tracerRange=ModuleManager.settingValue("Tracers","range",Integer.class,ModuleSettings.espRange);
   int maxRange=Math.max(entities||items?entityRange:0,tracers?tracerRange:0);
   if(entity.squaredDistanceTo(camera)>(double)maxRange*maxRange||entity==MinecraftClient.getInstance().player)continue;
   if(tracers&&(!ModuleManager.settingValue("Tracers","playersOnly",Boolean.class,false)||entity instanceof net.minecraft.entity.player.PlayerEntity)){var entry=matrices.peek();lines.vertex(entry,(float)camera.x,(float)camera.y,(float)camera.z).color(1.0f,0.15f,0.15f,0.9f).normal(entry,0.0f,1.0f,0.0f);lines.vertex(entry,(float)entity.getX(),(float)(entity.getY()+entity.getHeight()*0.5),(float)entity.getZ()).color(1.0f,0.15f,0.15f,0.9f).normal(entry,0.0f,1.0f,0.0f);}
   if(entity instanceof ItemEntity){if(items){int color=ModuleManager.settingValue("ItemESP","color",Integer.class,0xFF22DDAA);WorldRenderer.drawBox(matrices,lines,entity.getBoundingBox(),((color>>16)&255)/255.0f,((color>>8)&255)/255.0f,(color&255)/255.0f,((color>>>24)&255)/255.0f);}}
   else if(entities){int color=ModuleManager.settingValue("EntityESP","color",Integer.class,0xFFFF6655);WorldRenderer.drawBox(matrices,lines,entity.getBoundingBox(),((color>>16)&255)/255.0f,((color>>8)&255)/255.0f,(color&255)/255.0f,((color>>>24)&255)/255.0f);}
  }
  matrices.pop();
 }
}
