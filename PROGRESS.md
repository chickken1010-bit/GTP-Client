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
- [x] Build Gradle thành công trong GitHub Actions run #101 (commit `2f7b50d`).
- [ ] Kiểm chứng trực tiếp trong ZalithLauncher; chưa có thiết bị/game runtime trong CI nên không tuyên bố đã test thực tế.

## Chu kỳ 2 — HUD cảm ứng / chẩn đoán hiệu năng
- [x] TouchHudLayout — tính lề an toàn, vùng chạm tối thiểu và giới hạn tọa độ HUD.
- [x] LagMeter — hiển thị FPS, heap Java và cảnh báo theo ngưỡng FPS; mô tả/setting tiếng Việt.
- [x] Build tổng hợp xác nhận thành công trong GitHub Actions run #396 (commit `62b257a`).
- [ ] Kiểm chứng trực tiếp trên ZalithLauncher; chưa có runtime thiết bị trong CI.

## Chu kỳ 3 — Tự phục hồi kết nối / sao lưu
- [x] AutoReconnect — lưu máy chủ nhiều người chơi gần nhất và thử kết nối lại sau khoảng chờ cấu hình.
- [x] ConfigBackup — sao lưu định kỳ cấu hình JSON/JSON5/properties và dọn bản cũ theo giới hạn.
- [x] Build Gradle tổng hợp thành công ở GitHub Actions run #101 (đã bao gồm module chu kỳ 3).
- [ ] Kiểm tra thực tế trong game: reconnect sau timeout/kick và khôi phục bản sao lưu.

## Chu kỳ 4 — Hồ sơ cấu hình / chống AFK
- [x] ProfileSync — lưu và khôi phục cấu hình theo hồ sơ cục bộ; không tuyên bố đồng bộ đám mây.
- [x] AntiAFK — hành động nhảy/vung tay theo chu kỳ cấu hình; máy chủ vẫn có thể chặn macro.
- [x] Build Gradle tổng hợp thành công ở GitHub Actions run #101 (đã bao gồm module chu kỳ 4).
- [ ] Kiểm tra thực tế restore profile và hành vi AFK trong máy chủ thử nghiệm.

## Chu kỳ 5 — Nhật ký packet / tắt nhanh an toàn
- [x] PacketLogger — ghi timestamp, hướng và tên lớp packet; không ghi payload.
- [x] SelfDestructSafe — tắt các module BaoPlus khác và xóa bộ đệm đang chờ, không xóa tệp người dùng.
- [x] Build Gradle tổng hợp thành công ở GitHub Actions run #101 (đã bao gồm module chu kỳ 5).
- [ ] Kiểm thử runtime việc flush log và thao tác tắt nhanh.

## Chu kỳ 6 — Theo dõi chunk / tìm ứng viên căn cứ
- [x] ChunkFinder — đếm chunk đã tải trong bán kính và hiển thị tọa độ chunk hiện tại.
- [x] BaseFinder — quét chunk đã tải theo ngân sách cấu hình, tìm mật độ block lưu trữ/quartz bất thường; kết quả chỉ là ứng viên.
- [x] Build Gradle thành công trong GitHub Actions run #104.
- [ ] Kiểm thử hiệu năng quét trên máy yếu/ZalithLauncher; chưa có runtime thiết bị.

## Chu kỳ 7 — Tìm chunk prime / chunk đáng chú ý
- [x] PrimeChunkFinder — tìm chunk đã tải có mật độ block lưu trữ cao.
- [x] SusChunkFinder — tìm chunk đã tải có mật độ block obsidian/ancient debris/netherite/respawn anchor cao.
- [x] Build Gradle thành công trong GitHub Actions run #110.
- [ ] Kiểm thử hiệu năng và false-positive trên thế giới thử nghiệm.

## Chu kỳ 8 — Netherite / Storage ESP
- [x] NetheriteFinder — thống kê ancient debris và block netherite trong chunk Nether đã tải.
- [x] StorageESP — quét từng chunk theo nhịp cấu hình và vẽ viền block lưu trữ đã phát hiện.
- [x] Build Gradle thành công trong GitHub Actions run #117.
- [ ] Kiểm thử trực tiếp renderer và tải CPU trên ZalithLauncher.

