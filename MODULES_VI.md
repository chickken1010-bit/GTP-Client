# Danh mục module BaoPlus — tiếng Việt

## Chu kỳ 1 — Core / Zalith UI

| Module | Đường dẫn Java | Chức năng thực tế | Setting chính |
|---|---|---|---|
| GuiScaleGuard | `src/main/java/dev/baoplus/addon/modules/core/GuiScaleGuard.java` | Đo scale cửa sổ và framebuffer, cung cấp hệ số an toàn cho HUD BaoPlus. | Bù DPI 0.75x–2.0x |
| DpiAutoFit | `src/main/java/dev/baoplus/addon/modules/core/DpiAutoFit.java` | Đo scale, cấu hình bù DPI, đệm HUD cảm ứng và căn tọa độ theo pixel. | Giới hạn tỷ lệ, bù DPI, đệm cảm ứng, căn pixel |

## Helper nền
- `src/main/java/dev/baoplus/addon/util/ScaleGuard.java`: đo GUI scale, window scale, framebuffer scale; kẹp hệ số 0.75–2.0 và snap tọa độ.
- `src/main/java/dev/baoplus/addon/util/RenderUtils.java`: giới hạn khoảng cách và tạo Box hình học cho ESP/Finder. Helper này chưa tự phát lệnh vẽ Render3DEvent hoặc tắt depth test; phần renderer thực tế sẽ được bổ sung và kiểm chứng trước khi đánh dấu ESP hoàn thành.

## Quy ước
- Mọi module mới phải có mô tả module và mô tả setting bằng tiếng Việt.
- Chỉ tính module đã có class Java và được đăng ký bằng `Modules.get().add(...)`.
- Không tuyên bố khả năng xuyên tường hoặc bypass anti-cheat nếu chưa có implementation và test phù hợp.
