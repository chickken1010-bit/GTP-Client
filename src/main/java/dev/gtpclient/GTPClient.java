package dev.gtpclient;
import dev.gtpclient.gui.ClickGuiScreen;
import dev.gtpclient.modules.ModuleManager;
import dev.gtpclient.modules.HudFeatures;
import dev.gtpclient.modules.ConfigManager;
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
 private KeyBinding openGui; private boolean reconnectStarted=false;
 @Override public void onInitializeClient(){
  ConfigManager.load();
  ClientReceiveMessageEvents.GAME.register((message,overlay)->{
   if(ModuleManager.on("AutoGG")){
    String line=message.getString().toLowerCase(java.util.Locale.ROOT);
    if(line.contains("won the game")||line.contains("victory")||line.contains("you win")||line.contains("game over")){
     MinecraftClient mc=MinecraftClient.getInstance();if(mc.player!=null&&mc.getNetworkHandler()!=null)mc.getNetworkHandler().sendChatMessage("gg");
    }
   }
  });
  HudFeatures.register();
  ClientCommandRegistrationCallback.EVENT.register((dispatcher,registryAccess)->dispatcher.register(ClientCommandManager.literal("gtp").executes(context->{
   if(ModuleManager.on("ChatCommands"))context.getSource().sendFeedback(Text.literal("GTP Client 1.0 | 50+ modules | Right Shift opens ClickGUI"));
   else context.getSource().sendFeedback(Text.literal("Enable ChatCommands in the ClickGUI to use /gtp"));
   return 1;
  })));
  BaseFinderRenderer.register();
  openGui=KeyBindingHelper.registerKeyBinding(new KeyBinding("key.gtpclient.clickgui",InputUtil.Type.KEYSYM,GLFW.GLFW_KEY_RIGHT_SHIFT,"category.gtpclient"));
  ClientTickEvents.END_CLIENT_TICK.register(client->{
   if(ModuleManager.on("AutoReconnect")&&client.currentScreen instanceof DisconnectedScreen){
    if(!reconnectStarted){var server=client.getCurrentServerEntry();if(server!=null){reconnectStarted=true;ConnectScreen.connect(client.currentScreen,client,ServerAddress.parse(server.address),server,false,null);}}
   }else reconnectStarted=false;
   while(openGui.wasPressed())if(client.currentScreen==null)client.setScreen(new ClickGuiScreen());ModuleManager.tick(client);});
 }
}