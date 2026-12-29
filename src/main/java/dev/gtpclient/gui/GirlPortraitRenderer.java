package dev.gtpclient.gui;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.text.Text;

/** Original pixel-art mascot drawn with vanilla GUI primitives; no external image or network fetch. */
public final class GirlPortraitRenderer {
    private static final String[] PIXELS={
        ".......PP.......",
        "......PPPP......",
        ".....BBBBBB.....",
        "....BBBBBBBB....",
        "...BBHHHHHHBB...",
        "..BBHHHHHHHHBB..",
        ".BBHHSSSSSSHHBB.",
        ".BBHHSESSSESHHBB",
        ".BBHHSSSSSSHHBB.",
        "..BBHHSSMMSHHBB..",
        "...BBSSSSSSBB....",
        "....SSSSSSSS......",
        "...CCSSSSSSCC.....",
        "..CCCCCCCCCCCC....",
        "..CCCPCCCCPCCC....",
        "...CCCCCCCCCC.....",
        "....CC....CC......"
    };
    private GirlPortraitRenderer(){}
    public static void render(DrawContext ctx,int x,int y,int pixel){
        int width=18*pixel,height=PIXELS.length*pixel;
        ctx.fill(x-7,y-7,x+width+7,y+height+7,0xFF101A29);
        ctx.fill(x-5,y-5,x+width+5,y+height+5,0xFF263B54);
        ctx.fill(x-3,y-3,x+width+3,y+height+3,0xFF172638);
        for(int row=0;row<PIXELS.length;row++){
            String line=PIXELS[row];
            for(int col=0;col<line.length();col++){
                int color=switch(line.charAt(col)){
                    case 'B'->0xFF25233F;
                    case 'H'->0xFF55375B;
                    case 'S'->0xFFFFD6C8;
                    case 'E'->0xFF34263B;
                    case 'M'->0xFFB85F78;
                    case 'C'->0xFF526F9D;
                    case 'P'->0xFFFF8EBD;
                    default->0;
                };
                if(color!=0){int offset=(18-line.length())/2;ctx.fill(x+(col+offset)*pixel,y+row*pixel,x+(col+offset+1)*pixel,y+(row+1)*pixel,color);}
            }
        }
        ctx.drawTextWithShadow(net.minecraft.client.MinecraftClient.getInstance().textRenderer,Text.literal("LUNA"),x+width/2-12,y+height+11,0xFFFFB7D4);
    }
}
