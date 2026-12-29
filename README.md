# BảoPlusClient — Independent Fabric Client

BảoPlusClient is an independent Minecraft Java 1.21.1 Fabric client. Meteor Client is a UX and architecture reference only; it is not a runtime dependency and no Meteor branding or assets are bundled.

## Technical baseline
- Minecraft Java 1.21.1, Yarn 1.21.1+build.3
- Fabric Loader 0.16.10, Fabric API 0.116.1+1.21.1
- Java 21
- Standalone Fabric client entrypoint and its own module registry

## Current implementation state
- New original modules: **BlockRadar** scans only already-loaded chunks for a configurable block set, draws bounded markers, and shows a match count. It has radius, vertical range, refresh interval, result cap, target-block multi-select and color settings.
- 172 active module names after pruning 28 registry-only, duplicate or unwired entries. Registration is not a completion claim: each active module still requires a runtime, meaningful settings, cleanup and tests.
- 10 extensible categories: Combat, Movement, Player, Render, World, Exploit, Misc, Automation, HUD and Utility. Empty categories remain available for real feature additions.
- Typed setting API: boolean, integer, double, enum, multi-select, ARGB color, keybind, text, item/block/entity selector, position, numeric range, list, nested group and conditional visibility.
- Per-module keybind storage and rising-edge dispatch.
- Settings and keybinds persist in config/baoplusclient.properties; legacy gtpclient.properties is imported when the new file does not exist.
- AutoSprint is the first module with its own runtime-connected settings: mode, forward-only, ground-only, movement requirement, collision handling, water/sneak pauses and activation delay.

- **InventoryLedger** records item-count gains/losses in the player's own inventory, keeps a bounded history, optionally includes armor/offhand and can notify via action bar/HUD.
- **PotionTimer** lists active effects and remaining duration. **ChunkCoordinates** displays chunk, region and local block coordinates. HUD telemetry also includes BiomeTracker, WorldClock, LightLevelHUD, TargetInspector, InventoryCapacity, FoodStats, WeatherHUD, PingTrend and ServerSession.

Additional HUD/player telemetry includes health, hunger and inventory alerts; totem count; nearby player/mob counts; portal-coordinate conversion; world-border distance; fall distance; velocity; block-state inspection; container metadata; biome history; spawn distance; and time since damage.

Additional modules include DirectionHUD, MovementModeHUD, VehicleInfoHUD, BlockFaceHUD, ItemCooldownHUD, EntityCountHUD, OffhandInfoHUD and DeathMarker.

Additional diagnostics include FPSGraph, ChunkEntityCount, InventoryItemCounter, ArmorSetHUD, ModListHUD, PerformanceAdvisor, MemoryUsageHUD and WorldBorderWarning.

Further additions: WaypointCompass, BlockReachHUD, ServerConnectionHUD and EffectExpiryAlert.

Player alerts also include AirAlert, HighLatencyAlert and WeatherAlert.

**RouteRecorder** samples the local player's position into a bounded route, tracks distance and saves a CSV route when disabled.

ProjectileRadar, DroppedItemScanner and ProjectileWarning add bounded awareness of client-loaded projectiles and dropped items.

BlockBreakEstimator, ClientTickRateHUD and PlayerProximityAlert extend the block and player diagnostics.

**ChunkVisitLog** records unique chunk coordinates per dimension and exports a bounded CSV exploration log when disabled.

ContainerLootSummary, HotbarSummaryHUD, InventorySlotMap, SurfaceHeightHUD and BiomeTemperatureHUD add more inventory and environment telemetry.

BlockTargetHistory and EntityTargetHistory maintain bounded local histories of the blocks and entities inspected by the crosshair.

TargetMotionHUD and ServerPlayerCountHUD add target-entity velocity and server tab-list player counts.

TargetEquipmentHUD and TargetEffectHUD inspect the equipment and active effects of the entity under the crosshair.

ChatMentionAlert and ChatKeywordAlert provide local incoming-chat notifications for username mentions and custom keywords.

PlayerPoseHUD, WorldLightHUD, NearbyHostileCountHUD and NearbyPassiveCountHUD add player-state, lighting and mob classification telemetry.

**RealTimeHUD** displays the device local clock, with configurable 24-hour/12-hour format and optional date.

