# LION — GTP Client Standalone

Project: personal Minecraft Java client for Minecraft 1.21.1  
Repository: https://github.com/chickken1010-bit/GTP-Client  
Working branch: `standalone-client`  
Baseline commit: `52ac3dd5c9e08f325a7267ff540cf56e4857338d`  
Baseline CI: Actions run #514 — success  
Platform: Fabric client mod, Java 21; no Meteor dependency.

## Mission

Continue the user's own standalone client rather than the unrelated Alice premium-addon port. Prioritize a polished, responsive ClickGUI that remains usable on Android/Zalith-sized viewports, reliable module controls, settings persistence, clear mobile entry points, and honest build/runtime verification.

## Baseline audit

- Existing catalogue registers 73 module entries in `ModuleManager`.
- Existing ClickGUI has a multi-column category grid, search, click-to-toggle, right-click settings, and wheel scrolling.
- Narrow screens are forced to at least two columns; the current screen has no command-based GUI entry point, making the Right Shift binding awkward on a phone.
- The settings view exposes controls for selected modules, but several displayed settings are not actually adjustable from the view.
- `ConfigManager.load()` reads several performance/world fields that `save()` does not currently write, so those values do not persist reliably.
- Build workflow verifies the standalone jar and module registry; its generated `INSTALL.txt` says 72 modules while the registry check and README say 73.
- Latest successful baseline build is run #514 (2026-12-28); this proves compilation/package checks only, not in-game GUI rendering or Android runtime behavior.
- No LION file existed on this branch before this task.

## Implementation plan

1. Add automated tests for responsive GUI layout helpers and scroll bounds; wire Gradle/GitHub Actions to execute tests.
2. Improve ClickGUI layout for narrow/touch viewports and desktop, clarify active state, and make settings interactions match what the UI displays.
3. Add `/gtp gui` so mobile users can open the interface without a keyboard shortcut.
4. Make all settings loaded by ConfigManager persist when saved.
5. Correct module-count metadata, update README/audit notes, and append per-commit progress here.
6. Verify the final GitHub Actions build, unit tests, JAR metadata and artifact upload. Report physical-device testing separately; do not claim it was performed without an actual game session.

## Constraints

- Keep Minecraft target at 1.21.1, Fabric and Java 21.
- Keep the standalone client independent of Meteor.
- Do not bundle optional performance mods.
- Do not claim server-side bypasses or behavior the client cannot enforce.
- Each completed code change must have a corresponding GitHub commit and a note here.
- No JAR or runtime claim without fresh evidence from the matching workflow/device test.

## Work log

### 2026-12-30 — Task opened

- Confirmed the existing `standalone-client` branch is the correct personal client project.
- Confirmed baseline commit `52ac3dd` and successful Actions run #514.
- Audited current GUI, entrypoint, module registry, config persistence, and build workflow.
- No source changes made yet.

### 2026-12-30 — Test harness correction

- Added JUnit 5 test execution to Gradle and GitHub Actions.
- First test workflow run #518 correctly stopped at test compilation, but exposed that the initial dependency insertion had matched the wrong branch-specific dependency block: JUnit itself was not on the test classpath. This was a build-configuration defect, not a GUI test result.
- Added the JUnit Jupiter dependency to the actual standalone branch dependency block. The next CI run will now exercise the intended missing-layout-helper RED case before implementation.

### 2026-12-30 — Responsive GUI tests (RED)

- Added JUnit 5 and configured GitHub Actions to run `gradle clean test build --no-daemon`.
- First run #518 failed because the initial dependency edit missed the standalone branch's actual dependency block; corrected by adding JUnit to the standalone dependency set.
- Run #519 reached `:compileTestJava` and failed on the expected missing `ClickGuiLayout` class referenced by the narrow-screen, panel-width and scroll-bound tests. This is the intended RED result before implementation.
- Implemented the layout helper, responsive GUI integration and touch entry points in the next commit.

### 2026-12-30 — Touch settings polish and self-review

- Added explicit touch-friendly minus/plus buttons to numeric setting rows. Tapping minus decreases; tapping the row or plus increases. Right-click decrement remains supported.
- Added a RED→GREEN unit test for touch setting direction.
- Added the missing HoleESP radius adjustment; settings dialog click bounds now use the same dimensions as the rendered overlay on narrow viewports.
- Final self-review by the implementer (no separate reviewer tool available): checked ClickGUI grid/scroll calculations, category hit-testing, touch +/- geometry, /gtp gui command registration, settings persistence keys and workflow module-count assertions.
- Live Minecraft GPU/device rendering on Zalith remains unverified because no game session/device is connected to CI.

### 2026-12-30 — GREEN build, artifact verification and handoff

- Final touch-controls commit: `1a43e7a1ff0e8f6b2bdb3bc8e6eb4e3127fdcd78`.
- GitHub Actions run #522 completed successfully: `gradle clean test build --no-daemon`, JAR verification, 73-module registry check and artifact upload all passed.
- All five JUnit layout/interaction helper tests completed under the successful `:test` task.
- Artifact: `gtp-client-standalone-mc1.21.1`; Actions artifact id `18176410691`; run URL: https://github.com/chickken1010-bit/GTP-Client/actions/runs/52594141961.
- Downloaded the artifact ZIP, extracted the JAR, passed `unzip -t`, and confirmed standalone entrypoint, ClickGUI, tested layout helper, Mod Menu entrypoint, Fabric metadata and mixin config.
- JAR SHA-256: `bed796374bae37ec1f6e5d03a88fdee2215c83c8863fcfe2f9a0881e7746519c`.
- Final deliverable and installation/verification notes are in `FINAL_REPORT.md`.
- No physical Zalith/Android Minecraft runtime test was possible; the report explicitly keeps that as an outstanding manual check.


### 2026-12-30 — Remaining module port (1.1.0)

- Compared the standalone 73-entry registry with the legacy module roadmap and identified nine remaining modules not yet present in the standalone client.
- Added AutoMine, NukerArea, InventorySorter, AutoFirework, AutoTPA, AutoSellMacro, AntiTrap, NoRenderParticles and EntityCullHint. Registry now contains 82 entries.
- Added bounded mining limits and required the attack key for AutoMine/NukerArea; InventorySorter only operates in the player inventory screen with an empty cursor.
- AutoTPA requires exact whitelist matches; AutoSellMacro sends one validated configured command on enable; AntiTrap automatic pearl use defaults off.
- Added persistent settings and ClickGUI controls for the new modules, plus /gtp tpa whitelist <names> and /gtp sell set <command> configuration commands.
- Bumped mod version to 1.1.0 and changed the CI registry assertion/install notes to 82 modules.
- GitHub Actions run #592 passed: Gradle build, JUnit tests, standalone JAR checks and artifact upload all succeeded. The artifact contains all 82 modules; JAR size 89,976 bytes and SHA-256 aedea6ee3f103e3bf0a1fd1d63558d850901be1e3fdc6059a833b36efc5f68b0.
- Follow-up build #600 was started for the final version-label-only source edits. The verified #592 artifact contains the complete module behavior and validation tests. Physical Zalith/Android runtime remains untested.
