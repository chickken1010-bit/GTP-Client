package dev.gtpclient;
import dev.gtpclient.gui.ClickGuiScreen;
import dev.gtpclient.modules.ModuleManager;
import dev.gtpclient.modules.ModuleKeybindManager;
import dev.gtpclient.modules.HudFeatures;
import dev.gtpclient.modules.ConfigManager;
import dev.gtpclient.modules.WaypointManager;
import dev.gtpclient.modules.DeathMarker;
import dev.gtpclient.modules.ProfileManager;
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
 private KeyBinding openGui; private KeyBinding zoomKey; private boolean reconnectStarted=false; private DisconnectedScreen lastDisconnectedScreen; private int reconnectAttempts=0; private long lastReconnectAttemptAt=0; private static long lastAutoGgAt=0;
 @Override public void onInitializeClient(){
  ConfigManager.load();
  WaypointManager.load();
  DeathMarker.load();
  ClientReceiveMessageEvents.GAME.register((message,overlay)->{
   MinecraftClient messageClient=MinecraftClient.getInstance();
   if(messageClient.player!=null){
    boolean ignoreOverlay=ModuleManager.settingValue("ChatMentionAlert","ignoreOverlay",Boolean.class,true);
    if(ModuleManager.on("ChatMentionAlert")&&(!overlay||!ignoreOverlay)){
     String name=messageClient.player.getName().getString();
     if(message.getString().toLowerCase(java.util.Locale.ROOT).contains(name.toLowerCase(java.util.Locale.ROOT)))messageClient.player.sendMessage(Text.literal("[BảoPlusClient] You were mentioned in chat."),true);
    }
    if(!overlay&&ModuleManager.on("ChatKeywordAlert")){
     String keyword=ModuleManager.settingValue("ChatKeywordAlert","keyword",String.class,"base");String body=message.getString();boolean matchCase=ModuleManager.settingValue("ChatKeywordAlert","matchCase",Boolean.class,false);
     if(!keyword.isBlank()&&(matchCase?body.contains(keyword):body.toLowerCase(java.util.Locale.ROOT).contains(keyword.toLowerCase(java.util.Locale.ROOT))))messageClient.player.sendMessage(Text.literal("[BảoPlusClient] Chat keyword detected: "+keyword),true);
    }
   }
   if(ModuleManager.on("AutoGG")&&!overlay){
    String line=message.getString().toLowerCase(java.util.Locale.ROOT);
    if(line.contains("won the game")||line.contains("victory")||line.contains("you win")||line.contains("game over")){
     MinecraftClient mc=MinecraftClient.getInstance();
     String outgoing=ModuleManager.settingValue("AutoGG","message",String.class,"gg").trim();
     long now=System.currentTimeMillis();long cooldown=ModuleManager.settingValue("AutoGG","cooldownSeconds",Integer.class,30)*1000L;
     boolean multiplayerOnly=ModuleManager.settingValue("AutoGG","onlyMultiplayer",Boolean.class,true);
     if(mc.player!=null&&mc.getNetworkHandler()!=null&&!outgoing.isBlank()&&(!multiplayerOnly||mc.getCurrentServerEntry()!=null)&&now-lastAutoGgAt>=cooldown){
      mc.getNetworkHandler().sendChatMessage(outgoing);lastAutoGgAt=now;
     }
    }
   }
  });
  HudFeatures.register();
  ClientCommandRegistrationCallback.EVENT.register((dispatcher,registryAccess)->dispatcher.register(
   ClientCommandManager.literal("bao")
    .executes(context->{
     context.getSource().sendFeedback(Text.literal("BảoPlusClient 1.2 | "+ModuleManager.all().size()+" modules | Right Shift opens ClickGUI"));
     return 1;
    })
    .then(ClientCommandManager.literal("profile")
     .then(ClientCommandManager.literal("list").executes(context->{context.getSource().sendFeedback(Text.literal("Profiles: "+String.join(", ",ProfileManager.listProfiles())+" | Active: "+ProfileManager.activeProfile()));return 1;}))
     .then(ClientCommandManager.literal("save").then(ClientCommandManager.argument("name",com.mojang.brigadier.arguments.StringArgumentType.word()).executes(context->{String name=com.mojang.brigadier.arguments.StringArgumentType.getString(context,"name");boolean ok=ProfileManager.saveAs(name);context.getSource().sendFeedback(Text.literal(ok?"Saved and activated profile "+name:"Invalid profile name."));return ok?1:0;})))
     .then(ClientCommandManager.literal("load").then(ClientCommandManager.argument("name",com.mojang.brigadier.arguments.StringArgumentType.word()).executes(context->{String name=com.mojang.brigadier.arguments.StringArgumentType.getString(context,"name");boolean ok=ProfileManager.load(name);context.getSource().sendFeedback(Text.literal(ok?"Loaded profile "+name:"Profile not found or invalid."));return ok?1:0;})))
     .then(ClientCommandManager.literal("export").then(ClientCommandManager.argument("name",com.mojang.brigadier.arguments.StringArgumentType.word()).executes(context->{String name=com.mojang.brigadier.arguments.StringArgumentType.getString(context,"name");boolean ok=ProfileManager.exportProfile(name);context.getSource().sendFeedback(Text.literal(ok?"Exported profile "+name+" to config/baoplusclient/exports":"Export failed."));return ok?1:0;})))
     .then(ClientCommandManager.literal("import").then(ClientCommandManager.argument("name",com.mojang.brigadier.arguments.StringArgumentType.word()).executes(context->{String name=com.mojang.brigadier.arguments.StringArgumentType.getString(context,"name");boolean ok=ProfileManager.importProfile(name);context.getSource().sendFeedback(Text.literal(ok?"Imported and loaded profile "+name:"Import failed."));return ok?1:0;})))
    )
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
   if(ModuleManager.on("AutoReconnect")&&client.currentScreen instanceof DisconnectedScreen disconnected){
    if(disconnected!=lastDisconnectedScreen){lastDisconnectedScreen=disconnected;reconnectStarted=false;}
    int maxAttempts=ModuleManager.settingValue("AutoReconnect","maxAttempts",Integer.class,5);
    long delayMs=ModuleManager.settingValue("AutoReconnect","retryDelayTicks",Integer.class,100)*50L;
    if(!reconnectStarted&&reconnectAttempts<maxAttempts&&System.currentTimeMillis()-lastReconnectAttemptAt>=delayMs){
     var server=client.getCurrentServerEntry();
     if(server!=null){reconnectStarted=true;reconnectAttempts++;lastReconnectAttemptAt=System.currentTimeMillis();ConnectScreen.connect(disconnected,client,ServerAddress.parse(server.address),server,false,null);}
    }
   }else if(client.player!=null||client.currentScreen instanceof net.minecraft.client.gui.screen.TitleScreen){
    reconnectStarted=false;lastDisconnectedScreen=null;reconnectAttempts=0;lastReconnectAttemptAt=0;
   }else if(!(client.currentScreen instanceof ConnectScreen))reconnectStarted=false;
   while(openGui.wasPressed())if(client.currentScreen==null)client.setScreen(new ClickGuiScreen());
   dev.gtpclient.modules.SimpleFeatures.zoomHeld=zoomKey.isPressed();
   ModuleKeybindManager.tick(client);
   ModuleManager.tick(client);});
 }
}