> **Tài liệu lưu trữ:** Danh mục này mô tả nhánh Meteor-addon cũ với mã nguồn `dev/baoplus/addon`. Nó không đại diện cho danh mục BảoPlusClient độc lập hiện tại. Xem [MODULE_AUDIT.md](MODULE_AUDIT.md) để biết 149 module trên nhánh standalone và trạng thái triển khai hiện tại. Mã độc lập nằm trong `dev/gtpclient`; không thêm phụ thuộc Meteor.

# Danh mục module BaoPlus — tiếng Việt

## Chu kỳ 1 — Core / Zalith UI

| Module | Đường dẫn Java | Chức năng thực tế | Setting chính |
|---|---|---|---|
| GuiScaleGuard | `src/main/java/dev/baoplus/addon/modules/core/GuiScaleGuard.java` | Đo scale cửa sổ và framebuffer, cung cấp hệ số an toàn cho HUD BaoPlus. | Bù DPI 0.75x–2.0x |
| DpiAutoFit | `src/main/java/dev/baoplus/addon/modules/core/DpiAutoFit.java` | Đo scale, cấu hình bù DPI, đệm HUD cảm ứng và căn tọa độ theo pixel. | Giới hạn tỷ lệ, bù DPI, đệm cảm ứng, căn pixel |

## Chu kỳ 2 — HUD cảm ứng / chẩn đoán hiệu năng

| Module | Đường dẫn Java | Chức năng thực tế | Setting chính |
|---|---|---|---|
| TouchHudLayout | `src/main/java/dev/baoplus/addon/modules/core/TouchHudLayout.java` | Tính lề an toàn, vùng chạm tối thiểu và kẹp tọa độ HUD theo kích thước màn hình logic. | Lề an toàn, kích thước vùng chạm, lệch đáy, giữ trong màn hình |
| LagMeter | `src/main/java/dev/baoplus/addon/modules/core/LagMeter.java` | Hiển thị FPS và heap Java; đổi màu khi FPS dưới ngưỡng cảnh báo. | Ngưỡng cảnh báo FPS, hiện bộ nhớ Java, tô màu cảnh báo |

## Chu kỳ 3 — Tự phục hồi kết nối / sao lưu

| Module | Đường dẫn Java | Chức năng thực tế | Setting chính |
|---|---|---|---|
| AutoReconnect | `src/main/java/dev/baoplus/addon/modules/core/AutoReconnect.java` | Lưu máy chủ gần nhất và tự thử kết nối lại sau khi bị ngắt. | Độ trễ, số lần thử tối đa, hiển thị trạng thái |
| ConfigBackup | `src/main/java/dev/baoplus/addon/modules/core/ConfigBackup.java` | Sao lưu cấu hình định kỳ vào `config/baoplus-backups`, giới hạn số bản giữ lại. | Chu kỳ, số bản giữ, sao lưu khi bật |

## Chu kỳ 4 — Hồ sơ cấu hình / chống AFK

| Module | Đường dẫn Java | Chức năng thực tế | Setting chính |
|---|---|---|---|
| ProfileSync | `src/main/java/dev/baoplus/addon/modules/core/ProfileSync.java` | Lưu/khôi phục các tệp cấu hình client theo hồ sơ cục bộ. Không đồng bộ qua mạng. | Tên hồ sơ, khôi phục khi bật |
| AntiAFK | `src/main/java/dev/baoplus/addon/modules/core/AntiAFK.java` | Nhảy khi đứng đất hoặc vung tay theo chu kỳ để tạo hoạt động nhẹ. | Chu kỳ, nhảy, vung tay dự phòng |

## Chu kỳ 5 — Nhật ký packet / tắt nhanh an toàn

