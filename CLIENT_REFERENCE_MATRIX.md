# BảoPlusClient — reference matrix & implementation status

This document records the design baseline for Minecraft 1.21.1. It is a feature comparison guide, not a claim that five foreign clients' source code has been merged.

## Five reference clients

Each feature family is reviewed against the conventions and feature sets commonly associated with:
1. Meteor Client — module categories, settings, combat/world utilities, HUD and extensibility.
2. Wurst — accessible click-GUI, player/entity overlays, utility modules and keybind ergonomics.
3. LiquidBounce — configurable combat/movement modules, target selection and visual feedback.
4. BleachHack — compact utility modules, world scanning and practical survival/QoL features.
5. ThunderHack — advanced combat workflow, visual modules and configurable HUD presentation.

Implementation rule: use independent BảoPlus code and Fabric/Yarn APIs. Do not copy foreign source snippets into this repository without license review and attribution. “Inspired by five clients” means a feature is benchmarked against the five reference designs; it does not mean five implementations are blindly stacked into one module.

## Existing standalone catalogue

- 150 module registrations were verified on this branch.
- 150 unique names; no duplicate registration names.
- The typed settings catalog currently has 96 module-specific case entries. This is not the same as saying all 150 modules are fully implemented or have deep settings.
- Existing module runtime handlers are registered separately. A catalogue entry without a runtime handler may currently be a UI placeholder or a feature routed through shared tick/render logic.

## Implemented in this update

### Base and terrain analysis
- BaseFinder: configurable chunk radius, vertical scan range, quartz threshold, storage threshold and scan interval.
- StashFinder: separate storage threshold and scan radius.
- QuartzDetector: separate quartz threshold and scan radius.
- Scanning remains restricted to chunks already loaded by the client. It does not fetch hidden/unloaded chunks or claim to discover data the client has not received.
- Vertical scanning is bounded around the player's Y coordinate to avoid scanning the entire world height on every chunk pass.
- HoleESP: configurable radius, scan interval and marker cap.

### ESP / visual
- PlayerESP: configurable through-wall model rendering toggle.
- EntityESP: configurable through-wall model rendering toggle, range, color and optional dropped-item handling.
- StorageESP: configurable through-wall storage rendering toggle.
- ItemESP and Tracers: independent range controls; ItemESP and EntityESP have configurable marker colors; Tracers can be limited to players.
- NameTags: configurable range, maximum rows, health and distance display in the HUD overlay. This is a 2D player list overlay, not yet a billboard label floating over each 3D player model.

### Combat settings connected to runtime
- KillAura: range and delay.
- AimAssist: range and strength.
- TriggerBot: range.
- AutoClicker: delay.
- Velocity: horizontal and vertical knockback scale.
- Criticals remains limited to natural falling windows; no fake critical packet injection was added.

## Combat feature gap — do not mark complete yet

The independent dev.gtpclient runtime still needs a full, separately tested implementation pass for:
- CrystalAura / crystal placement and break sequencing.
- Respawn Anchor charge / detonation workflow.
- Bow and crossbow trajectory/lead assist.
- Mace fall-height and target alignment / safe hotbar swap.
- Elytra flight controls and firework management.
- Trident Riptide helper.

Some similarly named classes exist under dev.baoplus.addon, but that package uses the Meteor addon architecture. Their presence does not prove those features are available in the standalone dev.gtpclient client. They must be ported to the standalone runtime rather than counted as already integrated.

Minecraft 1.21.1 has the trident, not a vanilla item named “spear”. For this target version, “spear” is treated as a request for trident/Riptide support unless a server mod adds a custom spear item.

## Quality gates before calling this client-ready

- Build against the exact Minecraft 1.21.1 + Fabric Loader/Yarn versions in Gradle.
- Run client startup and inspect mixin application; verify ESP depth-state restoration after nested entity renders and screen changes.
- Test each module in a local single-player world first, then a private test server.
- Verify module settings survive restart and actually affect behavior, not merely appear in ClickGUI.
- Add per-module unit/static tests for setting bounds, scanner caps, world/dimension changes, null player/world states and cleanup when toggled off.
- Benchmark BaseFinder/HoleESP at maximum settings; scanning must stay bounded and avoid frame/tick stalls.
- Never advertise anti-cheat bypass or server-authoritative effects without repeatable tests on a server that explicitly permits the feature.

## Current verification boundary

The latest changes were statically inspected through repository source. No Gradle build, JAR packaging or Minecraft runtime test has been run in this pass. Therefore no claim is made that the new rendering or combat behavior is runtime-verified.