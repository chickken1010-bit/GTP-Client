package dev.baoplus.addon;

import dev.baoplus.addon.modules.core.AutoSprint;
import dev.baoplus.addon.modules.core.AutoReconnect;
import dev.baoplus.addon.modules.core.ConfigBackup;
import dev.baoplus.addon.modules.core.ChunkFinder;
import dev.baoplus.addon.modules.core.BaseFinder;
import dev.baoplus.addon.modules.core.PrimeChunkFinder;
import dev.baoplus.addon.modules.core.SusChunkFinder;
import dev.baoplus.addon.modules.core.NetheriteFinder;
import dev.baoplus.addon.modules.core.StorageESP;
import dev.baoplus.addon.modules.core.PlayerESP;
import dev.baoplus.addon.modules.core.MobESP;
import dev.baoplus.addon.modules.core.ItemESP;
import dev.baoplus.addon.modules.core.HoleESP;
import dev.baoplus.addon.modules.core.TargetESP;
import dev.baoplus.addon.modules.core.Tracers;
import dev.baoplus.addon.modules.core.Nametags;
import dev.baoplus.addon.modules.core.BlockHighlight;
import dev.baoplus.addon.modules.core.ChunkBorders;
import dev.baoplus.addon.modules.core.Fullbright;
import dev.baoplus.addon.modules.core.NoFog;
import dev.baoplus.addon.modules.core.NoWeather;
import dev.baoplus.addon.modules.core.CameraClip;
import dev.baoplus.addon.modules.core.FreeLook;
import dev.baoplus.addon.modules.core.Zoom;
import dev.baoplus.addon.modules.core.Freecam;
import dev.baoplus.addon.modules.core.Trajectories;
import dev.baoplus.addon.modules.core.Waypoints;
import dev.baoplus.addon.modules.core.KillAura;
import dev.baoplus.addon.modules.core.TriggerBot;
import dev.baoplus.addon.modules.core.AimAssist;
import dev.baoplus.addon.modules.core.Criticals;
import dev.baoplus.addon.modules.core.AutoTotem;
import dev.baoplus.addon.modules.core.HoverTotem;
import dev.baoplus.addon.modules.core.OffhandSwap;
import dev.baoplus.addon.modules.core.AutoDoubleHand;
import dev.baoplus.addon.modules.core.AnchorMacro;
import dev.baoplus.addon.modules.core.CrystalAura;
import dev.baoplus.addon.modules.core.AutoHitCrystal;
import dev.baoplus.addon.modules.core.CrystalOptimizer;
import dev.baoplus.addon.modules.core.SurroundHelper;
import dev.baoplus.addon.modules.core.AutoArmor;
import dev.baoplus.addon.modules.core.AutoWeapon;
import dev.baoplus.addon.modules.core.Velocity;
import dev.baoplus.addon.modules.core.AutoJumpReset;
import dev.baoplus.addon.modules.core.Hitboxes;
import dev.baoplus.addon.modules.core.BowAim;
import dev.baoplus.addon.modules.core.ShieldBreaker;
import dev.baoplus.addon.modules.core.MaceSlamHelper;
import dev.baoplus.addon.modules.core.MaceSwap;
import dev.baoplus.addon.modules.core.AutoSoupEat;
import dev.baoplus.addon.modules.core.PearlCatch;
import dev.baoplus.addon.modules.core.Sprint;
import dev.baoplus.addon.modules.core.AutoJump;
import dev.baoplus.addon.modules.core.Step;
import dev.baoplus.addon.modules.core.ReverseStep;
import dev.baoplus.addon.modules.core.SafeWalk;
import dev.baoplus.addon.modules.core.Scaffold;
import dev.baoplus.addon.modules.core.EagleBridge;
import dev.baoplus.addon.modules.core.NoSlow;
import dev.baoplus.addon.modules.core.InventoryMove;
import dev.baoplus.addon.modules.core.BoatFly;
import dev.baoplus.addon.modules.core.ElytraBoost;
import dev.baoplus.addon.modules.core.ElytraFireworkMacro;
import dev.baoplus.addon.modules.core.ElytraSwap;
import dev.baoplus.addon.modules.core.Jesus;
import dev.baoplus.addon.modules.core.Parkour;
import dev.baoplus.addon.modules.core.StrafeAssist;
import dev.baoplus.addon.modules.core.TimerControl;
import dev.baoplus.addon.modules.core.Blink;
import dev.baoplus.addon.modules.core.TridentRiptideHelper;
import dev.baoplus.addon.modules.core.SlimeBounce;
import dev.baoplus.addon.modules.core.CobwebEscape;
import dev.baoplus.addon.modules.core.EdgeSneak;
import dev.baoplus.addon.modules.core.DpiAutoFit;
import dev.baoplus.addon.modules.core.TouchHudLayout;
import dev.baoplus.addon.modules.core.GuiScaleGuard;
import dev.baoplus.addon.modules.core.LagMeter;
import dev.baoplus.addon.modules.core.ProfileSync;
import dev.baoplus.addon.modules.core.PacketLogger;
import dev.baoplus.addon.modules.core.SelfDestructSafe;
import dev.baoplus.addon.modules.core.AntiAFK;
import meteordevelopment.meteorclient.addons.MeteorAddon;
import meteordevelopment.meteorclient.systems.modules.Category;
import meteordevelopment.meteorclient.systems.modules.Modules;

