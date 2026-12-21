package dev.gtpclient.modules;
import net.minecraft.client.MinecraftClient;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.item.ArmorItem;
import net.minecraft.screen.slot.SlotActionType;
import net.minecraft.util.Hand;
public final class PlayerFeatures {
 private static int originalSlot=-1;
 private static int foodWait=0,armorWait=0;
 private PlayerFeatures(){}
 public static void tick(MinecraftClient mc){
  if(mc.player==null||mc.interactionManager==null||mc.currentScreen!=null)return;
  var p=mc.player;
  if(foodWait>0)foodWait--;
  if(ModuleManager.on("AutoEat")&&foodWait==0&&p.getHungerManager().getFoodLevel()<=16&&!p.isUsingItem()){
   int selected=p.getInventory().selectedSlot;
   for(int i=0;i<9;i++){
    var stack=p.getInventory().getStack(i);
    if(!stack.isEmpty()&&stack.get(DataComponentTypes.FOOD)!=null){
     originalSlot=selected;p.getInventory().selectedSlot=i;mc.interactionManager.interactItem(p,Hand.MAIN_HAND);foodWait=30;break;
    }
   }
  }
  if(ModuleManager.on("AutoEat")&&originalSlot>=0&&!p.isUsingItem()&&foodWait<25){p.getInventory().selectedSlot=originalSlot;originalSlot=-1;}
  if(ModuleManager.on("AutoArmor")&&armorWait==0){
   var handler=p.playerScreenHandler;
   EquipmentSlot[] slots={EquipmentSlot.HEAD,EquipmentSlot.CHEST,EquipmentSlot.LEGS,EquipmentSlot.FEET};
   int[] ids={5,6,7,8};
   for(int n=0;n<slots.length;n++){
    int bestSlot=-1,best=-1;
    for(int i=9;i<36&&i<handler.slots.size();i++){
     var stack=handler.getSlot(i).getStack();
     if(stack.getItem() instanceof ArmorItem armor&&armor.getSlotType()==slots[n]&&armor.getProtection()>best){best=armor.getProtection();bestSlot=i;}
    }
    var equipped=handler.getSlot(ids[n]).getStack();int current=equipped.getItem() instanceof ArmorItem armor?armor.getProtection():-1;
    if(bestSlot>=0&&best>current){
     mc.interactionManager.clickSlot(handler.syncId,bestSlot,0,SlotActionType.PICKUP,p);
     mc.interactionManager.clickSlot(handler.syncId,ids[n],0,SlotActionType.PICKUP,p);
     mc.interactionManager.clickSlot(handler.syncId,bestSlot,0,SlotActionType.PICKUP,p);
     armorWait=10;break;
    }
   }
  }else if(armorWait>0)armorWait--;
 }
}