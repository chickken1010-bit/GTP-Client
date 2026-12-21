# GTP Client 1.0
Client-side Fabric utility client for Minecraft Java 1.21.1. Requires Java 21, Fabric Loader and Fabric API.
Build with `./gradlew build`.
## Controls
Right Shift opens/closes ClickGUI. Search by module name/category, click rows to toggle, mouse wheel to scroll.
## Implemented
- AutoTotem: equips a totem into offhand when available.
- BaseFinder: scans loaded client-visible chunks for quartz building blocks and storage blocks; reports suspicious chunks.
- AutoSprint: sprint while moving forward unless sneaking or in water.
- Fullbright: raises gamma and restores the previous value when disabled.
- AutoRespawn: requests respawn after death.
- ClickGUI: categories, search, scrolling and toggles.
## Planned entries
Other modules shown in the GUI are roadmap entries and are not functional yet. They are deliberately labelled as planned here. XRay does not bypass server anti-xray; BaseFinder cannot inspect unloaded chunks or server-hidden block data.