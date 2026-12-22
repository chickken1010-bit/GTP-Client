package dev.baoplus.addon.util;

import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;

/**
 * Tiện ích hình học dùng chung cho ESP, Tracers và Finder.
 * Các hàm ở đây tạo hình học đã giới hạn khoảng cách; lớp gọi render phải
 * chọn depth-test phù hợp trong Render3DEvent để vẽ xuyên tường có chủ đích.
 */
public final class RenderUtils {
    private RenderUtils() {}

    /** Kiểm tra khoảng cách bình phương để tránh căn bậc hai trong vòng lặp render. */
    public static boolean withinDistance(Vec3d camera, Vec3d target, double maxDistance) {
        if (camera == null || target == null || !Double.isFinite(maxDistance) || maxDistance < 0) return false;
        return camera.squaredDistanceTo(target) <= maxDistance * maxDistance;
    }

    /** Tạo khung hộp quanh block với chiều cao cột được giới hạn an toàn. */
    public static Box pillar(BlockPos pos, double pillarHeight, double width) {
        double height = Math.max(-64.0, Math.min(320.0, pillarHeight));
        double halfWidth = Math.max(0.05, Math.min(1.0, width)) * 0.5;
        double x = pos.getX() + 0.5;
        double z = pos.getZ() + 0.5;
        double y1 = Math.min(pos.getY(), pos.getY() + height);
        double y2 = Math.max(pos.getY() + 1.0, pos.getY() + height);
        return new Box(x - halfWidth, y1, z - halfWidth, x + halfWidth, y2, z + halfWidth);
    }

    /** Tạo hộp bao quanh một thực thể và nới viền theo độ dày cấu hình. */
    public static Box outline(Box bounds, double outlineWidth) {
        double grow = Math.max(0.0, Math.min(0.25, outlineWidth));
        return bounds.expand(grow);
    }
}
