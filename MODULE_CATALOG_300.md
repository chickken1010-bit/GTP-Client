# BảoPlusClient — danh mục mục tiêu 300 module (Minecraft 1.21.1)

**Cách đếm hiện tại:** 172 module đang hoạt động trong registry. 28 mục trùng lặp hoặc chỉ đăng ký tên đã được loại khỏi client và đánh dấu RETIRED bên dưới. REGISTERED chỉ xác nhận có tên trong registry; không chứng minh có handler runtime. Mục PLANNED vẫn chưa được thêm.

## Năm client tham chiếu bắt buộc

Mỗi client có cột độc lập trong bảng. `PENDING` nghĩa là chưa có đối chiếu đã xác minh; sau khi review phải thay bằng tên module tương đương kèm path/link nguồn, hoặc `N/A` nếu client đó không có module tương ứng. Không ép các client có tên module giống nhau và không bịa feature parity.

Mỗi module phải được review qua đủ năm nguồn: **Meteor Client, Wurst, LiquidBounce, BleachHack, ThunderHack Recode**. Đây là năm góc benchmark, không có nghĩa cả năm đều có module trùng tên. Khi nghiên cứu từng module phải ghi module tương đương và đường dẫn nguồn của từng client, hoặc `N/A` nếu không có; tuyệt đối không bịa feature parity. ThunderHack Recode đã archived nên chỉ dùng làm tham khảo lịch sử.

## A. 150 module đã đăng ký trong standalone

REGISTERED chỉ xác nhận tên xuất hiện trong `ModuleManager`; không chứng minh mỗi module đã có handler riêng, settings sâu hoặc test runtime.

