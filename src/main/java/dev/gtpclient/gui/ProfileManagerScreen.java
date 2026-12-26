package dev.gtpclient.gui;

import dev.gtpclient.modules.ProfileManager;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.client.gui.widget.TextFieldWidget;
import net.minecraft.text.Text;
import org.lwjgl.glfw.GLFW;

/** UI for named JSON profiles and import/export in the BảoPlusClient config folder. */
public final class ProfileManagerScreen extends Screen{
 private final Screen parent;
 private TextFieldWidget nameField;
 private String selected="default",status="Profiles are stored under config/baoplusclient.";
 public ProfileManagerScreen(){super(Text.literal("BảoPlusClient Config Manager"));parent=MinecraftClient.getInstance().currentScreen;selected=ProfileManager.activeProfile();}
 @Override protected void init(){
  nameField=new TextFieldWidget(textRenderer,width/2-120,58,240,20,Text.literal("Profile name"));nameField.setMaxLength(32);nameField.setText(ProfileManager.activeProfile());addDrawableChild(nameField);
  addDrawableChild(ButtonWidget.builder(Text.literal("Save As"),b->{String n=nameField.getText();if(ProfileManager.saveAs(n)){selected=n;status="Saved and activated "+n;}else status="Invalid profile name.";}).dimensions(width/2-120,88,56,20).build());
  addDrawableChild(ButtonWidget.builder(Text.literal("Load"),b->{if(ProfileManager.load(selected)){nameField.setText(selected);status="Loaded "+selected;}else status="Profile not found or invalid.";}).dimensions(width/2-60,88,48,20).build());
  addDrawableChild(ButtonWidget.builder(Text.literal("Export"),b->{status=ProfileManager.exportProfile(selected)?"Exported "+selected+" to exports folder.":"Export failed.";}).dimensions(width/2-8,88,52,20).build());
  addDrawableChild(ButtonWidget.builder(Text.literal("Import"),b->{if(ProfileManager.importProfile(nameField.getText())){selected=nameField.getText();status="Imported and loaded "+selected;}else status="Import failed; place JSON in config/baoplusclient/exports.";}).dimensions(width/2+48,88,52,20).build());
  addDrawableChild(ButtonWidget.builder(Text.literal("Back"),b->MinecraftClient.getInstance().setScreen(parent)).dimensions(width/2-40,height-38,80,20).build());
 }
 @Override public void render(DrawContext d,int mx,int my,float delta){
  d.fill(0,0,width,height,0xDD080C14);d.drawCenteredTextWithShadow(textRenderer,Text.literal("CONFIG MANAGER"),width/2,24,0xFFFFFFFF);
  d.drawTextWithShadow(textRenderer,Text.literal("Active: "+ProfileManager.activeProfile()),width/2-120,45,0xFFB9D9FF);
  d.drawTextWithShadow(textRenderer,Text.literal("Saved profiles:"),width/2-120,120,0xFFFFFFFF);
  int y=138;for(String name:ProfileManager.listProfiles()){int color=name.equals(selected)?0xFF76F0A6:0xFFE2E8F0;d.drawTextWithShadow(textRenderer,Text.literal((name.equals(selected)?"> ":"  ")+name),width/2-112,y,color);y+=16;}
  d.drawTextWithShadow(textRenderer,Text.literal(status),width/2-120,height-60,0xFFFFD58A);
  d.drawTextWithShadow(textRenderer,Text.literal("Import reads JSON from config/baoplusclient/exports/<name>.json"),width/2-120,height-48,0xFF9DAAC0);
  super.render(d,mx,my,delta);
 }
 @Override public boolean mouseClicked(double x,double y,int button){
  if(y>=138&&y<height-70){int row=(int)((y-138)/16);var profiles=ProfileManager.listProfiles();if(row>=0&&row<profiles.size()){selected=profiles.get(row);nameField.setText(selected);return true;}}
  return super.mouseClicked(x,y,button);
 }
 @Override public boolean keyPressed(int key,int scan,int modifiers){if(key==GLFW.GLFW_KEY_ESCAPE){MinecraftClient.getInstance().setScreen(parent);return true;}return super.keyPressed(key,scan,modifiers);}
 @Override public boolean shouldPause(){return false;}
}
