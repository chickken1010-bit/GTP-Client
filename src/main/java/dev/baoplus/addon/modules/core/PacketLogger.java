package dev.baoplus.addon.modules.core;

import dev.baoplus.addon.BaoPlusAddon;
import meteordevelopment.meteorclient.events.packets.PacketEvent;
import meteordevelopment.meteorclient.settings.BoolSetting;
import meteordevelopment.meteorclient.settings.IntSetting;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.orbit.EventHandler;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;

/** Ghi nhật ký metadata gói tin theo hướng và tên lớp, không lưu payload hay nội dung riêng tư. */
public final class PacketLogger extends Module {
    private static final DateTimeFormatter TIME = DateTimeFormatter.ofPattern("HH:mm:ss.SSS");
    private final Setting<Boolean> logOutgoing = settings.getDefaultGroup().add(
        new BoolSetting.Builder().name("ghi-goi-gui")
            .description("Ghi tên lớp các gói tin gửi từ client.")
            .defaultValue(true).build());
    private final Setting<Boolean> logIncoming = settings.getDefaultGroup().add(
        new BoolSetting.Builder().name("ghi-goi-nhan")
            .description("Ghi tên lớp các gói tin nhận từ máy chủ.")
            .defaultValue(true).build());
    private final Setting<Integer> maxBuffered = settings.getDefaultGroup().add(
        new IntSetting.Builder().name("bo-dem-toi-da")
            .description("Số dòng tối đa giữ tạm trong bộ nhớ trước khi ghi xuống tệp.")
            .defaultValue(256).range(32, 2048).sliderRange(32, 512).build());

    private final ArrayDeque<String> pending = new ArrayDeque<>();
    private volatile String status = "chưa ghi";

    public PacketLogger() {
        super(BaoPlusAddon.CORE, "packet-logger",
            "Ghi thời gian, hướng và tên lớp packet để chẩn đoán mạng; không lưu nội dung payload.");
    }

    @EventHandler
    private void onSend(PacketEvent.Send event) {
        if (logOutgoing.get()) enqueue("OUT", event.packet);
    }

    @EventHandler
    private void onReceive(PacketEvent.Receive event) {
        if (logIncoming.get()) enqueue("IN", event.packet);
    }

    private void enqueue(String direction, Object packet) {
        if (packet == null) return;
        String line = TIME.format(LocalTime.now()) + " " + direction + " " + packet.getClass().getSimpleName();
        synchronized (pending) {
            while (pending.size() >= maxBuffered.get()) pending.removeFirst();
            pending.addLast(line);
        }
    }

    @EventHandler
    private void onTick(meteordevelopment.meteorclient.events.world.TickEvent.Post event) {
        List<String> batch = new ArrayList<>();
        synchronized (pending) {
            while (!pending.isEmpty()) batch.add(pending.removeFirst());
        }
        if (batch.isEmpty()) return;
        Path file = Path.of("config", "baoplus-packet-logs", "packets.log");
        try {
            Files.createDirectories(file.getParent());
            if (Files.exists(file) && Files.size(file) > 1_048_576L) {
                Path previous = file.resolveSibling("packets-previous.log");
                Files.deleteIfExists(previous);
                Files.move(file, previous);
            }
            Files.write(file, batch, java.nio.charset.StandardCharsets.UTF_8,
                StandardOpenOption.CREATE, StandardOpenOption.APPEND);
            status = batch.size() + " dòng";
        } catch (IOException exception) {
            status = "lỗi ghi";
            warning("Không thể ghi packet log: %s", exception.getMessage());
        }
    }

    public void clearPending() {
        synchronized (pending) {
            pending.clear();
        }
    }

    @Override
    public void onDeactivate() {
        clearPending();
    }

    @Override
    public String getInfoString() {
        return status;
    }
}
