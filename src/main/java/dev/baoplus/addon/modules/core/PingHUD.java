package dev.baoplus.addon.modules.core;

import dev.baoplus.addon.BaoPlusAddon;
import meteordevelopment.meteorclient.systems.modules.Module;
import net.minecraft.client.MinecraftClient;

/** Hiển thị ping của người chơi hiện tại trong danh sách thông tin module. */
public final class PingHUD extends Module {
    public PingHUD() {
        super(BaoPlusAddon.CORE, "ping-hud",
            "Hiển thị độ trễ mạng của tài khoản hiện tại theo dữ liệu player list do server gửi.");
    }

    public int getPing() {
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc.player == null || mc.getNetworkHandler() == null) return -1;
        var entry = mc.getNetworkHandler().getPlayerListEntry(mc.player.getUuid());
        return entry == null ? -1 : entry.getLatency();
    }

    @Override
    public String getInfoString() {
        int ping = getPing();
        return ping < 0 ? "N/A" : ping + " ms";
    }
}
