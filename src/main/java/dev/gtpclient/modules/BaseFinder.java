package dev.gtpclient.modules;
import net.minecraft.block.Block;import net.minecraft.block.Blocks;import net.minecraft.client.MinecraftClient;import net.minecraft.text.Text;import net.minecraft.util.math.BlockPos;import net.minecraft.util.math.ChunkPos;
import java.util.*;
public final class BaseFinder {
 public static boolean enabled=false; public static int radius=5; public static int minQuartz=18; public static int minStorage=3; private static int lastRadius=-1;
 private static final Set<Long> scanned=new HashSet<>(); private static final Set<Long> firstSeenChunks=new LinkedHashSet<>(); private static final Map<Long,Integer> findings=new LinkedHashMap<>(); private static final Set<BlockPos> storagePositions=new HashSet<>(); private static final Set<BlockPos> portalPositions=new HashSet<>();
 private static int centerX=Integer.MIN_VALUE,centerZ=Integer.MIN_VALUE,cursor=0;
 private static final Block[] QUARTZ={Blocks.QUARTZ_BLOCK,Blocks.CHISELED_QUARTZ_BLOCK,Blocks.QUARTZ_PILLAR,Blocks.SMOOTH_QUARTZ,Blocks.QUARTZ_BRICKS};
 private static final Block[] STORAGE={Blocks.CHEST,Blocks.TRAPPED_CHEST,Blocks.BARREL,Blocks.HOPPER,Blocks.ENDER_CHEST,Blocks.FURNACE,Blocks.BLAST_FURNACE,Blocks.SMOKER};
 private BaseFinder(){}
 public static Collection<Long> findings(){return Collections.unmodifiableSet(findings.keySet());} public static Collection<Long> firstSeenChunks(){return Collections.unmodifiableSet(firstSeenChunks);} public static Collection<BlockPos> storagePositions(){return Collections.unmodifiableSet(storagePositions);} public static Collection<BlockPos> portalPositions(){return Collections.unmodifiableSet(portalPositions);}
 public static void tick(MinecraftClient client){
  if((!enabled&&!ModuleManager.on("StashFinder")&&!ModuleManager.on("StorageESP")&&!ModuleManager.on("PortalFinder")&&!ModuleManager.on("QuartzDetector")&&!ModuleManager.on("NewChunks"))||client.player==null||client.world==null)return;
  String profile=ModuleManager.on("BaseFinder")?"BaseFinder":ModuleManager.on("StashFinder")?"StashFinder":"QuartzDetector";
  radius=ModuleManager.settingValue(profile,"radius",Integer.class,radius);
  minQuartz=ModuleManager.settingValue(profile,"minQuartz",Integer.class,minQuartz);
  minStorage=ModuleManager.settingValue(profile,"minStorage",Integer.class,minStorage);
  int scanInterval=ModuleManager.settingValue("BaseFinder","scanInterval",Integer.class,8);
  int verticalRange=ModuleManager.settingValue("BaseFinder","verticalRange",Integer.class,96);int cx=client.player.getBlockPos().getX()>>4,cz=client.player.getBlockPos().getZ()>>4;
  if(Math.abs(cx-centerX)>2||Math.abs(cz-centerZ)>2||radius!=lastRadius){centerX=cx;centerZ=cz;lastRadius=radius;scanned.clear();findings.clear();storagePositions.clear();portalPositions.clear();cursor=0;}
  if(client.player.age%Math.max(2,scanInterval)!=0)return;
  int diameter=radius*2+1,total=diameter*diameter;
  for(int n=0;n<total;n++){int index=cursor++%total,x=centerX+index%diameter-radius,z=centerZ+index/diameter-radius;long key=ChunkPos.toLong(x,z);
   if(!client.world.getChunkManager().isChunkLoaded(x,z))continue;if(ModuleManager.on("NewChunks"))firstSeenChunks.add(key);if(scanned.contains(key))continue;
   scanned.add(key);scanChunk(client,x,z,verticalRange);break;
  }
 }
 private static void scanChunk(MinecraftClient c,int cx,int cz,int verticalRange){
  Set<BlockPos> quartz=new HashSet<>();int storage=0;
  int centerY=c.player.getBlockY(),minY=Math.max(c.world.getBottomY(),centerY-verticalRange),maxY=Math.min(c.world.getTopY(),centerY+verticalRange+1);
  for(int x=cx<<4;x<(cx<<4)+16;x++)for(int z=cz<<4;z<(cz<<4)+16;z++)for(int y=minY;y<maxY;y++){
   Block b=c.world.getBlockState(new BlockPos(x,y,z)).getBlock();
   if(has(b,QUARTZ))quartz.add(new BlockPos(x,y,z).toImmutable());if(has(b,STORAGE)){storage++;storagePositions.add(new BlockPos(x,y,z).toImmutable());}if(b==Blocks.NETHER_PORTAL||b==Blocks.END_PORTAL)portalPositions.add(new BlockPos(x,y,z).toImmutable());
  }
  int largest=largestCluster(quartz),score=largest*2+storage*8;
  boolean baseMode=ModuleManager.on("BaseFinder");
  boolean quartzMatch=(baseMode||ModuleManager.on("QuartzDetector"))&&largest>=minQuartz;
  boolean storageMatch=(baseMode||ModuleManager.on("StashFinder"))&&storage>=minStorage;
  if(quartzMatch||storageMatch){long key=ChunkPos.toLong(cx,cz);findings.put(key,score);c.player.sendMessage(Text.literal("[BảoPlus] Candidate | chunk "+cx+", "+cz+" | quartz "+largest+" | storage "+storage+" | score "+score),false);}
 }
 private static int largestCluster(Set<BlockPos> remaining){
  int largest=0;int[][] ds={{1,0,0},{-1,0,0},{0,1,0},{0,-1,0},{0,0,1},{0,0,-1}};ArrayDeque<BlockPos> q=new ArrayDeque<>();
  while(!remaining.isEmpty()){BlockPos p=remaining.iterator().next();remaining.remove(p);q.add(p);int size=0;while(!q.isEmpty()){BlockPos a=q.removeFirst();size++;for(int[] d:ds){BlockPos b=a.add(d[0],d[1],d[2]);if(remaining.remove(b))q.addLast(b);}}largest=Math.max(largest,size);}return largest;
 }
 private static boolean has(Block b,Block[] list){for(Block x:list)if(x==b)return true;return false;}
 public static void clear(){scanned.clear();findings.clear();storagePositions.clear();portalPositions.clear();firstSeenChunks.clear();centerX=Integer.MIN_VALUE;centerZ=Integer.MIN_VALUE;}
}