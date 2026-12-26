# Matrix compatibility scope

Build version: **1.1.0**.

## What this build is

`gtp-matrix-safe` is a separate Fabric 1.21.1 variant. It prioritizes ordinary client UI, local display, and rendering/performance controls. It does not attempt to detect, evade, suppress, or bypass Matrix. It is designed to avoid generating non-vanilla gameplay actions from GTP modules.

## Matrix version matters

Matrix's current official documentation distinguishes two editions:

- **Matrix 8 / Modern**: Paper or Folia for Minecraft 1.21.2 or newer, Java 21+, with PacketEvents.
- **Matrix 7 / Legacy**: supports older server versions, including 1.21.1.

Therefore, a server running Minecraft 1.21.1 would ordinarily need Matrix Legacy. If the server is newer and uses a compatibility layer such as ViaVersion, the actual server version and protocol path matter. The server owner's configuration is not available to this project, so its installed Matrix edition and checks cannot be verified.

Official references:
- https://matrix.rip/blog/introducing-matrix-8
- https://docs.matrix.rip/modern/en/install
- https://docs.matrix.rip/modern/en/checks

Matrix 8 documents checks for protocol validity, movement/sprint/ground state, timer, reach and obstruction, block interaction/bridging, dig speed, click rate/timing, aim, and inventory actions. This is why the safe profile is stricter than merely disabling KillAura.

## Modules exposed

Only these 20 of the 76 registered project entries are visible and executable in this branch:

- Zoom
- ItemOptimizer
- NoRender
- DynamicRenderDistance
- BlockHighlight
- ChunkBorders
- Waypoints
- FPS
- Ping
- Coordinates
- ArmorHUD
- Keystrokes
- Watermark
- PerformanceHUD
- DurabilityAlert
- SessionStats
- EffectsHUD
- DirectionHUD
- FoodHUD
- TotemCounter

Every other registered module is both hidden from the ClickGUI and locked off by the central `ModuleManager.on(...)` gate. The safe-mode allowlist is enforced after config load. A saved value from another profile cannot reactivate a hidden module.

The disabled groups include:
- Combat automation and attack assistance.
- Player/inventory/container automation.
- Movement, flight, reach, timer, and other movement modifiers.
- Automatic block placement/breaking and fishing.
- Chat automation.
- Player/storage/entity through-wall ESP and entity/world scanners.

The two through-wall render mixins are removed from this build's active Mixin configuration.

## Network and rendering behavior

- No custom movement, combat, reach, timer, inventory, or packet-spoofing module is exposed.
- The build does not inject custom network packets.
- ItemOptimizer reads nearby ItemEntity objects already present in the client world and combines their display locally. It does **not** cancel, filter, or reduce server packets.
- NoRender only changes local particle rendering when the user enables it; it may still be disallowed by server rules.
- Waypoints are local coordinates explicitly saved by the player.
- Client-side visuals are not automatically permitted by every server. Ask the server owner about its mod policy.

## Isolated profile data

This branch uses:
- `config/gtpclient-matrix.properties`
- `config/gtpclient-matrix-waypoints.tsv`
- Fabric mod id `gtpclientmatrix`
- Artifact name `gtp-client-matrix-safe-1.0.0.jar`

The original `gtpclient` config and waypoint files are not read or overwritten.

## Compatibility limits

A locally successful Gradle build proves compilation and packaged metadata, not that a particular Matrix server accepts the client. There is no access to KingMCRuvat's IP, server version, Matrix edition/configuration, ViaVersion setup, mod policy, or server logs. No live join or anti-cheat false-positive test can be claimed.

The intended behavior is normal vanilla gameplay plus client-side utilities. On phones, use the local chat command `/gtp gui` if the launcher does not expose a Right Shift key. Do not interpret the name “Matrix Safe” as a guarantee, certification, or promise of zero flags.
