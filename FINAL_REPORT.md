# GTP Client Standalone — Final report

**Date:** 2026-12-30  
**Target:** Minecraft Java 1.21.1 / Fabric / Java 21  
**Release:** 1.0.0  
**Repository:** https://github.com/chickken1010-bit/GTP-Client/tree/standalone-client  
**Final implementation commit:** `1a43e7a1ff0e8f6b2bdb3bc8e6eb4e3127fdcd78`

## Delivered

A standalone Fabric client JAR that does not require Meteor Client. The existing 73-entry module catalogue is retained.

The ClickGUI now has:
- One column on narrow phone-sized viewports and a multi-column layout on wider screens.
- Search, per-category active counts, overall active count, and clear ON/OFF module states.
- A touchable `>` control to open module settings.
- On-screen minus/plus controls for numeric settings; boolean setting rows can be tapped.
- The `/gtp gui` client command, so a keyboard shortcut is not required on a touch-only device.
- Scroll bounds and panel hit areas covered by unit tests.

Settings that were already loaded but not saved are now written back to `config/gtpclient.properties`. The HoleESP radius can also be adjusted from its settings panel.

## Build and verification

**GitHub Actions run #522 succeeded:**  
https://github.com/chickken1010-bit/GTP-Client/actions/runs/52594141961

The workflow completed `gradle clean test build --no-daemon`, ran the five JUnit layout/input tests, verified the standalone entrypoint, ClickGUI, layout helper, Mod Menu integration, required mixins and Fabric metadata, checked that the registry contains 73 entries, and uploaded the artifact.

The downloaded JAR was independently checked in this workspace:
- ZIP/JAR integrity check passed.
- Confirmed the standalone client entrypoint, ClickGUI, layout helper, Mod Menu entrypoint and Fabric metadata are present.
- Fabric metadata identifies mod `gtpclient`, version `1.0.0`, Minecraft `~1.21.1`, Java `>=21`, and Fabric Loader `>=0.16.0`.
- JAR size: 77,791 bytes.
- JAR SHA-256: `bed796374bae37ec1f6e5d03a88fdee2215c83c8863fcfe2f9a0881e7746519c`.

## Install

1. Use a Minecraft Java 1.21.1 Fabric instance, Fabric Loader 0.16.10 or newer, Fabric API for 1.21.1, and Java 21.
2. Copy `gtp-client-standalone-1.0.0.jar` into that instance's `mods` folder.
3. Launch the instance. Press **Right Shift**, or type **`/gtp gui`** in chat to open the ClickGUI.
4. Tap **ON/OFF** to toggle a module. Tap **`>`** to open settings, then use **− / +** for numeric options.

Mod Menu 11.0.3 is optional. Meteor Client is not required. Sodium, Lithium, FerriteCore, ImmediatelyFast, EntityCulling and Krypton are separate optional mods and are not bundled.

## Remaining verification

The CI build and automated tests passed, but they do not launch Minecraft or exercise the graphics pipeline. No live Zalith/Android session or device screenshot was available, so touchscreen feel, scaling, rendering, memory use and actual in-game FPS remain unverified on physical hardware. The GUI has been reviewed in source and through layout/input tests, not certified by a live device test.

The 73 number is a registered menu/module count, not a promise that every feature works on every server. Server-authoritative actions may be rejected or corrected; this client does not claim anti-cheat, anti-xray or server-permission bypasses.
