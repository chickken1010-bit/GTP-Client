# BảoPlusClient module registry audit

This is an evidence ledger, not a marketing checklist. Registration does not equal completion.

**Current registry size:** 149 modules.  
**First-party additions in this branch:** 76.  
**Registry policy:** dynamic list; no fixed upper module cap. Add distinct features only—never pad with duplicate behavior or inert toggles.  
**Build policy:** no Gradle/CI/package build is run unless the user explicitly requests it.

| Category | Module | Description | Evidence status |
|---|---|---|---|
| COMBAT | AutoTotem | Equip offhand totem with configurable delay | Inherited implementation; individual behavior audit pending |
| COMBAT | KillAura | Attack nearby living entities in range | Inherited implementation; individual behavior audit pending |
| COMBAT | TriggerBot | Attack the entity under the crosshair | Inherited implementation; individual behavior audit pending |
| COMBAT | AimAssist | Smoothly aim toward the nearest living target | Inherited implementation; individual behavior audit pending |
| COMBAT | AutoClicker | Repeat normal attacks at a configurable delay | Inherited implementation; individual behavior audit pending |
| COMBAT | Criticals | Attack during a legitimate falling window | Inherited implementation; individual behavior audit pending |
| COMBAT | Velocity | Reduce local horizontal knockback; server may correct it | Inherited implementation; individual behavior audit pending |
| COMBAT | AutoWeapon | Choose a sword or axe for the current target | Inherited implementation; individual behavior audit pending |
| COMBAT | AutoShield | Raise an offhand shield when a nearby target threatens you | Inherited implementation; individual behavior audit pending |
| PLAYER | AutoArmor | Automatic armor equip | Inherited implementation; individual behavior audit pending |
| PLAYER | AutoEat | Eat food automatically below configurable hunger | Inherited implementation; individual behavior audit pending |
| PLAYER | AutoRespawn | Respawn automatically after death | Inherited implementation; individual behavior audit pending |
| PLAYER | AutoReplenish | Refill depleted hotbar stacks | Inherited implementation; individual behavior audit pending |
| PLAYER | AntiHunger | Stop sprinting at critical hunger to conserve food | Inherited implementation; individual behavior audit pending |
| PLAYER | InventoryMove | Forward movement key states while screens are open | Inherited implementation; individual behavior audit pending |
| PLAYER | AutoMend | Use experience bottles to repair equipped Mending gear | Inherited implementation; individual behavior audit pending |
| PLAYER | ChestStealer | Quick-move items from supported open containers | Inherited implementation; individual behavior audit pending |
| PLAYER | AntiBlindness | Remove local blindness and darkness effects | Inherited implementation; individual behavior audit pending |
| MOVEMENT | AutoSprint | Sprint while moving forward | Inherited runtime logic with typed settings connected; build/runtime unverified |
| MOVEMENT | AutoJump | Jump while moving on ground | Inherited implementation; individual behavior audit pending |
| MOVEMENT | AutoWalk | Hold forward while enabled | Inherited implementation; individual behavior audit pending |
| MOVEMENT | AutoSwim | Jump periodically while swimming | Inherited implementation; individual behavior audit pending |
| MOVEMENT | AntiAFK | Small periodic yaw movement | Inherited implementation; individual behavior audit pending |
| MOVEMENT | Speed | Small client-side movement boost (server may correct) | Inherited implementation; individual behavior audit pending |
| MOVEMENT | AutoSneak | Hold sneak while enabled | Inherited implementation; individual behavior audit pending |
| MOVEMENT | Jesus | Local surface movement helper; server may correct it | Inherited implementation; individual behavior audit pending |
| MOVEMENT | ElytraFly | Adjust glide velocity while elytra flying | Inherited implementation; individual behavior audit pending |
| MOVEMENT | Flight | Use flight only when the server grants flight permission | Inherited implementation; individual behavior audit pending |
| MOVEMENT | NoFall | Local safe-fall attribute helper; server may override | Inherited implementation; individual behavior audit pending |
| MOVEMENT | Reach | Adjust local interaction attribute; server remains authoritative | Inherited implementation; individual behavior audit pending |
| MOVEMENT | Step | Adjust local step-height attribute | Inherited implementation; individual behavior audit pending |
| MOVEMENT | SafeWalk | Prevent walking off edges while grounded | Inherited implementation; individual behavior audit pending |
| MOVEMENT | Parkour | Auto-jump across a one-block gap while moving | Inherited implementation; individual behavior audit pending |
| MOVEMENT | Zoom | Hold the configured zoom key while this module is enabled | Inherited implementation; individual behavior audit pending |
| RENDER | Fullbright | Raise gamma while enabled | Inherited implementation; individual behavior audit pending |
| RENDER | NoWeather | Hide rain and thunder on the local client | Inherited implementation; individual behavior audit pending |
| RENDER | StorageESP | Highlight storage blocks in loaded chunks | Inherited implementation; individual behavior audit pending |
| RENDER | EntityESP | Highlight loaded entities | Inherited implementation; individual behavior audit pending |
| RENDER | Tracers | Draw lines to loaded entities | Inherited implementation; individual behavior audit pending |
| RENDER | NameTags | Show nearby player names and distance in HUD | Inherited implementation; individual behavior audit pending |
| RENDER | PlayerESP | Render loaded player models through blocks when enabled | Inherited implementation; individual behavior audit pending |
| RENDER | ItemOptimizer | Group nearby matching dropped stacks and skip duplicate item models | Inherited implementation; individual behavior audit pending |
| RENDER | NoRender | Suppress local particles and selected visual effects | Inherited implementation; individual behavior audit pending |
| RENDER | DynamicRenderDistance | Adapt client view distance to maintain a target FPS | Inherited implementation; individual behavior audit pending |
| RENDER | ItemESP | Highlight dropped item entities known to the client | Inherited implementation; individual behavior audit pending |
| RENDER | TargetESP | Highlight the entity under the crosshair | Inherited implementation; individual behavior audit pending |
| RENDER | BlockHighlight | Highlight the block under the crosshair | Inherited implementation; individual behavior audit pending |
| WORLD | BaseFinder | Scan loaded chunks for suspicious quartz builds and storage | Inherited implementation; individual behavior audit pending |
| WORLD | StashFinder | Flag loaded chunks with unusually dense storage blocks | Inherited implementation; individual behavior audit pending |
| WORLD | QuartzDetector | Flag loaded chunks with large quartz-build clusters | Inherited implementation; individual behavior audit pending |
| WORLD | PortalFinder | Mark portal blocks in loaded chunks | Inherited implementation; individual behavior audit pending |
| WORLD | NewChunks | Mark chunks first observed during this client session | Inherited implementation; individual behavior audit pending |
| WORLD | BurrowFinder | Highlight known burrow block positions under nearby players | Inherited implementation; individual behavior audit pending |
| WORLD | HoleESP | Find bedrock/obsidian 1x1 safe holes near the player | Inherited implementation; individual behavior audit pending |
| WORLD | ChunkBorders | Draw the boundaries of nearby loaded chunks | Inherited implementation; individual behavior audit pending |
| WORLD | Waypoints | Show saved waypoints in the current dimension | Inherited implementation; individual behavior audit pending |
| WORLD | BlockRadar | Scan nearby loaded blocks for a configurable target list | First-party implementation present; build/runtime unverified |
| AUTOMATION | AutoFish | Cast and reel a fishing rod automatically | Inherited implementation; individual behavior audit pending |
| AUTOMATION | AutoTool | Select fastest hotbar tool for targeted block | Inherited implementation; individual behavior audit pending |
| AUTOMATION | AutoReconnect | Reconnect to the last multiplayer server after disconnect | Inherited implementation; individual behavior audit pending |
| MISC | FastPlace | Repeat normal block-use input; server placement limits still apply | Inherited implementation; individual behavior audit pending |
| MISC | FastBreak | Repeat normal block-breaking progress input | Inherited implementation; individual behavior audit pending |
| MISC | Timer | Adjust local world tick rate; multiplayer servers may correct it | Inherited implementation; individual behavior audit pending |
| AUTOMATION | AutoGG | Send gg after common victory messages | Inherited implementation; individual behavior audit pending |
| UTILITY | ServerSafe | Suppress automation, movement modifiers and through-wall/scanner modules for strict multiplayer servers | Inherited implementation; individual behavior audit pending |
| UTILITY | InventoryLedger | Track item gains and losses in your own inventory | First-party implementation present; build/runtime unverified |
| HUD | FPS | Display frames per second | Inherited implementation; individual behavior audit pending |
| HUD | Ping | Display server latency | Inherited implementation; individual behavior audit pending |
| HUD | Coordinates | Display player coordinates | Inherited implementation; individual behavior audit pending |
| HUD | ArmorHUD | Display armor points | Inherited implementation; individual behavior audit pending |
| HUD | Keystrokes | Display pressed movement keys | Inherited implementation; individual behavior audit pending |
| HUD | Watermark | Display GTP Client watermark | Inherited implementation; individual behavior audit pending |
| HUD | PerformanceHUD | Display FPS, Java heap, view distance and Sodium status | Inherited implementation; individual behavior audit pending |
| HUD | DurabilityAlert | Show armor and held-item durability warnings | Inherited implementation; individual behavior audit pending |
| HUD | SessionStats | Show current player session time and play statistics | Inherited implementation; individual behavior audit pending |
| HUD | BiomeTracker | Display the current biome and optional player coordinates | First-party implementation present; build/runtime unverified |
| HUD | WorldClock | Display Minecraft day and in-game time | First-party implementation present; build/runtime unverified |
| HUD | LightLevelHUD | Display light level at the targeted block | First-party implementation present; build/runtime unverified |
| HUD | TargetInspector | Inspect the entity under the crosshair | First-party implementation present; build/runtime unverified |
| HUD | InventoryCapacity | Display free inventory slots | First-party implementation present; build/runtime unverified |
| HUD | FoodStats | Display hunger and saturation values | First-party implementation present; build/runtime unverified |
| HUD | WeatherHUD | Display current rain and thunder state | First-party implementation present; build/runtime unverified |
| HUD | PingTrend | Track recent server latency samples | First-party implementation present; build/runtime unverified |
| HUD | ServerSession | Display time elapsed in the current world session | First-party implementation present; build/runtime unverified |
| PLAYER | HealthAlert | Notify when player health falls below a threshold | First-party implementation present; build/runtime unverified |
| PLAYER | FoodAlert | Notify when hunger falls below a threshold | First-party implementation present; build/runtime unverified |
| PLAYER | InventoryFullAlert | Notify when inventory space is nearly exhausted | First-party implementation present; build/runtime unverified |
| HUD | TotemCounter | Display total totems in player inventory | First-party implementation present; build/runtime unverified |
| HUD | NearbyPlayerCount | Count other loaded players within a radius | First-party implementation present; build/runtime unverified |
| HUD | NearbyMobCount | Count loaded mobs within a radius | First-party implementation present; build/runtime unverified |
| UTILITY | PortalCoordinate | Convert current coordinates between Overworld and Nether scales | First-party implementation present; build/runtime unverified |
| HUD | WorldBorderHUD | Display distance to the world border | First-party implementation present; build/runtime unverified |
| HUD | FallDistanceHUD | Display current fall distance | First-party implementation present; build/runtime unverified |
| HUD | VelocityHUD | Display player velocity and horizontal speed | First-party implementation present; build/runtime unverified |
| HUD | BlockStateInspector | Inspect targeted block registry ID and state properties | First-party implementation present; build/runtime unverified |
| HUD | ContainerInfo | Display information about the open container screen | First-party implementation present; build/runtime unverified |
| HUD | BiomeHistory | Track the most recently visited biomes | First-party implementation present; build/runtime unverified |
| HUD | SpawnMarker | Display distance and coordinates to world spawn | First-party implementation present; build/runtime unverified |
| HUD | TimeSinceDamage | Display time since the last damage event | First-party implementation present; build/runtime unverified |
| HUD | DirectionHUD | Display compass direction and heading | First-party implementation present; build/runtime unverified |
| HUD | MovementModeHUD | Display current movement state | First-party implementation present; build/runtime unverified |
| HUD | VehicleInfoHUD | Display information about the ridden vehicle | First-party implementation present; build/runtime unverified |
| HUD | BlockFaceHUD | Display the face of the targeted block | First-party implementation present; build/runtime unverified |
| HUD | ItemCooldownHUD | Display attack cooldown and held item | First-party implementation present; build/runtime unverified |
| HUD | EntityCountHUD | Display total loaded entity count | First-party implementation present; build/runtime unverified |
| HUD | OffhandInfoHUD | Display offhand item and stack count | First-party implementation present; build/runtime unverified |
| WORLD | DeathMarker | Record and display the most recent death location | First-party implementation present; build/runtime unverified |
| HUD | FPSGraph | Plot recent client FPS samples | First-party implementation present; build/runtime unverified |
| HUD | ChunkEntityCount | Count entities in the player current chunk | First-party implementation present; build/runtime unverified |
| HUD | InventoryItemCounter | Count a selected item in player inventory | First-party implementation present; build/runtime unverified |
| HUD | ArmorSetHUD | Display durability for equipped armor pieces | First-party implementation present; build/runtime unverified |
| HUD | ModListHUD | Display number of loaded Fabric mods | First-party implementation present; build/runtime unverified |
| HUD | PerformanceAdvisor | Summarize FPS and memory pressure | First-party implementation present; build/runtime unverified |
| HUD | MemoryUsageHUD | Display JVM heap usage | First-party implementation present; build/runtime unverified |
| HUD | WaypointCompass | Point toward the nearest saved waypoint | First-party implementation present; build/runtime unverified |
| HUD | BlockReachHUD | Display distance to the targeted block | First-party implementation present; build/runtime unverified |
| HUD | ServerConnectionHUD | Display current server name and latency | First-party implementation present; build/runtime unverified |
| PLAYER | EffectExpiryAlert | Notify when active status effects are about to expire | First-party implementation present; build/runtime unverified |
| PLAYER | AirAlert | Notify when underwater air supply becomes low | First-party implementation present; build/runtime unverified |
| PLAYER | HighLatencyAlert | Notify when server latency exceeds a threshold | First-party implementation present; build/runtime unverified |
| PLAYER | WeatherAlert | Notify when rain or thunder conditions begin | First-party implementation present; build/runtime unverified |
| WORLD | RouteRecorder | Record a bounded local movement route for later review | First-party implementation present; build/runtime unverified |
| WORLD | ChunkVisitLog | Record explored chunk coordinates by dimension | First-party implementation present; build/runtime unverified |
| HUD | ProjectileRadar | Count nearby loaded projectiles and nearest distance | First-party implementation present; build/runtime unverified |
| HUD | DroppedItemScanner | Count nearby dropped item entities and stack totals | First-party implementation present; build/runtime unverified |
| PLAYER | ProjectileWarning | Warn when a nearby projectile is moving toward the player | First-party implementation present; build/runtime unverified |
| HUD | BlockBreakEstimator | Estimate break time for the targeted block | First-party implementation present; build/runtime unverified |
| HUD | ClientTickRateHUD | Display measured client tick rate | First-party implementation present; build/runtime unverified |
| PLAYER | PlayerProximityAlert | Notify when another loaded player enters a radius | First-party implementation present; build/runtime unverified |
| PLAYER | WorldBorderWarning | Notify when approaching the world border | First-party implementation present; build/runtime unverified |
| HUD | PotionTimer | Display active potion effects and remaining duration | First-party implementation present; build/runtime unverified |
| HUD | ChunkCoordinates | Display chunk, region and local block coordinates | First-party implementation present; build/runtime unverified |

