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
- 150 module names currently registered in standalone `dev.gtpclient`.
- 150 additional module proposals in the 300-entry backlog.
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
Current source has 150 unique standalone registrations. No Gradle build, JAR packaging or Minecraft runtime test has been run for this update. The 150 proposed entries are a roadmap, not implemented code.
