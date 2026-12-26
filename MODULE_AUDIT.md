# BảoPlusClient module registry audit

This file is an evidence ledger, not a marketing checklist. A registered name is not automatically a completed feature.

**Current registry size:** 132 modules.  
**Target:** continue expanding without a fixed module cap.  
**Build policy:** no build or packaging is run unless the user explicitly requests it.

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
| MOVEMENT | AutoSprint | Sprint while moving forward | Runtime logic with typed settings connected; build/runtime unverified |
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
| WORLD | BlockRadar | Scan nearby loaded blocks for a configurable target list | New implementation in this branch; build/runtime unverified |
| AUTOMATION | AutoFish | Cast and reel a fishing rod automatically | Inherited implementation; individual behavior audit pending |
| AUTOMATION | AutoTool | Select fastest hotbar tool for targeted block | Inherited implementation; individual behavior audit pending |
| AUTOMATION | AutoReconnect | Reconnect to the last multiplayer server after disconnect | Inherited implementation; individual behavior audit pending |
| MISC | FastPlace | Repeat normal block-use input; server placement limits still apply | Inherited implementation; individual behavior audit pending |
| MISC | FastBreak | Repeat normal block-breaking progress input | Inherited implementation; individual behavior audit pending |
| MISC | Timer | Adjust local world tick rate; multiplayer servers may correct it | Inherited implementation; individual behavior audit pending |
| AUTOMATION | AutoGG | Send gg after common victory messages | Inherited implementation; individual behavior audit pending |
| UTILITY | ServerSafe | Suppress automation, movement modifiers and through-wall/scanner modules for strict multiplayer servers | Inherited implementation; individual behavior audit pending |
| HUD | FPS | Display frames per second | Inherited implementation; individual behavior audit pending |
| HUD | Ping | Display server latency | Inherited implementation; individual behavior audit pending |
| HUD | Coordinates | Display player coordinates | Inherited implementation; individual behavior audit pending |
| HUD | ArmorHUD | Display armor points | Inherited implementation; individual behavior audit pending |
| HUD | Keystrokes | Display pressed movement keys | Inherited implementation; individual behavior audit pending |
| HUD | Watermark | Display GTP Client watermark | Inherited implementation; individual behavior audit pending |
| HUD | PerformanceHUD | Display FPS, Java heap, view distance and Sodium status | Inherited implementation; individual behavior audit pending |
| HUD | DurabilityAlert | Show armor and held-item durability warnings | Inherited implementation; individual behavior audit pending |
| HUD | SessionStats | Show current player session time and play statistics | Inherited implementation; individual behavior audit pending |

## Completion rules

A module may be marked complete only after:
1. Its behavior is implemented in a dedicated handler or a clearly identified shared feature service.
2. Its settings are specific to the module, validated, persisted and exposed in the GUI.
3. Enable/disable cleanup restores changed client state.
4. Conflicts and dependencies are declared.
5. Errors are isolated to the failing module and surfaced to the user.
6. Static review and runtime verification are recorded separately.

## Current honest state

- 109 registrations are present in the source at this commit.
- BlockRadar and InventoryLedger are new first-party features that scans only already-loaded client chunks for a user-selected block set, stores bounded results, renders markers and reports match count.
- AutoSprint is the first migrated module using the typed setting API end-to-end.
- The other inherited entries have existing code paths, but have not yet all passed an individual audit. Do not describe all 74 as fully complete.
- The Exploit category is intentionally empty until a safe, genuinely useful and permission-respecting feature is implemented.

| UTILITY | InventoryLedger | Track item gains and losses in your own inventory | New implementation in this branch; build/runtime unverified |

| HUD | PotionTimer | Display active potion effects and remaining duration | New implementation in this branch; build/runtime unverified |
| HUD | ChunkCoordinates | Display chunk, region and local block coordinates | New implementation in this branch; build/runtime unverified |

| HUD | BiomeTracker | Display current biome and optional coordinates | New implementation in this branch; build/runtime unverified |
| HUD | WorldClock | Display world day and in-game time | New implementation in this branch; build/runtime unverified |
| HUD | LightLevelHUD | Display target block light level | New implementation in this branch; build/runtime unverified |
| HUD | TargetInspector | Inspect crosshair entity health and distance | New implementation in this branch; build/runtime unverified |
| HUD | InventoryCapacity | Display free inventory slots | New implementation in this branch; build/runtime unverified |
| HUD | FoodStats | Display hunger and saturation | New implementation in this branch; build/runtime unverified |
| HUD | WeatherHUD | Display rain and thunder state | New implementation in this branch; build/runtime unverified |
| HUD | PingTrend | Track recent latency samples | New implementation in this branch; build/runtime unverified |
| HUD | ServerSession | Display elapsed time in current world | New implementation in this branch; build/runtime unverified |

