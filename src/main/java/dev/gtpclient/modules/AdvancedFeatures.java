package dev.gtpclient.modules;

import net.minecraft.block.Blocks;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.ingame.InventoryScreen;
import net.minecraft.client.option.ParticlesMode;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Items;
import net.minecraft.registry.Registries;
import net.minecraft.screen.slot.SlotActionType;
import net.minecraft.util.Hand;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.hit.BlockHitResult;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Deque;
import java.util.List;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/** Implementations for the remaining standalone modules ported from the legacy catalogue. */
public final class AdvancedFeatures {
    private static final Pattern TPA_REQUEST = Pattern.compile(
        "^\\s*([A-Za-z0-9_]{3,16})\\s+(?:has requested to teleport to you|requested to teleport to you|wants to teleport to you)\\b.*$",
        Pattern.CASE_INSENSITIVE);
    private static final Pattern SAFE_COMMAND = Pattern.compile("[A-Za-z0-9_ ]{1,64}");

    private static BlockPos mineTarget;
    private static int mineTicks, mineCount;
    private static long mineWindow;

    private static BlockPos nukerCenter, nukerCurrent;
    private static final Deque<BlockPos> nukerQueue = new ArrayDeque<>();
    private static int nukerTicks, nukerCount;
    private static long nukerWindow;

    private static boolean sorterWasEnabled;
    private static int sortLeft = 9, sortRight = 10, sortPass, sortWait;
    private static boolean sortComplete;
    private static int fireworkTicks, fireworkUses, fireworkRestoreTicks, fireworkRestoreSlot = -1;
    private static long fireworkWindow;

    private static int tpaCommands;
    private static long tpaWindow;
    private static boolean sellWasEnabled;
    private static int trapTicks, trapBlockedSides, trapRestoreTicks, trapRestoreSlot = -1;
    private static boolean trapped;
    private static ParticlesMode oldParticles;
    private static Double oldEntityDistance;

    private AdvancedFeatures() {}

    public static void tick(MinecraftClient mc) {
        tickAutoMine(mc);
        tickNukerArea(mc);
        tickInventorySorter(mc);
        tickAutoFirework(mc);
        tickAutoSell(mc);
        tickAntiTrap(mc);
        tickParticleQuality(mc);
        tickEntityCull(mc);
    }

    private static void tickAutoMine(MinecraftClient mc) {
        if (!ModuleManager.on("AutoMine") || ModuleManager.on("NukerArea")
            || mc.player == null || mc.world == null || mc.interactionManager == null
            || !mc.options.attackKey.isPressed() || !(mc.crosshairTarget instanceof BlockHitResult hit)
            || mc.player.isUsingItem()) {
            mineTarget = null;
            mineTicks = 0;
            return;
        }
        if (mineTicks > 0) { mineTicks--; return; }
        if (System.currentTimeMillis() - mineWindow >= 60_000L) { mineWindow = System.currentTimeMillis(); mineCount = 0; }
        BlockPos pos = hit.getBlockPos();
        if (mc.world.getBlockState(pos).isAir()) { mineTarget = null; return; }
        if (mineTarget == null || !mineTarget.equals(pos)) {
            if (mineCount >= ModuleSettings.autoMineMaxPerMinute) return;
            mc.interactionManager.attackBlock(pos, hit.getSide());
            mineTarget = pos.toImmutable();
            mineCount++;
        } else {
            mc.interactionManager.updateBlockBreakingProgress(pos, hit.getSide());
        }
        mc.player.swingHand(Hand.MAIN_HAND);
        mineTicks = ModuleSettings.autoMineDelay;
    }

    private static void tickNukerArea(MinecraftClient mc) {
        if (!ModuleManager.on("NukerArea") || mc.player == null || mc.world == null
            || mc.interactionManager == null || !mc.options.attackKey.isPressed()
            || !(mc.crosshairTarget instanceof BlockHitResult hit) || mc.player.isUsingItem()) {
            nukerCenter = null;
            nukerCurrent = null;
            nukerQueue.clear();
            nukerTicks = 0;
            return;
        }
        if (nukerTicks > 0) { nukerTicks--; return; }
        long now = System.currentTimeMillis();
        if (now - nukerWindow >= 60_000L) { nukerWindow = now; nukerCount = 0; }
        BlockPos center = hit.getBlockPos();
        if (nukerCenter == null || !nukerCenter.equals(center)) {
            nukerCenter = center.toImmutable();
            nukerCurrent = null;
            nukerQueue.clear();
            int radius = Math.max(1, Math.min(2, ModuleSettings.nukerRadius));
            List<BlockPos> candidates = new ArrayList<>();
            for (int x = -radius; x <= radius; x++) {
                for (int y = -radius; y <= radius; y++) {
                    for (int z = -radius; z <= radius; z++) {
                        BlockPos pos = center.add(x, y, z);
                        var state = mc.world.getBlockState(pos);
                        if (!state.isAir() && state.getHardness(mc.world, pos) >= 0) candidates.add(pos.toImmutable());
                    }
                }
            }
            candidates.sort(Comparator.comparingDouble(pos -> pos.getSquaredDistance(center)));
            nukerQueue.addAll(candidates);
        }
        if (nukerCurrent == null || mc.world.getBlockState(nukerCurrent).isAir()) {
            nukerCurrent = null;
            if (nukerCount >= ModuleSettings.nukerMaxPerMinute || nukerQueue.isEmpty()) return;
            nukerCurrent = nukerQueue.removeFirst();
            mc.interactionManager.attackBlock(nukerCurrent, Direction.UP);
            nukerCount++;
        } else {
            mc.interactionManager.updateBlockBreakingProgress(nukerCurrent, Direction.UP);
        }
        mc.player.swingHand(Hand.MAIN_HAND);
        nukerTicks = ModuleSettings.nukerDelay;
    }