## Chu kỳ 9 — ESP người chơi / mob
- [x] PlayerESP — vẽ khung người chơi khác đã được client tải trong tầm nhìn.
- [x] MobESP — vẽ khung mob thù địch đã được client tải trong tầm nhìn.
- [x] Build Gradle thành công trong GitHub Actions run #123.
- [ ] Kiểm tra renderer và hiệu năng trong game thật.

## Chu kỳ 10 — ESP vật phẩm / hố
- [x] ItemESP — vẽ khung vật phẩm rơi đã được client tải.
- [x] HoleESP — tìm và vẽ hố 1x1 cao 2 block có sàn/tường obsidian hoặc bedrock.
- [x] Build Gradle thành công trong GitHub Actions run #128.
- [ ] Kiểm thử trực tiếp trong game và kiểm tra false-positive.

## Chu kỳ 11 — ESP mục tiêu / Tracers
- [x] TargetESP — vẽ khung thực thể đang được crosshair nhắm tới.
- [x] Tracers — vẽ đường từ camera tới thực thể client đang tải.
- [x] Build tổng hợp xác nhận thành công trong GitHub Actions run #396 (commit `62b257a`).
- [ ] Kiểm tra hiệu năng render với số lượng entity lớn.

## Chu kỳ 12 — Nametags / BlockHighlight
- [x] Nametags — hiển thị tên và khoảng cách người chơi gần đó trong HUD 2D (không giả nhận là nhãn 3D).
- [x] BlockHighlight — vẽ viền quanh block đang được crosshair nhắm tới.
- [x] Build Gradle thành công trong GitHub Actions run #141.
- [ ] Kiểm tra hiển thị HUD và block outline trong game.

## Chu kỳ 13 — ChunkBorders / Fullbright
- [x] ChunkBorders — vẽ biên chunk đã tải quanh người chơi.
- [x] Fullbright — tăng gamma client và khôi phục gamma ban đầu khi tắt.
- [x] Build Gradle thành công trong GitHub Actions run #146.
- [ ] Kiểm tra renderer và khôi phục gamma trong game.

## Chu kỳ 14 — NoFog / NoWeather
- [x] NoFog — mixin tắt fog shader phía client khi module bật.
- [x] NoWeather — ẩn mưa/sấm sét phía client và khôi phục gradient khi tắt.
- [x] Build Gradle thành công trong GitHub Actions run #154.
- [ ] Kiểm tra tương thích mixin và thời tiết trong game thật.

## Chu kỳ 15 — CameraClip / FreeLook
- [x] CameraClip — bỏ kiểm tra va chạm camera góc nhìn thứ ba qua mixin.
- [x] FreeLook — tách hướng camera khỏi hướng nhân vật qua mixin chuột/camera.
- [x] Build Gradle thành công trong GitHub Actions run #164.
- [ ] Kiểm thử runtime góc camera, chuột và chuyển thế giới; mixin chưa được xác nhận trong game thật.

## Chu kỳ 16 — Zoom / Freecam
- [x] Zoom — thu hẹp FOV và khôi phục FOV cũ khi tắt.
- [x] Freecam — tách vị trí camera khỏi nhân vật, điều khiển camera qua phím di chuyển và chuột.
- [x] Build Gradle thành công trong GitHub Actions run #173.
- [ ] Kiểm thử runtime camera và trạng thái chuột; mixin chưa được kiểm chứng trong game thật.

## Chu kỳ 17 — Trajectories / Waypoints
- [x] Trajectories — vẽ quỹ đạo parabol giả lập theo hướng nhìn, có setting tốc độ/trọng lực/số bước.
- [x] Waypoints — vẽ cột tại tọa độ X/Y/Z và tên do người dùng cấu hình.
- [x] Build Gradle thành công trong GitHub Actions run #178.
- [ ] Kiểm thử quỹ đạo với projectile thật; mô phỏng hiện tại chỉ là đường tham khảo.

## Chu kỳ 18 — KillAura / TriggerBot
- [x] KillAura — tìm mục tiêu sống gần nhất, tùy chọn xoay nhìn và đánh theo hồi chiêu.
- [x] TriggerBot — đánh khi crosshair nhắm sinh vật sống, có lọc người chơi và độ trễ.
- [x] Build Gradle thành công trong GitHub Actions run #184.
- [ ] Kiểm thử PvP trong máy chủ thử nghiệm; không tuyên bố bypass anti-cheat.

