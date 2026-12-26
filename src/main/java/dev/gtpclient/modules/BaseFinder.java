package dev.gtpclient.modules;
import net.minecraft.block.Block;import net.minecraft.block.Blocks;import net.minecraft.client.MinecraftClient;import net.minecraft.text.Text;import net.minecraft.util.math.BlockPos;import net.minecraft.util.math.ChunkPos;
import java.util.*;
public final class BaseFinder {
 public static boolean enabled=false; public static int radius=5; public static int minQuartz=18; public static int minStorage=3;
 private static final Set<Long> scanned=new HashSet<>(); private static final Set<Long> firstSeenChunks=new LinkedHashSet<>(); private static final Map<Long,Integer> findings=new LinkedHashMap<>(); private static final Set<BlockPos> storagePositions=new HashSet<>(); private static final Set<BlockPos> portalPositions=new HashSet<>();
 private static int centerX=Integer.MIN_VALUE,centerZ=Integer.MIN_VALUE,cursor=0;
 private static final Block[] QUARTZ={Blocks.QUARTZ_BLOCK,Blocks.CHISELED_QUARTZ_BLOCK,Blocks.QUARTZ_PILLAR,Blocks.SMOOTH_QUARTZ,Blocks.QUARTZ_BRICKS};
 private static final Block[] STORAGE={Blocks.CHEST,Blocks.TRAPPED_CHEST,Blocks.BARREL,Blocks.HOPPER,Blocks.ENDER_CHEST,Blocks.FURNACE,Blocks.BLAST_FURNACE,Blocks.SMOKER};
 private BaseFinder(){}
 public static Collection<Long> findings(){return Collections.unmodifiableSet(findings.keySet());} public static Collection<Long> firstSeenChunks(){return Collections.unmodifiableSet(firstSeenChunks);} public static Collection<BlockPos> storagePositions(){return Collections.unmodifiableSet(storagePositions);} public static Collection<BlockPos> portalPositions(){return Collections.unmodifiableSet(portalPositions);}
 public static void tick(MinecraftClient client){
  if((!enabled&&!ModuleManager.on("StashFinder")&&!ModuleManager.on("StorageESP")&&!ModuleManager.on("PortalFinder")&&!ModuleManager.on("QuartzDetector")&&!ModuleManager.on("NewChunks"))||client.player==null||client.world==null)return;
  int scanRadius=activeRadius();\n  int cx=client.player.getBlockPos().getX()>>4,cz=client.player.getBlockPos().getZ()>>4;
  if(Math.abs(cx-centerX)>2||Math.abs(cz-centerZ)>2){centerX=cx;centerZ=cz;scanned.clear();findings.clear();storagePositions.clear();portalPositions.clear();cursor=0;}
  if(client.player.age%8!=0)return;
  int diameter=radius*2+1,total=diameter*diameter;
  for(int n=0;n<total;n++){int index=cursor++%total,x=centerX+index%diameter-scanRadius,z=centerZ+index/diameter-scanRadius;long key=ChunkPos.toLong(x,z);
   if(!client.world.getChunkManager().isChunkLoaded(x,z))continue;if(ModuleManager.on("NewChunks"))firstSeenChunks.add(key);if(scanned.contains(key))continue;
   scanned.add(key);scanChunk(client,x,z);break;
  }
 }
 private static void scanChunk(MinecraftClient c,int cx,int cz){
  Set<BlockPos> quartz=new HashSet<>();int storage=0;
  for(int x=cx<<4;x<(cx<<4)+16;x++)for(int z=cz<<4;z<(cz<<4)+16;z++)for(int y=c.world.getBottomY();y<c.world.getTopY();y++){
   Block b=c.world.getBlockState(new BlockPos(x,y,z)).getBlock();
   if(has(b,QUARTZ))quartz.add(new BlockPos(x,y,z).toImmutable());if(has(b,STORAGE)){storage++;storagePositions.add(new BlockPos(x,y,z).toImmutable());}if(b==Blocks.NETHER_PORTAL||b==Blocks.END_PORTAL)portalPositions.add(new BlockPos(x,y,z).toImmutable());
  }
  int largest=largestCluster(quartz),score=largest*2+storage*8;
  if(largest>=minQuartz||storage>=minStorage){long key=ChunkPos.toLong(cx,cz);findings.put(key,score);c.player.sendMessage(Text.literal("[GTP] Base candidate | chunk "+cx+", "+cz+" | quartz "+largest+" | storage "+storage+" | score "+score),false);}
 }
 private static int largestCluster(Set<BlockPos> remaining){
  int largest=0;int[][] ds={{1,0,0},{-1,0,0},{0,1,0},{0,-1,0},{0,0,1},{0,0,-1}};ArrayDeque<BlockPos> q=new ArrayDeque<>();
  while(!remaining.isEmpty()){BlockPos p=remaining.iterator().next();remaining.remove(p);q.add(p);int size=0;while(!q.isEmpty()){BlockPos a=q.removeFirst();size++;for(int[] d:ds){BlockPos b=a.add(d[0],d[1],d[2]);if(remaining.remove(b))q.addLast(b);}}largest=Math.max(largest,size);}return largest;
 }
 private static boolean has(Block b,Block[] list){for(Block x:list)if(x==b)return true;return false;}
 private static int activeRadius(){int value=1;if(ModuleManager.on("BaseFinder"))value=Math.max(value,ModuleManager.settingValue("BaseFinder","scanRadius",Integer.class,radius));if(ModuleManager.on("StashFinder"))value=Math.max(value,ModuleManager.settingValue("StashFinder","scanRadius",Integer.class,radius));if(ModuleManager.on("QuartzDetector"))value=Math.max(value,ModuleManager.settingValue("QuartzDetector","scanRadius",Integer.class,radius));return Math.max(1,Math.min(12,value));}\n private static int activeScanInterval(){int value=40;if(ModuleManager.on("BaseFinder"))value=Math.min(value,ModuleManager.settingValue("BaseFinder","scanIntervalTicks",Integer.class,8));if(ModuleManager.on("StashFinder"))value=Math.min(value,8);if(ModuleManager.on("QuartzDetector"))value=Math.min(value,8);return Math.max(4,value);}\n public static void clear(){scanned.clear();findings.clear();storagePositions.clear();portalPositions.clear();firstSeenChunks.clear();centerX=Integer.MIN_VALUE;centerZ=Integer.MIN_VALUE;}
}