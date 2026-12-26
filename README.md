# GTP Client Standalone

Independent Minecraft Java **1.21.1** client-side Fabric mod. This branch does **not** depend on Meteor Client.

## Requirements
- Minecraft Java 1.21.1
- Fabric Loader 0.16.10 or newer
- Fabric API for Minecraft 1.21.1
- Java 21

## Controls
- **Right Shift** opens/closes ClickGUI.
- Left-click a module to toggle it; right-click to inspect its settings.
- Search by module name or category; mouse wheel scrolls.
- Settings persist in `config/gtpclient.properties`.

## Curated module catalogue
The ClickGUI now exposes **32 curated modules**, not the old 58-entry catalogue or the 104-module Meteor addon list.

- **Combat:** AutoTotem, KillAura, TriggerBot, AimAssist.
- **Player:** AutoArmor, AutoEat, AutoRespawn, AutoReplenish, AntiHunger, InventoryMove.
- **Movement:** AutoSprint, AutoJump, AutoWalk, AutoSwim, AntiAFK, Speed.
- **Render:** Fullbright, NoWeather, StorageESP, EntityESP, Tracers, NameTags.
- **World:** BaseFinder.
- **Misc:** AutoFish, AutoTool, AutoReconnect.
- **HUD:** FPS, Ping, Coordinates, ArmorHUD, Keystrokes, Watermark.

The smaller catalogue intentionally hides experimental, duplicate, alias and unfinished entries. This is a curated menu, not a claim that every listed module has identical support in single-player and multiplayer.

## Important limitations
- Some render and world scanning features inspect only chunks/entities already loaded by the client.
- Speed and other movement changes are client-side; multiplayer servers can correct or reject them.
- BaseFinder is a loaded-chunk heuristic, not a guarantee of finding every base.
- This client does not bypass server anti-cheat, anti-xray or server-side permissions.

## Build
Pushes and pull requests to `standalone-client` run GitHub Actions and upload a `gtp-client-standalone-mc1.21.1` artifact. Install the built JAR in the Fabric instance `mods` folder. Meteor Client is not needed.


## Performance and rendering (1.21.1)
- Optional compatible Fabric performance mods: Sodium, Lithium, FerriteCore, ImmediatelyFast, EntityCulling and Krypton. These are separate mods and are not bundled into the GTP JAR; check their individual 1.21.1 Fabric release compatibility.
- Item Optimizer groups nearby dropped ItemEntity stacks with matching item/component data on the client, suppresses duplicate item models, and displays total item count plus stack count in the HUD. It does not reduce packets received from the server: the client must receive entity/item data to know the true total.
- NoRender can suppress client particle creation.
- PlayerESP and StorageESP can render already-known player/block-entity models through walls. They cannot reveal entities or block entities the server has not sent or the client has not loaded.
- Dynamic Render Distance can reduce the client's configured view distance when FPS falls below the selected target and restore the original value when disabled.
- PerformanceHUD reports FPS, Java heap use, view distance and whether Sodium is detected.
- Settings are saved in config/gtpclient.properties. Right-click module rows for settings; left click toggles.


## Additional module coverage
- Combat additions: AutoWeapon and AutoShield, plus existing AutoTotem, KillAura, TriggerBot, AimAssist, AutoClicker, Criticals and Velocity.
- Movement additions: SafeWalk, Parkour and hold-key Zoom (C), alongside existing movement modules.
- Render additions: ItemESP, TargetESP and BlockHighlight.
- World additions: StashFinder, QuartzDetector, PortalFinder, NewChunks, BurrowFinder, HoleESP, ChunkBorders and Waypoints.
- Utility/HUD additions: AutoGG, DurabilityAlert and SessionStats.
- Waypoints persist in `config/gtpclient-waypoints.tsv`. Commands: `/gtp waypoint add <name>`, `/gtp waypoint list`, `/gtp waypoint remove <name>`.
- HoleESP checks only the nearby client-loaded area for 1x1 bedrock/obsidian holes; it is not a server data bypass.
- Mod Menu integration is optional and uses Mod Menu 11.0.3 for Minecraft 1.21–1.21.1. The mod remains launchable without Mod Menu.
