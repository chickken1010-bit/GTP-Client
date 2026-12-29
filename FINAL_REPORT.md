# GTP Client Standalone — Final report

**Date:** 2026-12-30  
**Target:** Minecraft Java 1.21.1 / Fabric / Java 21  
**Release:** 1.1.0  
**Repository:** https://github.com/chickken1010-bit/GTP-Client/tree/standalone-client  
**Latest source commit:** `f154fa0c360a4c9bbc339fc76d36a81273f06929`

## Delivered

A standalone Fabric client JAR that does not require Meteor Client. The registry now contains **82 modules**: the original 73 plus nine modules ported from the remaining legacy roadmap.

New modules:
- **AutoMine:** continues mining the targeted block while the attack key is held, with a per-minute limit.
- **NukerArea:** mines a bounded radius around the targeted block while attack is held; unbreakable blocks are skipped.
- **InventorySorter:** sorts the main inventory, optionally including the hotbar; only runs while the player inventory is open and the cursor is empty.
- **AutoFirework:** uses a hotbar rocket when elytra horizontal speed falls below the configured threshold, with cooldown and use limits.
- **AutoTPA:** accepts teleport requests only from exact names in the whitelist. Configure with `/gtp tpa whitelist name1,name2`.
- **AutoSellMacro:** sends one validated command when enabled. Configure with `/gtp sell set sell all`.
- **AntiTrap:** detects nearby block/cobweb traps; automatic pearl use is off by default.
- **NoRenderParticles:** lowers local particle quality and restores the previous setting when disabled.
- **EntityCullHint:** lowers vanilla entity render-distance scaling and restores the previous value when disabled.

Additional work:
- Persistent settings and ClickGUI controls for the new modules.
- ServerSafe blocks the newly added automation modules.
- Added input validation tests for TPA whitelist matching and sell-command validation.
- Updated the module catalogue, audit and install documentation to 82 entries and version 1.1.0.

## Build and verification

**GitHub Actions run #592 succeeded:**  
https://github.com/chickken1010-bit/GTP-Client/actions/runs/52622731281

The run completed `gradle clean test build --no-daemon`, verified the standalone JAR and 82-entry registry, and uploaded the artifact. It included the eight JUnit tests (five existing GUI/input tests and three new chat-input validation tests).

The downloaded JAR was independently checked in this workspace:
- ZIP/JAR integrity check passed.
- Confirmed the standalone entrypoint, ClickGUI, AdvancedFeatures, ModuleInputRules, ModuleManager, HUD, Fabric metadata and mixin configuration are present.
- JAR size: 89,976 bytes.
- JAR SHA-256: `aedea6ee3f103e3bf0a1fd1d63558d850901be1e3fdc6059a833b36efc5f68b0`.

The CI artifact was built from the 1.1.0 source baseline immediately before the final version-label-only source commit. The module behavior and tests are included; the final watermark/command version text update is in the current branch but not in this artifact. A follow-up build was started for that final source head.

## Install

1. Use a Minecraft Java 1.21.1 Fabric instance, Fabric Loader 0.16.10 or newer, Fabric API for 1.21.1, and Java 21.
2. Copy `gtp-client-standalone-1.1.0.jar` into that instance's `mods` folder.
3. Launch the instance. Press **Right Shift**, or type **`/gtp gui`** in chat to open the ClickGUI.
4. Tap **ON/OFF** to toggle a module. Tap **`>`** to open settings, then use **− / +** for numeric options.

Mod Menu is optional. Meteor Client is not required. Optional performance mods are separate and are not bundled.

## Remaining verification

The CI build and automated tests pass, but they do not launch Minecraft or exercise the graphics pipeline. No live Zalith/Android session or device screenshot was available, so touchscreen feel, scaling, rendering, memory use and actual in-game FPS remain unverified on physical hardware.

AutoMine and NukerArea still rely on server-authoritative block breaking. AutoTPA and AutoSellMacro send normal server commands; server permissions, cooldowns and anti-cheat rules can reject them. This client does not claim anti-cheat, anti-xray or server-permission bypasses.