/** Điểm khởi tạo addon BaoPlus và đăng ký các module vào Meteor Registry. */
public final class BaoPlusAddon extends MeteorAddon {
    public static final Category CORE = new Category("BaoPlus");

    @Override
    public void onInitialize() {
        Modules.get().add(new GuiScaleGuard());
        Modules.get().add(new DpiAutoFit());
        Modules.get().add(new TouchHudLayout());
        Modules.get().add(new AutoReconnect());
        Modules.get().add(new ConfigBackup());
        Modules.get().add(new ChunkFinder());
        Modules.get().add(new BaseFinder());
        Modules.get().add(new PrimeChunkFinder());
        Modules.get().add(new SusChunkFinder());
        Modules.get().add(new NetheriteFinder());
        Modules.get().add(new StorageESP());
        Modules.get().add(new PlayerESP());
        Modules.get().add(new MobESP());
        Modules.get().add(new ItemESP());
        Modules.get().add(new HoleESP());
        Modules.get().add(new TargetESP());
        Modules.get().add(new Tracers());
        Modules.get().add(new Nametags());
        Modules.get().add(new BlockHighlight());
        Modules.get().add(new ChunkBorders());
        Modules.get().add(new Fullbright());
        Modules.get().add(new NoFog());
        Modules.get().add(new NoWeather());
        Modules.get().add(new CameraClip());
        Modules.get().add(new FreeLook());
        Modules.get().add(new Zoom());
        Modules.get().add(new Freecam());
        Modules.get().add(new Trajectories());
        Modules.get().add(new Waypoints());
        Modules.get().add(new KillAura());
        Modules.get().add(new TriggerBot());
        Modules.get().add(new AimAssist());
        Modules.get().add(new Criticals());
        Modules.get().add(new AutoTotem());
        Modules.get().add(new HoverTotem());
        Modules.get().add(new OffhandSwap());
        Modules.get().add(new AutoDoubleHand());
        Modules.get().add(new AnchorMacro());
        Modules.get().add(new CrystalAura());
        Modules.get().add(new AutoHitCrystal());
        Modules.get().add(new CrystalOptimizer());
        Modules.get().add(new SurroundHelper());
        Modules.get().add(new AutoArmor());
        Modules.get().add(new AutoWeapon());
        Modules.get().add(new Velocity());
        Modules.get().add(new AutoJumpReset());
        Modules.get().add(new Hitboxes());
        Modules.get().add(new BowAim());
        Modules.get().add(new ShieldBreaker());
        Modules.get().add(new MaceSlamHelper());
        Modules.get().add(new MaceSwap());
        Modules.get().add(new AutoSoupEat());
        Modules.get().add(new PearlCatch());
        Modules.get().add(new Sprint());
        Modules.get().add(new AutoJump());
        Modules.get().add(new Step());
        Modules.get().add(new ReverseStep());
        Modules.get().add(new SafeWalk());
        Modules.get().add(new Scaffold());
        Modules.get().add(new EagleBridge());
        Modules.get().add(new NoSlow());
        Modules.get().add(new InventoryMove());
        Modules.get().add(new BoatFly());
        Modules.get().add(new ElytraBoost());
        Modules.get().add(new ElytraFireworkMacro());
        Modules.get().add(new ElytraSwap());
        Modules.get().add(new Jesus());
        Modules.get().add(new Parkour());
        Modules.get().add(new StrafeAssist());
        Modules.get().add(new TimerControl());
        Modules.get().add(new Blink());
        Modules.get().add(new TridentRiptideHelper());
        Modules.get().add(new SlimeBounce());
        Modules.get().add(new CobwebEscape());
        Modules.get().add(new EdgeSneak());
        Modules.get().add(new ProfileSync());
        Modules.get().add(new AntiAFK());
        Modules.get().add(new PacketLogger());
        Modules.get().add(new SelfDestructSafe());
        Modules.get().add(new LagMeter());
        Modules.get().add(new AutoSprint());
        System.getLogger("BaoPlus").log(System.Logger.Level.INFO,
            "BaoPlus Addon initialized. Registered 81 modules.");
    }

    @Override
    public void onRegisterCategories() {
        Modules.registerCategory(CORE);
    }

    @Override
    public String getPackage() {
        return "dev.baoplus.addon";
    }
}
