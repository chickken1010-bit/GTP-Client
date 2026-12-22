package dev.baoplus.addon.modules.core;

import dev.baoplus.addon.BaoPlusAddon;
import meteordevelopment.meteorclient.settings.BoolSetting;
import meteordevelopment.meteorclient.settings.StringSetting;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.systems.modules.Module;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.Locale;
import java.util.stream.Stream;

/** Lưu và khôi phục bộ cấu hình client theo từng hồ sơ cục bộ. */
public final class ProfileSync extends Module {
    private final Setting<String> profileName = settings.getDefaultGroup().add(
        new StringSetting.Builder().name("ten-ho-so")
            .description("Tên hồ sơ dùng làm thư mục lưu cấu hình.")
            .defaultValue("default").build());
    private final Setting<Boolean> restoreOnEnable = settings.getDefaultGroup().add(
        new BoolSetting.Builder().name("khoi-phuc-khi-bat")
            .description("Bật để chép hồ sơ đã lưu trở lại thư mục config khi kích hoạt; nên khởi động lại game để nạp toàn bộ thay đổi.")
            .defaultValue(false).build());
    private String status = "sẵn sàng";

    public ProfileSync() {
        super(BaoPlusAddon.CORE, "profile-sync",
            "Lưu/khôi phục cấu hình client theo hồ sơ cục bộ; không đồng bộ qua mạng hay dịch vụ đám mây.");
    }

    @Override
    public void onActivate() {
        if (restoreOnEnable.get()) restoreProfile();
        else saveProfile();
    }

    public void saveProfile() {
        Path config = Path.of("config").toAbsolutePath().normalize();
        Path profiles = config.resolve("baoplus-profiles");
        Path target = profiles.resolve(safeName(profileName.get()));
        try {
            if (!Files.isDirectory(config)) {
                status = "không có config";
                return;
            }
            Files.createDirectories(target);
            int copied = copyConfigFiles(config, target, false);
            status = "đã lưu " + copied + " tệp";
        } catch (IOException exception) {
            status = "lỗi lưu hồ sơ";
            warning("Không thể lưu hồ sơ: %s", exception.getMessage());
        }
    }

    public void restoreProfile() {
        Path config = Path.of("config").toAbsolutePath().normalize();
        Path source = config.resolve("baoplus-profiles").resolve(safeName(profileName.get()));
        try {
            if (!Files.isDirectory(source)) {
                status = "không tìm thấy hồ sơ";
                return;
            }
            int copied = copyConfigFiles(source, config, true);
            status = "đã khôi phục " + copied + " tệp";
        } catch (IOException exception) {
            status = "lỗi khôi phục";
            warning("Không thể khôi phục hồ sơ: %s", exception.getMessage());
        }
    }

    private static int copyConfigFiles(Path root, Path destination, boolean restoring) throws IOException {
        int copied = 0;
        try (Stream<Path> files = Files.walk(root)) {
            for (Path source : files.filter(Files::isRegularFile)
                .filter(ProfileSync::isConfigFile)
                .filter(path -> !path.startsWith(root.resolve("baoplus-profiles")))
                .filter(path -> !path.startsWith(root.resolve("baoplus-backups")))
                .toList()) {
                Path relative = root.relativize(source);
                Path target = destination.resolve(relative);
                if (restoring && (target.startsWith(destination.resolve("baoplus-profiles"))
                    || target.startsWith(destination.resolve("baoplus-backups")))) continue;
                Files.createDirectories(target.getParent());
                Files.copy(source, target, StandardCopyOption.REPLACE_EXISTING);
                copied++;
            }
        }
        return copied;
    }

    private static boolean isConfigFile(Path path) {
        String name = path.getFileName().toString().toLowerCase(Locale.ROOT);
        return name.endsWith(".json") || name.endsWith(".json5") || name.endsWith(".properties");
    }

    private static String safeName(String value) {
        if (value == null) return "default";
        String safe = value.trim().replaceAll("[^a-zA-Z0-9._-]", "_");
        if (safe.isEmpty() || safe.equals(".") || safe.equals("..")) return "default";
        return safe.substring(0, Math.min(48, safe.length()));
    }

    @Override
    public String getInfoString() {
        return status;
    }
}
