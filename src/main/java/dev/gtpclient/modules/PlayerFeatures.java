package dev.gtpclient.modules;
import net.minecraft.client.MinecraftClient;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.item.ArmorItem;
import net.minecraft.item.AxeItem;
import net.minecraft.item.SwordItem;
import net.minecraft.item.Items;
import net.minecraft.entity.LivingEntity;
import net.minecraft.util.hit.EntityHitResult;
import net.minecraft.screen.slot.SlotActionType;
import net.minecraft.util.Hand;
import net.minecraft.item.ItemStack;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.client.gui.screen.ingame.HandledScreen;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.enchantment.Enchantments;
import net.minecraft.registry.RegistryKeys;
public final class PlayerFeatures {
 private static int originalSlot=-1,automationOriginalSlot=-1; private static net.minecraft.client.network.ClientPlayerEntity automationSlotOwner=null,foodSlotOwner=null,mendSlotOwner=null;
 public static int hungerThreshold=16; private static int foodWait=0,armorWait=0,fishWait=0,chestWait=0,mendWait=0,mendOriginalSlot=-1,shieldWait=0;
 private static boolean shieldStarted=false;
 private PlayerFeatures(){}
 public static void cleanup(){
  if(automationSlotOwner!=null&&automationOriginalSlot>=0)automationSlotOwner.getInventory().selectedSlot=automationOriginalSlot;
  if(foodSlotOwner!=null&&originalSlot>=0)foodSlotOwner.getInventory().selectedSlot=originalSlot;
  if(mendSlotOwner!=null&&mendOriginalSlot>=0)mendSlotOwner.getInventory().selectedSlot=mendOriginalSlot;
  automationSlotOwner=null;foodSlotOwner=null;mendSlotOwner=null;automationOriginalSlot=-1;originalSlot=-1;mendOriginalSlot=-1;
  shieldStarted=false;shieldWait=0;foodWait=0;mendWait=0;chestWait=0;fishWait=0;armorWait=0;
 }
 public static void tick(MinecraftClient mc){
  if(mc.player==null||mc.interactionManager==null){cleanup();return;}
  var p=mc.player;
  if(automationSlotOwner!=null&&automationSlotOwner!=p){automationSlotOwner.getInventory().selectedSlot=automationOriginalSlot;automationSlotOwner=null;automationOriginalSlot=-1;}
  boolean slotAutomation=ModuleManager.on("AutoWeapon")||ModuleManager.on("AutoTool");
  if(slotAutomation&&originalSlot<0&&mendOriginalSlot<0&&automationOriginalSlot<0){automationOriginalSlot=p.getInventory().selectedSlot;automationSlotOwner=p;}
  else if(!slotAutomation&&automationOriginalSlot>=0){if(automationSlotOwner==p)p.getInventory().selectedSlot=automationOriginalSlot;automationSlotOwner=null;automationOriginalSlot=-1;}
  if(shieldWait>0)shieldWait--;
  if(ModuleManager.on("AutoWeapon")&&originalSlot<0&&mendOriginalSlot<0&&mc.options.attackKey.isPressed()&&mc.crosshairTarget instanceof EntityHitResult weaponHit&&weaponHit.getEntity() instanceof LivingEntity weaponTarget){
   boolean shielded=weaponTarget instanceof net.minecraft.entity.player.PlayerEntity targetPlayer&&targetPlayer.isBlocking();
   int bestSlot=-1;
   for(int slot=0;slot<9;slot++){var item=p.getInventory().getStack(slot).getItem();if(shielded&&item instanceof AxeItem){bestSlot=slot;break;}if(!shielded&&item instanceof SwordItem&&bestSlot<0)bestSlot=slot;}
   if(bestSlot>=0)p.getInventory().selectedSlot=bestSlot;
  }
  if(ModuleManager.on("AutoShield")&&shieldWait==0&&p.getOffHandStack().isOf(Items.SHIELD)&&!p.isUsingItem()){
   boolean threat=mc.world.getEntitiesByClass(LivingEntity.class,p.getBoundingBox().expand(ModuleSettings.autoShieldRange),e->e!=p&&e.isAlive()&&!(e instanceof net.minecraft.entity.passive.PassiveEntity)).size()>0;
   if(threat){mc.interactionManager.interactItem(p,Hand.OFF_HAND);shieldWait=24;shieldStarted=true;}
  }else if(shieldStarted&&(!ModuleManager.on("AutoShield")||shieldWait==0)&&p.isUsingItem()&&p.getActiveHand()==Hand.OFF_HAND){p.stopUsingItem();shieldStarted=false;}
  if(foodWait>0)foodWait--;
  if(mendWait>0)mendWait--;
  if(ModuleManager.on("AutoMend")&&originalSlot<0&&automationOriginalSlot<0&&mendOriginalSlot<0&&mendWait==0&&!p.isUsingItem()){
   var enchantments=mc.world.getRegistryManager().get(RegistryKeys.ENCHANTMENT);
   var mending=enchantments.getEntry(Enchantments.MENDING).orElse(null);
   boolean needsRepair=false;
   if(mending!=null)for(ItemStack gear:p.getArmorItems())if(gear.isDamaged()&&EnchantmentHelper.getLevel(mending,gear)>0){needsRepair=true;break;}
   if(needsRepair)for(int i=0;i<9;i++)if(p.getInventory().getStack(i).isOf(net.minecraft.item.Items.EXPERIENCE_BOTTLE)){
    mendOriginalSlot=p.getInventory().selectedSlot;mendSlotOwner=p;p.getInventory().selectedSlot=i;mc.interactionManager.interactItem(p,Hand.MAIN_HAND);mendWait=15;break;
   }
  }
  if(mendOriginalSlot>=0&&(!ModuleManager.on("AutoMend")||(!p.isUsingItem()&&mendWait<10))){if(mendSlotOwner==p)p.getInventory().selectedSlot=mendOriginalSlot;mendOriginalSlot=-1;mendSlotOwner=null;}
  if(chestWait>0)chestWait--;
  if(ModuleManager.on("ChestStealer")&&chestWait==0&&mc.currentScreen instanceof HandledScreen<?> screen&&p.currentScreenHandler instanceof net.minecraft.screen.GenericContainerScreenHandler){
   String title=screen.getTitle().getString().toLowerCase();
   if(title.contains("chest")||title.contains("barrel")||title.contains("shulker")){
    var handler=p.currentScreenHandler;int containerSlots=Math.max(0,handler.slots.size()-36);
    for(int i=0;i<containerSlots;i++)if(!handler.getSlot(i).getStack().isEmpty()){mc.interactionManager.clickSlot(handler.syncId,i,0,SlotActionType.QUICK_MOVE,p);chestWait=3;break;}
   }
  }
  if(mc.currentScreen!=null)return;
  if(fishWait>0)fishWait--;
  if(ModuleManager.on("AutoFish")&&p.getMainHandStack().isOf(net.minecraft.item.Items.FISHING_ROD)&&fishWait==0){
   if(p.fishHook==null){mc.interactionManager.interactItem(p,Hand.MAIN_HAND);fishWait=40;}
   else if(p.fishHook.isTouchingWater()&&p.fishHook.getVelocity().y < -0.08){mc.interactionManager.interactItem(p,Hand.MAIN_HAND);fishWait=30;}
  }
  if(ModuleManager.on("AutoTool")&&originalSlot<0&&mendOriginalSlot<0&&mc.options.attackKey.isPressed()&&mc.crosshairTarget instanceof BlockHitResult hit){
   var state=mc.world.getBlockState(hit.getBlockPos());int bestSlot=p.getInventory().selectedSlot;float best=p.getMainHandStack().getMiningSpeedMultiplier(state);
   for(int i=0;i<9;i++){float speed=p.getInventory().getStack(i).getMiningSpeedMultiplier(state);if(speed>best){best=speed;bestSlot=i;}}
   p.getInventory().selectedSlot=bestSlot;
  }
  if(ModuleManager.on("AutoReplenish")){
   var handler=p.playerScreenHandler;
   for(int hot=0;hot<9;hot++){ItemStack stack=p.getInventory().getStack(hot);if(stack.isEmpty()||stack.getCount()>2)continue;
    for(int inv=9;inv<36&&inv<handler.slots.size();inv++){ItemStack candidate=handler.getSlot(inv).getStack();if(!candidate.isEmpty()&&ItemStack.areItemsEqual(stack,candidate)){mc.interactionManager.clickSlot(handler.syncId,inv,hot,SlotActionType.SWAP,p);break;}}
   }
  }
  if(ModuleManager.on("AutoEat")&&automationOriginalSlot<0&&mendOriginalSlot<0&&foodWait==0&&p.getHungerManager().getFoodLevel()<=hungerThreshold&&!p.isUsingItem()){
   int selected=p.getInventory().selectedSlot;
   for(int i=0;i<9;i++){
    var stack=p.getInventory().getStack(i);
    if(!stack.isEmpty()&&stack.get(DataComponentTypes.FOOD)!=null){
     originalSlot=selected;foodSlotOwner=p;p.getInventory().selectedSlot=i;mc.interactionManager.interactItem(p,Hand.MAIN_HAND);foodWait=30;break;
    }
   }
  }
  if(originalSlot>=0&&(!ModuleManager.on("AutoEat")||(!p.isUsingItem()&&foodWait<25))){if(foodSlotOwner==p)p.getInventory().selectedSlot=originalSlot;originalSlot=-1;foodSlotOwner=null;}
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