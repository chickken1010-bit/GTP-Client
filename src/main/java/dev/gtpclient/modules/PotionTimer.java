package dev.gtpclient.modules;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.text.Text;

/** HUD renderer for active status-effect timers. */
public final class PotionTimer {
    private PotionTimer() {}
    public static int render(DrawContext draw,MinecraftClient client,int x,int y) {
        if(client.player==null)return y;
        boolean ambient=ModuleManager.settingValue("PotionTimer","showAmbient",Boolean.class,false);
        boolean seconds=ModuleManager.settingValue("PotionTimer","showSeconds",Boolean.class,true);
        int max=ModuleManager.settingValue("PotionTimer","maxRows",Integer.class,8);
        int rows=0;
        for(var effect:client.player.getStatusEffects()) {
            if(effect.isAmbient()&&!ambient)continue;
            if(rows>=max)break;
            String name=effect.getEffectType().value().getName().getString();
            int duration=effect.getDuration();
            String time=duration<0?"∞":seconds?(duration/20)+"s":Integer.toString(duration)+"t";
            String amplifier=effect.getAmplifier()>0?" "+(effect.getAmplifier()+1):"";
            draw.drawTextWithShadow(client.textRenderer,Text.literal(name+amplifier+"  "+time),x,y,0xFFB9D9FF);
            y+=11;rows++;
        }
        return y;
    }
}