| PLAYER | HealthAlert | Notify when health falls below threshold | New implementation in this branch; build/runtime unverified |
| PLAYER | FoodAlert | Notify when hunger falls below threshold | New implementation in this branch; build/runtime unverified |
| PLAYER | InventoryFullAlert | Notify when inventory space is nearly exhausted | New implementation in this branch; build/runtime unverified |
| HUD | TotemCounter | Count totems in inventory | New implementation in this branch; build/runtime unverified |
| HUD | NearbyPlayerCount | Count nearby loaded players | New implementation in this branch; build/runtime unverified |
| HUD | NearbyMobCount | Count nearby loaded mobs | New implementation in this branch; build/runtime unverified |
| UTILITY | PortalCoordinate | Convert coordinates between Overworld and Nether scales | New implementation in this branch; build/runtime unverified |
| HUD | WorldBorderHUD | Display distance to world border | New implementation in this branch; build/runtime unverified |
| HUD | FallDistanceHUD | Display current fall distance | New implementation in this branch; build/runtime unverified |
| HUD | VelocityHUD | Display velocity and horizontal speed | New implementation in this branch; build/runtime unverified |
| HUD | BlockStateInspector | Inspect targeted block state | New implementation in this branch; build/runtime unverified |
| HUD | ContainerInfo | Display open container metadata | New implementation in this branch; build/runtime unverified |
| HUD | BiomeHistory | Track recently visited biomes | New implementation in this branch; build/runtime unverified |
| HUD | SpawnMarker | Display distance to world spawn | New implementation in this branch; build/runtime unverified |
| HUD | TimeSinceDamage | Display time since last damage | New implementation in this branch; build/runtime unverified |

| HUD | DirectionHUD | Display compass direction and heading | New implementation in this branch; build/runtime unverified |
| HUD | MovementModeHUD | Display current movement state | New implementation in this branch; build/runtime unverified |
| HUD | VehicleInfoHUD | Display information about the ridden vehicle | New implementation in this branch; build/runtime unverified |
| HUD | BlockFaceHUD | Display the face of the targeted block | New implementation in this branch; build/runtime unverified |
| HUD | ItemCooldownHUD | Display attack cooldown and held item | New implementation in this branch; build/runtime unverified |
| HUD | EntityCountHUD | Display total loaded entity count | New implementation in this branch; build/runtime unverified |
| HUD | OffhandInfoHUD | Display offhand item and stack count | New implementation in this branch; build/runtime unverified |
| WORLD | DeathMarker | Record and display the most recent death location | New implementation in this branch; build/runtime unverified |

| HUD | FPSGraph | Plot recent client FPS samples | New implementation in this branch; build/runtime unverified |
| HUD | ChunkEntityCount | Count entities in current chunk | New implementation in this branch; build/runtime unverified |
| HUD | InventoryItemCounter | Count a selected item | New implementation in this branch; build/runtime unverified |
| HUD | ArmorSetHUD | Display equipped armor durability | New implementation in this branch; build/runtime unverified |
| HUD | ModListHUD | Display loaded Fabric mod count | New implementation in this branch; build/runtime unverified |
| HUD | PerformanceAdvisor | Summarize FPS and memory pressure | New implementation in this branch; build/runtime unverified |
| HUD | MemoryUsageHUD | Display JVM heap usage | New implementation in this branch; build/runtime unverified |
| PLAYER | WorldBorderWarning | Notify when approaching world border | New implementation in this branch; build/runtime unverified |

| HUD | WaypointCompass | Point toward nearest saved waypoint | New implementation in this branch; build/runtime unverified |
| HUD | BlockReachHUD | Display distance to targeted block | New implementation in this branch; build/runtime unverified |
| HUD | ServerConnectionHUD | Display server name and latency | New implementation in this branch; build/runtime unverified |
| PLAYER | EffectExpiryAlert | Notify before active effects expire | New implementation in this branch; build/runtime unverified |

| PLAYER | AirAlert | Notify when underwater air is low | New implementation in this branch; build/runtime unverified |
| PLAYER | HighLatencyAlert | Notify when latency exceeds threshold | New implementation in this branch; build/runtime unverified |
| PLAYER | WeatherAlert | Notify when rain or thunder begins | New implementation in this branch; build/runtime unverified |

| WORLD | RouteRecorder | Record bounded local movement route and export CSV | New implementation in this branch; build/runtime unverified |

| HUD | ProjectileRadar | Count nearby projectiles and nearest distance | New implementation in this branch; build/runtime unverified |
| HUD | DroppedItemScanner | Count nearby dropped items | New implementation in this branch; build/runtime unverified |
| PLAYER | ProjectileWarning | Warn about incoming projectiles | New implementation in this branch; build/runtime unverified |

| HUD | BlockBreakEstimator | Estimate targeted block break time | New implementation in this branch; build/runtime unverified |
| HUD | ClientTickRateHUD | Display measured client tick rate | New implementation in this branch; build/runtime unverified |
| PLAYER | PlayerProximityAlert | Notify when another player enters a radius | New implementation in this branch; build/runtime unverified |

| WORLD | ChunkVisitLog | Record unique explored chunks per dimension and export CSV | New implementation in this branch; build/runtime unverified |
