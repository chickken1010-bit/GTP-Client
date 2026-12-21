package dev.gtpclient;
import dev.gtpclient.gui.ClickGuiScreen;
import dev.gtpclient.modules.ModuleManager;
import dev.gtpclient.modules.HudFeatures;
import dev.gtpclient.modules.ConfigManager;
import dev.gtpclient.render.BaseFinderRenderer;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import org.lwjgl.glfw.GLFW;
public final class GTPClient implements ClientModInitializer {
 private KeyBinding openGui;
 @Override public void onInitializeClient(){
  ConfigManager.load();
  HudFeatures.register();
  BaseFinderRenderer.register();
  openGui=KeyBindingHelper.registerKeyBinding(new KeyBinding("key.gtpclient.clickgui",InputUtil.Type.KEYSYM,GLFW.GLFW_KEY_RIGHT_SHIFT,"category.gtpclient"));
  ClientTickEvents.END_CLIENT_TICK.register(client->{while(openGui.wasPressed())if(client.currentScreen==null)client.setScreen(new ClickGuiScreen());ModuleManager.tick(client);});
 }
}