## Chu kỳ 19 — AimAssist / Criticals
- [x] AimAssist — hỗ trợ xoay yaw/pitch dần về mục tiêu trong phạm vi và FOV.
- [x] Criticals — chỉ kích hoạt đòn đánh khi người chơi đang rơi tự nhiên (không spoof packet).
- [x] Build Gradle thành công trong GitHub Actions run #189.
- [ ] Kiểm thử độ ổn định góc nhìn và điều kiện critical trong máy chủ thử nghiệm.

## Chu kỳ 20 — AutoTotem / HoverTotem
- [x] AutoTotem — đổi totem từ inventory sang tay phụ theo ngưỡng máu hoặc chế độ luôn giữ.
- [x] HoverTotem — ưu tiên đổi totem khi đang rơi vượt ngưỡng.
- [x] TotemUtils — chỉ thao tác inventory người chơi, không thao tác khi đang mở container bên ngoài.
- [x] Build Gradle thành công trong GitHub Actions run #195.
- [ ] Kiểm thử swap trên server có độ trễ và khi mở/đóng inventory.

## Chu kỳ 21 — OffhandSwap / AutoDoubleHand
- [x] OffhandSwap — tự đổi totem/táo vàng/khiên vào tay phụ theo cấu hình.
- [x] AutoDoubleHand — thử dùng tay phụ khi nút sử dụng đang giữ và tay chính không có hành động dùng.
- [x] OffhandUtils — đổi vật phẩm trong inventory người chơi, không đụng container ngoài.
- [x] Build Gradle thành công trong GitHub Actions run #201.
- [ ] Kiểm thử input hai tay và tương thích từng loại item.

## Chu kỳ 22 — AnchorMacro / CrystalAura
- [x] AnchorMacro — tự sạc anchor bằng glowstone và tùy chọn kích nổ ngoài Nether (mặc định tắt).
- [x] CrystalAura — tấn công end crystal gần nhất theo tầm và hồi chiêu.
- [x] Build tổng hợp xác nhận thành công trong GitHub Actions run #396 (commit `62b257a`).
- [ ] Kiểm thử anchor/crystal trong server thử nghiệm; chế độ nổ anchor có nguy cơ tự gây sát thương.

## Chu kỳ 23 — AutoHitCrystal / CrystalOptimizer
- [x] AutoHitCrystal — đánh crystal gần nhất và tùy chọn đặt crystal theo delay min/max, jitter, safe mode.
- [x] CrystalOptimizer — điều phối nhịp đánh crystal bằng delay min/max, jitter và kiểm tra hồi chiêu.
- [x] Build #217 phát hiện lỗi truy cập selectedSlot trong SurroundHelper; đã sửa bằng field PlayerInventory. Build tổng hợp #396 xác nhận thành công.
- [ ] Kiểm thử nhịp crystal và hành vi đặt/nổ trên server thử nghiệm.

## Chu kỳ 24 — SurroundHelper / AutoArmor
- [x] SurroundHelper — đặt obsidian quanh chân người chơi từ hotbar, có safe mode.
- [x] AutoArmor — tự trang bị giáp vào ô đang trống từ inventory người chơi.
- [x] Build tổng hợp xác nhận thành công trong GitHub Actions run #396 (commit `62b257a`).
- [ ] Kiểm thử placement và equip trên server có độ trễ.

## Chu kỳ 25 — AutoWeapon / Velocity
- [x] AutoWeapon — tự chọn kiếm/rìu trong hotbar khi nhắm sinh vật sống.
- [x] Velocity — giảm vận tốc ngang/dọc phía client theo hệ số cấu hình; server có thể ghi đè.
- [x] Build #229 phát hiện `setSelectedSlot` không có trong PlayerInventory; đã sửa AutoWeapon/ShieldBreaker sang field `selectedSlot`. Build tổng hợp #396 xác nhận thành công.
- [ ] Kiểm thử chuyển vũ khí và knockback trong game thật.

## Chu kỳ 26 — AutoJumpReset / Hitboxes
- [x] AutoJumpReset — tự nhảy khi vừa nhận sát thương và đang đứng đất, có cooldown.
- [x] Hitboxes — vẽ hitbox thực thể sống; mở rộng chỉ tác động hình vẽ.
- [x] Build tổng hợp xác nhận thành công trong GitHub Actions run #396 (commit `62b257a`).
- [ ] Kiểm thử input và hiệu năng render.

