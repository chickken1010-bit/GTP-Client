package dev.gtpclient.modules;
import net.minecraft.client.MinecraftClient;
import net.minecraft.item.Items;
import net.minecraft.screen.slot.SlotActionType;
public final class AutoTotem {
 public static boolean enabled=true;
 public static int delayTicks=10;
 private static int wait=0;
 private AutoTotem(){}
 public static void tick(MinecraftClient client){
  if(!enabled||client.player==null||client.interactionManager==null){wait=0;return;}
  if(wait>0){wait--;return;}
  var player=client.player;
  if(player.getOffHandStack().isOf(Items.TOTEM_OF_UNDYING))return;
  var handler=player.playerScreenHandler;
  for(int slot=9;slot<=44&&slot<handler.slots.size();slot++){
   if(handler.getSlot(slot).getStack().isOf(Items.TOTEM_OF_UNDYING)){
    client.interactionManager.clickSlot(handler.syncId,slot,40,SlotActionType.SWAP,player);
    wait=Math.max(1,delayTicks);return;
   }
  }
 }
}