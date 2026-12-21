# GTP Client 1.0
Minecraft Java 1.21.1 client-side Fabric mod. Requires Java 21, Fabric Loader and Fabric API.
Right Shift opens ClickGUI. Left-click toggles modules; right-click opens settings. Panels are opaque with no game blur.
Implemented: AutoTotem with adjustable delay; BaseFinder scans loaded chunks for player-built quartz clusters and storage and reports candidates; AutoSprint; Fullbright; AutoRespawn. Other module labels are roadmap placeholders and are not functional yet.
BaseFinder cannot inspect unloaded chunks or defeat server anti-xray. The chunk overlay renderer is being added separately after API verification.
Build with Java 21 using ./gradlew build.