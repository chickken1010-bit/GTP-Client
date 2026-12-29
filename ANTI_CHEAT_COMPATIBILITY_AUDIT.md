# Anti-cheat compatibility and module risk audit

**Scope:** source-level review of the existing standalone BảoPlusClient branch `baoplusclient-150-ui` for Minecraft Java 1.21.1. This is a compatibility/safety audit, not an anti-cheat bypass project.

## Important boundary

No client can honestly guarantee that it "passes every anti-cheat". Server plugins, client-side anti-cheat, server rules, versions and configuration differ. This audit does not attempt to hide cheats, spoof packets, defeat checks, or tune combat/movement automation to avoid detection. It classifies features by gameplay impact and applies a conservative safe mode. For multiplayer, use only features explicitly permitted by that server.

## Main findings

1. The old `ServerSafe` implementation used a hand-maintained denylist. Newly added ESP/scanner modules were absent from it, so some newer features could remain active in ServerSafe mode.
2. A denylist is unsafe as the catalogue grows: an unlisted future module silently becomes allowed.
3. Combat automation, movement modifiers, interaction automation and hidden-information overlays have materially different risk profiles from passive HUD telemetry.
4. Registry presence is not implementation proof. Of the 200 registered names, only 40 of the 150 proposed additions are known to have dedicated runtime code; 10 waypoint entries are registry-only, and inherited modules still require individual behavior verification.
5. No Minecraft runtime test against a real server or anti-cheat was performed.

## Remediation applied

`ModuleManager` now uses a **default-deny allowlist** while `ServerSafe` is enabled:
- Allowed: an explicit allowlist of passive local telemetry HUDs (FPS, coordinates, armor, local inventory/status, performance and similar), plus `InventoryLedger`, `ChatMentionAlert`, `ChatKeywordAlert`, and `ServerSafe` itself. Target equipment/effects, nearby-player/entity radar and other target/entity intelligence HUDs are excluded.
- Blocked: every other category/module by default, including all combat, movement, player automation, render ESP/X-ray, world scanners, exploit, misc and automation features.
- Enabling ServerSafe actively disables currently enabled modules outside the allowlist through their lifecycle transition, then saves configuration. They do not silently resume when ServerSafe is later disabled.
- Attempting to enable a blocked module while ServerSafe is active is rejected with an explanatory message.
- New modules are blocked automatically unless explicitly reviewed and added to the allowlist. HUD category membership alone no longer grants permission.

This is a conservative compatibility mode, not a claim that allowed HUD features are approved by every server. The allowlist is intentionally narrower than the HUD category.

## Existing module risk matrix

