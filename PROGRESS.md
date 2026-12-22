# Tiến độ BaoPlus Addon

## Nền tảng
- Minecraft 1.21.1 / Fabric / Java 21.
- Meteor Client addon entrypoint: `dev.baoplus.addon.BaoPlusAddon`.
- Repository: `chickken1010-bit/GTP-Client`.

## Chu kỳ 1 — Core / Zalith UI
- [x] GuiScaleGuard — module đo scale cửa sổ, framebuffer và bù DPI.
- [x] DpiAutoFit — module cấu hình tỷ lệ HUD, bù DPI, đệm cảm ứng và căn pixel.
- [x] ScaleGuard — helper đo scale GUI/window/framebuffer và snap pixel.
- [x] RenderUtils — helper hình học, giới hạn khoảng cách và tạo cột/hộp cho renderer.
- [ ] Kiểm chứng build GitHub Actions cho commit chu kỳ này.
- [ ] Kiểm chứng trực tiếp trong ZalithLauncher; chưa có thiết bị/game runtime trong CI nên không tuyên bố đã test thực tế.

## Chu kỳ 2 — HUD cảm ứng / chẩn đoán hiệu năng
- [x] TouchHudLayout — tính lề an toàn, vùng chạm tối thiểu và giới hạn tọa độ HUD.
- [x] LagMeter — hiển thị FPS, heap Java và cảnh báo theo ngưỡng FPS; mô tả/setting tiếng Việt.
- [ ] Kiểm chứng build GitHub Actions cho commit chu kỳ này.
- [ ] Kiểm chứng trực tiếp trên ZalithLauncher; chưa có runtime thiết bị trong CI.

## Số liệu
- Module được đăng ký trong Meteor Registry: 5 (GuiScaleGuard, DpiAutoFit, TouchHudLayout, LagMeter, AutoSprint).
- Module trong danh sách yêu cầu 104: 4/104 hoàn thành qua 2 chu kỳ; các module nền cũ chưa được tính thêm nếu không thuộc danh sách mới.
- Không đánh dấu module chỉ vì có tên trong tài liệu.
