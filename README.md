# GTP Client 1.0
Minecraft Java 1.21.1 client-side Fabric mod. Requires Java 21, Fabric Loader and Fabric API.

## Controls
- Right Shift opens/closes ClickGUI.
- Left click a module to toggle it; right click opens its settings.
- Search by module name/category; mouse wheel scrolls.
- Module toggles and supported settings persist in `config/gtpclient.properties`.

## Implemented modules (55)
- **Combat:** AutoTotem (20-tick default refill delay), KillAura, TriggerBot, AutoClicker, AimAssist, Criticals, Reach (server may reject extra range).
- **Player:** AutoArmor, AutoEat, AutoMend, AutoRespawn, AutoReplenish, AntiHunger, AntiBlindness, InventoryMove.
- **Movement:** AutoSprint, AutoJump, AutoWalk, AutoSwim, AntiAFK, AutoSneak, Step, Flight (only where server/game mode permits).
- **Render:** Fullbright, NoWeather, StorageESP, EntityESP, Tracers, ItemESP, NameTags, FullbrightGamma, AntiBlindnessRender.
- **World:** BaseFinder, StashFinder, QuartzDetector, PortalFinder, BurrowFinder, NewChunks (first-seen session tracker).
- **Misc:** AutoFish, AutoTool, ChestStealer, AutoGG, FastPlace, FastBreak, ChatCommands (/gtp), Timer (local tick-rate adjustment), AutoReconnect.
- **HUD:** FPS, Ping, Coordinates, ArmorHUD, Keystrokes, Watermark.

## BaseFinder
Scans only chunks loaded by the client for player-placed quartz building blocks and storage blocks. Natural Nether Quartz Ore is ignored. Adjacent quartz blocks are grouped; minimum cluster and storage thresholds filter tiny finds. Candidate chunks get large orange outlines and trace lines; StorageESP outlines discovered containers. PortalFinder outlines visible portal blocks. Scanning is incremental.

## Settings
Right-click AutoTotem to change refill delay, BaseFinder to change scan radius and thresholds, KillAura to change range/delay, AutoClicker to change attack delay, and AutoEat to change its hunger threshold. Changes are saved automatically.

## Planned / unavailable modules
The remaining entries in the 59-module catalogue are visible as WIP in ClickGUI (for example Velocity, NoFall, Jesus, ElytraFly, XRay, Timer and AutoReconnect).

Server-authoritative features cannot be forced by a client mod on every server. BaseFinder cannot inspect unloaded chunks or blocks hidden by server-side anti-xray; there is no anti-cheat or anti-xray bypass.
