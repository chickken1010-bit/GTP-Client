package dev.gtpclient.gui;
import net.minecraft.client.MinecraftClient;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Properties;
/** Persistent first-party GUI palette and layout controls. */
public final class GuiTheme{
 private static final int[] ACCENTS={0xFF344158,0xFF285C78,0xFF5A3E76,0xFF28634F,0xFF7A4C2B,0xFF7A3347};
 private static final int[] TEXTS={0xFFF1F4FA,0xFFE4E8EE,0xFFD6E8FF,0xFFFFE2C6};
 private static int panelOpacity=96,backgroundOpacity=60,accentIndex=0,textIndex=0,spacing=6,scale=100;
 private static boolean shadow=true,hover=true,border=true,animations=true,loaded;
 private GuiTheme(){}
 public static void load(){if(loaded)return;loaded=true;try{Path f=file();if(!Files.exists(f))return;Properties p=new Properties();try(var in=Files.newInputStream(f)){p.load(in);}panelOpacity=num(p,"panelOpacity",panelOpacity,40,100);backgroundOpacity=num(p,"backgroundOpacity",backgroundOpacity,20,90);accentIndex=num(p,"accentIndex",accentIndex,0,ACCENTS.length-1);textIndex=num(p,"textIndex",textIndex,0,TEXTS.length-1);spacing=num(p,"spacing",spacing,2,18);scale=num(p,"scale",scale,75,125);shadow=Boolean.parseBoolean(p.getProperty("shadow",Boolean.toString(shadow)));hover=Boolean.parseBoolean(p.getProperty("hover",Boolean.toString(hover)));border=Boolean.parseBoolean(p.getProperty("border",Boolean.toString(border)));animations=Boolean.parseBoolean(p.getProperty("animations",Boolean.toString(animations)));}catch(IOException ignored){}}
 public static int settingCount(){return 10;}
 public static String label(int i){return switch(i){case 0->"Panel opacity";case 1->"Background opacity";case 2->"Accent palette";case 3->"Text palette";case 4->"Window spacing";case 5->"Window scale";case 6->"Drop shadows";case 7->"Hover highlight";case 8->"Window borders";default->"Entrance animation";};}
 public static String value(int i){return switch(i){case 0->panelOpacity+"%";case 1->backgroundOpacity+"%";case 2->String.format("#%06X",ACCENTS[accentIndex]&0xFFFFFF);case 3->String.format("#%06X",TEXTS[textIndex]&0xFFFFFF);case 4->spacing+" px";case 5->scale+"%";case 6->onOff(shadow);case 7->onOff(hover);case 8->onOff(border);default->onOff(animations);};}
 public static void cycle(int i,int d){switch(i){case 0->panelOpacity=clamp(panelOpacity+d*5,40,100);case 1->backgroundOpacity=clamp(backgroundOpacity+d*5,20,90);case 2->accentIndex=Math.floorMod(accentIndex+d,ACCENTS.length);case 3->textIndex=Math.floorMod(textIndex+d,TEXTS.length);case 4->spacing=clamp(spacing+d,2,18);case 5->scale=clamp(scale+d*5,75,125);case 6->shadow=!shadow;case 7->hover=!hover;case 8->border=!border;case 9->animations=!animations;default->{}}save();}
 public static int backgroundColor(){return alpha(0xFF070A10,backgroundOpacity);}
 public static int panelColor(){return alpha(0xFF202633,panelOpacity);}
 public static int accentColor(){return ACCENTS[accentIndex];}
 public static int textColor(){return TEXTS[textIndex];}
 public static int rowColor(){return alpha(0xFF292F3B,panelOpacity);}
 public static int activeColor(){return alpha(0xFF214638,panelOpacity);}
 public static int selectedColor(){return alpha(0xFF45536D,panelOpacity);}
 public static int hoverColor(){return alpha(ACCENTS[accentIndex],Math.min(100,panelOpacity));}
 public static boolean shadows(){return shadow;}public static boolean hoverHighlight(){return hover;}public static boolean borders(){return border;}public static boolean animations(){return animations;}
 public static int windowSpacing(){return spacing;}public static int scalePercent(){return scale;}
 private static int alpha(int c,int a){return ((a*255/100)<<24)|(c&0xFFFFFF);}private static String onOff(boolean b){return b?"ON":"OFF";}
 private static int clamp(int v,int min,int max){return Math.max(min,Math.min(max,v));}
 private static int num(Properties p,String k,int d,int min,int max){try{return clamp(Integer.parseInt(p.getProperty(k,Integer.toString(d))),min,max);}catch(NumberFormatException e){return d;}}
 private static Path file(){return MinecraftClient.getInstance().runDirectory.toPath().resolve("config").resolve("baoplusclient-gui-theme.properties");}
 private static void save(){try{Path f=file();Files.createDirectories(f.getParent());Properties p=new Properties();p.setProperty("panelOpacity",Integer.toString(panelOpacity));p.setProperty("backgroundOpacity",Integer.toString(backgroundOpacity));p.setProperty("accentIndex",Integer.toString(accentIndex));p.setProperty("textIndex",Integer.toString(textIndex));p.setProperty("spacing",Integer.toString(spacing));p.setProperty("scale",Integer.toString(scale));p.setProperty("shadow",Boolean.toString(shadow));p.setProperty("hover",Boolean.toString(hover));p.setProperty("border",Boolean.toString(border));p.setProperty("animations",Boolean.toString(animations));try(var out=Files.newOutputStream(f)){p.store(out,"BảoPlusClient GUI theme");}}catch(IOException ignored){}}
}
