package dev.baoplus.addon.modules.core;

import dev.baoplus.addon.BaoPlusAddon;
import meteordevelopment.meteorclient.events.world.TickEvent;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.world.ClientWorld;

/** Ẩn mưa và sấm sét phía client, đồng thời khôi phục gradient khi tắt. */
public final class NoWeather extends Module {
    private ClientWorld capturedWorld;
    private float previousRain;
    private float previousThunder;

    public NoWeather() {
        super(BaoPlusAddon.CORE, "no-weather",
            "Ẩn hiệu ứng mưa/sấm sét phía client; không thay đổi thời tiết máy chủ hoặc người chơi khác.");
    }

    @Override
    public void onActivate() {
        captureWorld();
        applyClearWeather();
    }

    private void captureWorld() {
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc.world == null || mc.world == capturedWorld) return;
        capturedWorld = mc.world;
        previousRain = capturedWorld.getRainGradient(1.0F);
        previousThunder = capturedWorld.getThunderGradient(1.0F);
    }

    @EventHandler
    private void onTick(TickEvent.Post event) {
        captureWorld();
        applyClearWeather();
    }

    private void applyClearWeather() {
        if (capturedWorld == null) return;
        capturedWorld.setRainGradient(0.0F);
        capturedWorld.setThunderGradient(0.0F);
    }

    @Override
    public void onDeactivate() {
        if (capturedWorld != null) {
            capturedWorld.setRainGradient(previousRain);
            capturedWorld.setThunderGradient(previousThunder);
        }
        capturedWorld = null;
    }

    @Override public String getInfoString() { return "client"; }
}