| Category | Existing modules | Assessment |
|---|---|---|
| COMBAT | `AutoTotem`, `KillAura`, `TriggerBot`, `AimAssist`, `AutoClicker`, `Criticals`, `Velocity`, `AutoWeapon`, `AutoShield` | HIGH — attack automation, target selection, aim/velocity manipulation. Disabled in ServerSafe. |
| PLAYER | `AutoArmor`, `AutoEat`, `AutoRespawn`, `AutoReplenish`, `AntiHunger`, `InventoryMove`, `AutoMend`, `ChestStealer`, `AntiBlindness`, `HealthAlert`, `FoodAlert`, `InventoryFullAlert`, `EffectExpiryAlert`, `AirAlert`, `HighLatencyAlert`, `WeatherAlert`, `ProjectileWarning`, `PlayerProximityAlert`, `WorldBorderWarning`, `WaypointArrivalAlert` | MIXED/HIGH — inventory actions and gameplay automation; conservative default deny. |
| MOVEMENT | `AutoSprint`, `AutoJump`, `AutoWalk`, `AutoSwim`, `AntiAFK`, `Speed`, `AutoSneak`, `Jesus`, `ElytraFly`, `Flight`, `NoFall`, `Reach`, `Step`, `SafeWalk`, `Parkour`, `Zoom` | HIGH — movement/attribute/tick changes can violate movement checks. Disabled in ServerSafe. |
| RENDER | `Fullbright`, `NoWeather`, `StorageESP`, `EntityESP`, `Tracers`, `NameTags`, `PlayerESP`, `ItemOptimizer`, `NoRender`, `DynamicRenderDistance`, `ItemESP`, `TargetESP`, `BlockHighlight`, `BlockESP`, `OreESP`, `SpawnerESP`, `PortalESP`, `BedrockESP`, `ObsidianESP`, `RedstoneESP`, `ChestESP`, `ShulkerESP`, `MobESP`, `HostileESP`, `PassiveESP`, `AnimalESP`, `VillagerESP`, `ProjectileESP`, `VehicleESP`, `BoatESP`, `MinecartESP`, `DroppedItemESP`, `WorldOverlay`, `ChunkHeatmap`, `ChunkAgeMap`, `ChunkEntityHeatmap`, `ChunkBlockHeatmap`, `ChunkClaimOverlay`, `RegionFileOverlay`, `BiomeOverlay`, `HeightmapOverlay`, `WaypointBeam` | POLICY-SENSITIVE — local render-only features may still provide x-ray/ESP information advantages. Disabled in ServerSafe. |
| WORLD | `BaseFinder`, `StashFinder`, `QuartzDetector`, `PortalFinder`, `NewChunks`, `BurrowFinder`, `HoleESP`, `ChunkBorders`, `Waypoints`, `BlockRadar`, `DeathMarker`, `RouteRecorder`, `ChunkVisitLog`, `OreDensityAnalyzer`, `AncientDebrisFinder`, `DiamondVeinFinder`, `SpawnerFinder`, `TrialChamberFinder`, `VaultFinder`, `ChestClusterFinder`, `ShulkerClusterFinder`, `BarrelClusterFinder`, `HopperClusterFinder`, `FurnaceClusterFinder`, `WaypointDimensionFilter`, `WaypointColorTags`, `WaypointRoutePlanner`, `WaypointFolder`, `WaypointSearch` | POLICY-SENSITIVE — scanners/ESP reveal information beyond ordinary observation; disabled in ServerSafe. |
| AUTOMATION | `AutoFish`, `AutoTool`, `AutoReconnect`, `AutoGG` | HIGH — repeated actions, reconnects and automated chat/interaction. Disabled in ServerSafe. |
| MISC | `FastPlace`, `FastBreak`, `Timer`, `ChatMentionAlert`, `ChatKeywordAlert` | MIXED — chat notifications are allowed by explicit exception; action automation remains blocked. |
| UTILITY | `ServerSafe`, `InventoryLedger`, `PortalCoordinate`, `WorldSeedNotes`, `WaypointExport`, `WaypointImport` | MIXED — InventoryLedger is local-only; ServerSafe controls the allowlist. |
| HUD | `FPS`, `Ping`, `Coordinates`, `ArmorHUD`, `Keystrokes`, `Watermark`, `PerformanceHUD`, `DurabilityAlert`, `SessionStats`, `BiomeTracker`, `WorldClock`, `LightLevelHUD`, `TargetInspector`, `InventoryCapacity`, `FoodStats`, `WeatherHUD`, `PingTrend`, `ServerSession`, `TotemCounter`, `NearbyPlayerCount`, `NearbyMobCount`, `WorldBorderHUD`, `FallDistanceHUD`, `VelocityHUD`, `BlockStateInspector`, `ContainerInfo`, `BiomeHistory`, `SpawnMarker`, `TimeSinceDamage`, `DirectionHUD`, `MovementModeHUD`, `VehicleInfoHUD`, `BlockFaceHUD`, `ItemCooldownHUD`, `EntityCountHUD`, `OffhandInfoHUD`, `FPSGraph`, `ChunkEntityCount`, `InventoryItemCounter`, `ArmorSetHUD`, `ModListHUD`, `PerformanceAdvisor`, `MemoryUsageHUD`, `WaypointCompass`, `BlockReachHUD`, `ServerConnectionHUD`, `ContainerLootSummary`, `HotbarSummaryHUD`, `InventorySlotMap`, `SurfaceHeightHUD`, `BiomeTemperatureHUD`, `BlockTargetHistory`, `EntityTargetHistory`, `TargetMotionHUD`, `ServerPlayerCountHUD`, `TargetEquipmentHUD`, `TargetEffectHUD`, `PlayerPoseHUD`, `WorldLightHUD`, `NearbyHostileCountHUD`, `NearbyPassiveCountHUD`, `ProjectileRadar`, `DroppedItemScanner`, `BlockBreakEstimator`, `ClientTickRateHUD`, `PotionTimer`, `ChunkCoordinates`, `RealTimeHUD`, `WaypointDistanceHUD` | LOWER NETWORK IMPACT — local telemetry and displays only; still subject to server policy. |

## High-risk behavior groups

### Combat and aim
`KillAura`, `TriggerBot`, `AimAssist`, `AutoClicker`, `Criticals`, `Velocity`, `AutoWeapon`, `AutoShield`, `AutoTotem`.

Automated target selection, attacks, aim changes, attack timing or knockback modification can produce behavior that server-side combat checks evaluate. No attempt is made to tune these to evade checks.

### Movement and physics
`Speed`, `Jesus`, `ElytraFly`, `Flight`, `NoFall`, `Reach`, `Step`, `Parkour`, `AutoJump`, `AutoWalk`, `AutoSwim`, `AntiAFK`, `Timer`, `SafeWalk`.

