# GTP Client Standalone

Independent Minecraft Java **1.21.1** client-side Fabric mod. It does not depend on Meteor Client.

## Requirements
- Minecraft Java 1.21.1
- Fabric Loader 0.16.10 or newer
- Fabric API for Minecraft 1.21.1
- Java 21
- Optional: Mod Menu 11.0.3 (adds a settings-screen entry)

## GUI controls
- **Right Shift** opens/closes ClickGUI; use **`/gtp gui`** on touch-only devices.
- **Left-click** a module to toggle it.
- **Right-click** a module or tap its **`>`** control to open settings; use **− / +** to adjust numeric values.
- **Escape** returns from settings or closes the GUI.
- Search filters modules by name/description; mouse wheel scrolls.
- Zoom: enable the Zoom module, then hold **C**.
- Module toggles and supported numeric options persist in `config/gtpclient.properties`.

## Module catalogue — 82 entries

| Category | Modules |
|---|---|
| Combat | AutoTotem, KillAura, TriggerBot, AimAssist, AutoClicker, Criticals, Velocity, AutoWeapon, AutoShield |
| Player | AutoArmor, AutoEat, AutoRespawn, AutoReplenish, AntiHunger, InventoryMove, AutoMend, ChestStealer, AntiBlindness |
| Movement | AutoSprint, AutoJump, AutoWalk, AutoSwim, AntiAFK, Speed, AutoSneak, Jesus, ElytraFly, Flight, NoFall, Reach, Step, SafeWalk, Parkour, Zoom |
| Render | Fullbright, NoWeather, StorageESP, EntityESP, Tracers, NameTags, PlayerESP, ItemOptimizer, NoRender, DynamicRenderDistance, ItemESP, TargetESP, BlockHighlight, NoRenderParticles, EntityCullHint |
| World | BaseFinder, StashFinder, QuartzDetector, PortalFinder, NewChunks, BurrowFinder, HoleESP, ChunkBorders, Waypoints |
| Misc | AutoFish, AutoTool, AutoReconnect, FastPlace, FastBreak, Timer, AutoGG, ServerSafe, AutoMine, NukerArea, InventorySorter, AutoFirework, AutoTPA, AutoSellMacro, AntiTrap |
| HUD | FPS, Ping, Coordinates, ArmorHUD, Keystrokes, Watermark, PerformanceHUD, DurabilityAlert, SessionStats |

The count is **82 registered module entries**, not a claim that each entry is a separate Java class or that every action is accepted by every server.

## Performance and rendering
- ItemOptimizer groups nearby dropped stacks with matching item/component data, renders a representative model, and displays the combined item count and stack count.
- Aggregation happens after the client receives entity data. It does **not** reduce packets sent by the server.
- NoRender can suppress client-side particle creation.
- DynamicRenderDistance reduces the configured client view distance when FPS falls below the selected target and restores the prior value when disabled.
- PerformanceHUD reports FPS, Java heap use, view distance and whether Sodium is detected.
- PlayerESP and StorageESP use client-known entities/block entities. They cannot reveal objects the server has not sent or the client has not loaded.
- ESP, item aggregation and world scanning are client-side visual/analysis features; they do not bypass anti-cheat, anti-xray or server permissions.

## Newly added modules (1.1.0)

- **AutoMine:** continues mining the targeted block while attack is held; has a per-minute block limit.
- **NukerArea:** mines a bounded radius around the targeted block while attack is held; normal server mining rules still apply.
- **InventorySorter:** sorts the main inventory by item ID only while the player inventory screen is open.
- **AutoFirework:** uses a rocket when elytra horizontal speed falls below a threshold; restores the previous hotbar slot.
- **AutoTPA:** accepts requests only from exact names in the configured whitelist. Set it with `/gtp tpa whitelist name1,name2`.
- **AutoSellMacro:** sends one configured command when enabled. Set it with `/gtp sell set sell all`; use only a command supported by the server.
- **AntiTrap:** detects block/cobweb traps; automatic pearl use is off by default.
- **NoRenderParticles:** lowers local particle quality and restores the previous option when disabled.
- **EntityCullHint:** lowers vanilla entity render-distance scaling and restores the previous value when disabled.

AutoMine and NukerArea require the attack button to be held. Server-authoritative block breaking, commands, teleport acceptance and item use remain subject to server rules.

## Optional performance mods
Sodium, Lithium, FerriteCore, ImmediatelyFast, EntityCulling and Krypton are separate mods and are **not bundled** in the GTP JAR. Install Fabric builds that explicitly support Minecraft 1.21.1. Mod Menu is also optional.

## World tools
Waypoints are saved to `config/gtpclient-waypoints.tsv`.
- `/gtp waypoint add <name>` saves the current position.
- `/gtp waypoint list` lists saved markers.
- `/gtp waypoint remove <name>` removes one.

HoleESP scans only a nearby loaded area for 1×1 holes with bedrock/obsidian floor and walls. BaseFinder/StashFinder/QuartzDetector and portal/chunk tracking only inspect client-loaded chunks; results can be incomplete or produce false positives.

## Known limitations and testing
- Speed, Reach, Flight, NoFall, Step, FastBreak, FastPlace, Timer and other movement/combat interactions remain subject to server authority. Multiplayer servers can correct or reject local changes.
- AutoWeapon and AutoShield are simple client-side helpers, not a guaranteed PvP automation suite.
- Some modules share scanner/render code; the menu count should not be read as 82 independent implementations.
- GitHub Actions verifies Java compilation, JAR metadata/classes, the 82-entry registry and artifact packaging.
- Runtime testing on a physical Zalith/Android device has **not** been performed by CI. Input behavior, touch/scale and GPU rendering still need device testing.

## Build and install
Pushes to `standalone-client` run the build workflow and publish a `gtp-client-standalone-mc1.21.1` artifact. Install the JAR into the Fabric instance `mods` folder. Meteor Client is not required.