## Chu kỳ 27 — BowAim / ShieldBreaker
- [x] BowAim — hỗ trợ căn hướng khi kéo cung/crossbow, không giả nhận dự đoán quỹ đạo chính xác.
- [x] ShieldBreaker — tự chọn rìu khi crosshair nhắm người chơi đang chặn khiên.
- [x] Build tổng hợp xác nhận thành công trong GitHub Actions run #396 (commit `62b257a`).
- [ ] Kiểm thử đổi vũ khí và aim trong game thật.

## Chu kỳ 28 — MaceSlamHelper / MaceSwap
- [x] MaceSlamHelper — nhận biết độ rơi, tìm mục tiêu phía dưới và hỗ trợ căn hướng khi cầm chùy.
- [x] MaceSwap — chuyển sang chùy khi rơi đủ độ cao, khôi phục ô cũ khi tiếp đất.
- [x] Build tổng hợp xác nhận thành công trong GitHub Actions run #396 (commit `62b257a`).
- [ ] Kiểm thử timing, swap slot và combo chùy trong game.

## Chu kỳ 29 — AutoSoupEat / PearlCatch
- [x] AutoSoupEat — tự dùng soup trong hotbar khi máu thấp; hiệu quả hồi máu tùy server/plugin.
- [x] PearlCatch — tự ném ender pearl khi rơi cao, có ngưỡng máu và safe mode.
- [x] Build tổng hợp xác nhận thành công trong GitHub Actions run #396 (commit `62b257a`).
- [ ] Kiểm thử item use, pearl timing và khôi phục hotbar.

## Chu kỳ 30 — Sprint / AutoJump
- [x] Sprint — tự bật chạy tiến hoặc đa hướng, có lọc đói và sử dụng vật phẩm.
- [x] AutoJump — tự nhảy theo nhịp khi di chuyển hoặc gặp va chạm ngang.
- [x] Build tổng hợp xác nhận thành công trong GitHub Actions run #396 (commit `62b257a`).
- [ ] Kiểm thử input và điều kiện nhảy trên địa hình thật.

## Chu kỳ 31 — Step / ReverseStep
- [x] Step — tăng step height qua mixin, có giới hạn cấu hình 0.6–2.0 block.
- [x] ReverseStep — tăng nhẹ tốc độ rơi khi mặt đất gần để xuống bậc gọn.
- [x] Build Gradle thành công trong GitHub Actions run #262–#266 (bao gồm module Step/ReverseStep).
- [ ] Kiểm thử mixin step và fall damage trong game thật.

## Chu kỳ 32 — SafeWalk / Scaffold
- [x] SafeWalk — giảm vận tốc ngang khi bước tiếp theo không có block đỡ.
- [x] Scaffold — tự đặt block dưới chân từ hotbar khi có mặt block lân cận để đặt.
- [x] Build Gradle thành công trong GitHub Actions run #282 (đã sửa thiếu import Setting).
- [ ] Kiểm thử edge detection, placement và độ trễ trong game.

## Chu kỳ 33 — EagleBridge / NoSlow
- [x] EagleBridge — tự giữ sneak khi sắp bước qua mép block; không tự đặt block.
- [x] NoSlow — thay hệ số slowdown input khi dùng item qua mixin ClientPlayerEntity.
- [x] Build Gradle thành công trong GitHub Actions run #282 (đã bao gồm EagleBridge/NoSlow).
- [ ] Kiểm thử key state, mixin tickMovement và các item use trong game.

## Chu kỳ 34 — InventoryMove / BoatFly
- [x] InventoryMove — cho phép di chuyển khi mở inventory người chơi, không áp dụng container/chat.
- [x] BoatFly — điều khiển thuyền theo hướng di chuyển và jump/sneak, có phục hồi gravity khi tắt/thoát thuyền.
- [x] Build Gradle thành công trong GitHub Actions run #285.
- [ ] Kiểm thử InventoryScreen key state và boat movement trong game thật.

## Chu kỳ 35 — ElytraBoost / ElytraFireworkMacro
- [x] ElytraBoost — tăng gia tốc ngang khi đang bay elytra, có giới hạn tốc độ.
- [x] ElytraFireworkMacro — tự dùng pháo hoa khi elytra bắt đầu tụt độ cao, có cooldown và khôi phục hotbar.
- [x] Build Gradle thành công trong GitHub Actions run #288–#290.
- [ ] Kiểm thử bay elytra và item swap trong game thật.

