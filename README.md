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
