# LightningClient FullSource — static audit checkpoint

Source archive supplied in chat: `LightningClient-FullSource.zip`
Archive SHA-256: `9f6d2c5f3a... ` (see the companion local report for the exact full digest).
This note is a static source inventory, not a build or runtime certification.

## Inventory
- 757 ZIP entries; 680 actual files; 610 Java source files and 70 non-Java resources.
- 55 Java packages.
- 154 classes annotated with `@RegisterModule`.
- Source includes Fabric metadata, Mixin config/access widener, module descriptions in Vietnamese/English, PNG textures, GLSL shaders, post-effect JSON, font, sound and Gradle build files.
- All Java files were read and indexed for package, class declarations, module registration and public/protected method names. All non-Java paths were inventoried.

## Registered modules by category
- COMBAT (31): AntiPhase, AutoArmor, AutoBowRelease, AutoCrystal, AutoLog, AutoMace, AutoMine, AutoPot, AutoTotem, AutoTrap, AutoWeb, BedAura, Blocker, CombatPlace, Criticals, FeetTrap, FightLog, HoleFill, KillAura, KillSay, MaceSpoof, Mainhand, ObsidianFarmer, OpponentScaffold, PearlCatcher, PearlChase, PistonCrystal, PistonKick, SelfBow, SelfFill, SelfTrap, SpearKill, Suicide, Surround.
- CORE (17): Capes, ClickGui, Color, Commands, Font, Friend, HUDEditor, HUD, IRC, IgnoreNaked, Menu, NoMiddleClick, Patch, PingBypass, RPC, Renders, Rotations.
- MISCELLANEOUS (23): Announcer, AutoEscape, AutoLogin, AutoReconnect, AutoRespawn, BetterChat, EURobotics, ExtraTab, FakePlayer, FastLatency, FightLog, FOVModifier, Handshake, LagNotify, MouseFix, NoPacketKick, NoSoundLag, Notifications, Scaffold, Screenshot, ShulkerInfo, Sounds, Spammer, TableTroll, Welcomer.
- MOVEMENT (26): AirStuck, Anchor, AntiVoid, ArrowControls, AutoWalk, ElytraBounceDebug, ElytraFly, EntityControl, FakeLag, FastClimb, FastSwim, FastWeb, HighJump, HitboxDesync, HoleSnap, InventoryControl, NoFall, NoJumpDelay, NoSlow, Phase, ReverseStep, Speed, Sprint, Step, TickShift, Velocity.
- PLAYER (23): AirPlace, AntiHunger, AutoShop, ChestStealer, ChorusControl, FastPlace, InventoryCleaner, InventorySorter, KeyAction, MultiStackXP, MultiTask, NoBreakDelay, NoEntityTrace, NoInteract, NoRotate, NoSpamKeyBind, Reach, Rekit, Replenish, RotationLock, SpeedMine, Swing, ThrowItem, Timer, XCarry.
- VISUALS (34): Ambience, ArrowTracers, AspectRatio, Atmosphere, BlockHighlight, BreakHighlight, Chams, ChestScan, CrystalPlacementFX, CrystalSplash, CrystalWings, DeathEffects, ESP, Freecam, FreecamV1, FullBright, HoleESP, Icons, LogoutSpot, MotionCamera, NameTags, NoRender, Particles, PhaseESP, PopChams, Shaders, StashFinder, TextESP, Tracers, Trails, Trajectories, ViewClip, ViewModel, VoidESP.

Note: category counts above are based on extracted `@RegisterModule` annotations. The detailed local report includes exact class names and paths; category counts and the module-name lists should be treated as an index, not evidence that all features work.

## Build metadata read from source
- Gradle root: `lightning-client`; Fabric Loom 1.18.2.
- Minecraft 26.2; Fabric Loader 0.19.5; Java toolchain/release 25.
- Archive base name `LightningClientfix`; Gradle version `Beta-loadfix2`; metadata version `Beta-offline`.
- Mod ID `lightning`; entrypoint `lightning.Night`; license metadata GPL-3.0.
- Fabric API property is 0.119.0+26.2, but its Gradle dependency line is commented out while fabric.mod.json declares fabric-api required.
- Mixin config says JAVA_21 while the project compiles with Java 25.
- JAR task references `LICENSE_lightning`, which is absent from the ZIP inventory.
- No Gradle wrapper files were found.

## Architecture map
- Bootstrap/core: `lightning.Night`, `lightning.loader`, `lightning.core`.
- Module framework: `lightning.modules`, `lightning.modules.api`, `lightning.modules.impl.*`.
- Settings/events/commands/managers: `lightning.settings*`, `lightning.events*`, `lightning.commands*`, `lightning.managers`.
- GUI/HUD: `lightning.gui*`, ClickGuiModule, HUDEditorModule, HUDModule.
- Mixin/accessors: `lightning.mixins*`.
- Network/PingBypass: `lightning.pingbypass*` (handlers, protocol packets, server, crystal/totem submodules).
- Account/auth/RPC and Discord IPC shaded classes.
- Minecraft/render/graphics/inventory/rotation/input/text/color/system utilities.
- Assets: PNG, GLSL, post-effect JSON, TTF, OGG.

## High-priority findings
1. Verify the Fabric API dependency mismatch.
2. Reconcile Gradle version and fabric.mod.json version.
3. Verify Java 25 versus Mixin JAVA_21 compatibility.
4. Resolve the missing LICENSE_lightning JAR input.
5. Validate all Mixin targets on exact Minecraft 26.2 mappings; defaultRequire=1 can make missing injections fatal.
6. Audit all 154 registered modules for behavior, settings, lifecycle cleanup, packet order, null safety and module conflicts.
7. Audit PingBypass protocol parsing, threading, reconnect, timeout and malformed packets.
8. Audit shader/render resource cleanup and GUI focus/resize/scaling.
9. Review account/auth/RPC secret handling and asset/font/sound licensing.
10. Add tests and perform real client, single-player and multiplayer verification.

## Verification limits
- Static inspection only. No Gradle build, game launch, multiplayer test, server compatibility test or visual GUI verification was performed.
- Some files contain CFR decompiler banners/missing-class notes; source fidelity is not established.
- Module registration and descriptions do not prove runtime correctness.
- Keep the original ZIP as the authoritative source snapshot.