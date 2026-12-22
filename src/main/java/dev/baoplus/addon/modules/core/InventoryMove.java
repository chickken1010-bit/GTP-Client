package dev.baoplus.addon.modules.core;

import dev.baoplus.addon.BaoPlusAddon;
import meteordevelopment.meteorclient.settings.BoolSetting;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.meteorclient.events.world.TickEvent;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.ingame.InventoryScreen;
import net.minecraft.client.util.InputUtil;

public final class InventoryMove extends Module {
    private final Setting<Boolean> allowSneak = settings.getDefaultGroup().add(
        new BoolSetting.Builder().name("cho-phep-cui")
            .description("Cho phép giữ sneak khi mở inventory người chơi.")
            .defaultValue(true).build());

    public InventoryMove() {
        super(BaoPlusAddon.CORE, "inventory-move",
            "Cho phép di chuyển khi mở inventory người chơi; không áp dụng cho rương/container, chat hoặc màn hình khác.");
    }

    @EventHandler
    private void onTick(TickEvent.Pre event) {
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc.player == null || mc.getWindow() == null || !(mc.currentScreen instanceof InventoryScreen)) return;
        setFromPhysicalKey(mc, mc.options.forwardKey);
        setFromPhysicalKey(mc, mc.options.backKey);
        setFromPhysicalKey(mc, mc.options.leftKey);
        setFromPhysicalKey(mc, mc.options.rightKey);
        setFromPhysicalKey(mc, mc.options.jumpKey);
        if (allowSneak.get()) setFromPhysicalKey(mc, mc.options.sneakKey);
    }

    private static void setFromPhysicalKey(MinecraftClient mc, net.minecraft.client.option.KeyBinding binding) {
        int code = binding.getDefaultKey().getCode();
        if (code >= 0) binding.setPressed(InputUtil.isKeyPressed(mc.getWindow().getHandle(), code));
    }

    @Override public String getInfoString() { return "inventory"; }
}
