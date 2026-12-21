package dev.gtpclient.modules;

import net.minecraft.block.Block;
import net.minecraft.block.Blocks;
import net.minecraft.client.MinecraftClient;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.ChunkPos;
import java.util.HashSet;
import java.util.Set;

public final class BaseFinder {
    public static boolean enabled=false;
    private static final int CHUNK_RADIUS=3;
    private static final Set<Long> scanned=new HashSet<>();
    private static int centerX=Integer.MIN_VALUE, centerZ=Integer.MIN_VALUE, cursor=0;
    private static final Block[] QUARTZ_BUILD_BLOCKS={Blocks.QUARTZ_BLOCK,Blocks.CHISELED_QUARTZ_BLOCK,Blocks.QUARTZ_PILLAR,Blocks.SMOOTH_QUARTZ,Blocks.QUARTZ_BRICKS};
    private static final Block[] STORAGE_BLOCKS={Blocks.CHEST,Blocks.TRAPPED_CHEST,Blocks.BARREL,Blocks.HOPPER,Blocks.ENDER_CHEST,Blocks.FURNACE,Blocks.BLAST_FURNACE,Blocks.SMOKER};
    private BaseFinder() {}
    public static void tick(MinecraftClient client) {
        if(!enabled || client.player==null || client.world==null) return;
        int cx=client.player.getBlockPos().getX()>>4, cz=client.player.getBlockPos().getZ()>>4;
        if(Math.abs(cx-centerX)>2 || Math.abs(cz-centerZ)>2) { centerX=cx; centerZ=cz; scanned.clear(); cursor=0; }
        if(client.player.age%20!=0) return;
        int diameter=CHUNK_RADIUS*2+1, total=diameter*diameter;
        for(int n=0;n<total;n++) {
            int index=cursor++%total, x=centerX+index%diameter-CHUNK_RADIUS, z=centerZ+index/diameter-CHUNK_RADIUS;
            long key=ChunkPos.toLong(x,z);
            if(scanned.contains(key)) continue;
            scanned.add(key); scanChunk(client,x,z); break;
        }
    }
    private static void scanChunk(MinecraftClient client,int chunkX,int chunkZ) {
        int quartz=0,storage=0,minY=client.world.getBottomY(),maxY=client.world.getTopY();
        int sx=chunkX<<4, sz=chunkZ<<4;
        for(int x=sx;x<sx+16;x++) for(int z=sz;z<sz+16;z++) for(int y=minY;y<maxY;y++) {
            Block b=client.world.getBlockState(new BlockPos(x,y,z)).getBlock();
            if(isOneOf(b,QUARTZ_BUILD_BLOCKS)) quartz++;
            if(isOneOf(b,STORAGE_BLOCKS)) storage++;
        }
        int score=quartz*2+storage*8;
        if(quartz>=12 || storage>=3 || score>=30)
            client.player.sendMessage(net.minecraft.text.Text.literal("[GTP] Possible base: chunk "+chunkX+", "+chunkZ+" | quartz="+quartz+" | storage="+storage+" | score="+score),false);
    }
    private static boolean isOneOf(Block target,Block[] blocks) { for(Block b:blocks) if(target==b) return true; return false; }
}
