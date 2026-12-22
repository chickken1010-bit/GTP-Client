package dev.baoplus.addon.modules.core;

import dev.baoplus.addon.BaoPlusAddon;
import meteordevelopment.meteorclient.settings.BoolSetting;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.systems.modules.Module;
import net.minecraft.client.MinecraftClient;

/** Hiển thị tọa độ người chơi và chunk hiện tại trong thông tin module. */
public final class CoordinatesHUD extends Module {
    private final Setting<Boolean> showChunk = settings.getDefaultGroup().add(
        new BoolSetting.Builder().name("hien-chunk")
            .description("Hiển thị tọa độ chunk hiện tại bên cạnh tọa độ block.")
            .defaultValue(true).build());
    private final Setting<Boolean> showNether = settings.getDefaultGroup().add(
        new BoolSetting.Builder().name("hien-toa-do-nether")
            .description("Hiển thị tọa độ quy đổi Nether khi đang ở Overworld.")
            .defaultValue(false).build());

    public CoordinatesHUD() {
        super(BaoPlusAddon.CORE, "coordinates-hud",
            "Hiển thị XYZ, chunk và tọa độ Nether quy đổi trong thông tin module; không gửi dữ liệu ra ngoài.");
    }

    @Override
    public String getInfoString() {
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc.player == null || mc.world == null) return "chưa vào thế giới";
        int x = mc.player.getBlockX(), y = mc.player.getBlockY(), z = mc.player.getBlockZ();
        String value = x + " " + y + " " + z;
        if (showChunk.get()) value += " | C " + (x >> 4) + "," + (z >> 4);
        if (showNether.get() && mc.world.getRegistryKey() == net.minecraft.world.World.OVERWORLD)
            value += " | N " + Math.floorDiv(x, 8) + "," + Math.floorDiv(z, 8);
        return value;
    }
}