    private static void tickInventorySorter(MinecraftClient mc) {
        boolean enabled = ModuleManager.on("InventorySorter");
        if (!enabled) {
            sorterWasEnabled = false;
            sortLeft = 9; sortRight = 10; sortPass = 0; sortWait = 0; sortComplete = false;
            return;
        }
        if (!sorterWasEnabled) {
            sorterWasEnabled = true;
            sortLeft = 9; sortRight = 10; sortPass = 0; sortComplete = false;
        }
        if (sortComplete || mc.player == null || mc.interactionManager == null
            || !(mc.currentScreen instanceof InventoryScreen)
            || mc.player.currentScreenHandler != mc.player.playerScreenHandler
            || !mc.player.playerScreenHandler.getCursorStack().isEmpty()) return;

        if (sortWait > 0) { sortWait--; return; }
        int end = ModuleSettings.inventorySortHotbar ? 45 : 36;
        int passEnd = end - sortPass;
        if (sortRight >= passEnd) {
            sortPass++;
            sortLeft = 9;
            sortRight = 10;
            if (sortPass >= end - 10) { sortComplete = true; return; }
            return;
        }
        var handler = mc.player.playerScreenHandler;
        var a = handler.getSlot(sortLeft).getStack();
        var b = handler.getSlot(sortRight).getStack();
        String keyA = a.isEmpty() ? "" : Registries.ITEM.getId(a.getItem()).toString();
        String keyB = b.isEmpty() ? "" : Registries.ITEM.getId(b.getItem()).toString();
        if (keyA.compareTo(keyB) > 0) {
            mc.interactionManager.clickSlot(handler.syncId, sortLeft, 0, SlotActionType.PICKUP, mc.player);
            mc.interactionManager.clickSlot(handler.syncId, sortRight, 0, SlotActionType.PICKUP, mc.player);
            mc.interactionManager.clickSlot(handler.syncId, sortLeft, 0, SlotActionType.PICKUP, mc.player);
        }
        sortLeft++;
        sortRight++;
        sortWait = ModuleSettings.inventorySortDelay;
    }

    private static void tickAutoFirework(MinecraftClient mc) {
        if (mc.player == null || mc.interactionManager == null) return;
        if (fireworkRestoreTicks > 0 && --fireworkRestoreTicks == 0 && fireworkRestoreSlot >= 0) {
            mc.player.getInventory().selectedSlot = fireworkRestoreSlot;
            fireworkRestoreSlot = -1;
        }
        if (!ModuleManager.on("AutoFirework") || fireworkTicks > 0 || !mc.player.isFallFlying()) {
            if (fireworkTicks > 0) fireworkTicks--;
            return;
        }
        long now = System.currentTimeMillis();
        if (now - fireworkWindow >= 60_000L) { fireworkWindow = now; fireworkUses = 0; }
        if (fireworkUses >= ModuleSettings.autoFireworkMaxPerMinute) return;
        var velocity = mc.player.getVelocity();
        if (Math.sqrt(velocity.x * velocity.x + velocity.z * velocity.z) >= ModuleSettings.autoFireworkMinSpeed) return;
        int slot = -1;
        for (int i = 0; i < 9; i++) {
            if (mc.player.getInventory().getStack(i).isOf(Items.FIREWORK_ROCKET)) { slot = i; break; }
        }
        if (slot < 0) return;
        fireworkRestoreSlot = mc.player.getInventory().selectedSlot;
        mc.player.getInventory().selectedSlot = slot;
        mc.interactionManager.interactItem(mc.player, Hand.MAIN_HAND);
        mc.player.swingHand(Hand.MAIN_HAND);
        fireworkRestoreTicks = 2;
        fireworkTicks = ModuleSettings.autoFireworkCooldown;
        fireworkUses++;
    }