| # | Module | Status | Meteor Client | Wurst | LiquidBounce | BleachHack | ThunderHack Recode |
|---:|---|---|---|---|---|---|---|
| 1 | `AutoTotem` | REGISTERED | PENDING | PENDING | PENDING | PENDING | PENDING |
| 2 | `KillAura` | REGISTERED | PENDING | PENDING | PENDING | PENDING | PENDING |
| 3 | `TriggerBot` | REGISTERED | PENDING | PENDING | PENDING | PENDING | PENDING |
| 4 | `AimAssist` | REGISTERED | PENDING | PENDING | PENDING | PENDING | PENDING |
| 5 | `AutoClicker` | REGISTERED | PENDING | PENDING | PENDING | PENDING | PENDING |
| 6 | `Criticals` | REGISTERED | PENDING | PENDING | PENDING | PENDING | PENDING |
| 7 | `Velocity` | REGISTERED | PENDING | PENDING | PENDING | PENDING | PENDING |
| 8 | `AutoWeapon` | REGISTERED | PENDING | PENDING | PENDING | PENDING | PENDING |
| 9 | `AutoShield` | REGISTERED | PENDING | PENDING | PENDING | PENDING | PENDING |
| 10 | `AutoArmor` | REGISTERED | PENDING | PENDING | PENDING | PENDING | PENDING |
| 11 | `AutoEat` | REGISTERED | PENDING | PENDING | PENDING | PENDING | PENDING |
| 12 | `AutoRespawn` | REGISTERED | PENDING | PENDING | PENDING | PENDING | PENDING |
| 13 | `AutoReplenish` | REGISTERED | PENDING | PENDING | PENDING | PENDING | PENDING |
| 14 | `AntiHunger` | REGISTERED | PENDING | PENDING | PENDING | PENDING | PENDING |
| 15 | `InventoryMove` | REGISTERED | PENDING | PENDING | PENDING | PENDING | PENDING |
| 16 | `AutoMend` | REGISTERED | PENDING | PENDING | PENDING | PENDING | PENDING |
| 17 | `ChestStealer` | REGISTERED | PENDING | PENDING | PENDING | PENDING | PENDING |
| 18 | `AntiBlindness` | REGISTERED | PENDING | PENDING | PENDING | PENDING | PENDING |
| 19 | `AutoSprint` | REGISTERED | PENDING | PENDING | PENDING | PENDING | PENDING |
| 20 | `AutoJump` | REGISTERED | PENDING | PENDING | PENDING | PENDING | PENDING |
| 21 | `AutoWalk` | REGISTERED | PENDING | PENDING | PENDING | PENDING | PENDING |
| 22 | `AutoSwim` | REGISTERED | PENDING | PENDING | PENDING | PENDING | PENDING |
| 23 | `AntiAFK` | REGISTERED | PENDING | PENDING | PENDING | PENDING | PENDING |
| 24 | `Speed` | REGISTERED | PENDING | PENDING | PENDING | PENDING | PENDING |
| 25 | `AutoSneak` | REGISTERED | PENDING | PENDING | PENDING | PENDING | PENDING |
| 26 | `Jesus` | REGISTERED | PENDING | PENDING | PENDING | PENDING | PENDING |
| 27 | `ElytraFly` | REGISTERED | PENDING | PENDING | PENDING | PENDING | PENDING |
| 28 | `Flight` | REGISTERED | PENDING | PENDING | PENDING | PENDING | PENDING |
| 29 | `NoFall` | REGISTERED | PENDING | PENDING | PENDING | PENDING | PENDING |
| 30 | `Reach` | REGISTERED | PENDING | PENDING | PENDING | PENDING | PENDING |
| 31 | `Step` | REGISTERED | PENDING | PENDING | PENDING | PENDING | PENDING |
| 32 | `SafeWalk` | REGISTERED | PENDING | PENDING | PENDING | PENDING | PENDING |
| 33 | `Parkour` | REGISTERED | PENDING | PENDING | PENDING | PENDING | PENDING |
| 34 | `Zoom` | REGISTERED | PENDING | PENDING | PENDING | PENDING | PENDING |
| 35 | `Fullbright` | REGISTERED | PENDING | PENDING | PENDING | PENDING | PENDING |
| 36 | `NoWeather` | REGISTERED | PENDING | PENDING | PENDING | PENDING | PENDING |
| 37 | `StorageESP` | REGISTERED | PENDING | PENDING | PENDING | PENDING | PENDING |
| 38 | `EntityESP` | REGISTERED | PENDING | PENDING | PENDING | PENDING | PENDING |
| 39 | `Tracers` | RETIRED — no connected runtime handler | PENDING | PENDING | PENDING | PENDING | PENDING |
| 40 | `NameTags` | REGISTERED | PENDING | PENDING | PENDING | PENDING | PENDING |
| 41 | `PlayerESP` | REGISTERED | PENDING | PENDING | PENDING | PENDING | PENDING |
| 42 | `ItemOptimizer` | REGISTERED | PENDING | PENDING | PENDING | PENDING | PENDING |
| 43 | `NoRender` | REGISTERED | PENDING | PENDING | PENDING | PENDING | PENDING |
| 44 | `DynamicRenderDistance` | REGISTERED | PENDING | PENDING | PENDING | PENDING | PENDING |
| 45 | `ItemESP` | RETIRED — no connected runtime handler | PENDING | PENDING | PENDING | PENDING | PENDING |
| 46 | `TargetESP` | RETIRED — no connected runtime handler | PENDING | PENDING | PENDING | PENDING | PENDING |
| 47 | `BlockHighlight` | RETIRED — no connected runtime handler | PENDING | PENDING | PENDING | PENDING | PENDING |
| 48 | `BaseFinder` | REGISTERED | PENDING | PENDING | PENDING | PENDING | PENDING |
| 49 | `StashFinder` | REGISTERED | PENDING | PENDING | PENDING | PENDING | PENDING |
| 50 | `QuartzDetector` | REGISTERED | PENDING | PENDING | PENDING | PENDING | PENDING |
| 51 | `PortalFinder` | REGISTERED | PENDING | PENDING | PENDING | PENDING | PENDING |
| 52 | `NewChunks` | REGISTERED | PENDING | PENDING | PENDING | PENDING | PENDING |
| 53 | `BurrowFinder` | RETIRED — no connected runtime handler | PENDING | PENDING | PENDING | PENDING | PENDING |
| 54 | `HoleESP` | REGISTERED | PENDING | PENDING | PENDING | PENDING | PENDING |
| 55 | `ChunkBorders` | RETIRED — no connected runtime handler | PENDING | PENDING | PENDING | PENDING | PENDING |
| 56 | `Waypoints` | RETIRED — no connected runtime handler | PENDING | PENDING | PENDING | PENDING | PENDING |
| 57 | `BlockRadar` | REGISTERED | PENDING | PENDING | PENDING | PENDING | PENDING |
| 58 | `AutoFish` | REGISTERED | PENDING | PENDING | PENDING | PENDING | PENDING |
| 59 | `AutoTool` | REGISTERED | PENDING | PENDING | PENDING | PENDING | PENDING |
| 60 | `AutoReconnect` | REGISTERED | PENDING | PENDING | PENDING | PENDING | PENDING |
| 61 | `FastPlace` | REGISTERED | PENDING | PENDING | PENDING | PENDING | PENDING |
| 62 | `FastBreak` | REGISTERED | PENDING | PENDING | PENDING | PENDING | PENDING |
| 63 | `Timer` | REGISTERED | PENDING | PENDING | PENDING | PENDING | PENDING |
| 64 | `AutoGG` | REGISTERED | PENDING | PENDING | PENDING | PENDING | PENDING |
| 65 | `ServerSafe` | REGISTERED | PENDING | PENDING | PENDING | PENDING | PENDING |
| 66 | `InventoryLedger` | REGISTERED | PENDING | PENDING | PENDING | PENDING | PENDING |
| 67 | `FPS` | REGISTERED | PENDING | PENDING | PENDING | PENDING | PENDING |
| 68 | `Ping` | REGISTERED | PENDING | PENDING | PENDING | PENDING | PENDING |
| 69 | `Coordinates` | REGISTERED | PENDING | PENDING | PENDING | PENDING | PENDING |
| 70 | `ArmorHUD` | REGISTERED | PENDING | PENDING | PENDING | PENDING | PENDING |
| 71 | `Keystrokes` | REGISTERED | PENDING | PENDING | PENDING | PENDING | PENDING |
| 72 | `Watermark` | REGISTERED | PENDING | PENDING | PENDING | PENDING | PENDING |
| 73 | `PerformanceHUD` | REGISTERED | PENDING | PENDING | PENDING | PENDING | PENDING |
| 74 | `DurabilityAlert` | REGISTERED | PENDING | PENDING | PENDING | PENDING | PENDING |
| 75 | `SessionStats` | REGISTERED | PENDING | PENDING | PENDING | PENDING | PENDING |
| 76 | `BiomeTracker` | REGISTERED | PENDING | PENDING | PENDING | PENDING | PENDING |
| 77 | `WorldClock` | REGISTERED | PENDING | PENDING | PENDING | PENDING | PENDING |
| 78 | `LightLevelHUD` | REGISTERED | PENDING | PENDING | PENDING | PENDING | PENDING |
| 79 | `TargetInspector` | REGISTERED | PENDING | PENDING | PENDING | PENDING | PENDING |
| 80 | `InventoryCapacity` | REGISTERED | PENDING | PENDING | PENDING | PENDING | PENDING |
| 81 | `FoodStats` | REGISTERED | PENDING | PENDING | PENDING | PENDING | PENDING |
| 82 | `WeatherHUD` | REGISTERED | PENDING | PENDING | PENDING | PENDING | PENDING |
| 83 | `PingTrend` | REGISTERED | PENDING | PENDING | PENDING | PENDING | PENDING |
| 84 | `ServerSession` | REGISTERED | PENDING | PENDING | PENDING | PENDING | PENDING |
| 85 | `HealthAlert` | REGISTERED | PENDING | PENDING | PENDING | PENDING | PENDING |
| 86 | `FoodAlert` | REGISTERED | PENDING | PENDING | PENDING | PENDING | PENDING |
| 87 | `InventoryFullAlert` | REGISTERED | PENDING | PENDING | PENDING | PENDING | PENDING |
| 88 | `TotemCounter` | REGISTERED | PENDING | PENDING | PENDING | PENDING | PENDING |
| 89 | `NearbyPlayerCount` | REGISTERED | PENDING | PENDING | PENDING | PENDING | PENDING |
| 90 | `NearbyMobCount` | REGISTERED | PENDING | PENDING | PENDING | PENDING | PENDING |
| 91 | `PortalCoordinate` | REGISTERED | PENDING | PENDING | PENDING | PENDING | PENDING |
| 92 | `WorldBorderHUD` | REGISTERED | PENDING | PENDING | PENDING | PENDING | PENDING |
| 93 | `FallDistanceHUD` | REGISTERED | PENDING | PENDING | PENDING | PENDING | PENDING |
| 94 | `VelocityHUD` | REGISTERED | PENDING | PENDING | PENDING | PENDING | PENDING |
| 95 | `BlockStateInspector` | REGISTERED | PENDING | PENDING | PENDING | PENDING | PENDING |
| 96 | `ContainerInfo` | REGISTERED | PENDING | PENDING | PENDING | PENDING | PENDING |
| 97 | `BiomeHistory` | REGISTERED | PENDING | PENDING | PENDING | PENDING | PENDING |
| 98 | `SpawnMarker` | REGISTERED | PENDING | PENDING | PENDING | PENDING | PENDING |
| 99 | `TimeSinceDamage` | REGISTERED | PENDING | PENDING | PENDING | PENDING | PENDING |
| 100 | `DirectionHUD` | REGISTERED | PENDING | PENDING | PENDING | PENDING | PENDING |
| 101 | `MovementModeHUD` | REGISTERED | PENDING | PENDING | PENDING | PENDING | PENDING |
| 102 | `VehicleInfoHUD` | REGISTERED | PENDING | PENDING | PENDING | PENDING | PENDING |
| 103 | `BlockFaceHUD` | REGISTERED | PENDING | PENDING | PENDING | PENDING | PENDING |
| 104 | `ItemCooldownHUD` | REGISTERED | PENDING | PENDING | PENDING | PENDING | PENDING |
| 105 | `EntityCountHUD` | REGISTERED | PENDING | PENDING | PENDING | PENDING | PENDING |
| 106 | `OffhandInfoHUD` | REGISTERED | PENDING | PENDING | PENDING | PENDING | PENDING |
| 107 | `DeathMarker` | REGISTERED | PENDING | PENDING | PENDING | PENDING | PENDING |
| 108 | `FPSGraph` | REGISTERED | PENDING | PENDING | PENDING | PENDING | PENDING |
| 109 | `ChunkEntityCount` | REGISTERED | PENDING | PENDING | PENDING | PENDING | PENDING |
| 110 | `InventoryItemCounter` | REGISTERED | PENDING | PENDING | PENDING | PENDING | PENDING |
| 111 | `ArmorSetHUD` | REGISTERED | PENDING | PENDING | PENDING | PENDING | PENDING |
| 112 | `ModListHUD` | REGISTERED | PENDING | PENDING | PENDING | PENDING | PENDING |
| 113 | `PerformanceAdvisor` | REGISTERED | PENDING | PENDING | PENDING | PENDING | PENDING |
| 114 | `MemoryUsageHUD` | REGISTERED | PENDING | PENDING | PENDING | PENDING | PENDING |
| 115 | `WaypointCompass` | REGISTERED | PENDING | PENDING | PENDING | PENDING | PENDING |
| 116 | `BlockReachHUD` | REGISTERED | PENDING | PENDING | PENDING | PENDING | PENDING |
| 117 | `ServerConnectionHUD` | REGISTERED | PENDING | PENDING | PENDING | PENDING | PENDING |
| 118 | `EffectExpiryAlert` | REGISTERED | PENDING | PENDING | PENDING | PENDING | PENDING |
| 119 | `AirAlert` | REGISTERED | PENDING | PENDING | PENDING | PENDING | PENDING |
| 120 | `HighLatencyAlert` | REGISTERED | PENDING | PENDING | PENDING | PENDING | PENDING |
| 121 | `WeatherAlert` | REGISTERED | PENDING | PENDING | PENDING | PENDING | PENDING |
| 122 | `RouteRecorder` | REGISTERED | PENDING | PENDING | PENDING | PENDING | PENDING |
| 123 | `ChunkVisitLog` | REGISTERED | PENDING | PENDING | PENDING | PENDING | PENDING |
| 124 | `ContainerLootSummary` | REGISTERED | PENDING | PENDING | PENDING | PENDING | PENDING |
| 125 | `HotbarSummaryHUD` | REGISTERED | PENDING | PENDING | PENDING | PENDING | PENDING |
| 126 | `InventorySlotMap` | REGISTERED | PENDING | PENDING | PENDING | PENDING | PENDING |
| 127 | `SurfaceHeightHUD` | REGISTERED | PENDING | PENDING | PENDING | PENDING | PENDING |
| 128 | `BiomeTemperatureHUD` | REGISTERED | PENDING | PENDING | PENDING | PENDING | PENDING |
| 129 | `BlockTargetHistory` | REGISTERED | PENDING | PENDING | PENDING | PENDING | PENDING |
| 130 | `EntityTargetHistory` | REGISTERED | PENDING | PENDING | PENDING | PENDING | PENDING |
| 131 | `TargetMotionHUD` | REGISTERED | PENDING | PENDING | PENDING | PENDING | PENDING |
| 132 | `ServerPlayerCountHUD` | REGISTERED | PENDING | PENDING | PENDING | PENDING | PENDING |
| 133 | `TargetEquipmentHUD` | REGISTERED | PENDING | PENDING | PENDING | PENDING | PENDING |
| 134 | `TargetEffectHUD` | REGISTERED | PENDING | PENDING | PENDING | PENDING | PENDING |
| 135 | `ChatMentionAlert` | REGISTERED | PENDING | PENDING | PENDING | PENDING | PENDING |
| 136 | `ChatKeywordAlert` | REGISTERED | PENDING | PENDING | PENDING | PENDING | PENDING |
| 137 | `PlayerPoseHUD` | REGISTERED | PENDING | PENDING | PENDING | PENDING | PENDING |
| 138 | `WorldLightHUD` | REGISTERED | PENDING | PENDING | PENDING | PENDING | PENDING |
| 139 | `NearbyHostileCountHUD` | REGISTERED | PENDING | PENDING | PENDING | PENDING | PENDING |
| 140 | `NearbyPassiveCountHUD` | REGISTERED | PENDING | PENDING | PENDING | PENDING | PENDING |
| 141 | `ProjectileRadar` | REGISTERED | PENDING | PENDING | PENDING | PENDING | PENDING |
| 142 | `DroppedItemScanner` | REGISTERED | PENDING | PENDING | PENDING | PENDING | PENDING |
| 143 | `ProjectileWarning` | REGISTERED | PENDING | PENDING | PENDING | PENDING | PENDING |
| 144 | `BlockBreakEstimator` | REGISTERED | PENDING | PENDING | PENDING | PENDING | PENDING |
| 145 | `ClientTickRateHUD` | REGISTERED | PENDING | PENDING | PENDING | PENDING | PENDING |
| 146 | `PlayerProximityAlert` | REGISTERED | PENDING | PENDING | PENDING | PENDING | PENDING |
| 147 | `WorldBorderWarning` | REGISTERED | PENDING | PENDING | PENDING | PENDING | PENDING |
| 148 | `PotionTimer` | REGISTERED | PENDING | PENDING | PENDING | PENDING | PENDING |
| 149 | `ChunkCoordinates` | REGISTERED | PENDING | PENDING | PENDING | PENDING | PENDING |
| 150 | `RealTimeHUD` | REGISTERED | PENDING | PENDING | PENDING | PENDING | PENDING |