## Chu kỳ 36 — ElytraSwap / Jesus
- [x] ElytraSwap — đổi áo giáp sang elytra khi rơi và khôi phục giáp cũ khi tiếp đất.
- [x] Jesus — hỗ trợ nổi lên mặt nước; lava yêu cầu Fire Resistance theo mặc định.
- [x] Build Gradle thành công trong GitHub Actions run #294–#295.
- [ ] Kiểm thử thao tác inventory và water/lava behavior trong game thật.

## Chu kỳ 37 — Parkour / StrafeAssist
- [x] Parkour — tự nhảy khi tiến tới mép block, có delay/randomize/giới hạn mỗi phút.
- [x] StrafeAssist — điều hướng vận tốc ngang trên không, có delay/randomize/giới hạn mỗi giây.
- [x] Build Gradle thành công trong GitHub Actions run #302.
- [ ] Kiểm thử di chuyển trong map parkour và server có anti-cheat.

## Chu kỳ 38 — TimerControl / Blink
- [x] TimerControl — điều chỉnh tickTime client trong giới hạn 0.8x–1.2x qua mixin.
- [x] Blink — giữ packet di chuyển có giới hạn, tự xả theo tick/packet và khi tắt.
- [x] Blink flush guard — tránh packet bị bắt lại khi xả hàng đợi.
- [x] Build Gradle thành công trong GitHub Actions run #312.
- [ ] Kiểm thử kết nối multiplayer và desync trong server thử nghiệm.

## Chu kỳ 39 — TridentRiptideHelper / SlimeBounce
- [x] TridentRiptideHelper — hỗ trợ dùng trident khi giữ nút, chỉ khi ướt nếu bật điều kiện.
- [x] SlimeBounce — tự nhảy khi tiếp đất trên slime block, có delay và giới hạn/phút.
- [x] Build Gradle thành công trong GitHub Actions run #317.
- [ ] Kiểm thử điều kiện Riptide và bounce trong game.

## Chu kỳ 40 — CobwebEscape / EdgeSneak
- [x] CobwebEscape — tăng nhẹ vận tốc khi ở trong mạng nhện, có delay/randomize/giới hạn mỗi phút.
- [x] EdgeSneak — tự giữ sneak khi sắp tới mép block, có delay/randomize và giới hạn thời gian giữ.
- [x] Build Gradle thành công trong GitHub Actions run #323.
- [ ] Kiểm thử input sneak và chuyển động trong cobweb.

## Chu kỳ 41 — FastUse / FastBreak
- [x] FastUse — giảm itemUseCooldown client theo cấu hình.
- [x] FastBreak — giảm blockBreakingCooldown client; tiến độ đào vẫn do server quyết định.
- [x] Mixins dùng đúng shadow cho các field cooldown không-final.
- [x] Build Gradle thành công trong GitHub Actions run #333.
- [ ] Kiểm thử item use/block break trong survival server.

## Chu kỳ 42 — AutoTool / AutoEat
- [x] AutoTool — chọn công cụ có mining speed cao nhất trong hotbar theo block mục tiêu.
- [x] AutoEat — tự ăn theo ngưỡng đói, delay/randomize/giới hạn/phút và khôi phục hotbar.
- [x] Build tổng hợp xác nhận thành công trong GitHub Actions run #396 (commit `62b257a`).
- [ ] Kiểm thử lựa chọn công cụ và ăn trong survival.

## Chu kỳ 43 — AutoReplenish / AutoMine
- [x] AutoReplenish — bù stack hotbar từ inventory khi số lượng thấp, có delay và giới hạn/phút.
- [x] AutoMine — liên tục cập nhật phá block đang nhắm, có delay và giới hạn block mới/phút.
- [x] Build tổng hợp xác nhận thành công trong GitHub Actions run #396 (commit `62b257a`).
- [ ] Kiểm thử slot merge, block break progress và container guard.

## Chu kỳ 44 — NukerArea / AutoFish
- [x] NukerArea — đào tuần tự block trong vùng quanh mục tiêu, có giới hạn/phút.
- [x] AutoFish — tự thả cần và thu dây khi phao có dấu hiệu giật, có delay/randomize/giới hạn.
- [x] Build tổng hợp xác nhận thành công trong GitHub Actions run #396 (commit `62b257a`).
- [ ] Kiểm thử phát hiện bite của phao và đào cụm block trên server thử nghiệm.

