package dev.gtpclient.modules;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.entity.LivingEntity;
import net.minecraft.text.Text;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.EntityHitResult;
import net.minecraft.world.World;
import java.util.ArrayDeque;
import java.util.Deque;

/** Independent HUD telemetry renderers for the modules in this feature pack. */
public final class HudTelemetry {
    private static final Deque<Integer> PING_SAMPLES=new ArrayDeque<>();
    private static int lastPingSampleAge=Integer.MIN_VALUE;
    private static World sessionWorld;
    private static long sessionStartedAt;
    private static int sessionStartAge;
    private HudTelemetry(){}

    public static int renderEnabled(DrawContext draw,MinecraftClient mc,int x,int y){
        if(ModuleManager.on("BiomeTracker"))y=biome(draw,mc,x,y);
        if(ModuleManager.on("WorldClock"))y=clock(draw,mc,x,y);
        if(ModuleManager.on("LightLevelHUD"))y=light(draw,mc,x,y);
        if(ModuleManager.on("TargetInspector"))y=target(draw,mc,x,y);
        if(ModuleManager.on("InventoryCapacity"))y=capacity(draw,mc,x,y);
        if(ModuleManager.on("FoodStats"))y=food(draw,mc,x,y);
        if(ModuleManager.on("WeatherHUD"))y=weather(draw,mc,x,y);
        if(ModuleManager.on("PingTrend"))y=ping(draw,mc,x,y);
        if(ModuleManager.on("ServerSession"))y=session(draw,mc,x,y);
        return y;
    }