    private static void tickAutoSell(MinecraftClient mc) {
        boolean enabled = ModuleManager.on("AutoSellMacro");
        if (enabled && !sellWasEnabled && mc.getNetworkHandler() != null) {
            String command = ModuleSettings.autoSellCommand == null ? "" : ModuleSettings.autoSellCommand.trim().replaceFirst("^/", "");
            if (SAFE_COMMAND.matcher(command).matches()) mc.getNetworkHandler().sendChatCommand(command);
        }
        sellWasEnabled = enabled;
    }

    private static void tickAntiTrap(MinecraftClient mc) {
        if (!ModuleManager.on("AntiTrap") || mc.player == null || mc.world == null) {
            trapped = false;
            trapBlockedSides = 0;
            return;
        }
        if (trapRestoreTicks > 0 && --trapRestoreTicks == 0 && trapRestoreSlot >= 0) {
            mc.player.getInventory().selectedSlot = trapRestoreSlot;
            trapRestoreSlot = -1;
        }
        if (trapTicks > 0) trapTicks--;
        BlockPos pos = mc.player.getBlockPos();
        trapBlockedSides = 0;
        for (Direction direction : Direction.Type.HORIZONTAL) {
            BlockPos side = pos.offset(direction);
            if (!mc.world.getBlockState(side).isAir() && !mc.world.getBlockState(side.up()).isAir()) trapBlockedSides++;
        }
        trapped = trapBlockedSides >= ModuleSettings.antiTrapThreshold
            || mc.world.getBlockState(pos).isOf(Blocks.COBWEB)
            || mc.world.getBlockState(pos.up()).isOf(Blocks.COBWEB);
        if (!trapped || !ModuleSettings.antiTrapAutoPearl || trapTicks > 0
            || mc.player.getHealth() < 8.0F || mc.interactionManager == null) return;
        for (int i = 0; i < 9; i++) {
            if (mc.player.getInventory().getStack(i).isOf(Items.ENDER_PEARL)) {
                int oldSlot = mc.player.getInventory().selectedSlot;
                mc.player.getInventory().selectedSlot = i;
                mc.interactionManager.interactItem(mc.player, Hand.MAIN_HAND);
                mc.player.swingHand(Hand.MAIN_HAND);
                trapRestoreSlot = oldSlot;
                trapRestoreTicks = 2;
                trapTicks = ModuleSettings.antiTrapCooldown;
                break;
            }
        }
    }

    private static void tickParticleQuality(MinecraftClient mc) {
        boolean enabled = ModuleManager.on("NoRenderParticles");
        if (enabled) {
            if (oldParticles == null && mc.options != null) oldParticles = mc.options.getParticles().getValue();
            if (mc.options != null && ModuleSettings.noRenderParticlesMinimal)
                mc.options.getParticles().setValue(ParticlesMode.MINIMAL);
        } else if (oldParticles != null && mc.options != null) {
            mc.options.getParticles().setValue(oldParticles);
            oldParticles = null;
        }
    }

    private static void tickEntityCull(MinecraftClient mc) {
        boolean enabled = ModuleManager.on("EntityCullHint");
        if (enabled) {
            if (oldEntityDistance == null && mc.options != null)
                oldEntityDistance = mc.options.getEntityDistanceScaling().getValue();
            if (mc.options != null)
                mc.options.getEntityDistanceScaling().setValue(Math.max(0.2, Math.min(1.0, ModuleSettings.entityCullPercent / 100.0)));
        } else if (oldEntityDistance != null && mc.options != null) {
            mc.options.getEntityDistanceScaling().setValue(oldEntityDistance);
            oldEntityDistance = null;
        }
    }

    public static void handleGameMessage(String message) {
        if (!ModuleManager.on("AutoTPA") || message == null) return;
        Matcher matcher = TPA_REQUEST.matcher(message.trim());
        if (!matcher.matches()) return;
        String requester = matcher.group(1);
        boolean allowed = false;
        for (String entry : ModuleSettings.autoTpaWhitelist.split(",")) {
            if (requester.equalsIgnoreCase(entry.trim())) { allowed = true; break; }
        }
        if (!allowed) return;
        long now = System.currentTimeMillis();
        if (now - tpaWindow >= 60_000L) { tpaWindow = now; tpaCommands = 0; }
        if (tpaCommands >= ModuleSettings.autoTpaMaxPerMinute) return;
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc.getNetworkHandler() == null) return;
        mc.getNetworkHandler().sendChatCommand("tpaccept " + requester);
        tpaCommands++;
    }

    public static boolean isTrapped() { return trapped; }
    public static int blockedSides() { return trapBlockedSides; }
}
