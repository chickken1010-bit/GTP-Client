package dev.gtpclient.modules;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.text.Text;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.Instant;
import java.util.LinkedHashSet;
import java.util.Set;
/** Bounded per-dimension exploration log. */
public final class ChunkVisitLog{
 private static final Set<String> VISITED=new LinkedHashSet<>();private static String dimension="";private static int lastChunkX=Integer.MIN_VALUE,lastChunkZ=Integer.MIN_VALUE;
 private ChunkVisitLog(){}
 public static void start(){VISITED.clear();dimension="";lastChunkX=Integer.MIN_VALUE;lastChunkZ=Integer.MIN_VALUE;}
 public static void tick(MinecraftClient mc){if(mc.player==null||mc.world==null)return;String dim=mc.world.getRegistryKey().getValue().toString();int cx=mc.player.getBlockX()>>4,cz=mc.player.getBlockZ()>>4;if(!dim.equals(dimension)){dimension=dim;lastChunkX=Integer.MIN_VALUE;lastChunkZ=Integer.MIN_VALUE;}if(cx==lastChunkX&&cz==lastChunkZ)return;lastChunkX=cx;lastChunkZ=cz;VISITED.add(dim+","+cx+","+cz);int max=ModuleManager.settingValue("ChunkVisitLog","maxChunks",Integer.class,2048);while(VISITED.size()>max){String first=VISITED.iterator().next();VISITED.remove(first);}}
 public static int render(DrawContext d,MinecraftClient mc,int x,int y){if(!ModuleManager.settingValue("ChunkVisitLog","showCount",Boolean.class,true))return y;d.drawTextWithShadow(mc.textRenderer,Text.literal("Chunks visited: "+VISITED.size()),x,y,0xFFB8E8C4);return y+11;}
 public static void save(){if(VISITED.isEmpty())return;try{Path dir=MinecraftClient.getInstance().runDirectory.toPath().resolve("config").resolve("baoplusclient").resolve("chunk-logs");Files.createDirectories(dir);String file="chunks-"+Instant.now().toString().replace(":","-")+".csv";Files.writeString(dir.resolve(file),"dimension,chunk_x,chunk_z\n"+String.join("\n",VISITED));}catch(IOException ignored){}}
}
