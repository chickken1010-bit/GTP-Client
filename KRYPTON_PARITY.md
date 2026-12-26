# Krypton feature-parity audit

## Scope and counts

- BảoPlusClient currently registers **105 Meteor modules** in `BaoPlusAddon.java`.
- The referenced Krypton public catalogue lists **82 modules** across Combat, Misc, Donut, BaseFinding, Render and Client.
- BảoPlusClient therefore exceeds Krypton's published module count numerically. This does **not** mean the two catalogues are identical or that every feature is a one-to-one equivalent.
- BảoPlusClient uses Meteor's native module registry and ClickGUI. Its categories include Meteor's standard categories plus a custom BaoPlus category.

Reference: https://krypton-client.net/features

## Existing functional overlaps

| Krypton feature | BảoPlusClient implementation | Assessment |
|---|---|---|
| Aim Assist | AimAssist | Direct overlap |
| Anchor Macro | AnchorMacro | Direct overlap |
| Auto Crystal | CrystalAura | Direct overlap |
| Auto Double Hand | AutoDoubleHand | Direct overlap |
| Auto Hit Crystal | AutoHitCrystal | Direct overlap |
| Auto Jump Reset | AutoJumpReset | Direct overlap |
| Crystal Optimizer | CrystalOptimizer | Direct overlap |
| Elytra Swap | ElytraSwap | Direct overlap |
| Hover Totem | HoverTotem | Direct overlap |
| Mace Bomber | MaceSlamHelper | Similar helper; behavior differs |
| Mace Swap | MaceSwap | Direct overlap |
| Shield Breaker | ShieldBreaker | Direct overlap |
| Totem Offhand | OffhandSwap | Direct overlap |
| Trigger Bot | TriggerBot | Direct overlap |
| Auto Inv Totem / Auto Totem | AutoTotem | Overlapping inventory/totem automation |
| HitBox / Static HitBoxes | Hitboxes | Visual hitbox tooling; verify parity |
| Auto Eat | AutoEat | Direct overlap |
| Auto Firework | AutoFirework / ElytraFireworkMacro | Overlapping firework automation |
| Auto Loot | ChestStealer / InventorySorter | Similar inventory workflow |
| Auto Mine | AutoMine | Direct overlap |
| Auto Reconnect | AutoReconnect | Direct overlap |
| Auto Tool | AutoTool | Direct overlap |
| Auto TPA | AutoTPA | Direct overlap |
| Auto Walk | AutoWalk | Direct overlap |
| Elytra Glide | ElytraBoost | Similar flight helper |
| Fast Place | FastUse / Scaffold | Partial overlap; distinct behavior |
| Freecam | Freecam | Direct overlap |
| Sprint | Sprint / AutoSprint | Direct overlap |
| Anti Trap | AntiTrap | Direct overlap |
| Auto Sell | AutoSellMacro | Direct overlap for supported workflows |
| Chunk Finder | ChunkFinder | Direct overlap |
| Netherite Finder | NetheriteFinder | Direct overlap |
| Block Entity Debug | StorageESP | Partial visual overlap |
| Hole ESP | HoleESP | Direct overlap |
| Prime Chunk Finder | PrimeChunkFinder | Direct overlap |
| Sus Chunk Finder | SusChunkFinder | Direct overlap |
| Suspicious ESP | BaseFinder / SusChunkFinder | Partial analysis overlap |
| Free Look | FreeLook | Direct overlap |
| Fullbright | Fullbright | Direct overlap |
| HUD | CoordinatesHUD / PingHUD / SessionStats / DurabilityAlert / LagMeter | Multiple HUD components |
| Mob ESP | MobESP | Direct overlap |
| Name Tags | Nametags | Direct overlap |
| Pearl Trajectory | Trajectories | Similar trajectory visualization |
| Player ESP | PlayerESP | Direct overlap |
| RealHitBox | Hitboxes | Visual hitbox overlap |
| Storage ESP | StorageESP | Direct overlap |

## Features without a confirmed one-to-one implementation

The following Krypton entries need a dedicated implementation or a stricter parity test before BảoPlusClient can claim complete feature parity:

- **Combat:** Double Anchor, No Hit Delay, Spear Swap.
- **Misc:** Auto Clicker, Auto Log, Cord Snapper, Fakeplayer, Key Pearl, Key Wind Charge, Name Protect, Skin Protect, Weather Notifier.
- **Donut:** Auto Spawner Sell, Fake Pay, Fake Stats, Item Dropper, Player Chunks, Spawner Protect.
- **BaseFinding:** Light Finder, Seed Chunk Finder, RTP Base Finder, Tunnel Base Finder.
- **Render:** Block ESP, Block Notifier, Jump Circles, Ore Sim, Music HUD, SwingSpeed, Target HUD.
- **Client:** Chat Macro, Discord Presence, Friends, Proxy, Compatibility.

Some overlaps are deliberately marked partial. A similarly named module is not automatically equivalent. Implement missing features only when they can be made functional and compatible with Minecraft 1.21.1 and the Meteor API; do not add inert registry entries just to inflate the count.

## Acceptance criteria for parity

1. Keep the existing 105 working registrations.
2. Add missing feature families as real modules with settings, lifecycle handling and cleanup.
3. Keep server-authoritative and client-only behavior clearly separated.
4. Add module-level tests or focused runtime checks where the API permits.
5. Verify the full addon build and module registry after each batch.
6. Record modules that remain unsupported instead of claiming full parity prematurely.
