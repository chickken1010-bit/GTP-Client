package dev.baoplus.addon.modules.core;

import dev.baoplus.addon.BaoPlusAddon;
import meteordevelopment.meteorclient.events.world.TickEvent;
import meteordevelopment.meteorclient.settings.BoolSetting;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.client.MinecraftClient;

/** Giữ phím tiến theo cấu hình, đồng thời khôi phục trạng thái phím vật lý khi tắt. */
public final class AutoWalk extends Module {
    private final Setting<Boolean> allowInScreens = settings.getDefaultGroup().add(
        new BoolSetting.Builder().name("chay-khi-mo-giao-dien")
            .description("Cho phép tự tiến khi mở giao diện không phải chat hoặc container.")
            .defaultValue(false).build());
    private final Setting<Boolean> stopInWater = settings.getDefaultGroup().add(
        new BoolSetting.Builder().name("dung-trong-nuoc")
            .description("Ngừng giữ phím tiến khi nhân vật đang ở trong nước.")
            .defaultValue(false).build());

    public AutoWalk() {
        super(BaoPlusAddon.CORE, "auto-walk",
            "Giữ phím tiến tự động; tôn trọng màn hình chat/container và khôi phục trạng thái phím khi module tắt.");
    }

    @EventHandler
    private void onTick(TickEvent.Post event) {
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc.player == null || mc.options == null) return;
        boolean screenAllowed = mc.currentScreen == null || allowInScreens.get();
        boolean shouldWalk = screenAllowed && !(stopInWater.get() && mc.player.isTouchingWater());
        int code = mc.options.forwardKey.getDefaultKey().getCode();
        boolean physical = code >= 0 && net.minecraft.client.util.InputUtil.isKeyPressed(mc.getWindow().getHandle(), code);
        mc.options.forwardKey.setPressed(shouldWalk || physical);
    }

    @Override
    public void onDeactivate() {
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc.options == null || mc.getWindow() == null) return;
        int code = mc.options.forwardKey.getDefaultKey().getCode();
        boolean physical = code >= 0 && net.minecraft.client.util.InputUtil.isKeyPressed(mc.getWindow().getHandle(), code);
        mc.options.forwardKey.setPressed(physical);
    }

    @Override
    public String getInfoString() {
        return "tiến";
    }
}
