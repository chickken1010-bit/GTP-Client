package dev.gtpclient.modules;

import net.minecraft.block.Block;
import net.minecraft.block.Blocks;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.text.Text;
import net.minecraft.registry.Registries;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;

/**
 * Bounded, client-side world intelligence scanners.
 * Only inspects chunks already loaded by the client; it never requests hidden chunks.
 */
public final class WorldScanFeatures {
    private static final String[] MODULES = {
        "OreDensityAnalyzer", "AncientDebrisFinder", "DiamondVeinFinder", "SpawnerFinder",
        "TrialChamberFinder", "VaultFinder", "ChestClusterFinder", "ShulkerClusterFinder",
        "BarrelClusterFinder", "HopperClusterFinder", "FurnaceClusterFinder", "BlockESP", "OreESP", "SpawnerESP",
        "PortalESP", "BedrockESP", "ObsidianESP", "RedstoneESP", "ChestESP", "ShulkerESP"
    };
    private static final Map<String, ScanState> STATES = new LinkedHashMap<>();

    private static final class ScanState {
        World world;
        int centerX, centerY, centerZ, radius, vertical, cursor, lastCompletedAge;
        final Set<BlockPos> results = new LinkedHashSet<>();
    }

    private WorldScanFeatures() {}

    public static void tick(MinecraftClient mc) {
        if (mc.player == null || mc.world == null) {
            clearAll();
            return;
        }
        for (String module : MODULES) {
            if (!ModuleManager.on(module)) {
                ScanState old = STATES.remove(module);
                if (old != null) old.results.clear();
                continue;
            }
            ScanState state = STATES.computeIfAbsent(module, ignored -> new ScanState());
            int radius = ModuleManager.settingValue(module, "radius", Integer.class, 24);
            int vertical = ModuleManager.settingValue(module, "verticalRange", Integer.class, 32);
            int interval = ModuleManager.settingValue(module, "scanInterval", Integer.class, 10);
            int cap = ModuleManager.settingValue(module, "maxResults", Integer.class, 128);
            if (state.world != mc.world || Math.abs(state.centerX - mc.player.getBlockX()) > Math.max(4, radius / 2)
                || Math.abs(state.centerZ - mc.player.getBlockZ()) > Math.max(4, radius / 2)
                || Math.abs(state.centerY - mc.player.getBlockY()) > Math.max(4, vertical / 2)
                || state.radius != radius || state.vertical != vertical) {
                reset(state, mc, radius, vertical);
            }
            int total = (radius * 2 + 1) * (radius * 2 + 1) * (vertical * 2 + 1);
            if (state.cursor >= total) {
                if (mc.player.age - state.lastCompletedAge < interval) continue;
                state.results.clear();
                state.cursor = 0;
            }
            int budget = 128;
            while (budget-- > 0 && state.cursor < total && state.results.size() < cap) {
                int index = state.cursor++;
                int width = radius * 2 + 1;
                int height = vertical * 2 + 1;
                int x = state.centerX - radius + index / (width * height);
                int z = state.centerZ - radius + (index / height) % width;
                int y = state.centerY - vertical + index % height;
                if (y < mc.world.getBottomY() || y >= mc.world.getTopY()) continue;
                if (!mc.world.getChunkManager().isChunkLoaded(x >> 4, z >> 4)) continue;
                Block block = mc.world.getBlockState(new BlockPos(x, y, z)).getBlock();
                if (matches(module, block)) state.results.add(new BlockPos(x, y, z).toImmutable());
            }
            if (state.results.size() >= cap) state.cursor = total;
            if (state.cursor >= total) state.lastCompletedAge = mc.player.age;
        }
    }

    private static void reset(ScanState state, MinecraftClient mc, int radius, int vertical) {
        state.world = mc.world;
        state.centerX = mc.player.getBlockX();
        state.centerY = mc.player.getBlockY();
        state.centerZ = mc.player.getBlockZ();
        state.radius = radius;
        state.vertical = vertical;
        state.cursor = 0;
        state.lastCompletedAge = Integer.MIN_VALUE / 2;
        state.results.clear();
    }

