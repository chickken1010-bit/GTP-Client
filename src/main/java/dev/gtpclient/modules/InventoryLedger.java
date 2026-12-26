package dev.gtpclient.modules;

import net.minecraft.client.MinecraftClient;
import net.minecraft.registry.Registries;
import net.minecraft.text.Text;
import net.minecraft.world.World;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

/**
 * Records item-count deltas in the local player's inventory. It never reads
 * another player's inventory or container contents.
 */
public final class InventoryLedger {
    private static Map<String,Integer> previous;
    private static UUID lastPlayer;
    private static World lastWorld;
    private static final ArrayDeque<String> HISTORY = new ArrayDeque<>();
    private InventoryLedger() {}

    public static void resetBaseline() { previous=null; lastPlayer=null; lastWorld=null; }

    public static void tick(MinecraftClient client) {
        if (client.player==null || client.world==null) { resetBaseline(); return; }
        UUID playerId=client.player.getUuid();
        if (previous==null || !playerId.equals(lastPlayer) || client.world!=lastWorld) {
            previous=snapshot(client,ModuleManager.settingValue("InventoryLedger","includeArmor",Boolean.class,true));
            lastPlayer=playerId;
            lastWorld=client.world;
            return;
        }
        boolean includeArmor=ModuleManager.settingValue("InventoryLedger","includeArmor",Boolean.class,true);
        Map<String,Integer> current=snapshot(client,includeArmor);
        boolean gains=ModuleManager.settingValue("InventoryLedger","notifyGains",Boolean.class,true);
        boolean losses=ModuleManager.settingValue("InventoryLedger","notifyLosses",Boolean.class,true);
        int limit=ModuleManager.settingValue("InventoryLedger","historySize",Integer.class,12);
        for (String id : union(previous,current)) {
            int delta=current.getOrDefault(id,0)-previous.getOrDefault(id,0);
            if (delta==0) continue;
            String label=id.substring(id.indexOf(':')+1).replace('_',' ');
            String entry=(delta>0?"+":"")+delta+" "+label;
            HISTORY.addFirst(entry);
            if (client.player!=null && ((delta>0&&gains)||(delta<0&&losses))) {
                client.player.sendMessage(Text.literal("[Inventory] "+entry),true);
            }
        }
        while(HISTORY.size()>limit)HISTORY.removeLast();
        previous=current;
    }

    private static Map<String,Integer> snapshot(MinecraftClient client,boolean includeArmor) {
        Map<String,Integer> counts=new LinkedHashMap<>();
        for(var stack:client.player.getInventory().main)add(counts,stack);
        if(includeArmor){
            for(var stack:client.player.getArmorItems())add(counts,stack);
            add(counts,client.player.getOffHandStack());
        }
        return counts;
    }

    private static void add(Map<String,Integer> counts,net.minecraft.item.ItemStack stack) {
        if(stack==null||stack.isEmpty())return;
        String id=Registries.ITEM.getId(stack.getItem()).toString();
        counts.merge(id,stack.getCount(),Integer::sum);
    }

    private static java.util.Set<String> union(Map<String,Integer> a,Map<String,Integer> b) {
        java.util.Set<String> ids=new java.util.LinkedHashSet<>(a.keySet());
        ids.addAll(b.keySet());
        return ids;
    }

    public static List<String> recent(){return List.copyOf(new ArrayList<>(HISTORY));}
}
