package dev.baoplus.addon.modules.core;

import dev.baoplus.addon.BaoPlusAddon;
import meteordevelopment.meteorclient.events.world.TickEvent;
import meteordevelopment.meteorclient.settings.BoolSetting;
import meteordevelopment.meteorclient.settings.IntSetting;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.client.MinecraftClient;
import net.minecraft.item.Items;
import net.minecraft.util.Hand;

public final class TridentRiptideHelper extends Module {
    private final Setting<Boolean> onlyWhenWet = settings.getDefaultGroup().add(
        new BoolSetting.Builder().name("chi-khi-uot")
            .description("Chỉ kích hoạt khi đang ở trong nước hoặc trời mưa.")
            .defaultValue(true).build());
    private final Setting<Integer> cooldown = settings.getDefaultGroup().add(
        new IntSetting.Builder().name("hoi-chieu-tick")
            .description("Số tick tối thiểu giữa hai lần thử kích hoạt.")
            .defaultValue(20).range(5, 100).sliderRange(5, 50).build());

    private int ticks;

    public TridentRiptideHelper() {
        super(BaoPlusAddon.CORE, "trident-riptide-helper",
            "Hỗ trợ kích hoạt trident khi giữ nút dùng và đủ điều kiện ướt; cần enchantment Riptide, không tự tạo enchantment.");
    }

    @EventHandler
    private void onTick(TickEvent.Post event) {
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc.player == null || mc.world == null || mc.interactionManager == null
            || !mc.player.getMainHandStack().isOf(Items.TRIDENT) || !mc.options.useKey.isPressed()
            || mc.player.isUsingItem()) return;
        if (onlyWhenWet.get() && !mc.player.isTouchingWater() && !mc.world.isRaining()) return;
        if (ticks > 0) { ticks--; return; }
        mc.interactionManager.interactItem(mc.player, Hand.MAIN_HAND);
        mc.player.swingHand(Hand.MAIN_HAND);
        ticks = cooldown.get();
    }

    @Override public String getInfoString() { return cooldown.get() + " tick"; }
}
