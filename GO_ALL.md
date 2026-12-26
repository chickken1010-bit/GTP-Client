# go_all — BảoPlusClient continuous development rules

## Execution policy
- Continue from the current repository state and implement work, not just plans.
- Do not ask for approval between normal development steps. Ask only for a truly blocking decision that cannot be safely inferred.
- Do not stop because a module count looks sufficient. There is no fixed upper module cap; continue adding distinct, useful modules while there is useful work to do.
- Never pad the registry with empty classes, duplicate behavior, inert toggles or cosmetic-only entries.
- Do not run Gradle, CI, packaging or release builds unless the user explicitly asks. Source inspection, static consistency checks and documentation are allowed.
- If a source issue is found, fix it and continue. Isolate optional module failures so one module cannot stop the client.
- Keep all project changes on the BảoPlusClient branch and keep the legacy Meteor addon source excluded from the independent client build.
- Record implementation state accurately. Do not claim compile, runtime, device or multiplayer tests unless they actually ran.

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
1. Finish auditing inherited module behavior and state cleanup.
2. Migrate existing feature-specific settings to ModuleSetting, then expose all controls in ClickGUI.
3. Replace remaining central tick logic with isolated feature handlers.
4. Add genuinely new modules in small feature packs, with bounded work and cleanup.
5. Expand the HUD editor from Core/Telemetry groups to independent elements. Profile JSON save/load/import/export and an in-client profile manager are implemented.
6. Add settings/theme customization and resolution-aware GUI layout.
7. Add automated tests and runtime/device test instructions. Do not execute builds until requested.

## Verification language
- "Registered" means present in ModuleManager.
- "Implemented in source" means code exists but may not compile or run yet.
- "Build verified" requires a successful build run.
- "Runtime verified" requires in-game testing on the target Minecraft version.
- "Device verified" requires testing on the actual Android/Zalith environment.
