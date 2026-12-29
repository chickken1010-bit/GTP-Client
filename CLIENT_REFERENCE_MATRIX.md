# BảoPlusClient — 5-client reference matrix

This document defines the benchmark method for the 300-module target. It does not claim that five foreign clients' source code has been merged.

## Five reference clients
1. Meteor Client — module categories, settings, combat/world utilities, HUD and extensibility.
2. Wurst — accessible click-GUI, player/entity overlays, utility modules and keybind ergonomics.
3. LiquidBounce — configurable combat/movement modules, target selection and visual feedback.
4. BleachHack — Fabric utility modules, world scanning and survival/QoL features.
5. ThunderHack Recode — combat/HUD/visual workflow. Its public repository is archived; historical reference only.

Every module in [MODULE_CATALOG_300.md](MODULE_CATALOG_300.md) is assigned all five review lenses. During implementation, record the exact counterpart and source path in each client, or mark N/A when no equivalent exists. Do not invent parity. Write independent BảoPlus code against Fabric/Yarn 1.21.1; review licenses before reusing any source.

## Target count
- 172 unique module names currently registered in standalone `dev.gtpclient` (verified against `ModuleManager`).
- 128 additional module proposals remain in the 300-entry backlog.
- Registration alone does not prove a working handler or in-game behavior.
- Every module must have meaningful settings, runtime behavior, cleanup, bounded performance and tests before being marked complete.

## Existing standalone work
- BaseFinder/StashFinder/QuartzDetector: radius, vertical range, thresholds and scan interval; only loaded chunks are inspected.
- HoleESP: radius, scan interval and result cap.
- PlayerESP/EntityESP/StorageESP: through-wall render toggles.
- NameTags is currently a 2D HUD list, not a world-space billboard.
- Combat setting wiring exists for KillAura, AimAssist, TriggerBot, AutoClicker and Velocity; runtime behavior still needs in-game verification.

## Known standalone gaps
Crystal placement/break sequencing, respawn anchor workflow, bow/crossbow trajectory, mace fall-height and target alignment, Elytra/firework controls, and Trident/Riptide still need dedicated standalone implementation. Similarly named classes under `dev.baoplus.addon` use Meteor addon architecture and do not prove standalone availability.

## Quality gates
Build with exact MC 1.21.1 + Fabric Loader/Yarn versions; verify mixins and render-state restoration; test in single-player then a private server; confirm settings persist and affect behavior; benchmark scanners; test cleanup and null/world-change cases. No anti-cheat bypass claims without repeatable permitted-server tests.

## Verification boundary
Current source has 172 unique standalone registrations. CI run #652 (commit `026c5c8`) passed Gradle build, tests, standalone JAR verification and artifact upload. No live Minecraft runtime test has been run for this update. The remaining 128 entries in the 300-entry roadmap are proposals, not implemented code.


## 2026-12-30 implementation batch: loaded-chunk world intelligence

Added dedicated standalone scanners for OreDensityAnalyzer, AncientDebrisFinder, DiamondVeinFinder, SpawnerFinder, TrialChamberFinder, VaultFinder, ChestClusterFinder, ShulkerClusterFinder, BarrelClusterFinder, HopperClusterFinder and FurnaceClusterFinder.

Implementation is independent Java/Fabric code in `WorldScanFeatures` and `WorldScanRenderer`. Each scanner has bounded radius, vertical range, scan interval, result cap and ARGB marker color. Work is budgeted to 256 block checks per active scanner per client tick. Only already-loaded chunks are inspected; no hidden chunk requests are made. Results clear on disable, world changes and invalid player/world context.

Five-client research remains a separate evidence gate: do not mark a client's column as matched or N/A until the exact counterpart or absence has been checked in that client's source. The batch uses public feature lists and repository structures as design references only; no GPL source was copied. Wurst7 official repository: https://github.com/Wurst-Imperium/Wurst7 (GPL-3.0). Meteor, LiquidBounce and ThunderHack Recode also require GPL compliance if source is copied. BleachHack's published feature page is an older 1.2.5 list and its public releases shown on the site are 1.20.4/1.19.4, so it is a historical feature reference rather than a 1.21.1 API source.


## Five-client source audit — first 11 coded scanners

The 11 scanner modules now have per-client source mapping in `MODULE_CATALOG_300.md`. Verified examples include Meteor `render/Xray.java` and `render/StorageESP.java`; Wurst `XRayHack.java`, `SearchHack.java`, and ChestESP groups for shulker boxes, barrels, hoppers and furnaces; LiquidBounce `ModuleXRay.kt` and `ModuleStorageESP.kt`; BleachHack `Xray.java`, `Search.java`, and `StorageESP.java`; ThunderHack Recode `render/XRay.java` and `render/StorageEsp.java`. These are design counterparts, not copied source.

For TrialChamberFinder and VaultFinder, Wurst's `XRayHack.java` explicitly includes `trial_spawner` and `vault` in its block list. BleachHack's publicly published source line is 1.19.4, before Trial Chambers/Vault blocks, so those two rows are marked N/A for BleachHack. Meteor, LiquidBounce and archived ThunderHack remain PENDING for these two features until exact source-level evidence is checked. SpawnerFinder counterparts in some clients are generic XRay block whitelists, not dedicated spawner-finder modules; the catalog says so rather than claiming exact parity.


## Batch 2 — block ESP scanners

Added standalone `BlockESP`, `OreESP`, `SpawnerESP`, `PortalESP`, `BedrockESP`, `ObsidianESP`, `RedstoneESP`, `ChestESP` and `ShulkerESP`. They reuse the bounded loaded-chunk scanner/renderer with independent settings and per-module colors. The generic BlockESP has a configurable block-ID whitelist. Per-client source analogues are XRay/StorageESP families: Meteor `render/Xray.java` and `render/StorageESP.java`; Wurst `XRayHack.java` and `ChestEspHack.java`/ShulkerBoxesGroup; LiquidBounce `ModuleXRay.kt` and `ModuleStorageESP.kt`; BleachHack `Xray.java` and `StorageESP.java`; archived ThunderHack `XRay.java` and `StorageEsp.java`. These are documented as related implementation patterns, not one-to-one parity claims.


## Batch 3 — entity overlay modules

Added MobESP, HostileESP, PassiveESP, AnimalESP, VillagerESP, ProjectileESP, VehicleESP, BoatESP, MinecartESP and DroppedItemESP. These use the client world entity list only, with per-module range, maximum targets, ARGB color, self-exclusion and alive-state settings. Rendering is isolated in `EntityOverlayRenderer`; it does not request or infer entities outside the client-loaded world. The five-client source audit for these ten rows remains pending until exact counterpart paths are checked.
\n\n## Verification correction — 2026-12-30\nThe exact registry count is 172 unique names. The earlier 150-count and 150-proposal wording in this document was stale and is superseded by this section. Registration remains distinct from a completed feature; grouped services and inherited logic still require per-feature audit. CI run #652 passed, but no live client/Android test is claimed.\n