| Module | Đường dẫn Java | Chức năng thực tế | Setting chính |
|---|---|---|---|
| PacketLogger | `src/main/java/dev/baoplus/addon/modules/core/PacketLogger.java` | Ghi thời gian, hướng và tên lớp packet vào `config/baoplus-packet-logs/packets.log`; giới hạn file và không lưu payload. | Ghi packet gửi/nhận, kích thước bộ đệm |
| SelfDestructSafe | `src/main/java/dev/baoplus/addon/modules/core/SelfDestructSafe.java` | Tắt các module BaoPlus khác và xóa bộ đệm log đang chờ; giữ nguyên tệp cấu hình và dữ liệu người dùng. | Không có setting |

## Chu kỳ 6 — Theo dõi chunk / tìm ứng viên căn cứ

| Module | Đường dẫn Java | Chức năng thực tế | Setting chính |
|---|---|---|---|
| ChunkFinder | `src/main/java/dev/baoplus/addon/modules/core/ChunkFinder.java` | Đếm chunk client đã tải trong bán kính và hiển thị tọa độ chunk hiện tại. | Bán kính chunk, chu kỳ cập nhật |
| BaseFinder | `src/main/java/dev/baoplus/addon/modules/core/BaseFinder.java` | Quét chunk đã tải để tìm mật độ block lưu trữ/quartz bất thường; chỉ đưa ra ứng viên, không xác nhận căn cứ. | Bán kính quét, ngưỡng kho, ngưỡng quartz, chunk mỗi đợt |

## Chu kỳ 7 — Tìm chunk prime / chunk đáng chú ý

| Module | Đường dẫn Java | Chức năng thực tế | Setting chính |
|---|---|---|---|
| PrimeChunkFinder | `src/main/java/dev/baoplus/addon/modules/core/PrimeChunkFinder.java` | Tìm chunk đã tải có mật độ block lưu trữ cao; không kiểm tra nội dung rương. | Bán kính chunk, ngưỡng block lưu trữ |
| SusChunkFinder | `src/main/java/dev/baoplus/addon/modules/core/SusChunkFinder.java` | Thống kê chunk có nhiều block obsidian, crying obsidian, respawn anchor, lodestone, netherite/ancient debris. | Bán kính quét, ngưỡng dấu hiệu |

## Chu kỳ 8 — Netherite / Storage ESP

| Module | Đường dẫn Java | Chức năng thực tế | Setting chính |
|---|---|---|---|
| NetheriteFinder | `src/main/java/dev/baoplus/addon/modules/core/NetheriteFinder.java` | Tìm chunk Nether đã tải có ancient debris hoặc block netherite. | Bán kính chunk, ngưỡng phát hiện |
| StorageESP | `src/main/java/dev/baoplus/addon/modules/core/StorageESP.java` | Vẽ viền các block lưu trữ đã quét; mỗi chu kỳ chỉ quét một chunk để hạn chế tải CPU. | Bán kính chunk, chu kỳ quét |

## Chu kỳ 9 — ESP người chơi / mob

| Module | Đường dẫn Java | Chức năng thực tế | Setting chính |
|---|---|---|---|
| PlayerESP | `src/main/java/dev/baoplus/addon/modules/core/PlayerESP.java` | Vẽ khung quanh người chơi khác đã được client tải. | Tầm nhìn |
| MobESP | `src/main/java/dev/baoplus/addon/modules/core/MobESP.java` | Vẽ khung quanh mob thù địch đã được client tải. | Tầm nhìn |

## Chu kỳ 10 — ESP vật phẩm / hố

| Module | Đường dẫn Java | Chức năng thực tế | Setting chính |
|---|---|---|---|
| ItemESP | `src/main/java/dev/baoplus/addon/modules/core/ItemESP.java` | Vẽ khung quanh vật phẩm rơi đã được client tải. | Tầm nhìn |
| HoleESP | `src/main/java/dev/baoplus/addon/modules/core/HoleESP.java` | Tìm và vẽ hố 1x1 cao 2 block, sàn/tường obsidian hoặc bedrock. | Bán kính, chu kỳ quét |

## Chu kỳ 11 — ESP mục tiêu / Tracers