    private static int biome(DrawContext d,MinecraftClient mc,int x,int y){
        if(mc.player==null||mc.world==null)return y;
        String id=mc.world.getBiome(mc.player.getBlockPos()).getKey().map(k->k.getValue().toString()).orElse("unregistered biome");
        if(ModuleManager.settingValue("BiomeTracker","showCoordinates",Boolean.class,false)){var p=mc.player.getBlockPos();id+=" @ "+p.getX()+", "+p.getY()+", "+p.getZ();}
        d.drawTextWithShadow(mc.textRenderer,Text.literal("Biome: "+id),x,y,0xFFB9D9FF);return y+11;
    }
    private static int clock(DrawContext d,MinecraftClient mc,int x,int y){
        if(mc.world==null)return y;
        long ticks=Math.floorMod(mc.world.getTimeOfDay(),24000L);
        int hour=(int)((ticks/1000L+6L)%24L),minute=(int)(ticks%1000L*60L/1000L);
        String value=String.format(java.util.Locale.ROOT,"%02d:%02d",hour,minute);
        if(ModuleManager.settingValue("WorldClock","showDay",Boolean.class,true))value+=" | Day "+(mc.world.getTime()/24000L+1L);
        d.drawTextWithShadow(mc.textRenderer,Text.literal("World time: "+value),x,y,0xFFFFD58A);return y+11;
    }
    private static int light(DrawContext d,MinecraftClient mc,int x,int y){
        if(mc.world==null||!(mc.crosshairTarget instanceof BlockHitResult hit))return y;
        int level=mc.world.getLightLevel(hit.getBlockPos());
        String value="Light: "+level+"/15";
        if(ModuleManager.settingValue("LightLevelHUD","showCoordinates",Boolean.class,true)){var p=hit.getBlockPos();value+=" @ "+p.getX()+", "+p.getY()+", "+p.getZ();}
        d.drawTextWithShadow(mc.textRenderer,Text.literal(value),x,y,0xFFFFE7A0);return y+11;
    }
    private static int target(DrawContext d,MinecraftClient mc,int x,int y){
        if(mc.player==null||!(mc.crosshairTarget instanceof EntityHitResult hit))return y;
        var entity=hit.getEntity();String value="Target: "+entity.getName().getString();
        if(entity instanceof LivingEntity living&&ModuleManager.settingValue("TargetInspector","showHealth",Boolean.class,true))value+=" | "+String.format(java.util.Locale.ROOT,"%.1f/%.1f HP",living.getHealth(),living.getMaxHealth());
        if(ModuleManager.settingValue("TargetInspector","showDistance",Boolean.class,true))value+=" | "+String.format(java.util.Locale.ROOT,"%.1fm",Math.sqrt(entity.squaredDistanceTo(mc.player)));
        d.drawTextWithShadow(mc.textRenderer,Text.literal(value),x,y,0xFFFFB0A0);return y+11;
    }
    private static int capacity(DrawContext d,MinecraftClient mc,int x,int y){
        if(mc.player==null)return y;
        long free=mc.player.getInventory().main.stream().filter(net.minecraft.item.ItemStack::isEmpty).count();
        if(ModuleManager.settingValue("InventoryCapacity","includeArmor",Boolean.class,false)){
            free+=mc.player.getArmorItems().stream().filter(net.minecraft.item.ItemStack::isEmpty).count();
            if(mc.player.getOffHandStack().isEmpty())free++;
        }
        d.drawTextWithShadow(mc.textRenderer,Text.literal("Free slots: "+free),x,y,0xFFB8E8C4);return y+11;
    }
    private static int food(DrawContext d,MinecraftClient mc,int x,int y){
        if(mc.player==null)return y;
        String value="Food: "+mc.player.getHungerManager().getFoodLevel()+"/20";
        if(ModuleManager.settingValue("FoodStats","showSaturation",Boolean.class,true))value+=" | Saturation: "+String.format(java.util.Locale.ROOT,"%.1f",mc.player.getHungerManager().getSaturationLevel());
        d.drawTextWithShadow(mc.textRenderer,Text.literal(value),x,y,0xFFFFD58A);return y+11;
    }
    private static int weather(DrawContext d,MinecraftClient mc,int x,int y){
        if(mc.world==null)return y;
        String value="Weather: "+(mc.world.isRaining()?"Rain":"Clear");
        if(ModuleManager.settingValue("WeatherHUD","showThunder",Boolean.class,true))value+=" | "+(mc.world.isThundering()?"Thunder":"No thunder");
        d.drawTextWithShadow(mc.textRenderer,Text.literal(value),x,y,0xFFB5D8FF);return y+11;
    }
    private static int ping(DrawContext d,MinecraftClient mc,int x,int y){
        if(mc.player==null||mc.getNetworkHandler()==null)return y;
        if(mc.player.age-lastPingSampleAge>=20){var entry=mc.getNetworkHandler().getPlayerListEntry(mc.player.getUuid());if(entry!=null){PING_SAMPLES.addLast(entry.getLatency());lastPingSampleAge=mc.player.age;}}
        int max=ModuleManager.settingValue("PingTrend","sampleCount",Integer.class,30);while(PING_SAMPLES.size()>max)PING_SAMPLES.removeFirst();
        if(PING_SAMPLES.isEmpty())return y;
        int sum=0,min=Integer.MAX_VALUE,maxPing=0;for(int sample:PING_SAMPLES){sum+=sample;min=Math.min(min,sample);maxPing=Math.max(maxPing,sample);}
        String value="Ping trend: "+(sum/PING_SAMPLES.size())+" ms avg";
        if(ModuleManager.settingValue("PingTrend","showMinMax",Boolean.class,true))value+=" ("+min+"-"+maxPing+")";
        d.drawTextWithShadow(mc.textRenderer,Text.literal(value),x,y,0xFFB5D8FF);
        int bx=x+180,base=y+8;int i=0;for(int sample:PING_SAMPLES){int h=Math.max(1,Math.min(12,sample/10));d.fill(bx+i*3,base-h,bx+i*3+2,base,0xFF65CFA5);i++;}
        return y+14;
    }
    private static int session(DrawContext d,MinecraftClient mc,int x,int y){
        if(mc.world==null||mc.player==null)return y;
        if(sessionWorld!=mc.world){sessionWorld=mc.world;sessionStartedAt=System.currentTimeMillis();sessionStartAge=mc.player.age;}
        long elapsed=Math.max(0,(System.currentTimeMillis()-sessionStartedAt)/1000L);
        String value="World session: "+(elapsed/3600)+"h "+((elapsed/60)%60)+"m "+(elapsed%60)+"s";
        if(ModuleManager.settingValue("ServerSession","showTicks",Boolean.class,false))value+=" | "+Math.max(0,mc.player.age-sessionStartAge)+" ticks";
        d.drawTextWithShadow(mc.textRenderer,Text.literal(value),x,y,0xFFB5D8FF);return y+11;
    }
}
