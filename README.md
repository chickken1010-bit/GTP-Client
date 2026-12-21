# GTP Client

Client-side Fabric mod for Minecraft Java 1.21.1.

## Current status
Early development build. This first milestone includes:
- Right Shift ClickGUI
- AutoTotem (moves a totem from the inventory to the offhand)
- BaseFinder (heuristic scan of client-visible blocks in nearby chunks)

BaseFinder only analyzes block data the server has sent to the client. It does not bypass anti-xray, reveal unloaded chunks, or defeat server-side obfuscation.

## Build
The GitHub Actions workflow builds the mod with Java 21 and Gradle 8.10.2. Download the GTP-Client artifact from the Actions run.

## Install
Install Fabric Loader for Minecraft 1.21.1, then place the built jar in the mods folder. Fabric API is required.
