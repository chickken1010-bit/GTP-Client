# GTP Client implementation audit

Audit basis: source at commit `cbe0d8dc44db7330b76f1ea998b66b0c7249f271`.

This audit separates catalogue entries from actual behavior. A menu entry is not counted as a separately implemented Java class. Most behavior is grouped in shared classes.

## Working behavior found in source

- Combat: AutoTotem, KillAura, TriggerBot, AutoClicker, AimAssist, Criticals, Velocity, Reach (local attribute only).
- Player: AutoArmor, AutoEat, AutoMend, ChestStealer, AutoRespawn, AutoReplenish, AntiHunger, InventoryMove, AntiBlindness.
- Movement: AutoSprint, AutoJump, AutoWalk, AutoSwim, AntiAFK, AutoSneak, Speed, Flight (only if flight permission exists), NoFall (local attribute), Step (local attribute), Jesus, ElytraFly.
- Render/HUD: Fullbright, NoWeather, StorageESP, EntityESP, Tracers, ItemESP, NameTags (HUD text), FPS, Ping, Coordinates, ArmorHUD, Keystrokes, Watermark.
- World: BaseFinder, StashFinder (shared storage scan), QuartzDetector (shared quartz scan), PortalFinder, NewChunks (session-first-observed tracking), BurrowFinder.
- Misc: AutoFish, AutoTool, FastPlace, FastBreak, AutoGG, AutoReconnect, ChatCommands, Timer (local world tick manager).

## Not full standalone implementations

- XRay: explicitly marked not implemented.
- FullbrightGamma: alias of Fullbright gamma behavior.
- AntiBlindnessRender: alias of AntiBlindness behavior.
- StashFinder, QuartzDetector, StorageESP, PortalFinder and NewChunks use the same BaseFinder scan/cache pipeline rather than independent scanners.
- FastBreak does not accelerate server-authoritative block breaking; it repeats the normal progress call.
- NameTags is a HUD text list, not a world-space nametag renderer.
- Several movement/range/timer effects are local and can be corrected by a multiplayer server.

## Known technical risks to address in subsequent work

- BaseFinder scans an entire chunk vertically and currently scans at most one chunk every 8 player ticks. Large radii can cause noticeable work.
- BaseFinder's findings and ESP caches are cleared when the player's chunk center moves beyond the reset threshold; long-distance findings are not retained.
- AutoWalk and some key-state modules can overwrite key state and should preserve/restore the user's physical key state more carefully.
- AutoTotem uses inventory slot swaps and needs in-game verification across open/closed inventory and server latency cases.
- No automated unit/integration tests currently cover module behavior or GUI interaction.
