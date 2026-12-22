package dev.baoplus.addon.modules.core;

import dev.baoplus.addon.BaoPlusAddon;
import meteordevelopment.meteorclient.events.world.TickEvent;
import meteordevelopment.meteorclient.settings.IntSetting;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.AxeItem;

public final class ShieldBreaker extends Module {
    private final Setting<Integer> delay = settings.getDefaultGroup().add(
        new IntSetting.Builder().name("tre-chuyen-riu-tick")
            .description("Số tick tối thiểu giữa các lần chuyển sang rìu.")
            .defaultValue(4).range(1, 30).sliderRange(1, 15).build());

    private int ticks;

    public ShieldBreaker() {
        super(BaoPlusAddon.CORE, "shield-breaker",
            "Tự chọn rìu trong hotbar khi crosshair nhắm người chơi đang chặn bằng khiên; không phá khiên bằng packet giả.");
    }

    @EventHandler
    private void onTick(TickEvent.Post event) {
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc.player == null || !(mc.targetedEntity instanceof PlayerEntity target) || !target.isBlocking()) return;
        if (++ticks < delay.get()) return;
        ticks = 0;
        for (int i = 0; i < 9; i++) {
            if (mc.player.getInventory().getStack(i).getItem() instanceof AxeItem) {
                mc.player.getInventory().setSelectedSlot(i);
                return;
            }
        }
    }

    @Override public String getInfoString() { return delay.get() + " tick"; }
}
