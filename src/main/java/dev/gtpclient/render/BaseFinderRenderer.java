package dev.gtpclient.render;
import dev.gtpclient.modules.BaseFinder;
import dev.gtpclient.modules.ModuleManager;
import net.fabricmc.fabric.api.client.rendering.v1.WorldRenderContext;
import net.fabricmc.fabric.api.client.rendering.v1.WorldRenderEvents;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.WorldRenderer;
import net.minecraft.entity.Entity;
import net.minecraft.entity.ItemEntity;
import net.minecraft.util.math.Vec3d;
public final class BaseFinderRenderer {
 private BaseFinderRenderer(){}
 public static void register(){WorldRenderEvents.AFTER_ENTITIES.register(BaseFinderRenderer::render);}
 private static void render(WorldRenderContext context){
  if(context.matrixStack()==null||context.consumers()==null||context.world()==null)return;
  boolean chunks=BaseFinder.enabled||ModuleManager.on("StashFinder")||ModuleManager.on("QuartzDetector"),newChunks=ModuleManager.on("NewChunks");
  boolean storage=ModuleManager.on("StorageESP"),portals=ModuleManager.on("PortalFinder");
  boolean entities=ModuleManager.on("EntityESP"),items=ModuleManager.on("ItemESP"),tracers=ModuleManager.on("Tracers"),burrow=ModuleManager.on("BurrowFinder");
  if(!chunks&&!newChunks&&!storage&&!portals&&!entities&&!items&&!tracers&&!burrow)return;
  Vec3d camera=context.camera().getPos();VertexConsumer lines=context.consumers().getBuffer(RenderLayer.getLines());
  var matrices=context.matrixStack();matrices.push();matrices.translate(-camera.x,-camera.y,-camera.z);
  if(chunks)for(long key:BaseFinder.findings()){
   int cx=(int)key,cz=(int)(key>>32);double x=cx*16.0,z=cz*16.0;
   WorldRenderer.drawBox(matrices,lines,x,context.world().getBottomY(),z,x+16.0,context.world().getTopY(),z+16.0,1.0f,0.35f,0.08f,0.95f);var entry=matrices.peek();lines.vertex(entry,(float)camera.x,(float)camera.y,(float)camera.z).color(1.0f,0.55f,0.1f,0.95f).normal(entry,0.0f,1.0f,0.0f);lines.vertex(entry,(float)(x+8.0),(float)camera.y,(float)(z+8.0)).color(1.0f,0.55f,0.1f,0.95f).normal(entry,0.0f,1.0f,0.0f);
  }
  if(newChunks)for(long key:BaseFinder.firstSeenChunks()){int cx=(int)key,cz=(int)(key>>32);double x=cx*16.0,z=cz*16.0;WorldRenderer.drawBox(matrices,lines,x,context.world().getBottomY(),z,x+16.0,context.world().getTopY(),z+16.0,0.15f,0.55f,1.0f,0.55f);}
  if(storage)for(var pos:BaseFinder.storagePositions())WorldRenderer.drawBox(matrices,lines,pos.getX(),pos.getY(),pos.getZ(),pos.getX()+1.0,pos.getY()+1.0,pos.getZ()+1.0,0.15f,0.9f,1.0f,1.0f);
  if(portals)for(var pos:BaseFinder.portalPositions())WorldRenderer.drawBox(matrices,lines,pos.getX(),pos.getY(),pos.getZ(),pos.getX()+1.0,pos.getY()+1.0,pos.getZ()+1.0,0.7f,0.15f,1.0f,1.0f);
  if(burrow)for(var player:context.world().getPlayers()){if(player==MinecraftClient.getInstance().player)continue;var pos=player.getBlockPos();var block=context.world().getBlockState(pos).getBlock();if(block==net.minecraft.block.Blocks.OBSIDIAN||block==net.minecraft.block.Blocks.ENDER_CHEST||block==net.minecraft.block.Blocks.ANVIL||block==net.minecraft.block.Blocks.CHIPPED_ANVIL||block==net.minecraft.block.Blocks.DAMAGED_ANVIL)WorldRenderer.drawBox(matrices,lines,pos.getX(),pos.getY(),pos.getZ(),pos.getX()+1.0,pos.getY()+1.0,pos.getZ()+1.0,1.0f,0.1f,0.1f,1.0f);}
  if(burrow)for(var player:context.world().getPlayers()){if(player==MinecraftClient.getInstance().player)continue;var pos=player.getBlockPos();var block=context.world().getBlockState(pos).getBlock();if(block==net.minecraft.block.Blocks.OBSIDIAN||block==net.minecraft.block.Blocks.ENDER_CHEST||block==net.minecraft.block.Blocks.ANVIL||block==net.minecraft.block.Blocks.CHIPPED_ANVIL||block==net.minecraft.block.Blocks.DAMAGED_ANVIL)WorldRenderer.drawBox(matrices,lines,pos.getX(),pos.getY(),pos.getZ(),pos.getX()+1.0,pos.getY()+1.0,pos.getZ()+1.0,1.0f,0.1f,0.1f,1.0f);}
  if(entities||items||tracers)for(Entity entity:context.world().getEntities()){
   if(entity.squaredDistanceTo(camera)>64.0*64.0||entity==MinecraftClient.getInstance().player)continue;
   if(tracers){var entry=matrices.peek();lines.vertex(entry,(float)camera.x,(float)camera.y,(float)camera.z).color(1.0f,0.15f,0.15f,0.9f).normal(entry,0.0f,1.0f,0.0f);lines.vertex(entry,(float)entity.getX(),(float)(entity.getY()+entity.getHeight()*0.5),(float)entity.getZ()).color(1.0f,0.15f,0.15f,0.9f).normal(entry,0.0f,1.0f,0.0f);}
   if(entity instanceof ItemEntity){if(items)WorldRenderer.drawBox(matrices,lines,entity.getBoundingBox(),0.15f,0.95f,0.8f,1.0f);}
   else if(entities)WorldRenderer.drawBox(matrices,lines,entity.getBoundingBox(),1.0f,0.3f,0.25f,1.0f);
  }
  matrices.pop();
 }
}