## Completion criteria

A module is complete only when:
1. It has real behavior in a dedicated handler or identified shared service.
2. Its module-specific settings are validated, persisted and exposed in ClickGUI.
3. Enable/disable cleanup restores client state.
4. Dependencies and conflicts are declared.
5. Errors are isolated to the module and reported.
6. Static review and runtime verification are recorded separately.

## Current honest state

- 172 unique module registrations are present. This is a registry count, not a claim that every inherited feature has passed a new audit.
- First-party feature work includes BlockRadar (loaded-chunk scan), InventoryLedger (local inventory deltas), RouteRecorder (bounded movement CSV), ChunkVisitLog (explored chunk CSV), HUD telemetry, alerts and diagnostics.
- Typed settings, per-module keybinds, numeric sliders, text/selector editing, conditional visibility, nested-setting traversal, JSON profiles, draggable ClickGUI windows and a basic HUD group editor are present.
- Inherited entries still require individual behavior, cleanup and settings audits. Some first-party modules are source-complete but uncompiled and untested.
- The Exploit category remains reserved for safe, permission-respecting gameplay utilities; it is not filled with server-bypass features.

| HUD | ContainerLootSummary | Summarize items in open handler | First-party implementation in this branch; build/runtime unverified |
| HUD | HotbarSummaryHUD | Summarize hotbar occupancy and selected item | First-party implementation in this branch; build/runtime unverified |
| HUD | InventorySlotMap | Display hotbar occupancy map | First-party implementation in this branch; build/runtime unverified |
| HUD | SurfaceHeightHUD | Display surface height and player depth | First-party implementation in this branch; build/runtime unverified |
| HUD | BiomeTemperatureHUD | Display current biome temperature | First-party implementation in this branch; build/runtime unverified |

