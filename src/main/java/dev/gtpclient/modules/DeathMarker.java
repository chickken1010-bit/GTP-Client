package dev.gtpclient.modules;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.text.Text;
import net.minecraft.util.math.BlockPos;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Properties;

/** Persists the local player's most recent death position and dimension. */
public final class DeathMarker {
    public record Marker(int x,int y,int z,String dimension) {}
    private static Marker last;
    private static boolean captured;
    private DeathMarker() {}
    private static Path file(){return MinecraftClient.getInstance().runDirectory.toPath().resolve("config").resolve("baoplusclient-death.properties");}
    public static void load(){try{Path f=file();if(!Files.exists(f))return;Properties p=new Properties();try(var in=Files.newInputStream(f)){p.load(in);}last=new Marker(Integer.parseInt(p.getProperty("x")),Integer.parseInt(p.getProperty("y")),Integer.parseInt(p.getProperty("z")),p.getProperty("dimension",""));}catch(Exception ignored){last=null;}}
    public static void tick(MinecraftClient mc){
        if(mc.player==null||mc.world==null){captured=false;return;}
        if(mc.player.isDead()&&!captured){BlockPos p=mc.player.getBlockPos();last=new Marker(p.getX(),p.getY(),p.getZ(),mc.world.getRegistryKey().getValue().toString());captured=true;save();mc.player.sendMessage(Text.literal("[BảoPlusClient] Death location saved: "+p.getX()+", "+p.getY()+", "+p.getZ()),false);}
        else if(!mc.player.isDead())captured=false;
    }
    private static void save(){try{Path f=file();Files.createDirectories(f.getParent());Properties p=new Properties();p.setProperty("x",Integer.toString(last.x()));p.setProperty("y",Integer.toString(last.y()));p.setProperty("z",Integer.toString(last.z()));p.setProperty("dimension",last.dimension());try(var out=Files.newOutputStream(f)){p.store(out,"BảoPlusClient death marker");}}catch(IOException ignored){}}
    public static int render(DrawContext draw,MinecraftClient mc,int x,int y){
        if(last==null||mc.player==null||mc.world==null)return y;
        String current=mc.world.getRegistryKey().getValue().toString();String value="Last death: "+last.x()+", "+last.y()+", "+last.z();
        if(current.equals(last.dimension())&&ModuleManager.settingValue("DeathMarker","showDistance",Boolean.class,true)){double dist=Math.sqrt(mc.player.squaredDistanceTo(last.x()+0.5,last.y()+0.5,last.z()+0.5));value+=" | "+String.format(java.util.Locale.ROOT,"%.1fm",dist);}
        else if(!current.equals(last.dimension()))value+=" ["+last.dimension()+"]";
        if(!ModuleManager.settingValue("DeathMarker","showCoordinates",Boolean.class,true))value="Last death saved"+(current.equals(last.dimension())?"":" ["+last.dimension()+"]");
        draw.drawTextWithShadow(mc.textRenderer,Text.literal(value),x,y,0xFFFF9B9B);return y+11;
    }
}
