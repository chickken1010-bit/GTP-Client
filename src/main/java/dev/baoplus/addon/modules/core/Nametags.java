package dev.baoplus.addon.modules.core;

import dev.baoplus.addon.BaoPlusAddon;
import meteordevelopment.meteorclient.settings.IntSetting;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.systems.modules.Module;
import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.minecraft.client.MinecraftClient;
import net.minecraft.text.Text;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

/** Hiển thị danh sách tên người chơi và khoảng cách trong HUD 2D. */
public final class Nametags extends Module {
    private final Setting<Integer> range = settings.getDefaultGroup().add(
        new IntSetting.Builder().name("tam-nhin")
            .description("Khoảng cách tối đa để đưa người chơi vào danh sách HUD.")
            .defaultValue(64).range(8, 256).sliderRange(8, 128).build());
    private final Setting<Integer> maxEntries = settings.getDefaultGroup().add(
        new IntSetting.Builder().name("so-nguoi-toi-da")
            .description("Số người chơi tối đa hiển thị trong danh sách.")
            .defaultValue(8).range(1, 32).sliderRange(1, 16).build());

    public Nametags() {
        super(BaoPlusAddon.CORE, "nametags",
            "Hiển thị tên và khoảng cách người chơi gần đó trong HUD 2D; đây không phải nhãn nổi 3D trên đầu nhân vật.");
        HudRenderCallback.EVENT.register((drawContext, tickCounter) -> {
            if (!isActive()) return;
            MinecraftClient mc = MinecraftClient.getInstance();
            if (mc.player == null || mc.world == null) return;
            List<net.minecraft.entity.player.PlayerEntity> players = new ArrayList<>();
            double maxDistance = (double) range.get() * range.get();
            for (var player : mc.world.getPlayers()) {
                if (player != mc.player && !player.isRemoved() && player.squaredDistanceTo(mc.player) <= maxDistance) players.add(player);
            }
            players.sort(Comparator.comparingDouble(player -> player.squaredDistanceTo(mc.player)));
            int y = 8;
            int count = Math.min(maxEntries.get(), players.size());
            for (int i = 0; i < count; i++) {
                var player = players.get(i);
                int distance = (int) Math.sqrt(player.squaredDistanceTo(mc.player));
                drawContext.drawText(mc.textRenderer, Text.literal(player.getName().getString() + " §7" + distance + "m"),
                    6, y, 0xFFFFFFFF, true);
                y += 11;
            }
        });
    }

    @Override public String getInfoString() { return range.get() + " block"; }
}
