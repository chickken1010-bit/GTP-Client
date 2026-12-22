package dev.baoplus.addon.modules.core;

import dev.baoplus.addon.BaoPlusAddon;
import meteordevelopment.meteorclient.events.world.TickEvent;
import meteordevelopment.meteorclient.settings.BoolSetting;
import meteordevelopment.meteorclient.settings.IntSetting;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.client.MinecraftClient;
import net.minecraft.item.Item;
import net.minecraft.item.Items;
import net.minecraft.util.Hand;

import java.util.concurrent.ThreadLocalRandom;

public final class AutoEat extends Module {
    private final Setting<Integer> hunger = settings.getDefaultGroup().add(
        new IntSetting.Builder().name("nguong-doi")
            .description("Tự ăn khi mức đói bằng hoặc thấp hơn ngưỡng.")
            .defaultValue(16).range(1, 20).sliderRange(1, 20).build());
    private final Setting<Integer> minDelay = settings.getDefaultGroup().add(
        new IntSetting.Builder().name("tre-min")
            .description("Số tick tối thiểu giữa các lần thử ăn.")
            .defaultValue(10).range(1, 60).sliderRange(1, 30).build());
    private final Setting<Integer> maxDelay = settings.getDefaultGroup().add(
        new IntSetting.Builder().name("tre-max")
            .description("Số tick tối đa khi randomize.")
            .defaultValue(16).range(1, 100).sliderRange(1, 50).build());
    private final Setting<Boolean> randomize = settings.getDefaultGroup().add(
        new BoolSetting.Builder().name("ngau-nhien-hoa")
            .description("Ngẫu nhiên hóa delay trong khoảng min/max.")
            .defaultValue(true).build());
    private final Setting<Integer> maxPerMinute = settings.getDefaultGroup().add(
        new IntSetting.Builder().name("gioi-han-moi-phut")
            .description("Giới hạn số lần tự ăn mỗi phút.")
            .defaultValue(20).range(1, 60).sliderRange(1, 30).build());

    private int ticks, meals, restoreSlot = -1, restoreIn;
    private long windowStart;

    public AutoEat() {
        super(BaoPlusAddon.CORE, "auto-eat",
            "Tự dùng thức ăn trong hotbar khi đói; có delay/randomize/giới hạn và tự khôi phục ô hotbar.");
    }

    @EventHandler
    private void onTick(TickEvent.Post event) {
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc.player == null || mc.interactionManager == null) return;
        if (restoreIn > 0 && --restoreIn == 0 && restoreSlot >= 0) {
            mc.player.getInventory().selectedSlot = restoreSlot;
            restoreSlot = -1;
        }
        if (ticks > 0) { ticks--; return; }
        long now = System.currentTimeMillis();
        if (now - windowStart >= 60_000L) { windowStart = now; meals = 0; }
        if (meals >= maxPerMinute.get() || mc.player.getHungerManager().getFoodLevel() > hunger.get()
            || mc.player.isUsingItem()) return;
        int slot = findFood(mc);
        if (slot < 0) return;
        restoreSlot = mc.player.getInventory().selectedSlot;
        mc.player.getInventory().selectedSlot = slot;
        mc.interactionManager.interactItem(mc.player, Hand.MAIN_HAND);
        mc.player.swingHand(Hand.MAIN_HAND);
        restoreIn = 3;
        meals++;
        int min = minDelay.get(), max = Math.max(min, maxDelay.get());
        ticks = randomize.get() && max > min ? ThreadLocalRandom.current().nextInt(min, max + 1) : min;
    }

    private static int findFood(MinecraftClient mc) {
        Item[] priority = {Items.COOKED_BEEF, Items.GOLDEN_CARROT, Items.COOKED_PORKCHOP,
            Items.COOKED_CHICKEN, Items.BREAD, Items.BAKED_POTATO, Items.COOKED_MUTTON,
            Items.COOKED_RABBIT, Items.APPLE, Items.CARROT, Items.POTATO};
        for (Item item : priority) for (int i = 0; i < 9; i++)
            if (mc.player.getInventory().getStack(i).isOf(item)) return i;
        return -1;
    }

    @Override public String getInfoString() { return meals + "/" + maxPerMinute.get(); }
}