| Module | Đường dẫn Java | Chức năng thực tế | Setting chính |
|---|---|---|---|
| TargetESP | `src/main/java/dev/baoplus/addon/modules/core/TargetESP.java` | Vẽ khung quanh thực thể đang được crosshair nhắm tới. | Tầm nhìn |
| Tracers | `src/main/java/dev/baoplus/addon/modules/core/Tracers.java` | Vẽ đường từ camera tới thực thể đang được client tải. | Tầm nhìn, bao gồm vật phẩm |

## Chu kỳ 12 — Nametags / BlockHighlight

| Module | Đường dẫn Java | Chức năng thực tế | Setting chính |
|---|---|---|---|
| Nametags | `src/main/java/dev/baoplus/addon/modules/core/Nametags.java` | Hiển thị tên và khoảng cách người chơi gần đó trong HUD 2D. | Tầm nhìn, số người tối đa |
| BlockHighlight | `src/main/java/dev/baoplus/addon/modules/core/BlockHighlight.java` | Vẽ viền quanh block đang được crosshair nhắm tới. | Tầm nhìn |

## Chu kỳ 13 — ChunkBorders / Fullbright

| Module | Đường dẫn Java | Chức năng thực tế | Setting chính |
|---|---|---|---|
| ChunkBorders | `src/main/java/dev/baoplus/addon/modules/core/ChunkBorders.java` | Vẽ biên chunk đã tải quanh người chơi. | Bán kính chunk |
| Fullbright | `src/main/java/dev/baoplus/addon/modules/core/Fullbright.java` | Tăng gamma client và khôi phục giá trị trước đó khi tắt. | Mức gamma |

## Chu kỳ 14 — NoFog / NoWeather

| Module | Đường dẫn Java | Chức năng thực tế | Setting chính |
|---|---|---|---|
| NoFog | `src/main/java/dev/baoplus/addon/modules/core/NoFog.java` + mixin | Bỏ thiết lập fog shader phía client khi bật. | Bật/tắt |
| NoWeather | `src/main/java/dev/baoplus/addon/modules/core/NoWeather.java` | Ẩn mưa/sấm sét phía client, khôi phục gradient khi tắt. | Bật/tắt |

## Chu kỳ 15 — CameraClip / FreeLook

| Module | Đường dẫn Java | Chức năng thực tế | Setting chính |
|---|---|---|---|
| CameraClip | `CameraClip.java` + `CameraClipMixin.java` | Bỏ kiểm tra va chạm camera góc nhìn thứ ba phía client. | Bật/tắt |
| FreeLook | `FreeLook.java` + `EntityFreeLookMixin.java` + `CameraFreeLookMixin.java` | Điều khiển hướng camera độc lập với hướng nhân vật. | Bật/tắt |

## Chu kỳ 16 — Zoom / Freecam

| Module | Đường dẫn Java | Chức năng thực tế | Setting chính |
|---|---|---|---|
| Zoom | `Zoom.java` | Thu hẹp FOV client và khôi phục giá trị cũ khi tắt. | FOV zoom |
| Freecam | `Freecam.java` + `CameraFreecamMixin.java` | Tách camera khỏi nhân vật và điều khiển camera tự do. | Tốc độ |

## Chu kỳ 17 — Trajectories / Waypoints

| Module | Đường dẫn Java | Chức năng thực tế | Setting chính |
|---|---|---|---|
| Trajectories | `Trajectories.java` | Vẽ quỹ đạo parabol giả lập theo hướng nhìn; không mô phỏng chính xác từng projectile. | Tốc độ giả lập, trọng lực, số bước |
| Waypoints | `Waypoints.java` | Vẽ cột đánh dấu tại tọa độ do người dùng cấu hình. | Tên, tọa độ X/Y/Z |

## Chu kỳ 18 — KillAura / TriggerBot

| Module | Đường dẫn Java | Chức năng thực tế | Setting chính |
|---|---|---|---|
| KillAura | `KillAura.java` | Tìm mục tiêu sống gần nhất, tùy chọn xoay nhìn và tấn công theo hồi chiêu. | Tầm đánh, độ trễ, chỉ người chơi, tự xoay nhìn |
| TriggerBot | `TriggerBot.java` | Tấn công khi crosshair nhắm sinh vật sống. | Độ trễ, chỉ người chơi, theo hồi chiêu |

