package dev.gtpclient.modules;
import net.minecraft.client.MinecraftClient;
import net.minecraft.item.Items;
import net.minecraft.screen.slot.SlotActionType;

public final class AutoTotem {
 public static boolean enabled=true;
 public static int delayTicks=20;
 private static int wait=0;
 private AutoTotem(){}
 public static void tick(MinecraftClient client){
  if(!enabled||client.player==null||client.interactionManager==null){wait=0;return;}
  var player=client.player;
  // Never interact with a chest, shop, or any other external container.
  if(player.currentScreenHandler!=player.playerScreenHandler){wait=0;return;}
  if(wait>0){wait--;return;}
  if(player.getOffHandStack().isOf(Items.TOTEM_OF_UNDYING))return;
  // Player main inventory only: slots 9-35. Hotbar (36-44) is intentionally excluded.
  var handler=player.playerScreenHandler;
  for(int slot=9;slot<=35&&slot<handler.slots.size();slot++){
   if(handler.getSlot(slot).getStack().isOf(Items.TOTEM_OF_UNDYING)){
    client.interactionManager.clickSlot(handler.syncId,slot,40,SlotActionType.SWAP,player);
    wait=Math.max(1,ModuleManager.settingValue("AutoTotem","delayTicks",Integer.class,delayTicks));return;
   }
  }
 }
}
