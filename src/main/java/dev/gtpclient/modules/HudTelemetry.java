package dev.gtpclient.modules;

import dev.gtpclient.gui.HudLayoutManager;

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
    private static int lastPingSampleAge=-1_000_000_000;
    private static World sessionWorld;
    private static long sessionStartedAt;
    private static int sessionStartAge;
    private HudTelemetry(){}

    public static int renderEnabled(DrawContext draw,MinecraftClient mc,int x,int y){
        if(ModuleManager.on("BiomeTracker"))y=HudLayoutManager.renderElement(draw,mc,"BiomeTracker","telemetry",y,HudTelemetry::biome);
        if(ModuleManager.on("WorldClock"))y=HudLayoutManager.renderElement(draw,mc,"WorldClock","telemetry",y,HudTelemetry::clock);
        if(ModuleManager.on("LightLevelHUD"))y=HudLayoutManager.renderElement(draw,mc,"LightLevelHUD","telemetry",y,HudTelemetry::light);
        if(ModuleManager.on("TargetInspector"))y=HudLayoutManager.renderElement(draw,mc,"TargetInspector","telemetry",y,HudTelemetry::target);
        if(ModuleManager.on("InventoryCapacity"))y=HudLayoutManager.renderElement(draw,mc,"InventoryCapacity","telemetry",y,HudTelemetry::capacity);
        if(ModuleManager.on("FoodStats"))y=HudLayoutManager.renderElement(draw,mc,"FoodStats","telemetry",y,HudTelemetry::food);
        if(ModuleManager.on("WeatherHUD"))y=HudLayoutManager.renderElement(draw,mc,"WeatherHUD","telemetry",y,HudTelemetry::weather);
        if(ModuleManager.on("PingTrend"))y=HudLayoutManager.renderElement(draw,mc,"PingTrend","telemetry",y,HudTelemetry::ping);
        if(ModuleManager.on("ServerSession"))y=HudLayoutManager.renderElement(draw,mc,"ServerSession","telemetry",y,HudTelemetry::session);
        if(ModuleManager.on("TotemCounter"))y=HudLayoutManager.renderElement(draw,mc,"TotemCounter","telemetry",y,HudTelemetry::totems);
        if(ModuleManager.on("NearbyPlayerCount"))y=HudLayoutManager.renderElement(draw,mc,"NearbyPlayerCount","telemetry",y,HudTelemetry::players);
        if(ModuleManager.on("NearbyMobCount"))y=HudLayoutManager.renderElement(draw,mc,"NearbyMobCount","telemetry",y,HudTelemetry::mobs);
        if(ModuleManager.on("PortalCoordinate"))y=HudLayoutManager.renderElement(draw,mc,"PortalCoordinate","telemetry",y,HudTelemetry::portal);
        if(ModuleManager.on("WorldBorderHUD"))y=HudLayoutManager.renderElement(draw,mc,"WorldBorderHUD","telemetry",y,HudTelemetry::border);
        if(ModuleManager.on("FallDistanceHUD"))y=HudLayoutManager.renderElement(draw,mc,"FallDistanceHUD","telemetry",y,HudTelemetry::fall);
        if(ModuleManager.on("VelocityHUD"))y=HudLayoutManager.renderElement(draw,mc,"VelocityHUD","telemetry",y,HudTelemetry::velocity);
        if(ModuleManager.on("BlockStateInspector"))y=HudLayoutManager.renderElement(draw,mc,"BlockStateInspector","telemetry",y,HudTelemetry::blockState);
        if(ModuleManager.on("ContainerInfo"))y=HudLayoutManager.renderElement(draw,mc,"ContainerInfo","telemetry",y,HudTelemetry::container);
        if(ModuleManager.on("BiomeHistory"))y=HudLayoutManager.renderElement(draw,mc,"BiomeHistory","telemetry",y,HudTelemetry::biomeHistory);
        if(ModuleManager.on("SpawnMarker"))y=HudLayoutManager.renderElement(draw,mc,"SpawnMarker","telemetry",y,HudTelemetry::spawn);
        if(ModuleManager.on("TimeSinceDamage"))y=HudLayoutManager.renderElement(draw,mc,"TimeSinceDamage","telemetry",y,HudTelemetry::damageTime);
        if(ModuleManager.on("DirectionHUD"))y=HudLayoutManager.renderElement(draw,mc,"DirectionHUD","telemetry",y,HudTelemetry::direction);
        if(ModuleManager.on("MovementModeHUD"))y=HudLayoutManager.renderElement(draw,mc,"MovementModeHUD","telemetry",y,HudTelemetry::movementMode);
        if(ModuleManager.on("VehicleInfoHUD"))y=HudLayoutManager.renderElement(draw,mc,"VehicleInfoHUD","telemetry",y,HudTelemetry::vehicle);
        if(ModuleManager.on("BlockFaceHUD"))y=HudLayoutManager.renderElement(draw,mc,"BlockFaceHUD","telemetry",y,HudTelemetry::blockFace);
        if(ModuleManager.on("ItemCooldownHUD"))y=HudLayoutManager.renderElement(draw,mc,"ItemCooldownHUD","telemetry",y,HudTelemetry::cooldown);
        if(ModuleManager.on("EntityCountHUD"))y=HudLayoutManager.renderElement(draw,mc,"EntityCountHUD","telemetry",y,HudTelemetry::entityCount);
        if(ModuleManager.on("OffhandInfoHUD"))y=HudLayoutManager.renderElement(draw,mc,"OffhandInfoHUD","telemetry",y,HudTelemetry::offhand);
        if(ModuleManager.on("DeathMarker"))y=HudLayoutManager.renderElement(draw,mc,"DeathMarker","telemetry",y,DeathMarker::render);
        if(ModuleManager.on("FPSGraph"))y=HudLayoutManager.renderElement(draw,mc,"FPSGraph","telemetry",y,SystemTelemetry::fpsGraph);
        if(ModuleManager.on("ChunkEntityCount"))y=HudLayoutManager.renderElement(draw,mc,"ChunkEntityCount","telemetry",y,SystemTelemetry::chunkEntityCount);
        if(ModuleManager.on("InventoryItemCounter"))y=HudLayoutManager.renderElement(draw,mc,"InventoryItemCounter","telemetry",y,SystemTelemetry::itemCounter);
        if(ModuleManager.on("ArmorSetHUD"))y=HudLayoutManager.renderElement(draw,mc,"ArmorSetHUD","telemetry",y,SystemTelemetry::armor);
        if(ModuleManager.on("ModListHUD"))y=HudLayoutManager.renderElement(draw,mc,"ModListHUD","telemetry",y,SystemTelemetry::modCount);
        if(ModuleManager.on("PerformanceAdvisor"))y=HudLayoutManager.renderElement(draw,mc,"PerformanceAdvisor","telemetry",y,SystemTelemetry::advisor);
        if(ModuleManager.on("MemoryUsageHUD"))y=HudLayoutManager.renderElement(draw,mc,"MemoryUsageHUD","telemetry",y,SystemTelemetry::memory);
        if(ModuleManager.on("WaypointCompass"))y=HudLayoutManager.renderElement(draw,mc,"WaypointCompass","telemetry",y,HudTelemetry::waypointCompass);
        if(ModuleManager.on("BlockReachHUD"))y=HudLayoutManager.renderElement(draw,mc,"BlockReachHUD","telemetry",y,HudTelemetry::blockReach);
        if(ModuleManager.on("ServerConnectionHUD"))y=HudLayoutManager.renderElement(draw,mc,"ServerConnectionHUD","telemetry",y,HudTelemetry::serverConnection);
        if(ModuleManager.on("BlockBreakEstimator"))y=HudLayoutManager.renderElement(draw,mc,"BlockBreakEstimator","telemetry",y,HudTelemetry::blockBreak);
        if(ModuleManager.on("ClientTickRateHUD"))y=HudLayoutManager.renderElement(draw,mc,"ClientTickRateHUD","telemetry",y,HudTelemetry::tickRate);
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
            for(net.minecraft.item.ItemStack armor:mc.player.getArmorItems())if(armor.isEmpty())free++;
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
        if(mc.player.age<lastPingSampleAge)lastPingSampleAge=-1_000_000_000;if(mc.player.age-lastPingSampleAge>=20){var entry=mc.getNetworkHandler().getPlayerListEntry(mc.player.getUuid());if(entry!=null){PING_SAMPLES.addLast(entry.getLatency());lastPingSampleAge=mc.player.age;}}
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
    private static int totems(DrawContext d,MinecraftClient mc,int x,int y){
        if(mc.player==null)return y;int count=0;for(var stack:mc.player.getInventory().main)if(stack.isOf(net.minecraft.item.Items.TOTEM_OF_UNDYING))count+=stack.getCount();
        if(ModuleManager.settingValue("TotemCounter","includeOffhand",Boolean.class,true)&&mc.player.getOffHandStack().isOf(net.minecraft.item.Items.TOTEM_OF_UNDYING))count+=mc.player.getOffHandStack().getCount();
        d.drawTextWithShadow(mc.textRenderer,Text.literal("Totems: "+count),x,y,0xFFFFD58A);return y+11;
    }
    private static int players(DrawContext d,MinecraftClient mc,int x,int y){
        if(mc.player==null||mc.world==null)return y;int range=ModuleManager.settingValue("NearbyPlayerCount","range",Integer.class,64);
        long count=mc.world.getPlayers().stream().filter(p->p!=mc.player&&p.isAlive()&&p.squaredDistanceTo(mc.player)<=range*(double)range).count();
        d.drawTextWithShadow(mc.textRenderer,Text.literal("Players nearby: "+count+" / "+range+"m"),x,y,0xFFFFB0A0);return y+11;
    }
    private static int mobs(DrawContext d,MinecraftClient mc,int x,int y){
        if(mc.player==null||mc.world==null)return y;int range=ModuleManager.settingValue("NearbyMobCount","range",Integer.class,48);
        int count=mc.world.getEntitiesByClass(net.minecraft.entity.mob.MobEntity.class,mc.player.getBoundingBox().expand(range),e->e.isAlive()).size();
        d.drawTextWithShadow(mc.textRenderer,Text.literal("Mobs nearby: "+count+" / "+range+"m"),x,y,0xFFB8E8C4);return y+11;
    }
    private static int portal(DrawContext d,MinecraftClient mc,int x,int y){
        if(mc.player==null||mc.world==null)return y;String dim=mc.world.getRegistryKey().getValue().toString();if(dim.equals("minecraft:the_end"))return y;
        double factor=dim.equals("minecraft:the_nether")?8.0:1.0/8.0;String label=dim.equals("minecraft:the_nether")?"Overworld":"Nether";
        String value=label+" coords: "+Math.round(mc.player.getX()*factor)+", "+Math.round(mc.player.getZ()*factor);
        if(ModuleManager.settingValue("PortalCoordinate","showY",Boolean.class,true))value+=" | Y "+mc.player.getBlockY();
        d.drawTextWithShadow(mc.textRenderer,Text.literal(value),x,y,0xFFFFD58A);return y+11;
    }
    private static int border(DrawContext d,MinecraftClient mc,int x,int y){
        if(mc.player==null||mc.world==null)return y;double distance=mc.world.getWorldBorder().getDistanceInsideBorder(mc.player);
        String value="World border: "+String.format(java.util.Locale.ROOT,"%.1f blocks",distance);
        if(ModuleManager.settingValue("WorldBorderHUD","showCenter",Boolean.class,false)){var b=mc.world.getWorldBorder();value+=" | Center "+Math.round(b.getCenterX())+", "+Math.round(b.getCenterZ());}
        d.drawTextWithShadow(mc.textRenderer,Text.literal(value),x,y,0xFFB5D8FF);return y+11;
    }
    private static int fall(DrawContext d,MinecraftClient mc,int x,int y){
        if(mc.player==null)return y;if(mc.player.isOnGround()&&!ModuleManager.settingValue("FallDistanceHUD","showOnGround",Boolean.class,false))return y;
        d.drawTextWithShadow(mc.textRenderer,Text.literal("Fall distance: "+String.format(java.util.Locale.ROOT,"%.2f",mc.player.fallDistance)),x,y,0xFFFFB0A0);return y+11;
    }
    private static int velocity(DrawContext d,MinecraftClient mc,int x,int y){
        if(mc.player==null)return y;var v=mc.player.getVelocity();double horizontal=Math.sqrt(v.x*v.x+v.z*v.z);
        String value="Speed: "+String.format(java.util.Locale.ROOT,"%.3f",horizontal*20.0)+" b/s";
        if(ModuleManager.settingValue("VelocityHUD","showVertical",Boolean.class,true))value+=" | Y "+String.format(java.util.Locale.ROOT,"%.3f",v.y);
        d.drawTextWithShadow(mc.textRenderer,Text.literal(value),x,y,0xFFB8E8C4);return y+11;
    }
    private static int blockState(DrawContext d,MinecraftClient mc,int x,int y){
        if(mc.world==null||!(mc.crosshairTarget instanceof BlockHitResult hit))return y;var state=mc.world.getBlockState(hit.getBlockPos());
        String id=net.minecraft.registry.Registries.BLOCK.getId(state.getBlock()).toString();
        if(ModuleManager.settingValue("BlockStateInspector","showProperties",Boolean.class,true)&&!state.getEntries().isEmpty())id+=" "+state.getEntries();
        if(ModuleManager.settingValue("BlockStateInspector","showCoordinates",Boolean.class,true)){var p=hit.getBlockPos();id+=" @ "+p.getX()+","+p.getY()+","+p.getZ();}
        if(id.length()>100)id=id.substring(0,97)+"...";
        d.drawTextWithShadow(mc.textRenderer,Text.literal("Block: "+id),x,y,0xFFFFE7A0);return y+11;
    }
    private static int container(DrawContext d,MinecraftClient mc,int x,int y){
        if(!(mc.currentScreen instanceof net.minecraft.client.gui.screen.ingame.HandledScreen<?> screen)||mc.player==null)return y;
        String value="Container: "+screen.getTitle().getString();
        if(ModuleManager.settingValue("ContainerInfo","showSlots",Boolean.class,true))value+=" | Slots "+mc.player.currentScreenHandler.slots.size();
        d.drawTextWithShadow(mc.textRenderer,Text.literal(value),x,y,0xFFB9D9FF);return y+11;
    }
    private static final Deque<String> BIOME_HISTORY=new ArrayDeque<>();private static String lastBiome="";
    private static int biomeHistory(DrawContext d,MinecraftClient mc,int x,int y){
        if(mc.player==null||mc.world==null)return y;String id=mc.world.getBiome(mc.player.getBlockPos()).getKey().map(k->k.getValue().toString()).orElse("unknown");
        if(!id.equals(lastBiome)){lastBiome=id;BIOME_HISTORY.addFirst(id);int limit=ModuleManager.settingValue("BiomeHistory","historySize",Integer.class,5);while(BIOME_HISTORY.size()>limit)BIOME_HISTORY.removeLast();}
        d.drawTextWithShadow(mc.textRenderer,Text.literal("Biome history: "+String.join(" → ",BIOME_HISTORY)),x,y,0xFFB9D9FF);return y+11;
    }
    private static int spawn(DrawContext d,MinecraftClient mc,int x,int y){
        if(mc.player==null||mc.world==null)return y;var p=mc.world.getSpawnPos();double distance=Math.sqrt(mc.player.squaredDistanceTo(p.getX()+0.5,p.getY()+0.5,p.getZ()+0.5));
        String value="Spawn: "+String.format(java.util.Locale.ROOT,"%.1fm",distance);
        if(ModuleManager.settingValue("SpawnMarker","showCoordinates",Boolean.class,true))value+=" @ "+p.getX()+", "+p.getY()+", "+p.getZ();
        d.drawTextWithShadow(mc.textRenderer,Text.literal(value),x,y,0xFFFFD58A);return y+11;
    }
    private static int lastDamageAge=-1;
    private static int damageTime(DrawContext d,MinecraftClient mc,int x,int y){
        if(mc.player==null)return y;if(mc.player.hurtTime>0)lastDamageAge=mc.player.age;
        String value=lastDamageAge<0?"Damage: none recorded":"Since damage: ";
        if(lastDamageAge>=0){int elapsed=Math.max(0,mc.player.age-lastDamageAge);value+=ModuleManager.settingValue("TimeSinceDamage","showTicks",Boolean.class,false)?elapsed+" ticks":(elapsed/20)+"s";}
        d.drawTextWithShadow(mc.textRenderer,Text.literal(value),x,y,0xFFFFB0A0);return y+11;
    }

    private static int direction(DrawContext d,MinecraftClient mc,int x,int y){
        if(mc.player==null)return y;float yaw=(mc.player.getYaw()%360+360)%360;String[] dirs={"S","SW","W","NW","N","NE","E","SE"};String value="Direction: "+dirs[Math.floorMod((int)Math.floor((yaw+22.5)/45.0),8)];
        if(ModuleManager.settingValue("DirectionHUD","showDegrees",Boolean.class,true))value+=" ("+Math.round(yaw)+"°)";
        d.drawTextWithShadow(mc.textRenderer,Text.literal(value),x,y,0xFFB9D9FF);return y+11;
    }
    private static int movementMode(DrawContext d,MinecraftClient mc,int x,int y){
        if(mc.player==null)return y;String mode=mc.player.isFallFlying()?"Elytra":mc.player.isSwimming()?"Swimming":mc.player.isClimbing()?"Climbing":mc.player.isOnGround()?"Ground":"Air";
        mode+=" | "+(mc.player.isSprinting()?"Sprinting":"Walking");if(ModuleManager.settingValue("MovementModeHUD","showSneak",Boolean.class,true)&&mc.player.isSneaking())mode+=" | Sneaking";
        d.drawTextWithShadow(mc.textRenderer,Text.literal("Movement: "+mode),x,y,0xFFB8E8C4);return y+11;
    }
    private static int vehicle(DrawContext d,MinecraftClient mc,int x,int y){
        if(mc.player==null||mc.player.getVehicle()==null)return y;var v=mc.player.getVehicle();String value="Vehicle: "+v.getName().getString();
        if(ModuleManager.settingValue("VehicleInfoHUD","showSpeed",Boolean.class,true)){var vel=v.getVelocity();value+=" | "+String.format(java.util.Locale.ROOT,"%.2f b/s",Math.sqrt(vel.x*vel.x+vel.z*vel.z)*20.0);}
        d.drawTextWithShadow(mc.textRenderer,Text.literal(value),x,y,0xFFFFD58A);return y+11;
    }
    private static int blockFace(DrawContext d,MinecraftClient mc,int x,int y){
        if(!(mc.crosshairTarget instanceof BlockHitResult hit))return y;String value="Block face: "+hit.getSide().toString();
        if(ModuleManager.settingValue("BlockFaceHUD","showCoordinates",Boolean.class,false)){var p=hit.getBlockPos();value+=" @ "+p.getX()+", "+p.getY()+", "+p.getZ();}
        d.drawTextWithShadow(mc.textRenderer,Text.literal(value),x,y,0xFFFFE7A0);return y+11;
    }
    private static int cooldown(DrawContext d,MinecraftClient mc,int x,int y){
        if(mc.player==null)return y;String value="Attack cooldown: "+Math.round(mc.player.getAttackCooldownProgress(0.0f)*100)+"%";
        if(ModuleManager.settingValue("ItemCooldownHUD","showHeldItem",Boolean.class,true))value+=" | "+mc.player.getMainHandStack().getName().getString();
        d.drawTextWithShadow(mc.textRenderer,Text.literal(value),x,y,0xFFB8E8C4);return y+11;
    }
    private static int entityCount(DrawContext d,MinecraftClient mc,int x,int y){
        if(mc.world==null)return y;int count=0;boolean playersOnly=ModuleManager.settingValue("EntityCountHUD","showPlayersOnly",Boolean.class,false);
        if(playersOnly)count=mc.world.getPlayers().size();else for(var ignored:mc.world.getEntities())count++;
        d.drawTextWithShadow(mc.textRenderer,Text.literal((playersOnly?"Players":"Loaded entities")+": "+count),x,y,0xFFB9D9FF);return y+11;
    }
    private static int offhand(DrawContext d,MinecraftClient mc,int x,int y){
        if(mc.player==null)return y;var stack=mc.player.getOffHandStack();if(stack.isEmpty()&&!ModuleManager.settingValue("OffhandInfoHUD","showEmpty",Boolean.class,false))return y;
        String value=stack.isEmpty()?"Offhand: Empty":"Offhand: "+stack.getName().getString()+" x"+stack.getCount();
        d.drawTextWithShadow(mc.textRenderer,Text.literal(value),x,y,0xFFFFD58A);return y+11;
    }

    private static int waypointCompass(DrawContext d,MinecraftClient mc,int x,int y){
        if(mc.player==null||mc.world==null)return y;String dim=mc.world.getRegistryKey().getValue().toString();boolean same=ModuleManager.settingValue("WaypointCompass","currentDimensionOnly",Boolean.class,true);WaypointManager.Waypoint best=null;double bestDist=Double.MAX_VALUE;
        for(var w:WaypointManager.all()){if(same&&!w.dimension().equals(dim))continue;double dist=mc.player.squaredDistanceTo(w.x()+0.5,w.y()+0.5,w.z()+0.5);if(dist<bestDist){bestDist=dist;best=w;}}
        if(best==null)return y;double dx=best.x()+0.5-mc.player.getX(),dz=best.z()+0.5-mc.player.getZ();double bearing=(Math.toDegrees(Math.atan2(dz,dx))+360)%360;String value="Waypoint: "+best.name()+" | "+String.format(java.util.Locale.ROOT,"%.1fm",Math.sqrt(bestDist))+" | "+Math.round(bearing)+"°";
        if(ModuleManager.settingValue("WaypointCompass","showCoordinates",Boolean.class,false))value+=" @ "+best.x()+","+best.y()+","+best.z();
        d.drawTextWithShadow(mc.textRenderer,Text.literal(value),x,y,0xFFB9D9FF);return y+11;
    }
    private static int blockReach(DrawContext d,MinecraftClient mc,int x,int y){
        if(mc.player==null||!(mc.crosshairTarget instanceof BlockHitResult hit))return y;var p=hit.getBlockPos();double distance=Math.sqrt(mc.player.squaredDistanceTo(p.getX()+0.5,p.getY()+0.5,p.getZ()+0.5));String value="Block reach: "+String.format(java.util.Locale.ROOT,"%.2fm",distance);
        if(ModuleManager.settingValue("BlockReachHUD","showCoordinates",Boolean.class,false))value+=" @ "+p.getX()+","+p.getY()+","+p.getZ();
        d.drawTextWithShadow(mc.textRenderer,Text.literal(value),x,y,0xFFFFE7A0);return y+11;
    }
    private static int serverConnection(DrawContext d,MinecraftClient mc,int x,int y){
        if(mc.getCurrentServerEntry()==null)return y;String value="Server: "+mc.getCurrentServerEntry().name;
        if(ModuleManager.settingValue("ServerConnectionHUD","showPing",Boolean.class,true)&&mc.player!=null&&mc.getNetworkHandler()!=null){var e=mc.getNetworkHandler().getPlayerListEntry(mc.player.getUuid());if(e!=null)value+=" | "+e.getLatency()+" ms";}
        d.drawTextWithShadow(mc.textRenderer,Text.literal(value),x,y,0xFFB9D9FF);return y+11;
    }

    private static int blockBreak(DrawContext d,MinecraftClient mc,int x,int y){
        if(mc.player==null||mc.world==null||!(mc.crosshairTarget instanceof BlockHitResult hit))return y;var state=mc.world.getBlockState(hit.getBlockPos());float hardness=state.getHardness(mc.world,hit.getBlockPos());if(hardness<0){d.drawTextWithShadow(mc.textRenderer,Text.literal("Break estimate: unbreakable"),x,y,0xFFFF9B9B);return y+11;}
        float speed=mc.player.getBlockBreakingSpeed(state);boolean harvest=mc.player.canHarvest(state);double progress=speed/Math.max(0.01,hardness)/(harvest?30.0:100.0);long ticks=progress<=0?Long.MAX_VALUE:(long)Math.ceil(1.0/progress);
        String value="Break estimate: "+(ticks==Long.MAX_VALUE?"—":ticks+" ticks");if(ModuleManager.settingValue("BlockBreakEstimator","showHardness",Boolean.class,true))value+=" | Hardness "+String.format(java.util.Locale.ROOT,"%.2f",hardness);if(ModuleManager.settingValue("BlockBreakEstimator","showTool",Boolean.class,true))value+=" | Speed "+String.format(java.util.Locale.ROOT,"%.2f",speed);
        d.drawTextWithShadow(mc.textRenderer,Text.literal(value),x,y,0xFFFFE7A0);return y+11;
    }
    private static long lastTickSample=0;private static int lastTickAge=-1_000_000_000;private static double tickRate=20.0;
    private static int tickRate(DrawContext d,MinecraftClient mc,int x,int y){
        if(mc.player==null)return y;long now=System.nanoTime();if(mc.player.age<lastTickAge)lastTickAge=-1_000_000_000;if(lastTickSample==0){lastTickSample=now;lastTickAge=mc.player.age;}else if(mc.player.age-lastTickAge>=20){double seconds=(now-lastTickSample)/1_000_000_000.0;tickRate=seconds<=0?20.0:20.0/seconds;lastTickSample=now;lastTickAge=mc.player.age;}
        d.drawTextWithShadow(mc.textRenderer,Text.literal("Client tick rate: "+String.format(java.util.Locale.ROOT,"%.1f",tickRate)+" TPS"),x,y,0xFFB9D9FF);return y+11;
    }

}