## Chu kỳ 19 — AimAssist / Criticals

| Module | Đường dẫn Java | Chức năng thực tế | Setting chính |
|---|---|---|---|
| AimAssist | `AimAssist.java` | Xoay yaw/pitch dần về mục tiêu gần nhất trong FOV. | Tầm hỗ trợ, độ mượt, góc nhìn, chỉ người chơi |
| Criticals | `Criticals.java` | Canh đòn đánh khi nhân vật đang rơi tự nhiên; không spoof packet. | Chỉ đánh khi rơi |

## Chu kỳ 20 — AutoTotem / HoverTotem

| Module | Đường dẫn Java | Chức năng thực tế | Setting chính |
|---|---|---|---|
| AutoTotem | `AutoTotem.java` | Đổi totem sang tay phụ theo ngưỡng máu hoặc luôn giữ. | Ngưỡng máu, trễ tick, luôn giữ totem |
| HoverTotem | `HoverTotem.java` | Đổi totem khi nhân vật đang rơi nguy hiểm. | Ngưỡng rơi |

Helper `TotemUtils.java` giới hạn thao tác ở inventory người chơi và không tương tác với container ngoài.

## Chu kỳ 21 — OffhandSwap / AutoDoubleHand

| Module | Đường dẫn Java | Chức năng thực tế | Setting chính |
|---|---|---|---|
| OffhandSwap | `OffhandSwap.java` | Đổi totem/táo vàng/khiên vào tay phụ theo lựa chọn. | Vật phẩm tay phụ, trễ tick |
| AutoDoubleHand | `AutoDoubleHand.java` | Thử tương tác tay phụ khi giữ nút dùng và tay chính không có hành động dùng. | Trễ thử lại |

Helper `OffhandUtils.java` bảo đảm thao tác chỉ xảy ra trong inventory người chơi.

## Chu kỳ 22 — AnchorMacro / CrystalAura

| Module | Đường dẫn Java | Chức năng thực tế | Setting chính |
|---|---|---|---|
| AnchorMacro | `AnchorMacro.java` | Sạc respawn anchor bằng glowstone; tùy chọn kích nổ ngoài Nether, mặc định tắt. | Tự sạc, tự kích nổ, trễ tick |
| CrystalAura | `CrystalAura.java` | Tấn công end crystal gần nhất theo tầm và hồi chiêu. | Tầm đánh, trễ tick |

## Chu kỳ 23 — AutoHitCrystal / CrystalOptimizer

| Module | Đường dẫn Java | Chức năng thực tế | Setting chính |
|---|---|---|---|
| AutoHitCrystal | `AutoHitCrystal.java` | Đánh crystal gần nhất, tùy chọn đặt crystal theo chu kỳ. | Tầm đánh, delay min/max, jitter, tự đặt, safe mode |
| CrystalOptimizer | `CrystalOptimizer.java` | Điều phối nhịp đánh crystal bằng delay và hồi chiêu. | Delay min/max, jitter, kiểm tra hồi chiêu, tầm đánh |

## Chu kỳ 24 — SurroundHelper / AutoArmor

| Module | Đường dẫn Java | Chức năng thực tế | Setting chính |
|---|---|---|---|
| SurroundHelper | `SurroundHelper.java` | Đặt obsidian quanh chân người chơi từ hotbar, có safe mode. | Trễ đặt, chế độ an toàn |
| AutoArmor | `AutoArmor.java` | Tự trang bị giáp vào ô giáp đang trống từ inventory. | Trễ kiểm tra |

## Chu kỳ 25 — AutoWeapon / Velocity

| Module | Đường dẫn Java | Chức năng thực tế | Setting chính |
|---|---|---|---|
| AutoWeapon | `AutoWeapon.java` | Tự chọn kiếm/rìu trong hotbar khi nhắm mục tiêu. | Ưu tiên rìu, chỉ khi nhắm mục tiêu |
| Velocity | `Velocity.java` | Giảm vận tốc ngang/dọc phía client theo hệ số. | Lực ngang, lực dọc |

