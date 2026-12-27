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
- Typed settings catalog cases: 149; all 149 case names resolve to unique registered modules.
- Modules awaiting a module-specific typed-settings migration: 0.
- Module audit rows: 149.
- Workflow checks the independent mod ID, required classes, absence of Meteor/legacy addon classes, unique module registrations, and parity between source registry and audit rows.
- Latest successful Gradle build and standalone JAR verification: run [#52014202258](https://github.com/chickken1010-bit/GTP-Client/actions/runs/52014202258), commit `02aa37cbcb1691ad4d31157245108508ef14ed69`.
- Build passed `:compileJava`, `:compileTestJava`, `:test` (7 tests), standalone JAR inspection, source inventory checks and artifact upload.
- Artifact: `baoplusclient-mc1.21.1`, 211,405 bytes, artifact ID `17937925982`; expires 2027-01-25.
- In-game, multiplayer-server and Android/Zalith device tests remain unverified.
- Added a registry integrity test covering all 149 module registrations, per-module setting-ID uniqueness, and default-value serialization round trips.
- Canonicalized multi-select setting serialization so Set iteration order cannot destabilize profile round trips.
- Added a Google-hosted Maven Central mirror fallback after CI hit transient HTTP 429 throttling.
- The workflow is restored to manual-only triggering and now asserts exact parity between registered modules and unique typed settings cases.

## Work completed
- Corrected stale CI identity, artifact naming, install notes and hard-coded module-count checks.
- Added runtime-connected typed settings across combat, movement, player automation, render, world scanning and HUD systems.
- Added bounded per-module scanner settings for BaseFinder, StashFinder, QuartzDetector, StorageESP, PortalFinder and NewChunks.
- Fixed bounded collection compile errors in BaseFinder by declaring ordered sets with their concrete LinkedHashSet type.
- Expanded the HUD layout system to persist per-element position, visibility and scale in addition to Core/Telemetry group layout.
- Hardened waypoint storage with versioned rows, legacy migration, per-row corruption recovery, bounded count and atomic writes.
- Hardened profile loading with active-profile fallback, settings-before-enable ordering, unique keybind restoration and atomic JSON writes.
- Converted 41 telemetry HUD renderers and 14 core HUD elements to independent layout transforms.
- Rebuilt the HUD editor with an element list, selection, drag-to-move, right-click visibility toggle, wheel scaling, Home reset, plus group drag/resize/hide.
- Updated README and marked the old Meteor-addon progress/catalogue documents as historical archives.

## Latest HUD editor verification
- Per-element HUD layout manager, render transforms, and editor UI passed Gradle CI in run [52013674941](https://github.com/chickken1010-bit/GTP-Client/actions/runs/52013674941).
- 41 telemetry HUD renderers and 14 core HUD elements use independent position/visibility/scale state.
- Per-element color/font styling and add/remove controls are not implemented yet.

## Latest reconnect, automation and settings verification
- AutoReconnect now has bounded retry delay and maximum attempts per disconnect.
- AutoGG has a configurable outgoing message, cooldown and multiplayer-only guard.
- AutoRespawn delay, InventoryMove screen permissions, AntiBlindness toggles, Jesus surface behavior, Flight speed and NoFall distance settings are connected to runtime behavior.
- These changes passed Gradle CI and standalone JAR verification in run 52012638476.

## Latest module settings verification
- All 149 registrations have unique typed settings definitions; no registered module is missing a definition.
- Runtime wiring covers combat, movement, player automation, render, scanning, HUD, reconnect, and ServerSafe policy controls. Continue auditing actual behavior; catalog presence alone is not proof of runtime effect.
- The 149-case catalog, PlayerESP self-render control, ServerSafe policy, HUD element editor, ModuleRuntime lifecycle hardening and detailed settings round-trip tests passed CI in run 52014263104.

## Latest verified lifecycle update
- Hardened ModuleRuntime lifecycle registration against duplicate callbacks.
- Prevented disable callbacks from being executed twice when their own cleanup throws; enable failures still attempt one cleanup pass.
- These changes passed CI in run 52013674941.

## Immediate next work
1. Test actual HUD positioning, scaling, visibility, reset and persistence in-game.
2. Add per-element color/font styling and safe add/remove controls to the HUD editor.
3. Audit every typed setting against live runtime behavior; wire or remove settings that do not affect their feature.
4. Audit all 149 module settings definitions for actual runtime effect, edge cases and cleanup; continue improving behavior beyond catalog coverage.
5. Audit inherited module behavior, conflict rules, lifecycle/state restoration and tick-handler failure handling.
6. Add tests for registry/category integrity, settings, lifecycle cleanup, config/profile round trips and HUD layout bounds.
7. Continue adding distinct useful modules beyond 149 whenever real feature gaps remain. There is no fixed module cap.

## Accuracy rules
- Registered != implemented.
- Catalogued setting != runtime-connected setting.
- Source test != executed test.
- Build verified != runtime verified.
- Never overwrite the archived Meteor-addon branch or merge this independent client into `main` without explicit direction.

## Meteor GUI port — 2026-12-27
- Began GUI-only Meteor migration on `baoplus-client`; gameplay/module implementations and the archived addon source tree were not changed.
- Updated the independent ClickGUI to use a translucent backdrop and a compact settings panel positioned beside its owning category window where screen space permits.
- Updated the default palette to a charcoal/amber Meteor-inspired theme while retaining BảoPlus theme persistence.
- Added `METEOR_GUI_PORT.md` with upstream source revision, Minecraft GUI API compatibility findings, scope boundaries, and remaining work.
- These GUI edits have not yet been built or visually tested. Do not describe the GUI as a complete 1:1 Meteor port until the compatible upstream widget/window/theme layer is migrated and verified.

- Confirmed a version-matched upstream GUI baseline: Meteor Client `v0.5.8` commit `37c5c5c640ba9c66721e824c62e84bf1223c9cd6` targets Minecraft 1.21.1 / Yarn 1.21.1+build.3. The newer upstream `master` GUI uses incompatible newer Minecraft APIs and will not be copied blindly.
- Reworked module setting rows into compact typed controls (boolean checkboxes and numeric sliders/value labels). This remains an adapted BảoPlus renderer, not yet the complete upstream widget toolkit.
- Hardened GUI viewport clamping so resized/moved category windows remain within the visible game area instead of being pushed partly below the screen.
- Added `ModuleSettingsScreen`, a dedicated scrollable module-settings window with module enable toggle, keybind capture, typed boolean/numeric controls, and back navigation. Right-clicking a module now opens this screen instead of overlaying settings on the category list.
- Added `ModuleSettingsScreen.class` to the standalone JAR verification list. The new screen and recent GUI edits remain unbuilt/unverified until the manual workflow is run.
- Reworked AutoTotem to track server-confirmed offhand state from InventoryS2CPacket and ScreenHandlerSlotUpdateS2CPacket updates, rather than trusting local optimistic slot changes. It now scans main inventory and hotbar, allows only one pending swap, and waits for a fresh server sync after a missing acknowledgement to avoid repeated speculative swaps/Ghost Totem.
- Added ClientPlayNetworkHandlerInventoryMixin, registered it in gtpclient.mixins.json, and added the mixin class to standalone JAR verification.
- Added AUTOTOTEM_SYNC.md documenting the synchronization state machine and its deliberate wait-for-resync limitation. This is not anti-cheat evasion; build and in-game validation remain pending.