## Chu kỳ 45 — ChestStealer / InventorySorter
- [x] ChestStealer — shift-click item từ màn hình container dạng rương với delay/randomize/giới hạn.
- [x] InventorySorter — sắp xếp inventory theo ID item theo từng bước, có delay/giới hạn.
- [x] Build #353 phát hiện GenericContainerScreen không generic; đã sửa type check. Build tổng hợp #396 xác nhận thành công.
- [ ] Kiểm thử các loại container, slot sync và thao tác cursor.

## Chu kỳ 46 — AutoFirework / AutoTPA
- [x] AutoFirework — tự dùng rocket khi elytra bay chậm, có cooldown/giới hạn và khôi phục hotbar.
- [x] AutoTPA — accept TPA theo whitelist, tùy chọn gửi TPA khi bật; giới hạn lệnh/phút.
- [x] ChatHudAccessor — đọc tin nhắn mới để tránh xử lý lại lịch sử cũ.
- [x] Build tổng hợp xác nhận thành công trong GitHub Actions run #396 (commit `62b257a`).
- [ ] Kiểm thử định dạng chat TPA của từng server và rocket timing.

## Chu kỳ 47 — AutoSellMacro / AntiTrap
- [x] AutoSellMacro — gửi lệnh bán do người dùng cấu hình khi bật, có whitelist ký tự và giới hạn/phút.
- [x] AntiTrap — phát hiện bị bao vây/cobweb, cảnh báo và tùy chọn ném pearl khi máu đủ.
- [x] Build tổng hợp xác nhận thành công trong GitHub Actions run #396 (commit `62b257a`).
- [ ] Kiểm thử cú pháp lệnh bán từng server và cảnh báo bẫy trong game.

## Chu kỳ 48 — NoRenderParticles / EntityCullHint
- [x] NoRenderParticles — giảm particle quality xuống Minimal và khôi phục cài đặt cũ khi tắt.
- [x] EntityCullHint — giảm entity distance scaling vanilla và khôi phục cài đặt cũ khi tắt.
- [x] Build tổng hợp xác nhận thành công trong GitHub Actions run #396 (commit `62b257a`).
- [ ] Kiểm thử cài đặt options và hiệu năng render trong game.

## Chu kỳ 49 — Hồi sinh / tự đi bộ
- [x] AutoRespawn — tự yêu cầu hồi sinh sau số tick chờ cấu hình; không bỏ qua luật máy chủ.
- [x] AutoWalk — giữ phím tiến tự động và khôi phục trạng thái phím vật lý khi tắt.
- [x] Build tổng hợp xác nhận thành công trong GitHub Actions run #396 (commit `62b257a`).
- [ ] Kiểm thử input và hồi sinh trong game thật.

## Chu kỳ 50 — Bơi tự động / tiết kiệm đói
- [x] AutoSwim — giữ jump khi bơi và khôi phục trạng thái phím vật lý khi rời nước/tắt.
- [x] AntiHunger — tắt sprint khi mức thức ăn xuống ngưỡng cấu hình.
- [x] Build tổng hợp xác nhận thành công trong GitHub Actions run #396 (commit `62b257a`).
- [ ] Kiểm thử input bơi và sprint trong game thật.

## Chu kỳ 51 — HUD phiên chơi / tọa độ
- [x] SessionStats — đếm thời gian module hoạt động trong phiên hiện tại.
- [x] CoordinatesHUD — hiển thị XYZ, chunk và tọa độ Nether quy đổi.
- [x] Run #396 thành công sau khi sửa enum particle sai package trong commit `62b257a`; JAR artifact đã được upload.

## Chu kỳ 52 — Ping / cảnh báo độ bền
- [x] PingHUD — hiển thị ping tài khoản theo player list của server.
- [x] DurabilityAlert — cảnh báo độ bền thấp của giáp và vật phẩm đang cầm.
- [x] Build tổng hợp thành công trong GitHub Actions run #396 sau khi sửa enum particle.

