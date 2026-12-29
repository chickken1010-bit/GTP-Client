# BảoPlusClient — Independent Fabric Client

BảoPlusClient is an independent Minecraft Java 1.21.1 Fabric client. Meteor Client is a UX and architecture reference only; it is not a runtime dependency and no Meteor branding or assets are bundled.

## Technical baseline
- Minecraft Java 1.21.1, Yarn 1.21.1+build.3
- Fabric Loader 0.16.10, Fabric API 0.116.1+1.21.1
- Java 21
- Standalone Fabric client entrypoint and its own module registry

## Current implementation state
- New original modules: **BlockRadar** scans only already-loaded chunks for a configurable block set, draws bounded markers, and shows a match count. It has radius, vertical range, refresh interval, result cap, target-block multi-select and color settings.
- 200 registered module names (190 previous entries plus 10 navigation entries). The 10 navigation entries are catalogue registrations only; they do not yet claim runtime behavior. Registration is not a completion claim: every module still requires a runtime, settings, cleanup and test audit.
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

The default ClickGUI is now a dense module-card grid inspired by the supplied sketch: a full-width title bar, category strip, search field and multi-column module tiles. Left-click toggles; right-click opens module details. The former floating-window GUI remains in source but is no longer the default.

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
5. Do not run a build unless the user explicitly asks. Source review and documentation can proceed without producing a JAR.

## Current limitations
- The new default ClickGUI uses a responsive multi-column module grid, category filters, search, enabled-state accents and a details panel. Per-setting editing and persistent grid layout are still pending in this new view.
- The GUI theme editor supports palette, text color, panel/background opacity, window spacing/scale, shadows, hover highlight, borders and a toggleable entrance fade. The ClickGUI supports drag-to-scroll gestures on module lists and drag-adjustable numeric sliders, alongside window move/resize. Font replacement and rounded corners are not implemented yet.
- The HUD editor currently moves/resizes/hides two composite groups (Core and Telemetry). Independent per-element placement, styling and add/remove remain in progress.
- JSON profile save/load, import/export and an in-client profile manager are implemented. Import reads from `config/baoplusclient/exports`.
- 73 module entries currently have typed settings catalog definitions; the remaining inherited entries still need module-specific setting migration. Some source-only settings are not yet connected to runtime behavior.
- The inherited module catalogue needs a module-by-module behavior audit; shared implementation helpers mean count is not a claim of independent implementations. The latest 10 navigation additions are registered only, with no dedicated runtime handlers yet.
- No Gradle build, JAR packaging or in-game test has been run for this work, by instruction.

## Research references
- Meteor public guide: Right Shift GUI access, left-click toggle, right-click settings, HUD editor and config copy/paste conventions: https://github.com/MeteorDevelopment/meteor-client/wiki
- Meteor public source is used to study architecture and interaction patterns only. BảoPlusClient maintains independent code, identity and assets.


## Module reference and implementation status

See [CLIENT_REFERENCE_MATRIX.md](CLIENT_REFERENCE_MATRIX.md) for the five-client feature benchmark, current standalone implementation status, Minecraft 1.21.1 item compatibility notes, and remaining quality gates.

## 300-module roadmap

See [MODULE_CATALOG_300.md](MODULE_CATALOG_300.md) for the complete 300-entry target list and the five-client review standard. Planned entries are not counted as implemented until they pass the documented code and test gates.
