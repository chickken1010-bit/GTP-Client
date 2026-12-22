package dev.baoplus.addon.modules.core;

import dev.baoplus.addon.BaoPlusAddon;
import meteordevelopment.meteorclient.events.world.TickEvent;
import meteordevelopment.meteorclient.settings.BoolSetting;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.client.MinecraftClient;

public final class Sprint extends Module {
    private final Setting<Boolean> omniDirectional = settings.getDefaultGroup().add(
        new BoolSetting.Builder().name("chay-moi-huong")
            .description("Cho phép tự chạy khi di chuyển ngang/lùi, không chỉ tiến về trước.")
            .defaultValue(false).build());
    private final Setting<Boolean> whileUsingItem = settings.getDefaultGroup().add(
        new BoolSetting.Builder().name("khi-dung-vat-pham")
            .description("Giữ chạy khi đang sử dụng vật phẩm nếu game cho phép.")
            .defaultValue(false).build());
    private final Setting<Boolean> ignoreHunger = settings.getDefaultGroup().add(
        new BoolSetting.Builder().name("bo-qua-doi")
            .description("Bỏ kiểm tra mức đói; server vẫn có thể chặn chạy.")
            .defaultValue(false).build());

    public Sprint() {
        super(BaoPlusAddon.CORE, "sprint",
            "Tự bật sprint theo hướng di chuyển và điều kiện cấu hình; không thay đổi tốc độ cơ bản của server.");
    }

    @EventHandler
    private void onTick(TickEvent.Post event) {
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc.player == null || mc.options == null) return;
        boolean forward = mc.options.forwardKey.isPressed();
        boolean moving = forward || mc.options.backKey.isPressed() || mc.options.leftKey.isPressed() || mc.options.rightKey.isPressed();
        boolean directionAllowed = omniDirectional.get() ? moving : forward;
        boolean itemAllowed = whileUsingItem.get() || !mc.player.isUsingItem();
        boolean foodAllowed = ignoreHunger.get() || mc.player.getHungerManager().getFoodLevel() > 6;
        mc.player.setSprinting(directionAllowed && itemAllowed && foodAllowed && !mc.player.isSneaking());
    }

    @Override public String getInfoString() { return omniDirectional.get() ? "mọi hướng" : "tiến"; }
}