## Số liệu
- Module được đăng ký trong Meteor Registry: 105 (GuiScaleGuard, DpiAutoFit, TouchHudLayout, LagMeter, AutoSprint, AutoReconnect, ConfigBackup, ProfileSync, AntiAFK, PacketLogger, SelfDestructSafe, ChunkFinder, BaseFinder, PrimeChunkFinder, SusChunkFinder, NetheriteFinder, StorageESP, PlayerESP, MobESP, ItemESP, HoleESP, TargetESP, Tracers, Nametags, BlockHighlight, ChunkBorders, Fullbright, NoFog, NoWeather, CameraClip, FreeLook, Zoom, Freecam, Trajectories, Waypoints, KillAura, TriggerBot, AimAssist, Criticals, AutoTotem, HoverTotem, OffhandSwap, AutoDoubleHand, AnchorMacro, CrystalAura, AutoHitCrystal, CrystalOptimizer, SurroundHelper, AutoArmor, AutoWeapon, Velocity, AutoJumpReset, Hitboxes, BowAim, ShieldBreaker, MaceSlamHelper, MaceSwap, AutoSoupEat, PearlCatch, Sprint, AutoJump, Step, ReverseStep, SafeWalk, Scaffold, EagleBridge, NoSlow, InventoryMove, BoatFly, ElytraBoost, ElytraFireworkMacro, ElytraSwap, Jesus, Parkour, StrafeAssist, TimerControl, Blink, TridentRiptideHelper, SlimeBounce, CobwebEscape, EdgeSneak, FastUse, FastBreak, AutoTool, AutoEat, AutoReplenish, AutoMine, NukerArea, AutoFish, ChestStealer, InventorySorter, AutoFirework, AutoTPA, AutoSellMacro, AntiTrap, NoRenderParticles, EntityCullHint, AutoRespawn, AutoWalk, AutoSwim, AntiHunger, SessionStats, CoordinatesHUD, PingHUD, DurabilityAlert).
- Module trong danh sách yêu cầu 104: 104/104 hoàn thành qua 52 chu kỳ; các module nền cũ chưa được tính thêm nếu không thuộc danh sách mới.
- Không đánh dấu module chỉ vì có tên trong tài liệu.


## Full standalone performance pass — 2026-12-26
- Added client-side dropped-item grouping with component-aware matching, representative rendering, duplicate model suppression, and HUD count/stack totals.
- Added particle suppression, player-model through-wall rendering, and container block-entity through-wall rendering as opt-in modules/settings.
- Added dynamic client view-distance tuning and performance HUD (FPS, Java heap, view distance, Sodium detection).
- Added configurable scan/group ranges, through-wall flags, FPS target and min/max view distance to persistent config.
- Added optional Fabric performance mod recommendations. Sodium/Lithium/FerriteCore/ImmediatelyFast/EntityCulling/Krypton are separate mods, not bundled in the GTP JAR.
- Protocol limitation: the client cannot ask a multiplayer server to send only one entity packet for many dropped stacks while retaining exact item counts. Aggregation happens after packets arrive; the client suppresses duplicate local rendering only.
- Build verification and device/runtime testing remain separate; CI passing does not prove the client has been tested on a physical Zalith device.


## Module completion pass — 2026-12-26
- Added 19 named modules to the standalone catalogue, expanding the registry from 53 to 72 entries.
- Ported orphaned renderer/scanner features into the visible menu: StashFinder, QuartzDetector, PortalFinder, NewChunks, BurrowFinder and ItemESP.
- Added SafeWalk, Parkour, Zoom, AutoWeapon, AutoShield, AutoGG, HoleESP, ChunkBorders, Waypoints, TargetESP, BlockHighlight, DurabilityAlert and SessionStats.
- Added persistent local waypoints and command interface.
- Added optional Mod Menu 11.0.3 config-screen entrypoint; it remains an optional integration, not a mandatory runtime dependency.
- All behavior remains client-side and limited to data/blocks/entities already loaded or supplied to the client; no server anti-cheat or anti-xray bypass is claimed.
- CI builds and validates the standalone jar; physical-device runtime verification is still required on Zalith.
\n\n## Autonomous quality pass — 2026-12-30\n- Re-read the active `baoplusclient-clean-meteor-ui` branch and verified the exact repository state before changes.\n- Audited registry count: 172 unique names, no duplicates; the module package has 36 Java files, many shared feature services. Registry count is not proof of 172 complete independent modules.\n- Fixed strict boolean parsing in `ModuleSetting`: malformed text/config values no longer silently become `false`; invalid persisted values fall back to the setting default. Added a regression test.\n- Verified prior commit `026c5c8` CI run #652: Gradle build, tests, JAR verification and artifact upload all passed.\n- Pushed the parser fix and test; a new CI run is expected from the branch push. Live game and Android/Zalith validation remain outstanding.\n