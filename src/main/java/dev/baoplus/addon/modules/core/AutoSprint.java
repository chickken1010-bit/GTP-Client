package dev.baoplus.addon.modules.core;

import dev.baoplus.addon.BaoPlusAddon;
import meteordevelopment.meteorclient.settings.BoolSetting;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.meteorclient.events.world.TickEvent;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.client.MinecraftClient;

public final class AutoSprint extends Module {
    private final Setting<Boolean> whileUsingItem = settings.getDefaultGroup().add(
        new BoolSetting.Builder().name("while-using-item").description("Keep sprinting while using an item when the game allows it.")
            .defaultValue(false).build()
    );

    public AutoSprint() {
        super(BaoPlusAddon.CORE, "auto-sprint", "Automatically sprints while moving forward and not sneaking.");
    }

    @EventHandler
    private void onTick(TickEvent.Post event) {
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc.player == null || mc.options == null) return;
        boolean moving = mc.options.forwardKey.isPressed();
        boolean usingAllowed = whileUsingItem.get() || !mc.player.isUsingItem();
        mc.player.setSprinting(moving && usingAllowed && !mc.player.isSneaking()
            && mc.player.getHungerManager().getFoodLevel() > 6);
    }
}
