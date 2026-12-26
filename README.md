# BảoPlusClient

BảoPlusClient is a Minecraft Java **1.21.1** Fabric addon built on Meteor Client. It uses Meteor's native module registry and ClickGUI, so the in-game interface follows the same UI system as Meteor rather than a separate imitation.

## Requirements
- Minecraft Java 1.21.1
- Java 21
- Fabric Loader 0.16.10+
- Fabric API for Minecraft 1.21.1
- Meteor Client build compatible with Minecraft 1.21.1 (project compile target: 0.5.8)

## Controls
- **Right Shift** opens/closes Meteor ClickGUI.
- Left-click a module to toggle it.
- Right-click a module to open its Meteor settings.
- Use Meteor's search, category windows, HUD editor, keybinds and config features.

## Module catalogue

The addon currently registers **105 module entries** across Meteor's standard categories and a dedicated BaoPlus category. The count is registrations, not a guarantee that all modules have identical feature depth or work on every server.

Feature groups include:
- **Combat:** KillAura, TriggerBot, AimAssist, Criticals, AutoTotem, HoverTotem, OffhandSwap, AnchorMacro, CrystalAura, AutoHitCrystal, CrystalOptimizer, SurroundHelper, AutoWeapon, Velocity, AutoJumpReset, BowAim, ShieldBreaker, MaceSlamHelper, MaceSwap, AutoDoubleHand.
- **Movement:** Sprint, AutoSprint, AutoJump, AutoWalk, AutoSwim, Step, ReverseStep, SafeWalk, Scaffold, EagleBridge, NoSlow, BoatFly, ElytraBoost, ElytraFireworkMacro, ElytraSwap, Jesus, Parkour, StrafeAssist, TimerControl, Blink, TridentRiptideHelper, SlimeBounce, CobwebEscape, EdgeSneak.
- **Player / inventory:** AutoArmor, AutoEat, AutoSoupEat, AutoTool, AutoReplenish, AutoMine, AutoFish, ChestStealer, InventoryMove, InventorySorter, AutoFirework, AutoTPA, AutoRespawn.
- **Render / HUD:** PlayerESP, MobESP, ItemESP, StorageESP, HoleESP, TargetESP, Tracers, Nametags, BlockHighlight, ChunkBorders, Fullbright, NoFog, NoWeather, NoRenderParticles, EntityCullHint, Trajectories, CoordinatesHUD, PingHUD, DurabilityAlert, SessionStats, LagMeter.
- **World / base analysis:** ChunkFinder, BaseFinder, PrimeChunkFinder, SusChunkFinder, NetheriteFinder, Waypoints.
- **Client utilities / core:** AutoReconnect, ConfigBackup, ProfileSync, PacketLogger, SelfDestructSafe, GuiScaleGuard, DpiAutoFit, TouchHudLayout, AntiAFK, AntiHunger, AntiTrap.

## Build

Run `gradle clean build --no-daemon` with Java 21. The resulting addon JAR is placed in `build/libs`. Install both Meteor Client and BảoPlusClient into the same Fabric 1.21.1 instance.

## Important limitations

- BảoPlusClient is a Meteor addon, not a standalone replacement client. Meteor Client is a required dependency.
- ESP, scanners and chunk tools only inspect data already known to the client. They do not reveal unloaded or server-hidden data.
- Movement, combat, timer and interaction modules remain subject to server authority and server rules. No anti-cheat, anti-xray or permission bypass is claimed.
- Some modules are helpers or heuristics and may share internal utilities. Module count does not equal independent Java implementation count.
- CI compilation does not prove every module works in-game. Runtime testing on a real 1.21.1 instance and Android/Zalith remains a separate verification step.
