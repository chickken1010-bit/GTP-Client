package dev.baoplus.addon.modules.core;

import dev.baoplus.addon.BaoPlusAddon;
import meteordevelopment.meteorclient.events.world.TickEvent;
import meteordevelopment.meteorclient.settings.BoolSetting;
import meteordevelopment.meteorclient.settings.IntSetting;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.orbit.EventHandler;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Stream;

/** Sao lưu cấu hình client định kỳ vào thư mục riêng và giới hạn số bản lưu. */
public final class ConfigBackup extends Module {
    private static final DateTimeFormatter STAMP = DateTimeFormatter.ofPattern("yyyyMMdd-HHmmss");
    private final Setting<Integer> intervalMinutes = settings.getDefaultGroup().add(
        new IntSetting.Builder().name("chu-ky-phut")
            .description("Khoảng thời gian giữa hai lần sao lưu tự động.")
            .defaultValue(30).range(1, 1440).sliderRange(1, 240).build());
    private final Setting<Integer> keepBackups = settings.getDefaultGroup().add(
        new IntSetting.Builder().name("so-ban-giu-lai")
            .description("Số thư mục sao lưu gần nhất được giữ lại; bản cũ hơn sẽ bị xóa.")
            .defaultValue(10).range(1, 50).sliderRange(1, 20).build());
    private final Setting<Boolean> backupOnEnable = settings.getDefaultGroup().add(
        new BoolSetting.Builder().name("sao-luu-khi-bat")
            .description("Tạo một bản sao lưu ngay khi bật module.")
            .defaultValue(true).build());

    private int ticksUntilBackup;
    private String lastStatus = "chưa sao lưu";

    public ConfigBackup() {
        super(BaoPlusAddon.CORE, "config-backup",
            "Sao lưu các tệp cấu hình JSON, JSON5 và properties trong thư mục config; tự dọn các bản cũ vượt giới hạn.");
    }

    @Override
    public void onActivate() {
        ticksUntilBackup = 0;
        if (backupOnEnable.get()) createBackup();
    }

    @EventHandler
    private void onTick(TickEvent.Post event) {
        if (--ticksUntilBackup > 0) return;
        createBackup();
    }

    private void createBackup() {
        Path configRoot = Path.of("config").toAbsolutePath().normalize();
        Path backupRoot = configRoot.resolve("baoplus-backups");
        String stamp = LocalDateTime.now().format(STAMP);
        Path destination = backupRoot.resolve(stamp);
        try {
            if (!Files.isDirectory(configRoot)) {
                lastStatus = "không có config";
                ticksUntilBackup = intervalMinutes.get() * 1200;
                return;
            }
            Files.createDirectories(destination);
            int copied = 0;
            try (Stream<Path> files = Files.walk(configRoot)) {
                for (Path source : files.filter(Files::isRegularFile)
                    .filter(path -> !path.startsWith(backupRoot))
                    .filter(ConfigBackup::isConfigFile).toList()) {
                    Path relative = configRoot.relativize(source);
                    Path target = destination.resolve(relative);
                    Files.createDirectories(target.getParent());
                    Files.copy(source, target, StandardCopyOption.REPLACE_EXISTING,
                        StandardCopyOption.COPY_ATTRIBUTES);
                    copied++;
                }
            }
            if (copied == 0) {
                deleteTree(destination);
                lastStatus = "không có tệp";
            } else {
                pruneBackups(backupRoot);
                lastStatus = copied + " tệp";
            }
        } catch (IOException exception) {
            lastStatus = "lỗi I/O";
            warning("Không thể sao lưu cấu hình: %s", exception.getMessage());
            try { deleteTree(destination); } catch (IOException ignored) { }
        }
        ticksUntilBackup = intervalMinutes.get() * 1200;
    }

    private static boolean isConfigFile(Path path) {
        String name = path.getFileName().toString().toLowerCase(java.util.Locale.ROOT);
        return name.endsWith(".json") || name.endsWith(".json5") || name.endsWith(".properties");
    }

    private void pruneBackups(Path root) throws IOException {
        if (!Files.isDirectory(root)) return;
        try (Stream<Path> entries = Files.list(root)) {
            List<Path> backups = entries.filter(Files::isDirectory)
                .sorted(Comparator.<Path, String>comparing(path -> path.getFileName().toString()).reversed())
                .toList();
            for (int i = keepBackups.get(); i < backups.size(); i++) deleteTree(backups.get(i));
        }
    }

    private static void deleteTree(Path root) throws IOException {
        if (!Files.exists(root)) return;
        try (Stream<Path> paths = Files.walk(root)) {
            for (Path path : paths.sorted(Comparator.reverseOrder()).toList()) Files.deleteIfExists(path);
        }
    }

    @Override
    public String getInfoString() {
        return lastStatus;
    }
}
