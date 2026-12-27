# AutoTotem server-confirmed inventory sync

## Purpose
Prevent the client from treating an optimistic local inventory swap as proof that a totem is actually in the server-confirmed offhand slot.

## Behavior
- Reads server inventory state from the 1.21.1 InventoryS2CPacket and ScreenHandlerSlotUpdateS2CPacket handlers.
- Tracks the server-confirmed offhand slot separately from the client's predicted inventory.
- Sends at most one offhand swap while waiting for the server's inventory acknowledgement.
- Scans both main inventory slots (9-35) and hotbar slots (36-44).
- If no authoritative offhand update arrives within 20 ticks, pauses further swaps until a later server inventory sync arrives. This avoids repeated speculative swaps and avoids claiming a totem is equipped when confirmation is missing.
- Continues to respect the existing player-inventory-handler restriction; it does not interact with external chest/shop handlers.

## Scope and limits
- This is inventory synchronization and duplicate-action prevention, not anti-cheat evasion.
- A server that rejects an action without sending any inventory correction may leave the module waiting for the next authoritative sync. The module deliberately prefers a confirmed state over blindly retrying and risking Ghost Totem.
- No Gradle build or in-game server test has yet verified this change.