## Chu kỳ 26 — AutoJumpReset / Hitboxes

| Module | Đường dẫn Java | Chức năng thực tế | Setting chính |
|---|---|---|---|
| AutoJumpReset | `AutoJumpReset.java` | Tự nhảy khi vừa nhận sát thương và đang đứng đất. | Hồi giữa lần nhảy |
| Hitboxes | `Hitboxes.java` | Vẽ hitbox sinh vật sống; mở rộng chỉ đổi hình vẽ. | Tầm nhìn, mở rộng hiển thị |

## Chu kỳ 27 — BowAim / ShieldBreaker

| Module | Đường dẫn Java | Chức năng thực tế | Setting chính |
|---|---|---|---|
| BowAim | `BowAim.java` | Hỗ trợ căn hướng khi kéo cung/crossbow; không mô phỏng chính xác quỹ đạo. | Tầm hỗ trợ, độ mượt, chỉ người chơi |
| ShieldBreaker | `ShieldBreaker.java` | Chọn rìu trong hotbar khi mục tiêu đang chặn khiên. | Trễ chuyển rìu |

## Chu kỳ 28 — MaceSlamHelper / MaceSwap

| Module | Đường dẫn Java | Chức năng thực tế | Setting chính |
|---|---|---|---|
| MaceSlamHelper | `MaceSlamHelper.java` | Nhận biết độ rơi, tìm mục tiêu phía dưới và hỗ trợ căn hướng khi cầm chùy. | Độ cao rơi, tầm mục tiêu, hỗ trợ xoay |
| MaceSwap | `MaceSwap.java` | Chuyển sang chùy khi rơi đủ độ cao và khôi phục ô cũ khi tiếp đất. | Độ cao đổi chùy, trễ đổi |

## Chu kỳ 29 — AutoSoupEat / PearlCatch

| Module | Đường dẫn Java | Chức năng thực tế | Setting chính |
|---|---|---|---|
| AutoSoupEat | `AutoSoupEat.java` | Dùng soup trong hotbar khi máu thấp; phụ thuộc server/plugin để hồi HP. | Ngưỡng máu, trễ tick |
| PearlCatch | `PearlCatch.java` | Ném pearl khi rơi cao, có kiểm tra máu và môi trường. | Ngưỡng rơi, máu tối thiểu, hồi chiêu, safe mode |

## Chu kỳ 30 — Sprint / AutoJump

| Module | Đường dẫn Java | Chức năng thực tế | Setting chính |
|---|---|---|---|
| Sprint | `Sprint.java` | Tự bật sprint tiến hoặc đa hướng theo điều kiện. | Chạy mọi hướng, khi dùng vật phẩm, bỏ qua đói |
| AutoJump | `AutoJump.java` | Tự nhảy theo nhịp khi di chuyển hoặc gặp vật cản. | Nhịp nhảy, chỉ khi tiến, chỉ khi gặp vật cản |

## Chu kỳ 31 — Step / ReverseStep

| Module | Đường dẫn Java | Chức năng thực tế | Setting chính |
|---|---|---|---|
| Step | `Step.java` + `StepMixin.java` | Tăng step height phía client qua mixin. | Độ cao bước |
| ReverseStep | `ReverseStep.java` | Tăng tốc rơi khi mặt đất gần để xuống bậc gọn. | Tốc độ hạ, độ cao hạ tối đa |

## Chu kỳ 32 — SafeWalk / Scaffold

| Module | Đường dẫn Java | Chức năng thực tế | Setting chính |
|---|---|---|---|
| SafeWalk | `SafeWalk.java` | Giảm vận tốc ngang khi bước tiếp theo không có block đỡ. | Hệ số giảm |
| Scaffold | `Scaffold.java` | Tự đặt block dưới chân khi có mặt block lân cận để đặt. | Trễ đặt, chế độ an toàn |

## Chu kỳ 33 — EagleBridge / NoSlow

