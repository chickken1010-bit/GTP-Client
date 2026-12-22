package dev.baoplus.addon.modules.core;

import dev.baoplus.addon.BaoPlusAddon;
import meteordevelopment.meteorclient.events.world.TickEvent;
import meteordevelopment.meteorclient.settings.IntSetting;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.client.MinecraftClient;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.c2s.play.PlayerMoveC2SPacket;

import java.util.concurrent.ConcurrentLinkedQueue;

public final class Blink extends Module {
    private static final ConcurrentLinkedQueue<Packet<?>> QUEUE = new ConcurrentLinkedQueue<>();
    private static volatile boolean enabled;
    private static volatile boolean flushing;
    private static volatile int maxPackets = 120;

    private final Setting<Integer> packetLimit = settings.getDefaultGroup().add(
        new IntSetting.Builder().name("gioi-han-packet")
            .description("Số packet di chuyển tối đa giữ trong hàng đợi trước khi tự xả.")
            .defaultValue(120).range(10, 500).sliderRange(10, 250).build());
    private final Setting<Integer> maxHoldTicks = settings.getDefaultGroup().add(
        new IntSetting.Builder().name("thoi-gian-giu-tick")
            .description("Số tick tối đa giữ packet trước khi tự xả để giảm nguy cơ lệch vị trí.")
            .defaultValue(40).range(5, 200).sliderRange(5, 100).build());

    private int heldTicks;

    public Blink() {
        super(BaoPlusAddon.CORE, "blink",
            "Giữ tạm packet di chuyển phía client rồi xả khi tắt/đạt giới hạn; server vẫn có thể loại bỏ hoặc hiệu chỉnh vị trí.");
    }

    @Override public void onActivate() {
        QUEUE.clear();
        heldTicks = 0;
        maxPackets = packetLimit.get();
        enabled = true;
    }

    public static boolean capture(Packet<?> packet) {
        if (!enabled || flushing || !(packet instanceof PlayerMoveC2SPacket)) return false;
        if (QUEUE.size() >= maxPackets) flush();
        QUEUE.add(packet);
        return true;
    }

    @EventHandler
    private void onTick(TickEvent.Post event) {
        if (++heldTicks >= maxHoldTicks.get() || QUEUE.size() >= packetLimit.get()) { flush(); heldTicks = 0; }
    }

    private static void flush() {
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc.getNetworkHandler() == null) { QUEUE.clear(); return; }
        flushing = true;
        try {
            Packet<?> packet;
            while ((packet = QUEUE.poll()) != null) mc.getNetworkHandler().getConnection().send(packet);
        } finally {
            flushing = false;
        }
    }

    @Override public void onDeactivate() {
        enabled = false;
        flush();
        heldTicks = 0;
    }

    @Override public String getInfoString() { return QUEUE.size() + " packet"; }
}
