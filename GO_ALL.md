# go_all — BảoPlusClient continuous development rules

## Execution policy
- Continue from the current repository state and implement work, not just plans.
- Do not ask for approval between normal development steps. Ask only for a truly blocking decision that cannot be safely inferred.
- Do not stop because a module count looks sufficient. There is no fixed upper module cap; continue adding distinct, useful modules while there is useful work to do.
- Never pad the registry with empty classes, duplicate behavior, inert toggles or cosmetic-only entries.
- Do not run Gradle, CI, packaging or release builds unless the user explicitly asks. Source inspection, static consistency checks and documentation are allowed.
- If a source issue is found, fix it and continue. Isolate optional module failures so one module cannot stop the client.
- Keep all project changes on the BảoPlusClient branch and keep the legacy Meteor addon source excluded from the independent client build.
- Record implementation state accurately in `GO_ALL_STATE.md` after each substantial work batch. Do not claim compile, runtime, device or multiplayer tests unless they actually ran.
- A handoff or near-finished response is not a project completion signal. Continue the next useful improvement while the session is active; if the session ends, leave a precise checkpoint for the next run.

## Product constraints
- Product: BảoPlusClient, independent Minecraft Java 1.21.1 Fabric client.
- Meteor is a UX/architecture reference only; no Meteor runtime dependency or copied brand assets.
- Target runtime: Java 21, Fabric Loader 0.16.10, Fabric API 0.116.1+1.21.1.
- Feature groups: Combat, Movement, Player, Render, World, Exploit, Misc, Automation, HUD and Utility.
- Client-side scanners may inspect only data already loaded and known to the client.
- Gameplay automation must remain within permitted gameplay and authorized test environments; no server disruption, unauthorized access, or protection bypass.

## Architecture direction
- ModuleManager: dynamic registry and category index.
- ModuleSetting: typed validation, serialization, conditional visibility and nested groups.
- ModuleSettingsCatalog: module-specific setting definitions.
- ModuleRuntime: isolated per-module tick handlers and error reporting.
- ModuleDependencyManager: conflict/dependency rules.
- ModuleKeybindManager: per-module rising-edge keybind dispatch.
- ConfigManager: per-module enabled state, settings and keybind persistence.
- GUI: floating category windows, persistent layout, searchable module registry and per-module settings/keybinds. Theme palette/opacity/layout controls are implemented; the HUD editor currently supports two persistent movable/resizable groups, with independent element editing still in progress.
- HUD, render and world-scanning systems remain separate feature services.

## Current work order
1. Audit inherited module behavior, conflicts and state cleanup.
2. Audit all 149 module settings definitions for runtime effect, edge cases and cleanup; keep improving modules even though every registration now has a typed settings definition.
3. Expand HUD editing from Core/Telemetry groups to independently movable, styled elements.
4. Continue adding genuinely new modules without a fixed cap; reject duplicates and inert entries.
5. Add automated tests for registry integrity, setting validation, serialization and lifecycle cleanup.
6. Improve resolution-aware GUI layout and accessibility controls.
7. Keep build/runtime/device verification pending until the user explicitly requests a build or test.

## Verification language
- "Registered" means present in ModuleManager.
- "Implemented in source" means code exists but may not compile or run yet.
- "Build verified" requires a successful build run.
- "Runtime verified" requires in-game testing on the target Minecraft version.
- "Device verified" requires testing on the actual Android/Zalith environment.