| Module | Đường dẫn Java | Chức năng thực tế | Setting chính |
|---|---|---|---|
| EagleBridge | `EagleBridge.java` | Tự giữ sneak khi sắp bước qua mép block. | Khoảng cách mép |
| NoSlow | `NoSlow.java` + `ClientPlayerNoSlowMixin.java` | Điều chỉnh hệ số slowdown khi dùng item qua mixin. | Hệ số di chuyển |

## Chu kỳ 34 — InventoryMove / BoatFly

| Module | Đường dẫn Java | Chức năng thực tế | Setting chính |
|---|---|---|---|
| InventoryMove | `InventoryMove.java` | Cho phép di chuyển khi mở inventory người chơi, không áp dụng container/chat. | Cho phép cúi |
| BoatFly | `BoatFly.java` | Điều khiển thuyền theo phím di chuyển và jump/sneak; khôi phục gravity khi tắt. | Tốc độ ngang, tốc độ dọc |

## Chu kỳ 35 — ElytraBoost / ElytraFireworkMacro

| Module | Đường dẫn Java | Chức năng thực tế | Setting chính |
|---|---|---|---|
| ElytraBoost | `ElytraBoost.java` | Tăng gia tốc ngang khi bay elytra, có giới hạn tốc độ. | Gia tốc, tốc độ ngang tối đa |
| ElytraFireworkMacro | `ElytraFireworkMacro.java` | Tự dùng pháo hoa khi bắt đầu tụt độ cao và khôi phục hotbar. | Hồi chiêu, ngưỡng rơi |

## Chu kỳ 36 — ElytraSwap / Jesus

| Module | Đường dẫn Java | Chức năng thực tế | Setting chính |
|---|---|---|---|
| ElytraSwap | `ElytraSwap.java` | Đổi áo giáp sang elytra khi rơi và khôi phục giáp cũ khi tiếp đất. | Ngưỡng rơi |
| Jesus | `Jesus.java` | Hỗ trợ nổi lên mặt nước; lava mặc định yêu cầu Fire Resistance. | Lực nổi, chỉ lava khi chống cháy |

## Chu kỳ 37 — Parkour / StrafeAssist

| Module | Đường dẫn Java | Chức năng thực tế | Setting chính |
|---|---|---|---|
| Parkour | `Parkour.java` | Tự nhảy khi tiến tới mép block, có delay/randomize/giới hạn. | Khoảng cách mép, delay min/max, randomize, giới hạn/phút |
| StrafeAssist | `StrafeAssist.java` | Điều hướng vận tốc ngang trên không, có delay/randomize/giới hạn. | Độ hỗ trợ, tốc độ tối đa, delay, giới hạn/giây, randomize |

## Chu kỳ 38 — TimerControl / Blink

| Module | Đường dẫn Java | Chức năng thực tế | Setting chính |
|---|---|---|---|
| TimerControl | `TimerControl.java` + `RenderTickCounterMixin.java` | Điều chỉnh tickTime client trong giới hạn 0.8x–1.2x. | Hệ số tick |
| Blink | `Blink.java` + `ClientConnectionBlinkMixin.java` | Giữ packet di chuyển có giới hạn và tự xả theo thời gian/packet. | Giới hạn packet, thời gian giữ |

## Chu kỳ 39 — TridentRiptideHelper / SlimeBounce

| Module | Đường dẫn Java | Chức năng thực tế | Setting chính |
|---|---|---|---|
| TridentRiptideHelper | `TridentRiptideHelper.java` | Hỗ trợ dùng trident khi giữ nút; chỉ khi ướt nếu bật điều kiện. | Chỉ khi ướt, hồi chiêu |
| SlimeBounce | `SlimeBounce.java` | Tự nhảy khi tiếp đất trên slime block. | Trễ nhảy, giới hạn/phút, yêu cầu di chuyển |

## Chu kỳ 40 — CobwebEscape / EdgeSneak

