package dev.gtpclient;
import dev.gtpclient.gui.ClickGuiScreen;
import dev.gtpclient.modules.ModuleManager;
import dev.gtpclient.modules.HudFeatures;
import dev.gtpclient.modules.ConfigManager;
import dev.gtpclient.modules.WaypointManager;
import dev.gtpclient.render.BaseFinderRenderer;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.message.v1.ClientReceiveMessageEvents;
import net.fabricmc.fabric.api.client.command.v2.ClientCommandRegistrationCallback;
import net.fabricmc.fabric.api.client.command.v2.ClientCommandManager;
import net.minecraft.text.Text;
import net.minecraft.client.MinecraftClient;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.gui.screen.DisconnectedScreen;
import net.minecraft.client.gui.screen.multiplayer.ConnectScreen;
import net.minecraft.client.network.ServerAddress;
import net.minecraft.client.util.InputUtil;
import org.lwjgl.glfw.GLFW;
public final class GTPClient implements ClientModInitializer {
 private KeyBinding openGui; private KeyBinding zoomKey; private boolean reconnectStarted=false;
 @Override public void onInitializeClient(){
  ConfigManager.load();
  ModuleManager.enforceMatrixProfile();
  WaypointManager.load();
  ClientReceiveMessageEvents.GAME.register((message,overlay)->{
   if(ModuleManager.on("AutoGG")){
    String line=message.getString().toLowerCase(java.util.Locale.ROOT);
    if(line.contains("won the game")||line.contains("victory")||line.contains("you win")||line.contains("game over")){
     MinecraftClient mc=MinecraftClient.getInstance();if(mc.player!=null&&mc.getNetworkHandler()!=null)mc.getNetworkHandler().sendChatMessage("gg");
    }
   }
  });
  HudFeatures.register();
  ClientCommandRegistrationCallback.EVENT.register((dispatcher,registryAccess)->dispatcher.register(
   ClientCommandManager.literal("gtp")
    .executes(context->{
     context.getSource().sendFeedback(Text.literal("GTP Matrix Safe | "+ModuleManager.visible().size()+" visible client modules | "+ModuleManager.all().size()+" audited entries"));
     return 1;
    })
    .then(ClientCommandManager.literal("gui").executes(context->{
     MinecraftClient mc=MinecraftClient.getInstance();
     mc.execute(()->mc.setScreen(new ClickGuiScreen()));
     context.getSource().sendFeedback(Text.literal("Opening GTP Matrix Safe GUI."));
     return 1;
    }))
    .then(ClientCommandManager.literal("waypoint")
     .then(ClientCommandManager.literal("add").then(ClientCommandManager.argument("name",com.mojang.brigadier.arguments.StringArgumentType.word()).executes(context->{
      boolean ok=WaypointManager.addCurrent(MinecraftClient.getInstance(),com.mojang.brigadier.arguments.StringArgumentType.getString(context,"name"));
      context.getSource().sendFeedback(Text.literal(ok?"Waypoint saved at your current position.":"Could not save waypoint."));
      return ok?1:0;
     })))
     .then(ClientCommandManager.literal("remove").then(ClientCommandManager.argument("name",com.mojang.brigadier.arguments.StringArgumentType.word()).executes(context->{
      boolean ok=WaypointManager.remove(com.mojang.brigadier.arguments.StringArgumentType.getString(context,"name"));
      context.getSource().sendFeedback(Text.literal(ok?"Waypoint removed.":"Waypoint not found."));
      return ok?1:0;
     })))
     .then(ClientCommandManager.literal("list").executes(context->{
      context.getSource().sendFeedback(Text.literal("Saved waypoints: "+WaypointManager.all().size()));
      for(var waypoint:WaypointManager.all())context.getSource().sendFeedback(Text.literal(waypoint.name()+" "+waypoint.x()+" "+waypoint.y()+" "+waypoint.z()+" ["+waypoint.dimension()+"]"));
      return 1;
     }))
    )
  ));
  BaseFinderRenderer.register();
  openGui=KeyBindingHelper.registerKeyBinding(new KeyBinding("key.gtpclientmatrix.clickgui",InputUtil.Type.KEYSYM,GLFW.GLFW_KEY_RIGHT_SHIFT,"category.gtpclientmatrix"));
  zoomKey=KeyBindingHelper.registerKeyBinding(new KeyBinding("key.gtpclientmatrix.zoom",InputUtil.Type.KEYSYM,GLFW.GLFW_KEY_C,"category.gtpclient"));
  ClientTickEvents.END_CLIENT_TICK.register(client->{
   if(ModuleManager.on("AutoReconnect")&&client.currentScreen instanceof DisconnectedScreen){
    if(!reconnectStarted){var server=client.getCurrentServerEntry();if(server!=null){reconnectStarted=true;ConnectScreen.connect(client.currentScreen,client,ServerAddress.parse(server.address),server,false,null);}}
   }else reconnectStarted=false;
   while(openGui.wasPressed())if(client.currentScreen==null)client.setScreen(new ClickGuiScreen());
   dev.gtpclient.modules.SimpleFeatures.zoomHeld=zoomKey.isPressed();
   ModuleManager.tick(client);});
 }
}