Movement, reach, tick-rate or state changes can diverge from server-authoritative physics and trigger corrections or rules enforcement. ServerSafe blocks all movement-category modules.

### Interaction and inventory automation
`FastPlace`, `FastBreak`, `ChestStealer`, `AutoMend`, `AutoReplenish`, `AutoArmor`, `AutoEat`, `AutoFish`, `AutoTool`, `AutoReconnect`.

Automated or unusually frequent inventory, block, fishing and reconnect actions can violate server rules or action-rate checks. ServerSafe blocks these categories.

### Hidden-information visuals and scanners
`PlayerESP`, `StorageESP`, `EntityESP`, `Tracers`, `ItemESP`, `TargetESP`, `BaseFinder`, `StashFinder`, `QuartzDetector`, `PortalFinder`, `NewChunks`, `BurrowFinder`, `HoleESP`, `BlockRadar`, `OreDensityAnalyzer`, `AncientDebrisFinder`, `DiamondVeinFinder`, `SpawnerFinder`, `TrialChamberFinder`, `VaultFinder`, `BlockESP`, `OreESP`, `SpawnerESP`, `PortalESP`, `BedrockESP`, `ObsidianESP`, `RedstoneESP`, `ChestESP`, `ShulkerESP`, `MobESP`, `HostileESP`, `PassiveESP`, `AnimalESP`, `VillagerESP`, `ProjectileESP`, `VehicleESP`, `BoatESP`, `MinecartESP`, `DroppedItemESP`, `WorldOverlay`, `ChunkHeatmap`, `ChunkAgeMap`, `ChunkEntityHeatmap`, `ChunkBlockHeatmap`, `ChunkClaimOverlay`, `RegionFileOverlay`, `BiomeOverlay`, `HeightmapOverlay`.

These are primarily client-side render/scan features, so they may not create obvious server packet anomalies; however, they can reveal hidden or non-obvious information and may violate server rules or client-side anti-cheat policy. They are disabled in ServerSafe rather than treated as "undetectable".

## Additional code-quality fixes in this pass

- `Flight` now remembers and restores the player's original flying state instead of always forcing flying=false on disable.
- `NoWeather` now remembers and restores rain/thunder gradients on disable and world change; stale state is also cleared when the player/world context disappears.
- `Fullbright`, `Timer`, modified player attributes (NoFall/Reach/Step), and weather state are restored or safely cleared on disconnect/world transition; player attributes are tied to the player instance so respawn does not apply stale originals to a new entity.
- `InventoryMove` and `AutoWalk` now restore the key states they replaced. Cleanup also runs when player/world context disappears.
- `AutoEat`, `AutoMend`, `AutoWeapon` and `AutoTool` now coordinate hotbar selection so they do not overwrite each other's temporary slot changes. Original hotbar state is restored when automation stops, and saved player references are cleaned up on disconnect/world loss.
- `ChestStealer` now requires a vanilla `GenericContainerScreenHandler` in addition to a matching handled screen title, avoiding accidental quick-move clicks in unrelated custom screens.
- `SafeWalk` now retains the original sneak state and restores it when the edge condition clears or the module is disabled; this avoids conflicting with AutoSneak. Zoom FOV is restored during disconnect cleanup.
- These are lifecycle/state-correctness fixes, not anti-cheat evasion.

## Remaining audit/test requirements

- Audit every module's real handler, settings, lifecycle and cleanup; a registered name is not evidence of behavior.
- Confirm all module disable/world-change/disconnect paths restore modified client state (gamma, tick rate, movement attributes, key states, FOV, selected hotbar slot and any other mutated state). The primary hotbar slot paths for AutoEat/AutoMend/AutoWeapon/AutoTool now have explicit restoration, but simultaneous state interactions still require in-game testing.
- Inventory automation must stop outside the player's own inventory and must not issue repeated clicks against external container handlers.
- Scanners must stay bounded and inspect only client-loaded chunks; overlays must restore render state and cap per-frame work.
- Validate settings at read/use sites and ensure null player/world, respawn and dimension changes clear stale state.
- Test only on a private test server configured by its owner. Record server, anti-cheat name/version/config and exact allowed feature set. Never infer universal compatibility from one server.

## Verification status