| Module | Đường dẫn Java | Chức năng thực tế | Setting chính |
|---|---|---|---|
| CobwebEscape | `CobwebEscape.java` | Tăng nhẹ vận tốc khi ở trong mạng nhện, có delay/randomize/giới hạn. | Lực thoát, trễ, giới hạn/phút, randomize |
| EdgeSneak | `EdgeSneak.java` | Tự giữ sneak khi sắp tới mép block và tự nhả theo giới hạn. | Khoảng cách mép, delay min/max, randomize, giữ tối đa |

## Chu kỳ 41 — FastUse / FastBreak

| Module | Đường dẫn Java | Chức năng thực tế | Setting chính |
|---|---|---|---|
| FastUse | `FastUse.java` + `MinecraftClientFastUseMixin.java` | Giảm itemUseCooldown phía client. | Cooldown sử dụng |
| FastBreak | `FastBreak.java` + `ClientPlayerInteractionManagerFastBreakMixin.java` | Giảm blockBreakingCooldown phía client; server vẫn tính tiến độ đào. | Cooldown đào |

## Chu kỳ 42 — AutoTool / AutoEat

| Module | Đường dẫn Java | Chức năng thực tế | Setting chính |
|---|---|---|---|
| AutoTool | `AutoTool.java` | Chọn công cụ có mining speed cao nhất trong hotbar theo block mục tiêu. | Trễ đổi, giới hạn/phút |
| AutoEat | `AutoEat.java` | Tự ăn theo ngưỡng đói, delay/randomize/giới hạn và khôi phục hotbar. | Ngưỡng đói, delay min/max, randomize, giới hạn/phút |

## Chu kỳ 43 — AutoReplenish / AutoMine

| Module | Đường dẫn Java | Chức năng thực tế | Setting chính |
|---|---|---|---|
| AutoReplenish | `AutoReplenish.java` | Bù stack hotbar từ inventory khi số lượng thấp. | Ngưỡng stack, trễ bù, giới hạn/phút |
| AutoMine | `AutoMine.java` | Liên tục cập nhật phá block đang được crosshair nhắm. | Trễ tick, giới hạn block/phút |

## Chu kỳ 44 — NukerArea / AutoFish

| Module | Đường dẫn Java | Chức năng thực tế | Setting chính |
|---|---|---|---|
| NukerArea | `NukerArea.java` | Đào tuần tự block trong vùng quanh mục tiêu. | Bán kính, trễ tick, giới hạn/phút |
| AutoFish | `AutoFish.java` | Tự thả cần và thu dây khi phao có dấu hiệu giật. | Delay min/max, randomize, giới hạn/phút |

## Chu kỳ 45 — ChestStealer / InventorySorter

| Module | Đường dẫn Java | Chức năng thực tế | Setting chính |
|---|---|---|---|
| ChestStealer | `ChestStealer.java` | Shift-click item từ container dạng rương vào inventory. | Trễ, randomize, giới hạn/phút |
| InventorySorter | `InventorySorter.java` | Sắp xếp inventory theo ID item theo từng bước. | Sắp xếp hotbar, trễ, giới hạn thao tác/phút |

## Chu kỳ 46 — AutoFirework / AutoTPA

| Module | Đường dẫn Java | Chức năng thực tế | Setting chính |
|---|---|---|---|
| AutoFirework | `AutoFirework.java` | Tự dùng rocket khi elytra bay chậm. | Tốc độ tối thiểu, hồi chiêu, giới hạn/phút |
| AutoTPA | `AutoTPA.java` + `ChatHudAccessor.java` | Accept TPA theo whitelist, tùy chọn gửi TPA khi bật. | Whitelist, tự accept, người nhận TPA, gửi khi bật, giới hạn/phút |

## Chu kỳ 47 — AutoSellMacro / AntiTrap

| Module | Đường dẫn Java | Chức năng thực tế | Setting chính |
|---|---|---|---|
| AutoSellMacro | `AutoSellMacro.java` | Gửi lệnh bán server do người dùng cấu hình khi bật. | Lệnh bán, gửi khi bật, cooldown, giới hạn/phút |
| AntiTrap | `AntiTrap.java` | Phát hiện bị bao vây/cobweb, cảnh báo và tùy chọn ném pearl. | Số mặt bị chặn, tự ném pearl, hồi chiêu |

