# GTP Client Matrix Safe 1.1.0

A separate, conservative Fabric client build for Minecraft Java 1.21.1.

## Purpose

This branch keeps the original project registry but exposes only a small set of client-side display and performance utilities. Combat automation, movement modifiers, inventory/container automation, server chat automation, through-wall ESP, and world scanners are forcibly disabled and hidden from the ClickGUI.

This is **not** an anti-cheat bypass and does not guarantee acceptance by any particular server. Server rules still decide which client-side visual utilities are allowed.

## Build

- Minecraft: Java Edition 1.21.1
- Fabric Loader: 0.16.10+
- Fabric API: 0.116.1+1.21.1
- Java: 21
- No Meteor Client dependency
- Separate mod id: `gtpclientmatrix`
- Separate config: `config/gtpclient-matrix.properties`

## Controls

- Right Shift: open/close ClickGUI.
- In mobile launchers, open chat and run `/gtp gui` to open the ClickGUI without a physical Shift key.
- Enable Zoom in the GUI, then hold C.
- Left click toggles a visible module; right click opens its settings.

## Exposed client-only modules

Zoom, ItemOptimizer, NoRender, DynamicRenderDistance, BlockHighlight, ChunkBorders, Waypoints, FPS, Ping, Coordinates, ArmorHUD, Keystrokes, Watermark, PerformanceHUD, DurabilityAlert, SessionStats, EffectsHUD, DirectionHUD, FoodHUD and TotemCounter.

NoRender and ItemOptimizer are visual-only options. They do not remove packets or change server-side entity state. ItemOptimizer aggregates only item entities already received by the client; it does not reduce incoming entity packets.

See [MATRIX_COMPATIBILITY.md](MATRIX_COMPATIBILITY.md) and [THIRD_PARTY_NOTICES.md](THIRD_PARTY_NOTICES.md) for the scope, anti-cheat notes, upstream references, and license handling.
