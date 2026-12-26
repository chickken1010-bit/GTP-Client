# BaoPlusClient GUI — visual direction and interaction requirements

The requested GUI direction is the generated BaoPlusClient concept: dark Minecraft-world background, black/purple translucent panels, vivid neon-purple accents, compact icons, rounded module cards, clear category navigation, searchable modules, and a readable in-game HUD.

## Main layout
- Left navigation: Home, Combat, Movement, Player, Render, World, Misc, Exploit, Fun, Client, plus settings/theme/power controls.
- Main panel: category title, module search, and a two-column module list with icon, name, short description, and enabled-state toggle.
- HUD: FPS, TPS, ping, enabled-module list, keystrokes/CPS, and normal Minecraft status/inventory remain legible.
- Visual identity: BaoPlusClient branding, purple neon accents, dark translucent surfaces, subtle glow, consistent spacing and typography.

## Required mouse behavior
- Left-click a module row/toggle: enable or disable that module only.
- Right-click a module: open that module's detailed configuration in a separate child panel/window. It must NOT toggle the module.
- The detailed panel must not replace, overwrite, or destroy the main GUI. Keep the parent panel and its state visible and intact.
- Opening settings for another module must not overwrite an already-open settings panel. Support multiple independent child panels, each associated with its own module; allow moving, resizing, minimizing, closing, and bringing a panel to front.
- Child panels must remain independently interactive and have clear focus/z-order behavior. Closing one child must not close the main GUI or other children.
- If screen space is limited, allow panels to be dragged and scrolled; do not silently stack them at the same coordinates or make controls inaccessible.

## Deep configuration
Each module should expose its own real settings, grouped logically (for example General, Behavior, Targeting, Timing, Render, and Advanced where relevant). Controls should use appropriate widgets such as toggles, sliders, dropdowns, text fields, color pickers, keybind selectors, and reset-to-default actions. Settings must persist and be loaded per module; do not show fake placeholder controls.

## Implementation notes
Treat this as the GUI design/interaction specification for the Fabric 1.21.1 client. Preserve existing module behavior and integrate with the current module/config architecture rather than creating duplicate module state. The visual concept is a target, not permission to replace working project systems with a mockup.

## Acceptance checks
1. Left-click toggles a module without opening its settings.
2. Right-click opens deep settings without changing enabled state.
3. Parent GUI remains open and unchanged while child panels are opened.
4. Two or more module settings panels can remain open simultaneously without overwriting each other.
5. Moving/resizing/focusing/closing one child panel does not corrupt another panel.
6. Search, category navigation, scrolling, and HUD remain usable.
7. All displayed settings are connected to actual module configuration and persist correctly.