- ServerSafe hardening commit: `10e72c3aca2b64c8ca65a4d6661d32505b87ce96`.
- State restoration commit: `9167f5e0c0c004565a690d9b61c4946b782ab1b9`.
- Module registrations parsed from source: 200.
- CI run #610 succeeded for commit `168abf46f9a991fff9aa57736774648d684c5f4b` (source cleanup through inventory slot restoration and GUI mascot integration).
- CI run #611 succeeded for commit `ae22fdafac71dbb971cdc357552d5d93e64a59d9` (portrait canvas centering).
- CI runs #612 and #613 were triggered for the regression test and JAR-verification workflow changes; their final results must be checked before declaring the latest branch green.
- `ModuleSafetyPolicyTest` adds regression checks for 200 unique registry names and the ServerSafe default-deny allowlist.
- In-game runtime validation is pending.
- No real anti-cheat server test has been performed.


## 2026-12-30 — ClickGUI settings interaction audit

- Finding: module detail cards rendered typed settings but provided no input path, so the displayed settings were read-only despite the underlying `ModuleSetting.cycle` API.
- Fix: left-click a setting row to advance its typed value; right-click to reverse it. The detail panel header toggles the selected module; ESC returns to the grid. Each edit persists through `ConfigManager.save()`.
- Commit: `0c0f1018fdec2db14bccd83f2db33fc0939c88de`.
- CI run #616 is queued at the time of this entry; do not call this patch build-verified until the run completes successfully.
- Free-form STRING/TEXT_AREA settings still need a dedicated text editor; cycling is intentionally a no-op for those kinds.


## 2026-12-30 — quality-first GUI and module curation

### User feedback and decision
- User rated AutoTotem 6/10 and described the rest of the module set as too low quality. Direction changed: stop adding modules; prioritize a smaller dependable core and the GUI reference.
- The main GUI now defaults to a curated 21-module set instead of exposing all 200 registrations at once. Experimental/untested/catalog entries remain accessible through the search prefix `all:`; this is a presentation filter, not a claim that the curated modules are all fully certified.
- Curated set: AutoTotem, AutoArmor, AutoEat, AutoRespawn, InventoryMove, AutoSprint, SafeWalk, Zoom, Fullbright, NoWeather, FPS, Ping, Coordinates, ArmorHUD, Keystrokes, Watermark, PerformanceHUD, DurabilityAlert, SessionStats, Waypoints and BlockHighlight.

### GUI redesign
- Replaced the previous tile-card dashboard with compact translucent category columns, small on/off indicators, dense rows, per-category scrolling, horizontal category scrolling, search and right-click settings.
- World remains visible behind the GUI through a dark translucent overlay, matching the supplied classic-client screenshot more closely.
- Added an offline bundled anime portrait in a right-side companion rail. Image is an original generated anime illustration, resized to 96×171 JPEG and bundled as base64 resource; the client does not fetch images from the network.
- Texture is decoded once into NativeImage and registered as a dynamic Minecraft texture. If decoding fails, a text fallback panel is rendered.
- Build workflow now checks for AnimePortraitRenderer and the bundled texture resource in the final JAR.

### Changed files
- `GridGuiScreen.java`: full compact-column layout and curated default list.
- `ModuleManager.java`: explicit 21-module curated display set; `all:` reveals the full catalogue.
- `AnimePortraitRenderer.java`: offline image decoding and dynamic texture registration.
- `src/main/resources/assets/baoplusclient/textures/gui/luna.jpg.b64`: bundled portrait asset.
- `.github/workflows/build.yml`: verify portrait renderer and image resource are packaged.

### Commits
- `ffaf068821e5ee0dfa3b342e37f18441307ae830` — bundle compact anime portrait data.
- `5b6a98bebfa9a92987e5b0c5f9d07e25441eb1ce` — offline portrait texture renderer.
- `2fb4981238022f1d85ed50dd3ec1cfbba14c05f5` — replace tile cards with classic translucent multi-column GUI.
- `f3aaa7c349d5fa9db79916f4ebbd71a1f103f0df` — fix settings scroll calculation and key routing.
- `6d7fea5742b16d053fec82d7b37e7b1d25f76591` — curated 21-module default list; full catalogue remains available with `all:`.
- `bc3b4e965241533f0f0813997f8063fb7b782ab5` — apply curated filter and only display non-empty category columns.
- `60ad61ccad820ca7643b5ff49505442896df921a` — CI verifier requires portrait class and bundled image resource.

### Validation status
- CI run #634 is currently in progress for commit `60ad61ccad820ca7643b5ff49505442896df921a`. Build and artifact status must be recorded after completion.
- Source/API choices checked against Yarn 1.21.1 documentation: NativeImage.read(InputStream), NativeImageBackedTexture(NativeImage), TextureManager.registerDynamicTexture, and DrawContext.drawTexture.
- No in-game launch or screenshot comparison has yet been performed. GUI visual fidelity and module quality still need user testing; the 21-module curated list is a starting surface, not a quality certification.