| HUD | BlockTargetHistory | Track recently inspected targeted blocks | First-party implementation in this branch; build/runtime unverified |
| HUD | EntityTargetHistory | Track recently inspected targeted entities | First-party implementation in this branch; build/runtime unverified |

| HUD | TargetMotionHUD | Display velocity of crosshair target | First-party implementation in this branch; build/runtime unverified |
| HUD | ServerPlayerCountHUD | Display server tab-list player count | First-party implementation in this branch; build/runtime unverified |

| HUD | TargetEquipmentHUD | Display equipment carried by crosshair target | First-party implementation in this branch; build/runtime unverified |
| HUD | TargetEffectHUD | Display active effects on crosshair target | First-party implementation in this branch; build/runtime unverified |

| MISC | ChatMentionAlert | Notify when incoming chat mentions local player | First-party implementation in this branch; build/runtime unverified |
| MISC | ChatKeywordAlert | Notify when incoming chat contains configured keyword | First-party implementation in this branch; build/runtime unverified |

| HUD | PlayerPoseHUD | Display local movement/stance state | First-party implementation in this branch; build/runtime unverified |
| HUD | WorldLightHUD | Display sky and block light | First-party implementation in this branch; build/runtime unverified |
| HUD | NearbyHostileCountHUD | Count hostile entities in range | First-party implementation in this branch; build/runtime unverified |
| HUD | NearbyPassiveCountHUD | Count passive entities in range | First-party implementation in this branch; build/runtime unverified |
\n\n## Verified correction — 2026-12-30\n- Registry count: 172 unique names, confirmed by parsing `ModuleManager` and the `ModuleSafetyPolicyTest` assertion. Earlier 132/149 counts in this file were stale and are superseded.\n- The module source directory contains 36 Java files, many of which are shared feature services rather than one class per module. Do not describe the registry as 172 independent implementations.\n- GitHub Actions run #652 for commit `026c5c8` passed the Gradle build, tests, standalone JAR verification and artifact upload.\n- Live Minecraft behavior, GUI appearance, PvP performance, Totem timing and Android/Zalith compatibility remain NOT TESTED.\n