## Chu kỳ 48 — NoRenderParticles / EntityCullHint

| Module | Đường dẫn Java | Chức năng thực tế | Setting chính |
|---|---|---|---|
| NoRenderParticles | `NoRenderParticles.java` | Giảm particle quality xuống Minimal và khôi phục khi tắt. | Giảm hạt tối thiểu |
| EntityCullHint | `EntityCullHint.java` | Giảm entity distance scaling vanilla và khôi phục khi tắt. | Hệ số khoảng cách thực thể |

## Chu kỳ 49 — Hồi sinh / tự đi bộ

| Module | Đường dẫn Java | Chức năng thực tế | Setting chính |
|---|---|---|---|
| AutoRespawn | `src/main/java/dev/baoplus/addon/modules/core/AutoRespawn.java` | Tự yêu cầu hồi sinh sau thời gian chờ cấu hình. | Trễ hồi sinh (tick) |
| AutoWalk | `src/main/java/dev/baoplus/addon/modules/core/AutoWalk.java` | Giữ phím tiến tự động, khôi phục trạng thái phím vật lý khi tắt. | Cho phép khi mở giao diện, dừng trong nước |

## Chu kỳ 50 — Bơi tự động / tiết kiệm đói

| Module | Đường dẫn Java | Chức năng thực tế | Setting chính |
|---|---|---|---|
| AutoSwim | `src/main/java/dev/baoplus/addon/modules/core/AutoSwim.java` | Giữ jump khi đang bơi và khôi phục trạng thái phím vật lý khi rời nước/tắt module. | Áp dụng khi bơi ngập |
| AntiHunger | `src/main/java/dev/baoplus/addon/modules/core/AntiHunger.java` | Tắt sprint khi thanh thức ăn thấp hơn ngưỡng. | Ngưỡng đói |

## Chu kỳ 51 — HUD phiên chơi / tọa độ

| Module | Đường dẫn Java | Chức năng thực tế |
|---|---|---|
| SessionStats | `src/main/java/dev/baoplus/addon/modules/core/SessionStats.java` | Đếm thời gian module hoạt động trong phiên hiện tại. |
| CoordinatesHUD | `src/main/java/dev/baoplus/addon/modules/core/CoordinatesHUD.java` | Hiển thị XYZ, chunk và tọa độ Nether quy đổi trong thông tin module. |

## Chu kỳ 52 — Ping / cảnh báo độ bền

| Module | Đường dẫn Java | Chức năng thực tế | Setting |
|---|---|---|---|
| PingHUD | `src/main/java/dev/baoplus/addon/modules/core/PingHUD.java` | Hiển thị ping theo player list của server. | Không có |
| DurabilityAlert | `src/main/java/dev/baoplus/addon/modules/core/DurabilityAlert.java` | Cảnh báo khi độ bền trang bị/vật phẩm cầm tay thấp. | Ngưỡng độ bền |

## Helper nền
- `src/main/java/dev/baoplus/addon/util/ScaleGuard.java`: đo GUI scale, window scale, framebuffer scale; kẹp hệ số 0.75–2.0 và snap tọa độ.
- `src/main/java/dev/baoplus/addon/util/RenderUtils.java`: giới hạn khoảng cách và tạo Box hình học cho ESP/Finder. Helper này chưa tự phát lệnh vẽ Render3DEvent hoặc tắt depth test; phần renderer thực tế sẽ được bổ sung và kiểm chứng trước khi đánh dấu ESP hoàn thành.

## Quy ước
- Mọi module mới phải có mô tả module và mô tả setting bằng tiếng Việt.
- Chỉ tính module đã có class Java và được đăng ký bằng `Modules.get().add(...)`.
- Không tuyên bố khả năng xuyên tường hoặc bypass anti-cheat nếu chưa có implementation và test phù hợp.
