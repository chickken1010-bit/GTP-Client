# GTP Client 1.0
Minecraft Java 1.21.1 client-side Fabric mod. Requires Java 21, Fabric Loader and Fabric API.

## Controls
- Right Shift opens/closes ClickGUI.
- Left click a module to toggle it.
- Right click a module to open its settings panel.
- Search by module name or category; mouse wheel scrolls.
- Settings and enabled modules are stored in `config/gtpclient.properties`.

## Working modules
- Combat: AutoTotem (20 tick default refill cooldown), KillAura, TriggerBot, AutoClicker, AimAssist, Criticals.
- Player: AutoArmor, AutoEat, AutoRespawn, AutoReplenish, AntiBlindness.
- Movement: AutoSprint, AutoJump, AutoWalk, AutoSwim, AntiAFK, AutoSneak, permission-respecting Flight.
- Render/HUD: Fullbright, StorageESP, EntityESP, ItemESP, Tracers, FPS, Ping, Coordinates, ArmorHUD, Keystrokes, Watermark.
- World: BaseFinder, StashFinder, QuartzDetector, PortalFinder, BurrowFinder.
- Misc: AutoFish, AutoTool, ChestStealer.

## BaseFinder
Scans client-loaded chunks for player-placed quartz building blocks and storage blocks. Ignores natural Nether Quartz Ore. Groups adjacent quartz blocks, applies minimum-size and storage thresholds, and outlines candidate chunks in orange. StorageESP outlines detected containers; PortalFinder outlines visible portal blocks. Scans are incremental to reduce frame/tick load.

## Limits and unfinished entries
The GUI catalogue includes additional planned modules. Entries whose descriptions say “not yet implemented” are placeholders, not working features. Server-authoritative features (such as survival flight, extended reach, no-fall, speed, and anti-cheat bypasses) cannot be guaranteed by a client mod. BaseFinder cannot see unloaded chunks or block data hidden by server anti-xray.
