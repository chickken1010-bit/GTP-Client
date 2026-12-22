package dev.baoplus.addon.modules.core;

import dev.baoplus.addon.BaoPlusAddon;
import meteordevelopment.meteorclient.settings.BoolSetting;
import meteordevelopment.meteorclient.settings.IntSetting;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.systems.modules.Module;
import net.minecraft.client.MinecraftClient;

/** Hiển thị FPS hiện tại và mức heap Java đang sử dụng để nhận biết tình trạng giật/lag. */
public final class LagMeter extends Module {
    private final Setting<Integer> warningFps = settings.getDefaultGroup().add(
        new IntSetting.Builder().name("nguong-canh-bao-fps")
            .description("Đổi màu cảnh báo khi FPS thấp hơn ngưỡng này.")
            .defaultValue(30).range(5, 240).sliderRange(5, 120).build());
    private final Setting<Boolean> showHeap = settings.getDefaultGroup().add(
        new BoolSetting.Builder().name("hien-bo-nho-java")
            .description("Hiển thị dung lượng heap Java đang sử dụng bên cạnh FPS.")
            .defaultValue(true).build());
    private final Setting<Boolean> showColor = settings.getDefaultGroup().add(
        new BoolSetting.Builder().name("to-mau-canh-bao")
            .description("Dùng màu đỏ dưới ngưỡng FPS và màu xanh khi FPS đạt ngưỡng.")
            .defaultValue(true).build());

    public LagMeter() {
        super(BaoPlusAddon.CORE, "lag-meter",
            "Theo dõi FPS client và heap Java đang dùng; hiển thị cảnh báo FPS thấp trong ArrayList của Meteor.");
    }

    public int getCurrentFps() {
        MinecraftClient mc = MinecraftClient.getInstance();
        return mc == null ? 0 : mc.getCurrentFps();
    }

    public long getUsedHeapMb() {
        Runtime runtime = Runtime.getRuntime();
        return (runtime.totalMemory() - runtime.freeMemory()) / (1024L * 1024L);
    }

    @Override
    public String getInfoString() {
        int fps = getCurrentFps();
        String prefix = showColor.get() ? (fps < warningFps.get() ? "§c" : "§a") : "";
        return prefix + fps + " FPS" + (showHeap.get() ? " §7| " + getUsedHeapMb() + " MB" : "");
    }
}