## Module groups
- Combat, Movement, Player, Render, World, Exploit, Misc, Automation, HUD and Utility are registered categories. Exploit is intentionally empty until a safe, genuinely implemented module is ready.
- World tools include BlockRadar, a new bounded scanner for client-known block states; it does not reveal unloaded chunks or server-hidden blocks.

The default ClickGUI is an original Meteor-inspired workspace: a vertical category rail, searchable module browser and dedicated live-settings panel. It is responsive, uses an independent BảoPlusClient visual identity and has no Meteor runtime or code dependency. Left-click toggles; right-click opens settings.

## Profile commands
- `/bao profile list` — list saved profiles.
- `/bao profile save <name>` — save current settings as an active profile.
- `/bao profile load <name>` — switch profiles.
- `/bao profile export <name>` and `/bao profile import <name>` — exchange JSON files through `config/baoplusclient/exports`.

## Controls
- Right Shift opens/closes ClickGUI.
- Left-click toggles a module; right-click opens its settings.
- /bao displays client status; /bao waypoint add|list|remove manages waypoints.
- Per-module keybind values are stored independently. Right-click a module, then click its keybind row and press a key; Escape clears the binding.

## Design principles
1. A module is not complete merely because it is registered. It needs real behavior, validated settings, state cleanup and documented limitations.
2. Client-side rendering and analysis may only use data known to the client.
3. Movement/combat interactions remain subject to server authority and server rules.
4. Feature packs should register independently; growing the catalogue must not require rewriting the registry.
5. Build and tests are required for release candidates; in-game validation remains a separate gate.

## Current limitations
- The default ClickGUI has category navigation, search, a module browser and an editable settings panel. Numeric settings use draggable sliders; booleans/enums/multi-select settings can be cycled; text, lists, positions, ranges and colors use a text editor.
- The new ClickGUI supports module search, category navigation, keybind editing, runtime error display, numeric sliders, setting cycling and text editing for string/list/position/range/color values. Specialized selector widgets and per-setting layout customization remain pending.
- The HUD editor currently moves/resizes/hides two composite groups (Core and Telemetry). Independent per-element placement, styling and add/remove remain in progress.
- JSON profile save/load, import/export and an in-client profile manager are implemented. Import reads from `config/baoplusclient/exports`.
- 73 module entries currently have typed settings catalog definitions; the remaining inherited entries still need module-specific setting migration. Some source-only settings are not yet connected to runtime behavior.
- The inherited module catalogue needs a module-by-module behavior audit; shared implementation helpers mean count is not a claim of independent implementations. The 28 removed entries were registry-only navigation stubs, overlapping scanners or modules with no connected runtime handler; they are not included in the active module list.
- CI verification: GitHub Actions run #652 for commit `026c5c8` completed successfully; Gradle build, tests, standalone JAR verification and artifact upload all passed. This does not replace Minecraft in-game or Android/Zalith testing.

## Research references
- Meteor public guide: Right Shift GUI access, left-click toggle, right-click settings, HUD editor and config copy/paste conventions: https://github.com/MeteorDevelopment/meteor-client/wiki
- Meteor public source is used to study architecture and interaction patterns only. BảoPlusClient maintains independent code, identity and assets.


## Module reference and implementation status

See [CLIENT_REFERENCE_MATRIX.md](CLIENT_REFERENCE_MATRIX.md) for the five-client feature benchmark, current standalone implementation status, Minecraft 1.21.1 item compatibility notes, and remaining quality gates.

## 300-module roadmap

See [MODULE_CATALOG_300.md](MODULE_CATALOG_300.md) for the complete 300-entry target list and the five-client review standard. Planned entries are not counted as implemented until they pass the documented code and test gates.
\n\n## Verified quality snapshot — 2026-12-30\n- The standalone registry contains 172 unique names (verified from `ModuleManager` and the registry safety test). This is not 172 independently implemented Java classes: behavior is grouped into shared feature services and must be audited by feature.\n- Latest verified CI before this snapshot: run #652, commit `026c5c8`; build, tests, JAR checks and artifact upload passed.\n- A settings correctness issue was fixed: invalid boolean text/config values are rejected instead of silently being interpreted as `false`; invalid persisted values fall back to the declared default. A regression test covers it.\n- No claim is made that the GUI, combat or totem behavior has been tested inside a live Minecraft client.\n