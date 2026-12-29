# GTP Client Standalone — implementation audit

Audit basis: branch `standalone-client`, commit `1a43e7a1ff0e8f6b2bdb3bc8e6eb4e3127fdcd78`.

The ClickGUI registers **82 module entries**. This is a menu/registry count; many features are grouped into shared Java classes and render/event handlers. The registry count is not equivalent to 82 separate Java classes or a guarantee that every feature works on every multiplayer server.

## Implemented behavior found in source

- **Combat:** AutoTotem, KillAura, TriggerBot, AimAssist, AutoClicker, Criticals, Velocity, AutoWeapon, AutoShield.
- **Player:** AutoArmor, AutoEat, AutoRespawn, AutoReplenish, AntiHunger, InventoryMove, AutoMend, ChestStealer, AntiBlindness.
- **Movement:** AutoSprint, AutoJump, AutoWalk, AutoSwim, AntiAFK, Speed, AutoSneak, Jesus, ElytraFly, Flight (requires server-granted flight), NoFall (local safe-fall attribute), Reach (local interaction attributes), Step (local step-height attribute), SafeWalk, Parkour, Zoom.
- **Render:** Fullbright, NoWeather, StorageESP, EntityESP, Tracers, NameTags (2D HUD list), PlayerESP (client-known player models through walls), ItemOptimizer (client-side aggregation and duplicate model suppression), NoRender (particle creation suppression), DynamicRenderDistance, ItemESP, TargetESP, BlockHighlight, NoRenderParticles, EntityCullHint.
- **World:** BaseFinder, StashFinder, QuartzDetector, PortalFinder, NewChunks (first observed in this client session), BurrowFinder, HoleESP, ChunkBorders, Waypoints.
- **Misc:** AutoFish, AutoTool, AutoReconnect, FastPlace, FastBreak, Timer, AutoGG, ServerSafe, AutoMine, NukerArea, InventorySorter, AutoFirework, AutoTPA, AutoSellMacro, AntiTrap (ServerSafe suppresses selected automation, movement modifiers and through-wall/scanner features).
- **HUD:** FPS, Ping, Coordinates, ArmorHUD, Keystrokes, Watermark, PerformanceHUD, DurabilityAlert, SessionStats.

## Configuration coverage

Numeric settings are persisted in `config/gtpclient.properties` for AutoTotem delay, BaseFinder radius/thresholds, Timer rate, AutoClicker delay, KillAura range/delay, AutoEat hunger threshold, item grouping range/radius, particle/through-wall flags, dynamic view-distance target/min/max, HoleESP radius, AimAssist range/strength, TriggerBot range, Speed/Elytra boost, Zoom factor, AutoShield threat range, ESP distance, chunk-border radius and durability alert threshold, AutoMine delay/limit, NukerArea radius/delay/limit, InventorySorter hotbar/delay, AutoFirework speed/cooldown/limit, AutoTPA whitelist/limit, AutoSellMacro command, AntiTrap threshold/auto-pearl, NoRenderParticles quality and EntityCullHint scaling.

The ClickGUI opens settings by right-clicking a module or tapping its `>` control. Configurable numeric rows expose touch-friendly minus/plus targets; boolean options can be toggled by tapping the row. Other modules use fixed/default behavior or have no additional numeric control yet.

## Added module behavior

- **AutoMine:** advances the targeted block only while the attack key is held; bounded by a per-minute block-start limit.
- **NukerArea:** builds a bounded radius-1–2 target queue around the crosshair and mines one block at a time while attack is held; unbreakable blocks are skipped.
- **InventorySorter:** sorts the main inventory, optionally including the hotbar; runs only while the player inventory screen is open and the cursor is empty.
- **AutoFirework:** uses a hotbar rocket when elytra horizontal speed falls below a threshold; restores the previous slot after use and enforces cooldown/use limits.
- **AutoTPA:** accepts only exact comma-separated whitelist names; configure with /gtp tpa whitelist <names>.
- **AutoSellMacro:** sends one validated user-configured command when enabled; configure with /gtp sell set <command>.
- **AntiTrap:** detects surrounding solid blocks/cobwebs; automatic pearl use is disabled by default.
- **NoRenderParticles:** optionally switches local particle quality to Minimal and restores the previous option when disabled.
- **EntityCullHint:** reduces vanilla entity render-distance scaling and restores the previous value when disabled.

## Data and server-authority limits

- ItemOptimizer aggregates only after dropped-item entity data arrives. It reduces duplicate local model rendering, **not server-to-client packet traffic**.
- PlayerESP/StorageESP can only render entities/block entities already known to the client. They do not expose server-hidden or unloaded objects.
- BaseFinder and related world tools inspect client-loaded chunks. Results are heuristics, can be incomplete and can contain false positives.
- FastBreak repeats the regular client block-breaking progress call; it does not bypass server block-breaking rules.
- FastPlace repeats normal client block-use input; server placement limits still apply.
- Movement/range/timer/attack behavior is client-side or permission-dependent. Servers can correct, reject or flag it.
- No anti-cheat, anti-xray or packet-bypass claim is made.

## Verification status

- GitHub Actions run #522: Java 21 Gradle `clean test build` succeeded.
- Five JUnit layout/input tests passed.
- JAR verification succeeded for the standalone entrypoint, ClickGUI, layout helper, Mod Menu integration, required mixins, Fabric metadata and 82 registry entries.
- Artifact packaging succeeded; downloaded JAR integrity and required entries were checked.
- No automated in-game integration tests currently exercise every module.
- No physical Zalith/Android runtime test has been performed. Renderer compatibility, touchscreen layout, memory pressure and actual FPS must still be checked on device.
