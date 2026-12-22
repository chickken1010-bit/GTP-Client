# GTP Client

Minecraft Java **1.21.1** client-side Fabric mod. Requires Java 21, Fabric Loader and Fabric API.

## Controls
- **Right Shift** opens/closes ClickGUI.
- Left-click a module to toggle it; right-click to inspect its settings.
- Search by module name or category; mouse wheel scrolls.
- Supported settings and module toggles persist in `config/gtpclient.properties`.

## Module catalogue

The ClickGUI currently contains **58 catalogue entries**. This is a count of menu entries, not 58 separate Java classes and not a claim that every entry is a fully independent feature. Several features share implementation classes and some are aliases or server-limited.

### Combat
AutoTotem, KillAura, TriggerBot, AutoClicker, AimAssist, Criticals, Velocity, Reach.

### Player
AutoArmor, AutoEat, AutoMend, ChestStealer, AutoRespawn, AutoReplenish, AntiHunger, InventoryMove, AntiBlindness.

### Movement
AutoSprint, AutoJump, AutoWalk, AutoSwim, AntiAFK, AutoSneak, Speed, Flight, NoFall, Step, Jesus, ElytraFly.

### Render
Fullbright, NoWeather, StorageESP, EntityESP, Tracers, ItemESP, XRay, NameTags, FullbrightGamma, AntiBlindnessRender.

### World
BaseFinder, StashFinder, QuartzDetector, PortalFinder, NewChunks, BurrowFinder.

### Misc
AutoFish, AutoTool, FastPlace, FastBreak, AutoGG, AutoReconnect, ChatCommands, Timer.

### HUD
FPS, Ping, Coordinates, ArmorHUD, Keystrokes, Watermark.

## Implementation notes and limitations

- Most active behavior is grouped in shared implementation classes such as `SimpleFeatures`, `PlayerFeatures`, `ModuleManager`, and `BaseFinder`. The number of compiled `.class` files therefore does not equal the number of menu entries.
- **XRay is not implemented yet.** It is a visible WIP entry.
- **FullbrightGamma** shares the Fullbright gamma behavior; **AntiBlindnessRender** shares the local blindness/darkness removal behavior.
- **StashFinder**, **QuartzDetector**, **StorageESP**, **PortalFinder**, and **NewChunks** reuse the loaded-chunk scanner. NewChunks means first observed by this client session; it is not proof that a chunk was newly generated.
- **NameTags** currently draws player names and distance in the HUD, not full 3D nametags.
- **FastBreak** repeats the normal client block-breaking progress call; it does not bypass server block-breaking rules. FastPlace similarly cannot bypass server placement limits.
- **BaseFinder** scans only chunks loaded by the client. It looks for quartz building blocks and storage blocks; natural Nether Quartz Ore is not treated as a base. Server anti-xray and unloaded chunks remain inaccessible.
- Flight, reach, no-fall, step, timer, and movement changes are client-side or permission-dependent. A multiplayer server can correct or reject them. There is no anti-cheat or anti-xray bypass.

## Build

GitHub Actions runs `gradle build` on pushes to `main` and uploads the build output as the `GTP-Client` artifact. Download the ZIP from the Actions run and extract the JAR from it before placing the JAR in the Fabric `mods` folder.
