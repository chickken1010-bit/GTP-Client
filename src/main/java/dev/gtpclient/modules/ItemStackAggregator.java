package dev.gtpclient.modules;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.entity.ItemEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.Registries;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import net.minecraft.world.World;

import java.util.*;

/**
 * Client-side dropped-item aggregation.
 * It intentionally does not cancel or filter network packets: counts are only correct
 * after the client has received the nearby ItemEntity data.
 */
public final class ItemStackAggregator {
    public record Group(ItemStack stack, int totalCount, int stackCount, int representativeId) {}
    private record Key(Identifier item, int componentsHash) {}
    private record CellKey(Key key, int x, int y, int z) {}
    private static final class Builder {
        final ItemEntity representative;
        int total;
        int stacks;
        Builder(ItemEntity entity) {
            representative = entity;
            total = entity.getStack().getCount();
            stacks = 1;
        }
    }

    private static final Set<Integer> suppressedIds = new HashSet<>();
    private static final List<Group> groups = new ArrayList<>();
    private static World lastWorld;
    private static int lastUpdateAge = Integer.MIN_VALUE;

    private ItemStackAggregator() {}

    public static void tick(MinecraftClient client) {
        if (!ModuleManager.on("ItemOptimizer") || client.player == null || client.world == null) {
            clear();
            return;
        }
        if (client.world != lastWorld) {
            clear();
            lastWorld = client.world;
        }
        int updateInterval = ModuleManager.settingValue("ItemOptimizer", "updateIntervalTicks", Integer.class, 4);\n        if (client.player.age - lastUpdateAge < updateInterval) return;
        lastUpdateAge = client.player.age;

        suppressedIds.clear();
        groups.clear();
        double range = PerformanceSettings.itemRange;
        double radiusSquared = (double) PerformanceSettings.itemClusterRadius * PerformanceSettings.itemClusterRadius;
        List<ItemEntity> entities = client.world.getEntitiesByClass(
            ItemEntity.class,
            client.player.getBoundingBox().expand(range),
            entity -> entity.isAlive() && !entity.getStack().isEmpty()
        );
        entities.sort(Comparator.comparingInt(ItemEntity::getId));

        // Bound work on mobile: aggregate only the nearest 1,200 entities in the configured radius.
        int maxEntities = ModuleManager.settingValue("ItemOptimizer", "maxEntities", Integer.class, 1200);\n        if (entities.size() > maxEntities) {
            entities.sort(Comparator.comparingDouble(entity -> entity.squaredDistanceTo(client.player)));
            entities.subList(maxEntities, entities.size()).clear();
        }
        entities.sort(Comparator.comparingInt(ItemEntity::getId));

        // Spatial buckets keep grouping close to O(n): search only the 27 neighboring cells.
        double cellSize = Math.max(1.0, clusterRadius);
        Map<CellKey, List<Builder>> buckets = new LinkedHashMap<>();
        for (ItemEntity entity : entities) {
            ItemStack stack = entity.getStack();
            Key key = new Key(Registries.ITEM.getId(stack.getItem()), stack.getComponents().hashCode());
            int bx = (int) Math.floor(entity.getX() / cellSize);
            int by = (int) Math.floor(entity.getY() / cellSize);
            int bz = (int) Math.floor(entity.getZ() / cellSize);
            Builder found = null;
            for (int dx = -1; dx <= 1 && found == null; dx++) {
                for (int dy = -1; dy <= 1 && found == null; dy++) {
                    for (int dz = -1; dz <= 1 && found == null; dz++) {
                        List<Builder> candidates = buckets.get(new CellKey(key, bx + dx, by + dy, bz + dz));
                        if (candidates == null) continue;
                        for (Builder candidate : candidates) {
                            if (candidate.representative.squaredDistanceTo(entity) <= radiusSquared) {
                                found = candidate;
                                break;
                            }
                        }
                    }
                }
            }
            if (found == null) {
                buckets.computeIfAbsent(new CellKey(key, bx, by, bz), ignored -> new ArrayList<>()).add(new Builder(entity));
            } else {
                found.total += stack.getCount();
                found.stacks++;
                suppressedIds.add(entity.getId());
            }
        }

        for (List<Builder> typedGroups : buckets.values()) {
            for (Builder group : typedGroups) {
                if (group.stacks > 1) {
                    groups.add(new Group(group.representative.getStack().copy(), group.total, group.stacks, group.representative.getId()));
                }
            }
        }
        groups.sort(Comparator.comparingInt(Group::totalCount).reversed());
    }

    public static boolean shouldRender(ItemEntity entity) {
        return !ModuleManager.on("ItemOptimizer") || !suppressedIds.contains(entity.getId());
    }

    public static List<Group> groups() {
        return Collections.unmodifiableList(groups);
    }

    public static int renderHud(DrawContext draw, MinecraftClient client, int x, int y) {
        if (!ModuleManager.on("ItemOptimizer") || groups.isEmpty()) return y;
        int shown = 0;
        for (Group group : groups) {
            if (shown++ >= 5) break;
            draw.fill(x - 4, y - 3, x + 124, y + 19, 0x990A0D14);
            draw.drawItem(group.stack(), x, y - 1);
            String itemName = group.stack().getName().getString();
            if (itemName.length() > 13) itemName = itemName.substring(0, 12) + "…";
            draw.drawTextWithShadow(client.textRenderer,
                Text.literal(itemName + " ×" + group.totalCount() + " (" + group.stackCount() + " stacks)"),
                x + 20, y + 4, 0xFFFFFFFF);
            y += 23;
        }
        return y;
    }

    public static void renderHud(DrawContext draw, MinecraftClient client) {
        renderHud(draw, client, client.getWindow().getScaledWidth() - 128, 12);
    }

    public static void clear() {
        suppressedIds.clear();
        groups.clear();
        lastWorld = null;
        lastUpdateAge = Integer.MIN_VALUE;
    }
}
