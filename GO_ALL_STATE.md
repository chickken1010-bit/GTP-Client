# GO_ALL_STATE — BảoPlusClient

Updated: 2026-12-27
Active branch: `baoplus-client`
Independent alias branch: `baoplus-independent` (kept synchronized)
Legacy Meteor-addon archive: `baoplus-meteor-addon-archive` (preserved)
Independent mod ID: `baoplusclient`
Independent entrypoint: `dev.gtpclient.GTPClient`

## Verified source inventory
- Module registrations: 149.
- Unique registration names: 149; no duplicate registration names.
- Typed settings catalog cases: 117; all 117 case names resolve to unique registered modules.
- Modules awaiting a module-specific typed-settings migration: 32.
- Module audit rows: 149.
- Workflow checks the independent mod ID, required classes, absence of Meteor/legacy addon classes, unique module registrations, and parity between source registry and audit rows.
- Latest successful Gradle build and standalone JAR verification: run [#52011465213](https://github.com/chickken1010-bit/GTP-Client/actions/runs/52011465213), commit `bbe98a99bd000b658a96db9f66b7d0f5682845d9`.
- Build passed `:compileJava`, `:compileTestJava`, `:test`, standalone JAR inspection, source inventory checks and artifact upload.
- Artifact: `baoplusclient-mc1.21.1`, 190,732 bytes, artifact ID `17937071402`; expires 2027-01-25.
- In-game, multiplayer-server and Android/Zalith device tests remain unverified.
- The workflow is restored to manual-only triggering after the requested verification run.

## Work completed
- Corrected stale CI identity, artifact naming, install notes and hard-coded module-count checks.
- Added runtime-connected typed settings across combat, movement, player automation, render, world scanning and HUD systems.
- Added bounded per-module scanner settings for BaseFinder, StashFinder, QuartzDetector, StorageESP, PortalFinder and NewChunks.
- Fixed bounded collection compile errors in BaseFinder by declaring ordered sets with their concrete LinkedHashSet type.
- Expanded the HUD layout system to persist per-element position, visibility and scale in addition to Core/Telemetry group layout.
- Converted 41 telemetry HUD renderers and 14 core HUD elements to independent layout transforms.
- Rebuilt the HUD editor with an element list, selection, drag-to-move, right-click visibility toggle, wheel scaling, Home reset, plus group drag/resize/hide.
- Updated README and marked the old Meteor-addon progress/catalogue documents as historical archives.

## Latest HUD editor verification
- Per-element HUD layout manager, render transforms, and editor UI passed Gradle CI in run [52012021073](https://github.com/chickken1010-bit/GTP-Client/actions/runs/52012021073).
- 41 telemetry HUD renderers and 14 core HUD elements use independent position/visibility/scale state.
- Per-element color/font styling and add/remove controls are not implemented yet.

## Immediate next work
1. Build and verify the per-element HUD editor; fix any API/compiler issues revealed by CI.
2. Test actual HUD positioning, scaling, visibility, reset and persistence in-game.
3. Audit every typed setting against live runtime behavior; wire or remove settings that do not affect their feature.
4. Migrate the remaining 32 modules in coherent feature groups with real behavior, validation and cleanup.
5. Audit inherited module behavior, conflict rules, lifecycle/state restoration and tick-handler failure handling.
6. Add tests for registry/category integrity, settings, lifecycle cleanup, config/profile round trips and HUD layout bounds.
7. Continue adding distinct useful modules beyond 149 whenever real feature gaps remain. There is no fixed module cap.

## Accuracy rules
- Registered != implemented.
- Catalogued setting != runtime-connected setting.
- Source test != executed test.
- Build verified != runtime verified.
- Never overwrite the archived Meteor-addon branch or merge this independent client into `main` without explicit direction.
