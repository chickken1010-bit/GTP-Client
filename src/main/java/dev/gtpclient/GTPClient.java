package dev.gtpclient;
import dev.gtpclient.gui.ClickGuiScreen;
import dev.gtpclient.modules.ModuleManager;
import dev.gtpclient.modules.AdvancedFeatures;
import dev.gtpclient.modules.ModuleSettings;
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
  WaypointManager.load();
  ClientReceiveMessageEvents.GAME.register((message,overlay)->AdvancedFeatures.handleGameMessage(message.getString()));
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
     context.getSource().sendFeedback(Text.literal("GTP Client 1.1.0 | "+ModuleManager.all().size()+" modules | Right Shift opens ClickGUI"));
     return 1;
    })
    .then(ClientCommandManager.literal("gui").executes(context -> {
     MinecraftClient.getInstance().setScreen(new ClickGuiScreen());
     return 1;
    }))
    .then(ClientCommandManager.literal("tpa")
     .then(ClientCommandManager.literal("whitelist")
      .then(ClientCommandManager.argument("names",com.mojang.brigadier.arguments.StringArgumentType.greedyString()).executes(context->{
       ModuleSettings.autoTpaWhitelist=com.mojang.brigadier.arguments.StringArgumentType.getString(context,"names").trim();
       ConfigManager.save();
       context.getSource().sendFeedback(Text.literal("AutoTPA whitelist saved. Empty value disables auto-accept."));
       return 1;
      }))))
    .then(ClientCommandManager.literal("sell")
     .then(ClientCommandManager.literal("set")
      .then(ClientCommandManager.argument("command",com.mojang.brigadier.arguments.StringArgumentType.greedyString()).executes(context->{
       String value=com.mojang.brigadier.arguments.StringArgumentType.getString(context,"command").trim().replaceFirst("^/","");
       if(!dev.gtpclient.modules.ModuleInputRules.isSafeSellCommand(value)){
        context.getSource().sendFeedback(Text.literal("Invalid command. Use 1-64 letters, numbers, underscores or spaces."));
        return 0;
       }
       ModuleSettings.autoSellCommand=value;
       ConfigManager.save();
       context.getSource().sendFeedback(Text.literal("AutoSellMacro command saved. Enable the module to send it once."));
       return 1;
      }))))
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
  openGui=KeyBindingHelper.registerKeyBinding(new KeyBinding("key.gtpclient.clickgui",InputUtil.Type.KEYSYM,GLFW.GLFW_KEY_RIGHT_SHIFT,"category.gtpclient"));
  zoomKey=KeyBindingHelper.registerKeyBinding(new KeyBinding("key.gtpclient.zoom",InputUtil.Type.KEYSYM,GLFW.GLFW_KEY_C,"category.gtpclient"));
  ClientTickEvents.END_CLIENT_TICK.register(client->{
   if(ModuleManager.on("AutoReconnect")&&client.currentScreen instanceof DisconnectedScreen){
    if(!reconnectStarted){var server=client.getCurrentServerEntry();if(server!=null){reconnectStarted=true;ConnectScreen.connect(client.currentScreen,client,ServerAddress.parse(server.address),server,false,null);}}
   }else reconnectStarted=false;
   while(openGui.wasPressed())if(client.currentScreen==null)client.setScreen(new ClickGuiScreen());
   dev.gtpclient.modules.SimpleFeatures.zoomHeld=zoomKey.isPressed();
   ModuleManager.tick(client);});
 }
}