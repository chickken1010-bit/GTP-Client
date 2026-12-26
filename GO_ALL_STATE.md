# GO_ALL_STATE — BảoPlusClient

Updated: 2026-12-27
Active branch: `baoplus-client`
Latest verified source commit: `21f6d787c398e397358a84dd44afc493bfe9137d`
Build verification was explicitly requested by the user.

## Verified source inventory
- Module registrations: 149.
- Unique registration names: 149; no duplicate registration names in the audited source.
- Typed settings catalog cases: 103; all 103 case names resolve to unique registered modules.
- Modules still awaiting module-specific typed-settings migration: 46.
- Module audit rows: 149.
- Independent mod ID: `baoplusclient`.
- Independent entrypoint: `dev.gtpclient.GTPClient`; legacy Meteor addon sources remain excluded.
- Latest GitHub Actions build and JAR verification: **success**, run [#455](https://github.com/chickken1010-bit/GTP-Client/actions/runs/52010628705), source commit `21f6d787c398e397358a84dd44afc493bfe9137d`.
- Gradle `build` completed, including `:compileJava`, `:compileTestJava`, and `:test`.
- Artifact: `baoplusclient-mc1.21.1`, 186,275 bytes, artifact ID `17936507498`. It expires 2027-01-25.
- In-game, multiplayer-server and Android/Zalith device tests remain unverified.

## Work completed in this batch
- Corrected the stale build workflow assumptions: independent mod ID, module count, artifact naming and install instructions.
- Added dynamic checks for unique module registrations, audit-row parity, expected independent classes and absence of Meteor/legacy addon classes.
- Fixed compiler issues found by actual CI:
  - Count armor slots by iterating the `Iterable` API instead of calling unsupported `.stream()`.
  - Added missing `MinecraftClient` and `BlockRadar` imports.
  - Converted typed `Double` settings explicitly to `float` for Timer and AimAssist.
  - Fixed the WorldBorder alert string and its cooldown state.
- Restored the build workflow to manual-only triggering after the requested verification.
- Updated README and inventory documentation to 103 typed-settings definitions and 46 remaining migrations.

## Next work — continue without treating this as a finish line
1. Audit all 103 typed-setting definitions against the live runtime. Remove or wire any setting that currently has no effect.
2. Migrate the 46 remaining modules in coherent feature groups, with real behavior, validation and cleanup—not cosmetic settings.
3. Audit inherited module behavior, conflict rules, lifecycle/state restoration and tick-handler failure handling.
4. Expand the HUD editor from composite Core/Telemetry groups to independently movable, resizable, styled and hideable HUD elements.
5. Add tests for registry/category integrity, setting validation, lifecycle cleanup, config/profile round trips, and HUD layout bounds.
6. Continue adding distinct useful modules beyond 149 whenever genuine feature gaps remain. There is no fixed module cap.
7. Keep build/runtime/device claims evidence-based. The workflow is manual-only; temporarily trigger CI only when a build/test is explicitly requested, then restore manual-only triggering.

## Accuracy rules
- Registered != implemented.
- Catalogued setting != runtime-connected setting.
- Source test != executed test.
- Build verified != runtime verified.
- Never overwrite the archived Meteor-addon branch or merge this independent client into `main` without explicit direction.