## B. 150 module bổ sung để đạt mục tiêu 300

Các mục chưa triển khai vẫn là PLANNED. 30 mục đầu tiên của nhóm này đã được chuyển sang CODED sau khi thêm handler quét chunk đã tải, settings và renderer riêng; cần CI/static check và in-game test trước khi đánh dấu BUILT hoặc IN_GAME_TESTED.

| # | Module | Nhóm | Status | Meteor Client | Wurst | LiquidBounce | BleachHack | ThunderHack Recode |
|---:|---|---|---|---|---|---|---|---|
| 151 | `AutoCrystalPlace` | Combat & PvP | PLANNED | [CrystalAura.java](https://github.com/MeteorDevelopment/meteor-client/blob/master/src/main/java/meteordevelopment/meteorclient/systems/modules/combat/CrystalAura.java) | [KillauraHack.java](https://github.com/Wurst-Imperium/Wurst7/blob/master/src/main/java/net/wurstclient/hacks/KillauraHack.java) — AutoCrystal search alias only, not a dedicated crystal placer | [ModuleCrystalAura.kt](https://github.com/CCBlueX/LiquidBounce/blob/main/src/main/kotlin/net/ccbluex/liquidbounce/features/module/modules/combat/crystalaura/ModuleCrystalAura.kt) | [CrystalAura.java](https://github.com/BleachDev/BleachHack/blob/1.19.4/src/main/java/org/bleachhack/module/mods/CrystalAura.java) | PENDING |
| 152 | `CrystalDamagePredictor` | Combat & PvP | PLANNED | [CrystalAura.java](https://github.com/MeteorDevelopment/meteor-client/blob/master/src/main/java/meteordevelopment/meteorclient/systems/modules/combat/CrystalAura.java) — crystal damage settings/logic | PENDING — no exact damage predictor counterpart confirmed | [ModuleCrystalAura.kt](https://github.com/CCBlueX/LiquidBounce/blob/main/src/main/kotlin/net/ccbluex/liquidbounce/features/module/modules/combat/crystalaura/ModuleCrystalAura.kt) — damage options submodule | [CrystalAura.java](https://github.com/BleachDev/BleachHack/blob/1.19.4/src/main/java/org/bleachhack/module/mods/CrystalAura.java) — damage/safety controls | PENDING |
| 153 | `CrystalSafety` | Combat & PvP | PLANNED | [CrystalAura.java](https://github.com/MeteorDevelopment/meteor-client/blob/master/src/main/java/meteordevelopment/meteorclient/systems/modules/combat/CrystalAura.java) — self-damage safeguards | PENDING — exact self-damage module not confirmed | [ModuleCrystalAura.kt](https://github.com/CCBlueX/LiquidBounce/blob/main/src/main/kotlin/net/ccbluex/liquidbounce/features/module/modules/combat/crystalaura/ModuleCrystalAura.kt) — damage options | [CrystalAura.java](https://github.com/BleachDev/BleachHack/blob/1.19.4/src/main/java/org/bleachhack/module/mods/CrystalAura.java) — AntiSuicide setting | PENDING |
| 154 | `AnchorAura` | Combat & PvP | PLANNED | [AnchorAura.java](https://github.com/MeteorDevelopment/meteor-client/blob/master/src/main/java/meteordevelopment/meteorclient/systems/modules/combat/AnchorAura.java) | [AnchorAuraHack.java](https://github.com/Wurst-Imperium/Wurst7/blob/master/src/main/java/net/wurstclient/hacks/AnchorAuraHack.java) | N/A — no dedicated AnchorAura found in reviewed module tree | N/A — no dedicated AnchorAura found in reviewed module tree | N/A — no dedicated AnchorAura found in archived module tree |
| 155 | `AnchorChargeHelper` | Combat & PvP | PLANNED | [AnchorAura.java](https://github.com/MeteorDevelopment/meteor-client/blob/master/src/main/java/meteordevelopment/meteorclient/systems/modules/combat/AnchorAura.java) — anchor charge behavior | [AnchorAuraHack.java](https://github.com/Wurst-Imperium/Wurst7/blob/master/src/main/java/net/wurstclient/hacks/AnchorAuraHack.java) — charge behavior | N/A — no dedicated anchor helper found | N/A — no dedicated anchor helper found | N/A — no dedicated anchor helper found in archived source |
| 156 | `AnchorDetonationGuard` | Combat & PvP | PLANNED | [AnchorAura.java](https://github.com/MeteorDevelopment/meteor-client/blob/master/src/main/java/meteordevelopment/meteorclient/systems/modules/combat/AnchorAura.java) — anchor damage controls | [AnchorAuraFilterList.java](https://github.com/Wurst-Imperium/Wurst7/blob/master/src/main/java/net/wurstclient/settings/filterlists/AnchorAuraFilterList.java) — damage filter/warning | N/A — no dedicated anchor detonation guard found | N/A — no dedicated anchor detonation guard found | N/A — no dedicated anchor detonation guard found in archived source |
| 157 | `BedAura` | Combat & PvP | PLANNED | PENDING | PENDING | PENDING | PENDING | PENDING |
| 158 | `BedTrap` | Combat & PvP | PLANNED | PENDING | PENDING | PENDING | PENDING | PENDING |
| 159 | `AutoBedDefense` | Combat & PvP | PLANNED | PENDING | PENDING | PENDING | PENDING | PENDING |
| 160 | `BowTrajectorySolver` | Combat & PvP | PLANNED | [BowAimbot.java](https://github.com/MeteorDevelopment/meteor-client/blob/master/src/main/java/meteordevelopment/meteorclient/systems/modules/combat/BowAimbot.java) — projectile aiming analogue | [BowAimbotHack.java](https://github.com/Wurst-Imperium/Wurst7/blob/master/src/main/java/net/wurstclient/hacks/BowAimbotHack.java) | [AutoBowAimbotFeature.kt](https://github.com/CCBlueX/LiquidBounce/blob/main/src/main/kotlin/net/ccbluex/liquidbounce/features/module/modules/combat/aimbot/autobow/AutoBowAimbotFeature.kt) | [BowBot.java](https://github.com/BleachDev/BleachHack/blob/1.19.4/src/main/java/org/bleachhack/module/mods/BowBot.java) | PENDING |
| 161 | `CrossbowTrajectorySolver` | Combat & PvP | PLANNED | [BowAimbot.java](https://github.com/MeteorDevelopment/meteor-client/blob/master/src/main/java/meteordevelopment/meteorclient/systems/modules/combat/BowAimbot.java) — related projectile aim, crossbow-specific parity not yet confirmed | [BowAimbotHack.java](https://github.com/Wurst-Imperium/Wurst7/blob/master/src/main/java/net/wurstclient/hacks/BowAimbotHack.java) — related bow aim, crossbow-specific parity pending | [AutoBowAimbotFeature.kt](https://github.com/CCBlueX/LiquidBounce/blob/main/src/main/kotlin/net/ccbluex/liquidbounce/features/module/modules/combat/aimbot/autobow/AutoBowAimbotFeature.kt) — related bow aim, crossbow-specific parity pending | [BowBot.java](https://github.com/BleachDev/BleachHack/blob/1.19.4/src/main/java/org/bleachhack/module/mods/BowBot.java) — related bow aim, crossbow-specific parity pending | PENDING |
| 162 | `ProjectileLeadAssist` | Combat & PvP | PLANNED | [BowAimbot.java](https://github.com/MeteorDevelopment/meteor-client/blob/master/src/main/java/meteordevelopment/meteorclient/systems/modules/combat/BowAimbot.java) — predictive projectile aim analogue | [BowAimbotHack.java](https://github.com/Wurst-Imperium/Wurst7/blob/master/src/main/java/net/wurstclient/hacks/BowAimbotHack.java) — movement prediction setting | [AutoBowAimbotFeature.kt](https://github.com/CCBlueX/LiquidBounce/blob/main/src/main/kotlin/net/ccbluex/liquidbounce/features/module/modules/combat/aimbot/autobow/AutoBowAimbotFeature.kt) — target tracker/rotation prediction | [BowBot.java](https://github.com/BleachDev/BleachHack/blob/1.19.4/src/main/java/org/bleachhack/module/mods/BowBot.java) — bow aiming analogue | PENDING |
| 163 | `MaceFallPlanner` | Combat & PvP | PLANNED | [Criticals.java](https://github.com/MeteorDevelopment/meteor-client/blob/master/src/main/java/meteordevelopment/meteorclient/systems/modules/combat/Criticals.java) — mace smash option | [MaceDmgHack.java](https://github.com/Wurst-Imperium/Wurst7/blob/master/src/main/java/net/wurstclient/hacks/MaceDmgHack.java) | [ModuleMaceKill.kt](https://github.com/CCBlueX/LiquidBounce/blob/main/src/main/kotlin/net/ccbluex/liquidbounce/features/module/modules/combat/ModuleMaceKill.kt) | N/A — no mace-specific module in reviewed 1.19.4 source | PENDING |
| 164 | `MaceTargetAlign` | Combat & PvP | PLANNED | PENDING | PENDING | PENDING | PENDING | PENDING |
| 165 | `MaceSwapGuard` | Combat & PvP | PLANNED | PENDING | PENDING | PENDING | PENDING | PENDING |
| 166 | `ElytraRouteAssist` | Combat & PvP | PLANNED | PENDING | PENDING | PENDING | PENDING | PENDING |
| 167 | `ElytraLandingAssist` | Combat & PvP | PLANNED | PENDING | PENDING | PENDING | PENDING | PENDING |
| 168 | `FireworkManager` | Combat & PvP | PLANNED | PENDING | PENDING | PENDING | PENDING | PENDING |
| 169 | `TridentRiptideAssist` | Combat & PvP | PLANNED | PENDING | PENDING | PENDING | PENDING | PENDING |
| 170 | `WindChargeAssist` | Combat & PvP | PLANNED | PENDING | PENDING | PENDING | PENDING | PENDING |
| 171 | `TargetPriority` | Targeting & combat HUD | PLANNED | PENDING | PENDING | PENDING | PENDING | PENDING |
| 172 | `TargetSwitcher` | Targeting & combat HUD | PLANNED | PENDING | PENDING | PENDING | PENDING | PENDING |
| 173 | `TargetLock` | Targeting & combat HUD | PLANNED | PENDING | PENDING | PENDING | PENDING | PENDING |
| 174 | `AimPrediction` | Targeting & combat HUD | PLANNED | PENDING | PENDING | PENDING | PENDING | PENDING |
| 175 | `RotationSmoother` | Targeting & combat HUD | PLANNED | PENDING | PENDING | PENDING | PENDING | PENDING |
| 176 | `HitTimingHUD` | Targeting & combat HUD | PLANNED | PENDING | PENDING | PENDING | PENDING | PENDING |
| 177 | `AttackCooldownGuard` | Targeting & combat HUD | PLANNED | PENDING | PENDING | PENDING | PENDING | PENDING |
| 178 | `ShieldTiming` | Targeting & combat HUD | PLANNED | PENDING | PENDING | PENDING | PENDING | PENDING |
| 179 | `SwordBlockHelper` | Targeting & combat HUD | PLANNED | PENDING | PENDING | PENDING | PENDING | PENDING |
| 180 | `CombatReplay` | Targeting & combat HUD | PLANNED | PENDING | PENDING | PENDING | PENDING | PENDING |
| 181 | `TotemPopCounter` | Player & inventory | PLANNED | PENDING | PENDING | PENDING | PENDING | PENDING |
| 182 | `TotemPopAlert` | Player & inventory | PLANNED | PENDING | PENDING | PENDING | PENDING | PENDING |
| 183 | `ArmorDurabilitySwap` | Player & inventory | PLANNED | PENDING | PENDING | PENDING | PENDING | PENDING |
| 184 | `AutoGapple` | Player & inventory | PLANNED | PENDING | PENDING | PENDING | PENDING | PENDING |
| 185 | `AutoPearl` | Player & inventory | PLANNED | PENDING | PENDING | PENDING | PENDING | PENDING |
| 186 | `PearlTrajectory` | Player & inventory | PLANNED | PENDING | PENDING | PENDING | PENDING | PENDING |
| 187 | `PearlCatchPredictor` | Player & inventory | PLANNED | PENDING | PENDING | PENDING | PENDING | PENDING |
| 188 | `AutoPotion` | Player & inventory | PLANNED | PENDING | PENDING | PENDING | PENDING | PENDING |
| 189 | `PotionRefill` | Player & inventory | PLANNED | PENDING | PENDING | PENDING | PENDING | PENDING |
| 190 | `CombatItemReminder` | Player & inventory | PLANNED | PENDING | PENDING | PENDING | PENDING | PENDING |
| 191 | `OreDensityAnalyzer` | World scan & terrain | RETIRED — removed from active client | [Xray.java](https://github.com/MeteorDevelopment/meteor-client/blob/master/src/main/java/meteordevelopment/meteorclient/systems/modules/render/Xray.java) | [XRayHack.java](https://github.com/Wurst-Imperium/Wurst7/blob/master/src/main/java/net/wurstclient/hacks/XRayHack.java) | [ModuleXRay.kt](https://github.com/CCBlueX/LiquidBounce/blob/main/src/main/kotlin/net/ccbluex/liquidbounce/features/module/modules/render/ModuleXRay.kt) | [Xray.java](https://github.com/BleachDev/BleachHack/blob/1.19.4/src/main/java/org/bleachhack/module/mods/Xray.java) | [XRay.java](https://github.com/Pan4ur/ThunderHack-Recode/blob/main/src/main/java/thunder/hack/features/modules/render/XRay.java) |
| 192 | `AncientDebrisFinder` | World scan & terrain | RETIRED — removed from active client | [Xray.java](https://github.com/MeteorDevelopment/meteor-client/blob/master/src/main/java/meteordevelopment/meteorclient/systems/modules/render/Xray.java) — ore whitelist | [XRayHack.java](https://github.com/Wurst-Imperium/Wurst7/blob/master/src/main/java/net/wurstclient/hacks/XRayHack.java) — block whitelist | [ModuleXRay.kt](https://github.com/CCBlueX/LiquidBounce/blob/main/src/main/kotlin/net/ccbluex/liquidbounce/features/module/modules/render/ModuleXRay.kt) | [Xray.java](https://github.com/BleachDev/BleachHack/blob/1.19.4/src/main/java/org/bleachhack/module/mods/Xray.java) | [XRay.java](https://github.com/Pan4ur/ThunderHack-Recode/blob/main/src/main/java/thunder/hack/features/modules/render/XRay.java) |
| 193 | `DiamondVeinFinder` | World scan & terrain | RETIRED — removed from active client | [Xray.java](https://github.com/MeteorDevelopment/meteor-client/blob/master/src/main/java/meteordevelopment/meteorclient/systems/modules/render/Xray.java) | [SearchHack.java](https://github.com/Wurst-Imperium/Wurst7/blob/master/src/main/java/net/wurstclient/hacks/SearchHack.java) | [ModuleXRay.kt](https://github.com/CCBlueX/LiquidBounce/blob/main/src/main/kotlin/net/ccbluex/liquidbounce/features/module/modules/render/ModuleXRay.kt) | [Search.java](https://github.com/BleachDev/BleachHack/blob/1.19.4/src/main/java/org/bleachhack/module/mods/Search.java) | [XRay.java](https://github.com/Pan4ur/ThunderHack-Recode/blob/main/src/main/java/thunder/hack/features/modules/render/XRay.java) |
| 194 | `SpawnerFinder` | World scan & terrain | RETIRED — removed from active client | [Xray.java](https://github.com/MeteorDevelopment/meteor-client/blob/master/src/main/java/meteordevelopment/meteorclient/systems/modules/render/Xray.java) — generic block whitelist; dedicated finder not verified | [XRayHack.java](https://github.com/Wurst-Imperium/Wurst7/blob/master/src/main/java/net/wurstclient/hacks/XRayHack.java) — spawner is in block list | [ModuleXRay.kt](https://github.com/CCBlueX/LiquidBounce/blob/main/src/main/kotlin/net/ccbluex/liquidbounce/features/module/modules/render/ModuleXRay.kt) — block list | [Xray.java](https://github.com/BleachDev/BleachHack/blob/1.19.4/src/main/java/org/bleachhack/module/mods/Xray.java) — generic Xray; spawner-specific support pending | [XRay.java](https://github.com/Pan4ur/ThunderHack-Recode/blob/main/src/main/java/thunder/hack/features/modules/render/XRay.java) — generic block Xray |
| 195 | `TrialChamberFinder` | World scan & terrain | RETIRED — removed from active client | PENDING — current Meteor source counterpart not yet confirmed | [XRayHack.java](https://github.com/Wurst-Imperium/Wurst7/blob/master/src/main/java/net/wurstclient/hacks/XRayHack.java) — trial_spawner/vault block IDs | PENDING — trial-spawner-specific source not yet confirmed | N/A — published BleachHack source line is 1.19.4, predates Trial Chambers | PENDING — archived source block list not yet confirmed |
| 196 | `VaultFinder` | World scan & terrain | RETIRED — removed from active client | PENDING — current Meteor source counterpart not yet confirmed | [XRayHack.java](https://github.com/Wurst-Imperium/Wurst7/blob/master/src/main/java/net/wurstclient/hacks/XRayHack.java) — vault block ID | PENDING — vault-specific source not yet confirmed | N/A — published BleachHack source line is 1.19.4, predates Vault blocks | PENDING — archived source block list not yet confirmed |
| 197 | `StructureHintScanner` | World scan & terrain | PLANNED | PENDING | PENDING | PENDING | PENDING | PENDING |
| 198 | `CaveEntranceFinder` | World scan & terrain | PLANNED | PENDING | PENDING | PENDING | PENDING | PENDING |
| 199 | `SurfaceAnomalyScanner` | World scan & terrain | PLANNED | PENDING | PENDING | PENDING | PENDING | PENDING |
| 200 | `TerrainAnomalyMap` | World scan & terrain | PLANNED | PENDING | PENDING | PENDING | PENDING | PENDING |
| 201 | `ChestClusterFinder` | Storage analysis | RETIRED — removed from active client | [StorageESP.java](https://github.com/MeteorDevelopment/meteor-client/blob/master/src/main/java/meteordevelopment/meteorclient/systems/modules/render/StorageESP.java) | [ChestEspHack.java](https://github.com/Wurst-Imperium/Wurst7/blob/master/src/main/java/net/wurstclient/hacks/ChestEspHack.java) | [ModuleStorageESP.kt](https://github.com/CCBlueX/LiquidBounce/blob/main/src/main/kotlin/net/ccbluex/liquidbounce/features/module/modules/render/ModuleStorageESP.kt) | [StorageESP.java](https://github.com/BleachDev/BleachHack/blob/1.19.4/src/main/java/org/bleachhack/module/mods/StorageESP.java) | [StorageEsp.java](https://github.com/Pan4ur/ThunderHack-Recode/blob/main/src/main/java/thunder/hack/features/modules/render/StorageEsp.java) |
| 202 | `ShulkerClusterFinder` | Storage analysis | RETIRED — removed from active client | [StorageESP.java](https://github.com/MeteorDevelopment/meteor-client/blob/master/src/main/java/meteordevelopment/meteorclient/systems/modules/render/StorageESP.java) | [ShulkerBoxesGroup.java](https://github.com/Wurst-Imperium/Wurst7/blob/master/src/main/java/net/wurstclient/hacks/chestesp/groups/ShulkerBoxesGroup.java) | [ModuleStorageESP.kt](https://github.com/CCBlueX/LiquidBounce/blob/main/src/main/kotlin/net/ccbluex/liquidbounce/features/module/modules/render/ModuleStorageESP.kt) | [StorageESP.java](https://github.com/BleachDev/BleachHack/blob/1.19.4/src/main/java/org/bleachhack/module/mods/StorageESP.java) | [StorageEsp.java](https://github.com/Pan4ur/ThunderHack-Recode/blob/main/src/main/java/thunder/hack/features/modules/render/StorageEsp.java) |
| 203 | `BarrelClusterFinder` | Storage analysis | RETIRED — removed from active client | [StorageESP.java](https://github.com/MeteorDevelopment/meteor-client/blob/master/src/main/java/meteordevelopment/meteorclient/systems/modules/render/StorageESP.java) | [BarrelsGroup.java](https://github.com/Wurst-Imperium/Wurst7/blob/master/src/main/java/net/wurstclient/hacks/chestesp/groups/BarrelsGroup.java) | [ModuleStorageESP.kt](https://github.com/CCBlueX/LiquidBounce/blob/main/src/main/kotlin/net/ccbluex/liquidbounce/features/module/modules/render/ModuleStorageESP.kt) | [StorageESP.java](https://github.com/BleachDev/BleachHack/blob/1.19.4/src/main/java/org/bleachhack/module/mods/StorageESP.java) | [StorageEsp.java](https://github.com/Pan4ur/ThunderHack-Recode/blob/main/src/main/java/thunder/hack/features/modules/render/StorageEsp.java) |
| 204 | `HopperClusterFinder` | Storage analysis | RETIRED — removed from active client | [StorageESP.java](https://github.com/MeteorDevelopment/meteor-client/blob/master/src/main/java/meteordevelopment/meteorclient/systems/modules/render/StorageESP.java) | [HoppersGroup.java](https://github.com/Wurst-Imperium/Wurst7/blob/master/src/main/java/net/wurstclient/hacks/chestesp/groups/HoppersGroup.java) | [ModuleStorageESP.kt](https://github.com/CCBlueX/LiquidBounce/blob/main/src/main/kotlin/net/ccbluex/liquidbounce/features/module/modules/render/ModuleStorageESP.kt) | [StorageESP.java](https://github.com/BleachDev/BleachHack/blob/1.19.4/src/main/java/org/bleachhack/module/mods/StorageESP.java) | [StorageEsp.java](https://github.com/Pan4ur/ThunderHack-Recode/blob/main/src/main/java/thunder/hack/features/modules/render/StorageEsp.java) |
| 205 | `FurnaceClusterFinder` | Storage analysis | RETIRED — removed from active client | [StorageESP.java](https://github.com/MeteorDevelopment/meteor-client/blob/master/src/main/java/meteordevelopment/meteorclient/systems/modules/render/StorageESP.java) | [FurnacesGroup.java](https://github.com/Wurst-Imperium/Wurst7/blob/master/src/main/java/net/wurstclient/hacks/chestesp/groups/FurnacesGroup.java) | [ModuleStorageESP.kt](https://github.com/CCBlueX/LiquidBounce/blob/main/src/main/kotlin/net/ccbluex/liquidbounce/features/module/modules/render/ModuleStorageESP.kt) | [StorageESP.java](https://github.com/BleachDev/BleachHack/blob/1.19.4/src/main/java/org/bleachhack/module/mods/StorageESP.java) | [StorageEsp.java](https://github.com/Pan4ur/ThunderHack-Recode/blob/main/src/main/java/thunder/hack/features/modules/render/StorageEsp.java) |
| 206 | `StorageRoutePlanner` | Storage analysis | PLANNED | PENDING | PENDING | PENDING | PENDING | PENDING |
| 207 | `LootContainerTracker` | Storage analysis | PLANNED | PENDING | PENDING | PENDING | PENDING | PENDING |
| 208 | `ContainerHistory` | Storage analysis | PLANNED | PENDING | PENDING | PENDING | PENDING | PENDING |
| 209 | `ContainerNameTags` | Storage analysis | PLANNED | PENDING | PENDING | PENDING | PENDING | PENDING |
| 210 | `ContainerDistanceHUD` | Storage analysis | PLANNED | PENDING | PENDING | PENDING | PENDING | PENDING |
| 211 | `BlockESP` | ESP & render | CODED | [Xray.java](https://github.com/MeteorDevelopment/meteor-client/blob/master/src/main/java/meteordevelopment/meteorclient/systems/modules/render/Xray.java) | [XRayHack.java](https://github.com/Wurst-Imperium/Wurst7/blob/master/src/main/java/net/wurstclient/hacks/XRayHack.java) | [ModuleXRay.kt](https://github.com/CCBlueX/LiquidBounce/blob/main/src/main/kotlin/net/ccbluex/liquidbounce/features/module/modules/render/ModuleXRay.kt) | [Xray.java](https://github.com/BleachDev/BleachHack/blob/1.19.4/src/main/java/org/bleachhack/module/mods/Xray.java) | [XRay.java](https://github.com/Pan4ur/ThunderHack-Recode/blob/main/src/main/java/thunder/hack/features/modules/render/XRay.java) |
| 212 | `OreESP` | ESP & render | CODED | [Xray.java](https://github.com/MeteorDevelopment/meteor-client/blob/master/src/main/java/meteordevelopment/meteorclient/systems/modules/render/Xray.java) | [XRayHack.java](https://github.com/Wurst-Imperium/Wurst7/blob/master/src/main/java/net/wurstclient/hacks/XRayHack.java) | [ModuleXRay.kt](https://github.com/CCBlueX/LiquidBounce/blob/main/src/main/kotlin/net/ccbluex/liquidbounce/features/module/modules/render/ModuleXRay.kt) | [Xray.java](https://github.com/BleachDev/BleachHack/blob/1.19.4/src/main/java/org/bleachhack/module/mods/Xray.java) | [XRay.java](https://github.com/Pan4ur/ThunderHack-Recode/blob/main/src/main/java/thunder/hack/features/modules/render/XRay.java) |
| 213 | `SpawnerESP` | ESP & render | CODED | N/A — no dedicated spawner overlay found in reviewed module source | [XRayHack.java](https://github.com/Wurst-Imperium/Wurst7/blob/master/src/main/java/net/wurstclient/hacks/XRayHack.java) — generic whitelist includes spawner | [ModuleXRay.kt](https://github.com/CCBlueX/LiquidBounce/blob/main/src/main/kotlin/net/ccbluex/liquidbounce/features/module/modules/render/ModuleXRay.kt) — generic whitelist includes spawner | N/A — reviewed Xray whitelist has no spawner target; no dedicated overlay found | N/A — reviewed XRay whitelist has no spawner target; no dedicated overlay found |
| 214 | `PortalESP` | ESP & render | CODED | N/A — no dedicated portal overlay found in reviewed source | [XRayHack.java](https://github.com/Wurst-Imperium/Wurst7/blob/master/src/main/java/net/wurstclient/hacks/XRayHack.java) — generic whitelist includes portal blocks | [ModuleXRay.kt](https://github.com/CCBlueX/LiquidBounce/blob/main/src/main/kotlin/net/ccbluex/liquidbounce/features/module/modules/render/ModuleXRay.kt) — generic whitelist includes portal blocks | N/A — no portal target in reviewed Xray whitelist | N/A — no portal target in reviewed XRay whitelist |
| 215 | `BedrockESP` | ESP & render | CODED | N/A — no dedicated BedrockESP or bedrock target in reviewed Xray list | N/A — no dedicated BedrockESP or bedrock target in reviewed XRay list | N/A — no dedicated BedrockESP or bedrock target in reviewed XRay list | N/A — no dedicated BedrockESP or bedrock target in reviewed Xray list | N/A — no dedicated BedrockESP or bedrock target in reviewed XRay list |
| 216 | `ObsidianESP` | ESP & render | CODED | N/A — no dedicated ObsidianESP or obsidian target in reviewed Xray list | N/A — no dedicated ObsidianESP or obsidian target in reviewed XRay list | N/A — no dedicated ObsidianESP or obsidian target in reviewed XRay list | N/A — no dedicated ObsidianESP or obsidian target in reviewed Xray list | N/A — no dedicated ObsidianESP or obsidian target in reviewed XRay list |
| 217 | `RedstoneESP` | ESP & render | CODED | [Xray.java](https://github.com/MeteorDevelopment/meteor-client/blob/master/src/main/java/meteordevelopment/meteorclient/systems/modules/render/Xray.java) — redstone ore whitelist | [XRayHack.java](https://github.com/Wurst-Imperium/Wurst7/blob/master/src/main/java/net/wurstclient/hacks/XRayHack.java) — redstone ore whitelist | [ModuleXRay.kt](https://github.com/CCBlueX/LiquidBounce/blob/main/src/main/kotlin/net/ccbluex/liquidbounce/features/module/modules/render/ModuleXRay.kt) — redstone ore whitelist | [Xray.java](https://github.com/BleachDev/BleachHack/blob/1.19.4/src/main/java/org/bleachhack/module/mods/Xray.java) — redstone ore whitelist | [XRay.java](https://github.com/Pan4ur/ThunderHack-Recode/blob/main/src/main/java/thunder/hack/features/modules/render/XRay.java) — redstone ore whitelist |
| 218 | `ChestESP` | ESP & render | CODED | [StorageESP.java](https://github.com/MeteorDevelopment/meteor-client/blob/master/src/main/java/meteordevelopment/meteorclient/systems/modules/render/StorageESP.java) | [ChestEspHack.java](https://github.com/Wurst-Imperium/Wurst7/blob/master/src/main/java/net/wurstclient/hacks/ChestEspHack.java) | [ModuleStorageESP.kt](https://github.com/CCBlueX/LiquidBounce/blob/main/src/main/kotlin/net/ccbluex/liquidbounce/features/module/modules/render/ModuleStorageESP.kt) | [StorageESP.java](https://github.com/BleachDev/BleachHack/blob/1.19.4/src/main/java/org/bleachhack/module/mods/StorageESP.java) | [StorageEsp.java](https://github.com/Pan4ur/ThunderHack-Recode/blob/main/src/main/java/thunder/hack/features/modules/render/StorageEsp.java) |
| 219 | `ShulkerESP` | ESP & render | CODED | [StorageESP.java](https://github.com/MeteorDevelopment/meteor-client/blob/master/src/main/java/meteordevelopment/meteorclient/systems/modules/render/StorageESP.java) | [ShulkerBoxesGroup.java](https://github.com/Wurst-Imperium/Wurst7/blob/master/src/main/java/net/wurstclient/hacks/chestesp/groups/ShulkerBoxesGroup.java) | [ModuleStorageESP.kt](https://github.com/CCBlueX/LiquidBounce/blob/main/src/main/kotlin/net/ccbluex/liquidbounce/features/module/modules/render/ModuleStorageESP.kt) | [StorageESP.java](https://github.com/BleachDev/BleachHack/blob/1.19.4/src/main/java/org/bleachhack/module/mods/StorageESP.java) | [StorageEsp.java](https://github.com/Pan4ur/ThunderHack-Recode/blob/main/src/main/java/thunder/hack/features/modules/render/StorageEsp.java) |
| 220 | `EntityOutlineESP` | ESP & render | PLANNED | PENDING | PENDING | PENDING | PENDING | PENDING |
| 221 | `MobESP` | Entity ESP | CODED | [ESP.java](https://github.com/MeteorDevelopment/meteor-client/blob/master/src/main/java/meteordevelopment/meteorclient/systems/modules/render/ESP.java) | [MobEspHack.java](https://github.com/Wurst-Imperium/Wurst7/blob/master/src/main/java/net/wurstclient/hacks/MobEspHack.java) | [ModuleCombineMobs.kt](https://github.com/CCBlueX/LiquidBounce/blob/main/src/main/kotlin/net/ccbluex/liquidbounce/features/module/modules/render/ModuleCombineMobs.kt) | [ESP.java](https://github.com/BleachDev/BleachHack/blob/1.19.4/src/main/java/org/bleachhack/module/mods/ESP.java) | [ESP.java](https://github.com/Pan4ur/ThunderHack-Recode/blob/main/src/main/java/thunder/hack/features/modules/render/ESP.java) |
| 222 | `HostileESP` | Entity ESP | CODED | [ESP.java](https://github.com/MeteorDevelopment/meteor-client/blob/master/src/main/java/meteordevelopment/meteorclient/systems/modules/render/ESP.java) — general entity overlay | [MobEspHack.java](https://github.com/Wurst-Imperium/Wurst7/blob/master/src/main/java/net/wurstclient/hacks/MobEspHack.java) — mob categories | PENDING — no dedicated hostile-only filter confirmed | [ESP.java](https://github.com/BleachDev/BleachHack/blob/1.19.4/src/main/java/org/bleachhack/module/mods/ESP.java) — general entity overlay | [ESP.java](https://github.com/Pan4ur/ThunderHack-Recode/blob/main/src/main/java/thunder/hack/features/modules/render/ESP.java) — general entity overlay |
| 223 | `PassiveESP` | Entity ESP | CODED | [ESP.java](https://github.com/MeteorDevelopment/meteor-client/blob/master/src/main/java/meteordevelopment/meteorclient/systems/modules/render/ESP.java) — general entity overlay | [MobEspHack.java](https://github.com/Wurst-Imperium/Wurst7/blob/master/src/main/java/net/wurstclient/hacks/MobEspHack.java) — mob categories | [ModuleCombineMobs.kt](https://github.com/CCBlueX/LiquidBounce/blob/main/src/main/kotlin/net/ccbluex/liquidbounce/features/module/modules/render/ModuleCombineMobs.kt) | [ESP.java](https://github.com/BleachDev/BleachHack/blob/1.19.4/src/main/java/org/bleachhack/module/mods/ESP.java) | PENDING — passive-only filter not confirmed in archived source |
| 224 | `AnimalESP` | Entity ESP | CODED | [ESP.java](https://github.com/MeteorDevelopment/meteor-client/blob/master/src/main/java/meteordevelopment/meteorclient/systems/modules/render/ESP.java) — animal category | [MobEspHack.java](https://github.com/Wurst-Imperium/Wurst7/blob/master/src/main/java/net/wurstclient/hacks/MobEspHack.java) — mob overlay | [ModuleCombineMobs.kt](https://github.com/CCBlueX/LiquidBounce/blob/main/src/main/kotlin/net/ccbluex/liquidbounce/features/module/modules/render/ModuleCombineMobs.kt) | [ESP.java](https://github.com/BleachDev/BleachHack/blob/1.19.4/src/main/java/org/bleachhack/module/mods/ESP.java) | PENDING — animal-specific counterpart not confirmed |
| 225 | `VillagerESP` | Entity ESP | CODED | [ESP.java](https://github.com/MeteorDevelopment/meteor-client/blob/master/src/main/java/meteordevelopment/meteorclient/systems/modules/render/ESP.java) — general entity overlay | [MobEspHack.java](https://github.com/Wurst-Imperium/Wurst7/blob/master/src/main/java/net/wurstclient/hacks/MobEspHack.java) — villager filtering | PENDING — no villager-only overlay confirmed | [ESP.java](https://github.com/BleachDev/BleachHack/blob/1.19.4/src/main/java/org/bleachhack/module/mods/ESP.java) — general entity overlay | PENDING — no villager-only overlay confirmed |
| 226 | `ProjectileESP` | Entity ESP | CODED | PENDING — projectile-only ESP source not confirmed | PENDING — projectile-only ESP source not confirmed | [ModuleItemESP.kt](https://github.com/CCBlueX/LiquidBounce/blob/main/src/main/kotlin/net/ccbluex/liquidbounce/features/module/modules/render/ModuleItemESP.kt) — includes projectile handling | PENDING — projectile-only ESP source not confirmed | [ESP.java](https://github.com/Pan4ur/ThunderHack-Recode/blob/main/src/main/java/thunder/hack/features/modules/render/ESP.java) — projectile handling |
| 227 | `VehicleESP` | Entity ESP | CODED | PENDING — vehicle-only ESP source not confirmed | PENDING — vehicle-only ESP source not confirmed | [ModuleCombineMobs.kt](https://github.com/CCBlueX/LiquidBounce/blob/main/src/main/kotlin/net/ccbluex/liquidbounce/features/module/modules/render/ModuleCombineMobs.kt) — includes minecart entities | [ESP.java](https://github.com/BleachDev/BleachHack/blob/1.19.4/src/main/java/org/bleachhack/module/mods/ESP.java) — boat/minecart entities | PENDING — vehicle-only ESP source not confirmed |
| 228 | `BoatESP` | Entity ESP | CODED | PENDING — boat-only ESP source not confirmed | PENDING — boat-only ESP source not confirmed | PENDING — boat-only ESP source not confirmed | [ESP.java](https://github.com/BleachDev/BleachHack/blob/1.19.4/src/main/java/org/bleachhack/module/mods/ESP.java) — boat entities | PENDING — boat-only ESP source not confirmed |
| 229 | `MinecartESP` | Entity ESP | CODED | PENDING — minecart-only ESP source not confirmed | PENDING — minecart-only ESP source not confirmed | [ModuleCombineMobs.kt](https://github.com/CCBlueX/LiquidBounce/blob/main/src/main/kotlin/net/ccbluex/liquidbounce/features/module/modules/render/ModuleCombineMobs.kt) — minecart entities | [ESP.java](https://github.com/BleachDev/BleachHack/blob/1.19.4/src/main/java/org/bleachhack/module/mods/ESP.java) — minecart entities | PENDING — minecart-only ESP source not confirmed |
| 230 | `DroppedItemESP` | Entity ESP | CODED | N/A — no dropped-item ESP found in reviewed Meteor ESP module | [ItemEspHack.java](https://github.com/Wurst-Imperium/Wurst7/blob/master/src/main/java/net/wurstclient/hacks/ItemEspHack.java) | [ModuleItemESP.kt](https://github.com/CCBlueX/LiquidBounce/blob/main/src/main/kotlin/net/ccbluex/liquidbounce/features/module/modules/render/ModuleItemESP.kt) | [ESP.java](https://github.com/BleachDev/BleachHack/blob/1.19.4/src/main/java/org/bleachhack/module/mods/ESP.java) | [ItemESP.java](https://github.com/Pan4ur/ThunderHack-Recode/blob/main/src/main/java/thunder/hack/features/modules/render/ItemESP.java) |
| 231 | `WorldOverlay` | World map & chunks | CODED | [ESPChunk.java](https://github.com/MeteorDevelopment/meteor-client/blob/d55aa7ab3a5f44d4d2d150abc4af78d5ae8ffda7/src/main/java/meteordevelopment/meteorclient/systems/modules/render/blockesp/ESPChunk.java) — chunk render analogue | [NewChunksChunkRenderer.java](https://github.com/Wurst-Imperium/Wurst7/blob/3fc9e15dd83ac1cd32e7511dc831d9578f1ce249/src/main/java/net/wurstclient/hacks/newchunks/NewChunksChunkRenderer.java) | [ChunkRenderer.kt](https://github.com/CCBlueX/LiquidBounce/blob/d7ec989112e9fb3c3a1e76f24a2af6c7de13a89a/src/main/kotlin/net/ccbluex/liquidbounce/integration/theme/component/components/minimap/ChunkRenderer.kt) | [NewChunks.java](https://github.com/BleachDev/BleachHack/blob/2a30d34be73aa62484bb1ede97a7f657044fe333/src/main/java/org/bleachhack/module/mods/NewChunks.java) — chunk visual analogue | PENDING — no exact chunk overlay module confirmed |
| 232 | `ChunkHeatmap` | World map & chunks | CODED | [ChunkIterator.java](https://github.com/MeteorDevelopment/meteor-client/blob/d55aa7ab3a5f44d4d2d150abc4af78d5ae8ffda7/src/main/java/meteordevelopment/meteorclient/utils/world/ChunkIterator.java) — chunk traversal utility, not a heatmap | [ChunkSearcher.java](https://github.com/Wurst-Imperium/Wurst7/blob/3fc9e15dd83ac1cd32e7511dc831d9578f1ce249/src/main/java/net/wurstclient/util/chunk/ChunkSearcher.java) — chunk traversal utility | [ChunkScanner.kt](https://github.com/CCBlueX/LiquidBounce/blob/d7ec989112e9fb3c3a1e76f24a2af6c7de13a89a/src/main/kotlin/net/ccbluex/liquidbounce/utils/block/ChunkScanner.kt) — loaded chunk scan utility | [ChunkProcessor.java](https://github.com/BleachDev/BleachHack/blob/2a30d34be73aa62484bb1ede97a7f657044fe333/src/main/java/org/bleachhack/util/world/ChunkProcessor.java) — chunk processing utility | PENDING — no exact heatmap source confirmed |
| 233 | `ChunkAgeMap` | World map & chunks | CODED | N/A — no NewChunks module found in reviewed Meteor source | [NewChunksHack.java](https://github.com/Wurst-Imperium/Wurst7/blob/3fc9e15dd83ac1cd32e7511dc831d9578f1ce249/src/main/java/net/wurstclient/hacks/NewChunksHack.java) — newly generated chunk detection analogue | [ModuleNewChunks.kt](https://github.com/CCBlueX/LiquidBounce/blob/d7ec989112e9fb3c3a1e76f24a2af6c7de13a89a/src/main/kotlin/net/ccbluex/liquidbounce/features/module/modules/render/ModuleNewChunks.kt) — newly generated chunk detection analogue | [NewChunks.java](https://github.com/BleachDev/BleachHack/blob/2a30d34be73aa62484bb1ede97a7f657044fe333/src/main/java/org/bleachhack/module/mods/NewChunks.java) — newly generated chunk detection analogue | PENDING — no exact new-chunk module confirmed |
| 234 | `ChunkEntityHeatmap` | World map & chunks | CODED | [ESP.java](https://github.com/MeteorDevelopment/meteor-client/blob/master/src/main/java/meteordevelopment/meteorclient/systems/modules/render/ESP.java) — entity rendering analogue | [MobEspHack.java](https://github.com/Wurst-Imperium/Wurst7/blob/master/src/main/java/net/wurstclient/hacks/MobEspHack.java) — entity rendering analogue | [ModuleCombineMobs.kt](https://github.com/CCBlueX/LiquidBounce/blob/main/src/main/kotlin/net/ccbluex/liquidbounce/features/module/modules/render/ModuleCombineMobs.kt) — entity rendering analogue | [ESP.java](https://github.com/BleachDev/BleachHack/blob/1.19.4/src/main/java/org/bleachhack/module/mods/ESP.java) — entity rendering analogue | [ESP.java](https://github.com/Pan4ur/ThunderHack-Recode/blob/main/src/main/java/thunder/hack/features/modules/render/ESP.java) — entity rendering analogue |
| 235 | `ChunkBlockHeatmap` | World map & chunks | CODED | [ESPChunk.java](https://github.com/MeteorDevelopment/meteor-client/blob/d55aa7ab3a5f44d4d2d150abc4af78d5ae8ffda7/src/main/java/meteordevelopment/meteorclient/systems/modules/render/blockesp/ESPChunk.java) — chunk block access/render analogue | [ChunkSearcher.java](https://github.com/Wurst-Imperium/Wurst7/blob/3fc9e15dd83ac1cd32e7511dc831d9578f1ce249/src/main/java/net/wurstclient/util/chunk/ChunkSearcher.java) — chunk block scan utility | [ChunkScanner.kt](https://github.com/CCBlueX/LiquidBounce/blob/d7ec989112e9fb3c3a1e76f24a2af6c7de13a89a/src/main/kotlin/net/ccbluex/liquidbounce/utils/block/ChunkScanner.kt) — chunk block scan utility | [Search.java](https://github.com/BleachDev/BleachHack/blob/1.19.4/src/main/java/org/bleachhack/module/mods/Search.java) — block search analogue | PENDING — no exact chunk block heatmap source confirmed |
| 236 | `ChunkClaimOverlay` | World map & chunks | CODED | N/A — no native claim overlay confirmed in reviewed source | N/A — no native claim overlay confirmed in reviewed source | N/A — no native claim overlay confirmed in reviewed source | N/A — no native claim overlay confirmed in reviewed source | N/A — no native claim overlay confirmed in reviewed source |
| 237 | `RegionFileOverlay` | World map & chunks | CODED | N/A — no region-file overlay confirmed | N/A — no region-file overlay confirmed | N/A — no region-file overlay confirmed | N/A — no region-file overlay confirmed | N/A — no region-file overlay confirmed |
| 238 | `WorldSeedNotes` | World map & chunks | CODED | N/A — manual local notes, not a client feature found in reviewed source | N/A — manual local notes, not a client feature found in reviewed source | N/A — manual local notes, not a client feature found in reviewed source | N/A — manual local notes, not a client feature found in reviewed source | N/A — manual local notes, not a client feature found in reviewed source |
| 239 | `BiomeOverlay` | World map & chunks | CODED | N/A — no matching biome overlay module confirmed | N/A — no matching biome overlay module confirmed | N/A — no matching biome overlay module confirmed | N/A — no matching biome overlay module confirmed | N/A — no matching biome overlay module confirmed |
| 240 | `HeightmapOverlay` | World map & chunks | CODED | N/A — no matching heightmap overlay module confirmed | N/A — no matching heightmap overlay module confirmed | N/A — no matching heightmap overlay module confirmed | N/A — no matching heightmap overlay module confirmed | N/A — no matching heightmap overlay module confirmed |
| 241 | `WaypointDistanceHUD` | Navigation & waypoints | RETIRED — removed from active client | PENDING | PENDING | PENDING | PENDING | PENDING |
| 242 | `WaypointBeam` | Navigation & waypoints | RETIRED — removed from active client | PENDING | PENDING | PENDING | PENDING | PENDING |
| 243 | `WaypointArrivalAlert` | Navigation & waypoints | RETIRED — removed from active client | PENDING | PENDING | PENDING | PENDING | PENDING |
| 244 | `WaypointDimensionFilter` | Navigation & waypoints | RETIRED — removed from active client | PENDING | PENDING | PENDING | PENDING | PENDING |
| 245 | `WaypointColorTags` | Navigation & waypoints | RETIRED — removed from active client | PENDING | PENDING | PENDING | PENDING | PENDING |
| 246 | `WaypointRoutePlanner` | Navigation & waypoints | RETIRED — removed from active client | PENDING | PENDING | PENDING | PENDING | PENDING |
| 247 | `WaypointExport` | Navigation & waypoints | RETIRED — removed from active client | PENDING | PENDING | PENDING | PENDING | PENDING |
| 248 | `WaypointImport` | Navigation & waypoints | RETIRED — removed from active client | PENDING | PENDING | PENDING | PENDING | PENDING |
| 249 | `WaypointFolder` | Navigation & waypoints | RETIRED — removed from active client | PENDING | PENDING | PENDING | PENDING | PENDING |
| 250 | `WaypointSearch` | Navigation & waypoints | RETIRED — removed from active client | PENDING | PENDING | PENDING | PENDING | PENDING |
| 251 | `AutoCraftQueue` | Crafting & economy | PLANNED | PENDING | PENDING | PENDING | PENDING | PENDING |
| 252 | `RecipeAssistant` | Crafting & economy | PLANNED | PENDING | PENDING | PENDING | PENDING | PENDING |
| 253 | `CraftingPlanner` | Crafting & economy | PLANNED | PENDING | PENDING | PENDING | PENDING | PENDING |
| 254 | `SmeltingQueue` | Crafting & economy | PLANNED | PENDING | PENDING | PENDING | PENDING | PENDING |
| 255 | `FuelEstimator` | Crafting & economy | PLANNED | PENDING | PENDING | PENDING | PENDING | PENDING |
| 256 | `VillagerTradeAssistant` | Crafting & economy | PLANNED | PENDING | PENDING | PENDING | PENDING | PENDING |
| 257 | `TradePriceTracker` | Crafting & economy | PLANNED | PENDING | PENDING | PENDING | PENDING | PENDING |
| 258 | `BrewingAssistant` | Crafting & economy | PLANNED | PENDING | PENDING | PENDING | PENDING | PENDING |
| 259 | `FarmingPlanner` | Crafting & economy | PLANNED | PENDING | PENDING | PENDING | PENDING | PENDING |
| 260 | `CropGrowthTimer` | Crafting & economy | PLANNED | PENDING | PENDING | PENDING | PENDING | PENDING |
| 261 | `AutoFarm` | Farming & automation | PLANNED | PENDING | PENDING | PENDING | PENDING | PENDING |
| 262 | `TreeFarmAssist` | Farming & automation | PLANNED | PENDING | PENDING | PENDING | PENDING | PENDING |
| 263 | `CropReplant` | Farming & automation | PLANNED | PENDING | PENDING | PENDING | PENDING | PENDING |
| 264 | `AutoReplant` | Farming & automation | PLANNED | PENDING | PENDING | PENDING | PENDING | PENDING |
| 265 | `HarvestHelper` | Farming & automation | PLANNED | PENDING | PENDING | PENDING | PENDING | PENDING |
| 266 | `FishingLootTracker` | Farming & automation | PLANNED | PENDING | PENDING | PENDING | PENDING | PENDING |
| 267 | `FishingBiteAlert` | Farming & automation | PLANNED | PENDING | PENDING | PENDING | PENDING | PENDING |
| 268 | `AnimalBreedingTimer` | Farming & automation | PLANNED | PENDING | PENDING | PENDING | PENDING | PENDING |
| 269 | `MobFarmCounter` | Farming & automation | PLANNED | PENDING | PENDING | PENDING | PENDING | PENDING |
| 270 | `SpawnerEfficiencyHUD` | Farming & automation | PLANNED | PENDING | PENDING | PENDING | PENDING | PENDING |
| 271 | `InventorySorter` | Inventory & item tools | PLANNED | PENDING | PENDING | PENDING | PENDING | PENDING |
| 272 | `InventorySearch` | Inventory & item tools | PLANNED | PENDING | PENDING | PENDING | PENDING | PENDING |
| 273 | `ItemTagFilter` | Inventory & item tools | PLANNED | PENDING | PENDING | PENDING | PENDING | PENDING |
| 274 | `ItemBlacklist` | Inventory & item tools | PLANNED | PENDING | PENDING | PENDING | PENDING | PENDING |
| 275 | `ItemWhitelist` | Inventory & item tools | PLANNED | PENDING | PENDING | PENDING | PENDING | PENDING |
| 276 | `StackMergeHelper` | Inventory & item tools | PLANNED | PENDING | PENDING | PENDING | PENDING | PENDING |
| 277 | `ShulkerPreview` | Inventory & item tools | PLANNED | PENDING | PENDING | PENDING | PENDING | PENDING |
| 278 | `ShulkerSorter` | Inventory & item tools | PLANNED | PENDING | PENDING | PENDING | PENDING | PENDING |
| 279 | `ContainerQuickMove` | Inventory & item tools | PLANNED | PENDING | PENDING | PENDING | PENDING | PENDING |
| 280 | `InventoryUndoLog` | Inventory & item tools | PLANNED | PENDING | PENDING | PENDING | PENDING | PENDING |
| 281 | `DurabilityPredictor` | Item inspection | PLANNED | PENDING | PENDING | PENDING | PENDING | PENDING |
| 282 | `EnchantmentInspector` | Item inspection | PLANNED | PENDING | PENDING | PENDING | PENDING | PENDING |
| 283 | `ItemValueHUD` | Item inspection | PLANNED | PENDING | PENDING | PENDING | PENDING | PENDING |
| 284 | `ItemCompareHUD` | Item inspection | PLANNED | PENDING | PENDING | PENDING | PENDING | PENDING |
| 285 | `PotionEffectInspector` | Item inspection | PLANNED | PENDING | PENDING | PENDING | PENDING | PENDING |
| 286 | `FoodValueHUD` | Item inspection | PLANNED | PENDING | PENDING | PENDING | PENDING | PENDING |
| 287 | `RepairCostHUD` | Item inspection | PLANNED | PENDING | PENDING | PENDING | PENDING | PENDING |
| 288 | `AnvilPlanner` | Item inspection | PLANNED | PENDING | PENDING | PENDING | PENDING | PENDING |
| 289 | `SmithingPlanner` | Item inspection | PLANNED | PENDING | PENDING | PENDING | PENDING | PENDING |
| 290 | `BundlePreview` | Item inspection | PLANNED | PENDING | PENDING | PENDING | PENDING | PENDING |
| 291 | `FPSLimiter` | Performance & diagnostics | PLANNED | PENDING | PENDING | PENDING | PENDING | PENDING |
| 292 | `FrameTimeGraph` | Performance & diagnostics | PLANNED | PENDING | PENDING | PENDING | PENDING | PENDING |
| 293 | `ChunkUpdateHUD` | Performance & diagnostics | PLANNED | PENDING | PENDING | PENDING | PENDING | PENDING |
| 294 | `EntityTickProfiler` | Performance & diagnostics | PLANNED | PENDING | PENDING | PENDING | PENDING | PENDING |
| 295 | `RenderCostHUD` | Performance & diagnostics | PLANNED | PENDING | PENDING | PENDING | PENDING | PENDING |
| 296 | `MemoryLeakWatch` | Performance & diagnostics | PLANNED | PENDING | PENDING | PENDING | PENDING | PENDING |
| 297 | `GCMonitor` | Performance & diagnostics | PLANNED | PENDING | PENDING | PENDING | PENDING | PENDING |
| 298 | `NetworkGraph` | Performance & diagnostics | PLANNED | PENDING | PENDING | PENDING | PENDING | PENDING |
| 299 | `PacketRateHUD` | Performance & diagnostics | PLANNED | PENDING | PENDING | PENDING | PENDING | PENDING |
| 300 | `ClientDiagnostics` | Performance & diagnostics | PLANNED | PENDING | PENDING | PENDING | PENDING | PENDING |

## C. Tiêu chuẩn hoàn thành cho từng module

1. Đối chiếu đủ 5 client; ghi chính xác tên module tương đương và đường dẫn/tài liệu nguồn, hoặc N/A.
2. Mã độc lập dùng Fabric API/Yarn 1.21.1 trong package `dev.gtpclient`; không phụ thuộc Meteor.
3. Có tối thiểu 5 setting thực sự được runtime đọc (nếu module có thể cấu hình), có giới hạn và mô tả rõ.
4. Có handler tick/render/event thật; bật/tắt phải cleanup, không để trạng thái gamma/FOV/renderer/velocity bị kẹt.
5. Scan có ngân sách mỗi tick, giới hạn kết quả và chỉ đọc chunk client đã tải.
6. Kiểm tra null player/world, đổi dimension, disconnect, respawn, toggle liên tục và xung đột module.
7. Unit/static tests; build chính xác MC 1.21.1; in-game test trước khi đánh dấu TESTED.
8. Trạng thái theo luồng: PLANNED → CODED → STATIC_CHECKED → BUILT → IN_GAME_TESTED.

## D. Nguồn tham chiếu
- Meteor Client: https://github.com/MeteorDevelopment/meteor-client
- Wurst: https://github.com/Wurst-Imperium/Wurst7
- LiquidBounce: https://liquidbounce.net/docs/modules/overview
- BleachHack: https://bleachhack.org/
- ThunderHack Recode (archived): https://github.com/Pan4ur/ThunderHack-Recode

## E. Ràng buộc 1.21.1
- Minecraft 1.21.1 có Trident, không có item vanilla tên Spear.
- BaseFinder/ESP chỉ có thể phân tích chunk/dữ liệu client đã nhận; không đọc được chunk ẩn hoặc chưa tải.
- Lớp trong `dev.baoplus.addon` dùng kiến trúc Meteor; phải port sang standalone trước khi được tính.
- Không quảng cáo anti-cheat bypass hoặc tác động server-authoritative khi chưa có test lặp lại trên server cho phép.