    private static boolean matches(String module, Block block) {
        if (module.equals("BlockESP")) {
            Set<?> raw = ModuleManager.settingValue("BlockESP", "targets", Set.class, Set.of());
            String id = Registries.BLOCK.getId(block).toString();
            for (Object target : raw) if (target instanceof String value && value.equals(id)) return true;
            return false;
        }
        if (module.equals("OreESP")) {
            var id = Registries.BLOCK.getId(block);
            return id.getPath().endsWith("_ore") || block == Blocks.ANCIENT_DEBRIS;
        }
        if (module.equals("SpawnerESP")) return block == Blocks.SPAWNER || block == Blocks.TRIAL_SPAWNER;
        if (module.equals("PortalESP")) return block == Blocks.NETHER_PORTAL || block == Blocks.END_PORTAL || block == Blocks.END_PORTAL_FRAME;
        if (module.equals("BedrockESP")) return block == Blocks.BEDROCK;
        if (module.equals("ObsidianESP")) return block == Blocks.OBSIDIAN || block == Blocks.CRYING_OBSIDIAN;
        if (module.equals("RedstoneESP")) return block == Blocks.REDSTONE_ORE || block == Blocks.DEEPSLATE_REDSTONE_ORE
            || block == Blocks.REDSTONE_BLOCK || block == Blocks.REDSTONE_WIRE || block == Blocks.REPEATER
            || block == Blocks.COMPARATOR || block == Blocks.OBSERVER;
        if (module.equals("ChestESP")) return block == Blocks.CHEST || block == Blocks.TRAPPED_CHEST || block == Blocks.ENDER_CHEST;
        if (module.equals("ShulkerESP")) return Registries.BLOCK.getId(block).getPath().endsWith("_shulker_box");
        if (module.equals("AncientDebrisFinder")) return block == Blocks.ANCIENT_DEBRIS;
        if (module.equals("DiamondVeinFinder")) return block == Blocks.DIAMOND_ORE || block == Blocks.DEEPSLATE_DIAMOND_ORE;
        if (module.equals("SpawnerFinder")) return block == Blocks.SPAWNER;
        if (module.equals("TrialChamberFinder")) return block == Blocks.TRIAL_SPAWNER || block == Blocks.VAULT;
        if (module.equals("VaultFinder")) return block == Blocks.VAULT;
        if (module.equals("ChestClusterFinder")) return block == Blocks.CHEST || block == Blocks.TRAPPED_CHEST;
        if (module.equals("BarrelClusterFinder")) return block == Blocks.BARREL;
        if (module.equals("HopperClusterFinder")) return block == Blocks.HOPPER;
        if (module.equals("FurnaceClusterFinder")) return block == Blocks.FURNACE || block == Blocks.BLAST_FURNACE || block == Blocks.SMOKER;
        var id = Registries.BLOCK.getId(block);
        if (module.equals("ShulkerClusterFinder")) return id.getPath().endsWith("_shulker_box");
        if (module.equals("OreDensityAnalyzer")) return id.getPath().endsWith("_ore") || block == Blocks.ANCIENT_DEBRIS;
        return false;
    }


    public static int renderHud(DrawContext draw, MinecraftClient mc, int x, int y) {
        for (String module : MODULES) {
            if (!ModuleManager.on(module)) continue;
            ScanState state = STATES.get(module);
            int count = state == null ? 0 : state.results.size();
            String label = module + ": " + count + " markers";
            if (state != null && state.cursor < (state.radius * 2 + 1) * (state.radius * 2 + 1) * (state.vertical * 2 + 1)) {
                label += " | scanning";
            }
            draw.drawTextWithShadow(mc.textRenderer, Text.literal(label), x, y, 0xFFB9D9FF);
            y += 11;
        }
        return y;
    }

    public static Set<BlockPos> results(String module) {
        ScanState state = STATES.get(module);
        return state == null ? Set.of() : Collections.unmodifiableSet(state.results);
    }

    public static void clearAll() {
        for (ScanState state : STATES.values()) state.results.clear();
        STATES.clear();
    }
}
