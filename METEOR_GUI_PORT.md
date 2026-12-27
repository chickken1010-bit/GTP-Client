# Meteor GUI port — BảoPlusClient

## Scope
- Port the GUI system only. Do not import Meteor gameplay modules, combat logic, module registry, accounts, or unrelated systems.
- Keep BảoPlus module implementations, typed settings, keybinds, profiles, and HUD backend.
- Target Minecraft Java 1.21.1 / Fabric / Java 21.

## Source audit
- Upstream: https://github.com/MeteorDevelopment/meteor-client
- Upstream license: GNU GPL-3.0 (see upstream LICENSE).
- The inspected upstream `master` tree is commit `d55aa7ab3a5f44d4d2d150abc4af78d5ae8ffda7`.
- That current tree uses newer Minecraft GUI APIs (for example `GuiGraphicsExtractor`, `MouseButtonEvent`, and `net.minecraft.client.gui.screens.Screen`) and is not a drop-in source set for this project's Minecraft 1.21.1 / Yarn build.
- Do not copy current-master files blindly. Find a compatible 1.21.1 upstream revision before transplanting source files and preserve their copyright/license notices.

## BảoPlus integration points
- Independent entrypoint: `dev.gtpclient.GTPClient`.
- Existing GUI: `dev.gtpclient.gui.ClickGuiScreen`.
- Existing theme persistence: `dev.gtpclient.gui.GuiTheme`.
- Existing per-category window persistence: `dev.gtpclient.gui.GuiLayoutManager`.
- Module data/settings backend: `dev.gtpclient.modules.ModuleManager` and `ModuleSetting`.
- The old `dev.baoplus.addon` Meteor-addon source tree is excluded from the independent build and must remain untouched.

## Implemented in this phase
- Changed the ClickGUI backdrop from an opaque full-screen fill to a translucent overlay.
- Changed the default palette to a charcoal/amber Meteor-inspired palette while retaining BảoPlus theme persistence and alternate accent choices.
- Changed the module settings panel from a fixed centered popup to a compact panel positioned beside its owning category window when screen space permits; it falls back to a clamped position on smaller screens.
- Expanded the settings panel's usable height for better scrolling/visibility.

## Not yet verified / next steps
- These changes are source edits only. No Gradle build, in-game test, Android/Zalith test, or visual comparison has been run for this phase.
- Port the compatible upstream widget/window/theme implementation in dependency order, replacing Meteor module/settings dependencies with BảoPlus adapters.
- Preserve Meteor's GUI-only behavior: floating draggable windows, clipping/scrolling, collapsible sections, proper widget spacing, searchable module list, independent module settings screen, and responsive scaling.
- Add a focused GUI test/CI check for bounds calculations, settings visibility, and persistent window positions.
- Keep all GUI-only upstream notices and GPL-3.0 obligations if upstream source code is copied or modified. Private use does not itself require publishing modifications; distribution triggers the applicable GPL requirements.
