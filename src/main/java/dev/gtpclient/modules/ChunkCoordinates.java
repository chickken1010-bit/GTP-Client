package dev.gtpclient.modules;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.text.Text;

/** Compact chunk and region coordinate HUD. */
public final class ChunkCoordinates {
    private ChunkCoordinates() {}
    public static int render(DrawContext draw,MinecraftClient client,int x,int y) {
        if(client.player==null)return y;
        var pos=client.player.getBlockPos();
        int chunkX=pos.getX()>>4,chunkZ=pos.getZ()>>4;
        boolean region=ModuleManager.settingValue("ChunkCoordinates","showRegion",Boolean.class,true);
        boolean local=ModuleManager.settingValue("ChunkCoordinates","showLocal",Boolean.class,true);
        StringBuilder line=new StringBuilder("Chunk: ").append(chunkX).append(", ").append(chunkZ);
        if(region)line.append(" | Region: ").append(chunkX>>5).append(", ").append(chunkZ>>5);
        if(local)line.append(" | Local: ").append(pos.getX()&15).append(", ").append(pos.getZ()&15);
        draw.drawTextWithShadow(client.textRenderer,Text.literal(line.toString()),x,y,0xFFB5E5C8);
        return y+11;
    }
}
