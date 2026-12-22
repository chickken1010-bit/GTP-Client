package dev.baoplus.addon.modules.core;

import dev.baoplus.addon.BaoPlusAddon;
import meteordevelopment.meteorclient.events.world.TickEvent;
import meteordevelopment.meteorclient.settings.BoolSetting;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.util.InputUtil;

/** Hỗ trợ bơi lên bằng cách giữ jump khi người chơi đang ở trong nước. */
public final class AutoSwim extends Module {
    private final Setting<Boolean> inBubbleColumn = settings.getDefaultGroup().add(
        new BoolSetting.Builder().name("ap-dung-cot-bot-khi")
            .description("Áp dụng giữ jump cả khi đang trong cột bong bóng.")
            .defaultValue(false).build());

    public AutoSwim() {
        super(BaoPlusAddon.CORE, "auto-swim",
            "Giữ jump khi đang bơi để hỗ trợ nổi lên; khôi phục trạng thái phím vật lý khi rời nước hoặc tắt module.");
    }

    @EventHandler
    private void onTick(TickEvent.Post event) {
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc.player == null || mc.options == null || mc.getWindow() == null) return;
        boolean swimming = mc.player.isTouchingWater() || (inBubbleColumn.get() && mc.player.isSubmergedInWater());
        int code = mc.options.jumpKey.getDefaultKey().getCode();
        boolean physical = code >= 0 && InputUtil.isKeyPressed(mc.getWindow().getHandle(), code);
        mc.options.jumpKey.setPressed(swimming || physical);
    }

    @Override
    public void onDeactivate() {
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc.options == null || mc.getWindow() == null) return;
        int code = mc.options.jumpKey.getDefaultKey().getCode();
        boolean physical = code >= 0 && InputUtil.isKeyPressed(mc.getWindow().getHandle(), code);
        mc.options.jumpKey.setPressed(physical);
    }

    @Override
    public String getInfoString() {
        return "bơi lên";
    }
}
