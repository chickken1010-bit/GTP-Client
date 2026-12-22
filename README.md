# GTP Client Standalone

Independent Minecraft Java **1.21.1** client-side Fabric mod. This branch does **not** depend on Meteor Client.

## Requirements
- Minecraft Java 1.21.1
- Fabric Loader 0.16.10 or newer
- Fabric API for Minecraft 1.21.1
- Java 21

## Controls
- **Right Shift** opens/closes ClickGUI.
- Left-click a module to toggle it; right-click to inspect its settings.
- Search by module name or category; mouse wheel scrolls.
- Settings persist in `config/gtpclient.properties`.

## Module catalogue
The current GUI contains 58 catalogue entries across Combat, Player, Movement, Render, World, Misc and HUD. This is a smaller independent feature set, not the 104-module Meteor addon catalogue. Some entries are aliases, server-limited, or marked WIP; the menu count is not a claim that every entry is a fully independent feature.

## Important limitations
- XRay is a visible WIP entry and is not implemented.
- Some render and world scanning features inspect only chunks/entities already loaded by the client.
- Reach, flight, no-fall, step, timer and movement changes are client-side or permission-dependent; multiplayer servers can correct or reject them.
- This client does not bypass server anti-cheat, anti-xray or server-side permissions.

## Build
Pushes and pull requests to `standalone-client` run GitHub Actions and upload a `gtp-client-standalone-mc1.21.1` artifact. Install the built JAR in the Fabric instance `mods` folder. Meteor Client is not needed.
