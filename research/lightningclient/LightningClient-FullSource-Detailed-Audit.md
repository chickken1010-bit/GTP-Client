# LightningClient FullSource — complete static inventory & audit

Source: user-supplied `LightningClient-FullSource.zip`. This is a static inspection record for future continuation, not a build/runtime certification.

## Scope
- ZIP entries: 757; files: 680; extracted bytes: 6,895,477.
- Java: 610 files; non-Java: 70 files; Java packages: 55.
- `@RegisterModule` registrations: 154.
- Archive SHA-256: `389e845ecf3d614b49e536087fda59afa32859c46ea6a779006f566c53ac8ebb`.
- All Java files were read and statically indexed for package, declarations, registration annotation, and public/protected method names. All non-Java paths and hashes were inventoried.
- No build, game launch, multiplayer test, server test, or runtime behavior verification was performed.

## Build identity
| Setting | Source value |
|---|---|
| Gradle root | `lightning-client` |
| Loom | `fabric-loom 1.18.2` |
| Minecraft | `26.2` (Gradle); metadata minimum `26.1.2` |
| Loader | `0.19.5` (Gradle); metadata minimum `0.19.3` |
| Fabric API | `0.119.0+26.2` property; dependency line commented in build.gradle |
| Java | 25 toolchain/release |
| archive base name | `LightningClientfix` |
| Gradle mod version | `Beta-loadfix2` |
| fabric.mod.json version | `Beta-offline` |
| Mod ID/name | `lightning` / `LightningClient` |
| Entrypoint | `lightning.Night` |
| License metadata | `GPL-3.0` |
| Mixin config | `lightning.mixins.json` |

## Important findings
1. Fabric API is declared as required in `fabric.mod.json` but its `modImplementation` dependency is commented out in `build.gradle`; resolve and verify.
2. Gradle version `Beta-loadfix2` and metadata version `Beta-offline` differ; inspect processed resources and final JAR.
3. Project targets Java 25, while `lightning.mixins.json` declares `compatibilityLevel: JAVA_21`; verify compatibility.
4. `jar` task references `LICENSE_lightning`, but that file is absent from the ZIP inventory.
5. No Gradle wrapper files were found in the archive.
6. Mixin config uses `defaultRequire: 1`; validate every injection target against Minecraft 26.2 and selected mappings.
7. Several Java files contain CFR decompiler banners and missing-class notes; treat decompiled source fidelity as unverified.
8. Static module registration count is not proof of correct module behavior. Every module needs lifecycle, settings, packet, state cleanup, conflict and server-compatibility testing.
9. Asset/font/texture/sound/shader provenance and license compliance need separate review.

## Module registry
Found 154 classes annotated with `@RegisterModule`.
| Category | Count |
|---|---:|
| COMBAT | 31 |
| CORE | 17 |
| MISCELLANEOUS | 23 |
| MOVEMENT | 26 |
| PLAYER | 23 |
| VISUALS | 34 |

### Full registered-module list

#### COMBAT
- **AntiPhase** (`AntiPhaseModule.java`) — Places a climbable block (Scaffolding, Ladder, Vines, Rail) directly at a target enemy's feet.
  - VI: Đặt khối có thể leo (giàn giáo, thang, dây leo, đường ray) ngay tại chân kẻ địch mục tiêu.
- **AutoArmor** (`AutoArmorModule.java`) — Automatically equips the best armor.
  - VI: Tự động mặc bộ giáp tốt nhất.
- **AutoBowRelease** (`AutoBowReleaseModule.java`) — Automatically releases your bow after a certain amount of time has passed.
  - VI: Tự động thả dây cung sau một khoảng thời gian nhất định.
- **AutoCrystal** (`AutoCrystalModule.java`) — Automatically places and attacks crystals to annihilate your opponents.
  - VI: Tự động đặt và đánh crystal để tiêu diệt đối thủ.
- **AutoLog** (`AutoLogModule.java`) — Logs out automatically to avoid dying.
  - VI: Tự động thoát máy chủ để tránh chết.
- **AutoMace** (`AutoMaceModule.java`) — Elytra-boosts above the target, free-falls in, and mace-smashes on repeat.
  - VI: Dùng Elytra tăng độ cao lên trên mục tiêu, rơi tự do xuống và liên tục đập bằng mace.
- **AutoMine** (`AutoMineModule.java`) — Manages which blocks SpeedMine should mine to defeat your opponents.
  - VI: Quản lý các khối SpeedMine cần đào để đánh bại đối thủ.
- **AutoPot** (`AutoPotModule.java`) — Throws a splash potion under/above you to keep whitelisted potions' effects topped up.
  - VI: Ném thuốc văng xuống dưới hoặc lên trên bạn để duy trì hiệu ứng của các loại thuốc trong danh sách cho phép.
- **AutoTotem** (`AutoTotemModule.java`) — Automatically puts a specified item in your offhand slot.
  - VI: Tự động đặt vật phẩm chỉ định vào ô tay phụ.
- **AutoTrap** (`AutoTrapModule.java`) — Automatically places blocks around you to prevent other people from getting inside your hole.
  - VI: Tự động đặt khối quanh bạn để ngăn người khác vào hố của bạn.
- **AutoWeb** (`AutoWebModule.java`) — Automatically places webs on other people's feet.
  - VI: Tự động đặt mạng nhện ở chân người khác.
- **BedAura** (`BedAuraModule.java`) — Automatically places and detonates beds in the Nether and End.
  - VI: Tự động đặt và kích nổ giường trong Nether và End.
- **Blocker** (`BlockerModule.java`) — Places blocks to stop enemies from placing crystals.
  - VI: Đặt khối để ngăn kẻ địch đặt crystal.
- **CombatPlace** (`CombatPlace.java`) — Automatically places blocks in front of moving targets to block them.
  - VI: Tự động đặt khối trước mục tiêu đang di chuyển để chặn họ.
- **Criticals** (`CriticalsModule.java`) — Changes player movement for always landing critical hits.
  - VI: Thay đổi chuyển động của người chơi để luôn đánh chí mạng.
- **HoleFill** (`HoleFillModule.java`) — Automatically places blocks inside of holes to prevent others from getting inside of them.
  - VI: Tự động lấp hố bằng khối để ngăn người khác vào hố.
- **KillAura** (`KillAuraModule.java`) — Automatically attacks optimal targets using Nami's combat engine.
  - VI: Tự động đánh các mục tiêu tối ưu bằng hệ thống chiến đấu của Nami.
- **KillSay** (`KillSayModule.java`) — Automatically sends a message when you kill someone.
  - VI: Tự động gửi tin nhắn khi bạn giết ai đó.
- **KingMCTotem** (`MainhandModule.java`) — No EN description
- **MaceSpoof** (`MaceSpoofModule.java`) — Spoof fall height for mace damage.
  - VI: Giả mạo độ cao rơi để gây sát thương bằng mace.
- **ObsidianFarmer** (`ObsidianFarmerModule.java`) — Places and mines ender chests using SpeedMine.
  - VI: Đặt và đào rương Ender bằng SpeedMine.
- **OpponentScaffold** (`OpponentScaffold.java`) — Automatically places blocks under non-friended players to prevent them from falling.
  - VI: Tự động đặt khối dưới chân người chơi ngoài danh sách bạn bè để ngăn họ rơi.
- **PearlCatcher** (`PearlCatcher.java`) — Places obsidian in the air to stop players pearls from reaching their destination.
  - VI: Đặt obsidian trên không để chặn ngọc Ender của người chơi tới đích.
- **PearlChase** (`PearlChaseModule.java`) — Automatically throws an Ender Pearl to chase enemy pearl throws with trajectory prediction and obstacle avoidance.
  - VI: Tự động ném ngọc Ender để đuổi theo lần ném ngọc của kẻ địch, có dự đoán quỹ đạo và tránh chướng ngại vật.
- **PistonCrystal** (`PistonCrystalModule.java`) — Places piston + redstone to push a crystal into targets.
  - VI: Đặt piston và redstone để đẩy crystal vào mục tiêu.
- **SelfBow** (`SelfBowModule.java`) — Automatically shoots arrows at you in order to give yourself potion effects.
  - VI: Tự động bắn tên vào chính bạn để nhận hiệu ứng thuốc.
- **SelfFill** (`SelfFillModule.java`) — Automatically places a block in the spot that you were previously in.
  - VI: Tự động đặt khối tại vị trí bạn vừa đứng trước đó.
- **SelfTrap** (`SelfTrapModule.java`) — Automatically places blocks around you to prevent other people from getting inside your hole.
  - VI: Tự động đặt khối quanh bạn để ngăn người khác vào hố của bạn.
- **SpearKill** (`SpearKillModule.java`) — Lunges at players and attacks with a spear/trident.
  - VI: Lao vào người chơi và tấn công bằng giáo hoặc đinh ba.
- **Suicide** (`SuicideModule.java`) — Makes all of the combat modules target you so that you die.
  - VI: Cho tất cả module chiến đấu nhắm vào bạn để bạn chết.
- **Surround** (`SurroundModule.java`) — Automatically places blocks at your feet to prevent crystal damage.
  - VI: Tự động đặt khối ở chân bạn để ngăn sát thương crystal.
#### CORE
- **Capes** (`CapesModule.java`) — Applies the Lightning cape to yourself and to other users.
  - VI: Áp dụng áo choàng Lightning cho bạn và những người dùng khác.
- **ClickGui** (`ClickGuiModule.java`) — Allows you to change and interact with the client's modules and settings through a GUI.
  - VI: Cho phép chỉnh và sử dụng các module, cài đặt của client qua giao diện GUI.
- **Color** (`ColorModule.java`) — Manages the client's global color system.
  - VI: Quản lý hệ thống màu chung của client.
- **Commands** (`CommandsModule.java`) — Manages the client's command and chat message system.
  - VI: Quản lý hệ thống lệnh và tin nhắn chat của client.
- **Font** (`FontModule.java`) — Manages the client and the game's font rendering.
  - VI: Quản lý việc hiển thị phông chữ của client và trò chơi.
- **Friend** (`FriendModule.java`) — Allows you to manage the client's friend system.
  - VI: Cho phép quản lý hệ thống bạn bè của client.
- **HUD** (`HUDModule.java`) — Renders information about the game and the client on the screen.
  - VI: Hiển thị thông tin về trò chơi và client trên màn hình.
- **HUDEditor** (`HUDEditorModule.java`) — Lets you drag-and-drop and toggle individual HUD elements directly on screen.
  - VI: Cho phép kéo thả và bật/tắt từng thành phần HUD trực tiếp trên màn hình.
- **IgnoreNaked** (`IgnoreNakedModule.java`) — Ignore Naked, even that player wears elytra only
  - VI: Bỏ qua người chơi không mặc giáp, kể cả khi họ chỉ đeo Elytra.
- **IRC** (`IRCModule.java`) — Internet Relay Chat with other Lightning users.
  - VI: Chat IRC với những người dùng Lightning khác.
- **Menu** (`MenuModule.java`) — Replaces the default title screen with the client's custom main menu screen.
  - VI: Thay màn hình tiêu đề mặc định bằng menu chính riêng của client.
- **NoMiddleClick** (`NoMiddleClickModule.java`) — Prevents middle clicking from picking blocks into your hand.
  - VI: Ngăn thao tác nhấn chuột giữa lấy khối vào tay.
- **Patch** (`PatchModule.java`) — Server/anticheat-specific hotfixes.
  - VI: Các bản sửa nhanh dành riêng cho từng máy chủ hoặc anticheat.
- **PingBypass** (`PingBypassModule.java`) — Connects to a PingBypass proxy server for low-latency combat.
  - VI: Kết nối tới máy chủ proxy PingBypass để chiến đấu với độ trễ thấp.
- **Renders** (`RendersModule.java`) — Manages the client world renders.
  - VI: Quản lý việc hiển thị thế giới của client.
- **Rotations** (`RotationsModule.java`) — Manages the client's rotation system.
  - VI: Quản lý hệ thống rotation của client.
- **RPC** (`RPCModule.java`) — Enables Discord Rich Presence for the client.
  - VI: Bật Discord Rich Presence cho client.
#### MISCELLANEOUS
- **Announcer** (`AnnouncerModule.java`) — Announces your actions in chat.
  - VI: Thông báo các hành động của bạn trong chat.
- **AutoEscape** (`AutoEscapeModule.java`) — Eats a chorus fruit to escape as soon as you get trapped on all sides.
  - VI: Ăn quả chorus để thoát ngay khi bạn bị vây kín mọi phía.
- **AutoLogin** (`AutoLoginModule.java`) — Automatically logs in on cracked servers.
  - VI: Tự động đăng nhập trên máy chủ cracked.
- **AutoReconnect** (`AutoReconnectModule.java`) — Automatically reconnects you to a server after a specified time period.
  - VI: Tự động kết nối lại máy chủ sau khoảng thời gian chỉ định.
- **AutoRespawn** (`AutoRespawnModule.java`) — Makes it so that you respawn immediately after dying.
  - VI: Hồi sinh ngay sau khi chết.
- **BetterChat** (`BetterChatModule.java`) — Improves the default minecraft chat.
  - VI: Cải thiện chat mặc định của Minecraft.
- **ExtraTab** (`ExtraTabModule.java`) — Extends the size of the player list.
  - VI: Mở rộng kích thước danh sách người chơi.
- **FakePlayer** (`FakePlayerModule.java`) — Spawns in a fake player entity that you can use to test modules on.
  - VI: Tạo một thực thể người chơi giả để thử các module.
- **FastLatency** (`FastLatencyModule.java`) — Makes ping resolving much faster.
  - VI: Tăng tốc việc xác định ping.
- **FightLog** (`FightLogModule.java`) — No EN description
- **FOVModifier** (`FOVModifierModule.java`) — Gives you more customizability for the games FOV.
  - VI: Cho phép tùy chỉnh FOV của trò chơi nhiều hơn.
- **Handshake** (`HandshakeModule.java`) — Spoofs your client handshake to make the server think that you are playing on a different client.
  - VI: Giả mạo handshake của client để máy chủ tưởng bạn đang dùng client khác.
- **LagNotify** (`LagNotifyModule.java`) — Notifies you when you lag.
  - VI: Thông báo khi bạn bị lag.
- **MouseFix** (`MouseFixModule.java`) — Fixes multiple mouse issues.
  - VI: Sửa nhiều vấn đề về chuột.
- **NoPacketKick** (`NoPacketKickModule.java`) — Prevents you from being kicked from the server due to Netty, packet decoding, or codec exceptions.
  - VI: Ngăn bạn bị máy chủ kick do lỗi Netty, giải mã packet hoặc codec.
- **NoSoundLag** (`NoSoundLagModule.java`) — Prevents lagging caused by a large amount of sounds being played.
  - VI: Ngăn lag do quá nhiều âm thanh phát cùng lúc.
- **Notifications** (`NotificationsModule.java`) — Notifies you in chat whenever something significant happens.
  - VI: Thông báo trong chat khi có sự kiện đáng chú ý.
- **Scaffold** (`ScaffoldModule.java`) — Places blocks under the player to bridge automatically.
  - VI: Đặt khối dưới chân người chơi để tự động bắc cầu.
- **Screenshot** (`ScreenshotModule.java`) — Automatically copies screenshots to clipboard when pressing F2.
  - VI: Tự động sao chép ảnh chụp màn hình vào clipboard khi nhấn F2.
- **ShulkerInfo** (`ShulkerInfoModule.java`) — Renders a preview of the contents of the shulker you are hovering.
  - VI: Hiển thị trước đồ trong hộp shulker mà bạn đang rê chuột lên.
- **Sounds** (`SoundsModule.java`) — Plays custom sounds when something happens. Put .wav files in .minecraft/Lightning/Client/
  - VI: Phát âm thanh tùy chỉnh khi có sự kiện. Đặt tệp .wav trong .minecraft/Lightning/Client/
- **Spammer** (`SpammerModule.java`) — Spams messages in chat from a text file.
  - VI: Spam tin nhắn trong chat từ một tệp văn bản.
- **Welcomer** (`WelcomerModule.java`) — Sends a message when a player joins or leaves the server.
  - VI: Gửi tin nhắn khi người chơi vào hoặc rời máy chủ.
#### MOVEMENT
- **AirStuck** (`AirStuckModule.java`) — Suspends movement in the air by freezing movement packets.
  - VI: Giữ bạn đứng yên trên không bằng cách đóng băng packet di chuyển.
- **Anchor** (`Anchor.java`) — Pulls you toward your nearest hole when looking down.
  - VI: Kéo bạn về hố gần nhất khi nhìn xuống.
- **AntiVoid** (`AntiVoidModule.java`) — Prevents you from falling into the void.
  - VI: Ngăn bạn rơi xuống void.
- **ArrowControls** (`ArrowControlsModule.java`) — Allows you to control the camera using your arrow keys.
  - VI: Cho phép điều khiển camera bằng các phím mũi tên.
- **AutoWalk** (`AutoWalkModule.java`) — Holds forward (or backward) movement every tick. Auto-pauses while Baritone is actively driving movement (e.g. EBounce+'s ObstaclePassing) so the two don't fight over input.
  - VI: Giữ di chuyển tiến hoặc lùi mỗi tick. Tự tạm dừng khi Baritone đang điều khiển di chuyển (ví dụ ObstaclePassing của EBounce+) để tránh xung đột điều khiển.
- **BounceDebug** (`ElytraBounceDebugModule.java`) — Prints ElytraFly Bounce speed/recast diagnostics to chat -- toggle independently of ElytraFly's own settings.
  - VI: In thông tin chẩn đoán tốc độ và recast của ElytraFly Bounce vào chat; bật/tắt độc lập với cài đặt của ElytraFly.
- **ElytraFly** (`ElytraFlyModule.java`) — Allows you to fly using an elytra without fireworks.
  - VI: Cho phép bay bằng Elytra mà không cần pháo hoa.
- **EntityControl** (`EntityControlModule.java`) — Allows you to control and fly with ridden entities.
  - VI: Cho phép điều khiển và bay cùng thực thể đang cưỡi.
- **FakeLag** (`FakeLagModule.java`) — Chokes sent packets to look like you are lagging.
  - VI: Giữ lại packet gửi đi để trông như bạn đang lag.
- **FastClimb** (`FastClimbModule.java`) — Modifies your climbing speed on ladders, scaffolding, vines and other climbables.
  - VI: Chỉnh tốc độ leo thang, giàn giáo, dây leo và các khối có thể leo khác.
- **FastSwim** (`FastSwimModule.java`) — Modifies your swim speed in water and lava.
  - VI: Chỉnh tốc độ bơi trong nước và dung nham.
- **FastWeb** (`FastWebModule.java`) — Allows you to move quickly through webs.
  - VI: Cho phép di chuyển nhanh qua mạng nhện.
- **HighJump** (`HighJumpModule.java`) — Alek Grim Shulker HighJump.
  - VI: Nhảy cao kiểu Alek Grim Shulker.
- **HitboxDesync** (`HitboxDesyncModule.java`) — Precisely offsets your position to glitch out Minecraft hitbox calculations.
  - VI: Dịch vị trí của bạn một cách chính xác để gây lỗi tính toán hitbox của Minecraft.
- **HoleSnap** (`HoleSnapModule.java`) — Pulls you toward your nearest hole.
  - VI: Kéo bạn về hố gần nhất.
- **InventoryControl** (`InventoryControlModule.java`) — Allows you to control things such as movement and your camera while a GUI is open.
  - VI: Cho phép điều khiển các thao tác như di chuyển và camera khi GUI đang mở.
- **NoFall** (`NoFallModule.java`) — Prevents you from taking fall damage.
  - VI: Ngăn sát thương do rơi.
- **NoJumpDelay** (`NoJumpDelayModule.java`) — Removes the delay that slows down your jumping.
  - VI: Loại bỏ độ trễ làm chậm việc nhảy.
- **NoSlow** (`NoSlowModule.java`) — Removes the slowness effect that you receive when doing certain actions.
  - VI: Loại bỏ hiệu ứng làm chậm bạn nhận được khi thực hiện một số hành động.
- **Phase** (`PhaseModule.java`) — Throws an ender pearl to phase into blocks. KingMC Crawl mode requires crawling away from the target block before throwing.
  - VI: Ném ngọc Ender để chui vào khối. Chế độ KingMC Crawl yêu cầu bò ra xa khối mục tiêu trước khi ném.
- **ReverseStep** (`ReverseStepModule.java`) — Makes it so that you fall down instantly at a specified height.
  - VI: Cho phép rơi xuống ngay lập tức ở độ cao chỉ định.
- **Speed** (`SpeedModule.java`) — Makes it so that you move faster than normal.
  - VI: Cho phép di chuyển nhanh hơn bình thường.
- **Sprint** (`SprintModule.java`) — Makes it so that you are always sprinting when possible.
  - VI: Luôn chạy nước rút khi có thể.
- **Step** (`StepModule.java`) — Gives you the ability to instantly climb over a customizable amount of blocks.
  - VI: Cho phép bước lên ngay lập tức qua số khối có thể tùy chỉnh.
- **TickShift** (`TickShiftModule.java`) — Manipulates minecraft timer to give you a small speed boost.
  - VI: Điều chỉnh timer của Minecraft để tăng nhẹ tốc độ.
- **Velocity** (`VelocityModule.java`) — Modifies the amount of knockback that you receive.
  - VI: Chỉnh mức knockback bạn nhận được.
#### PLAYER
- **AirPlace** (`AirPlaceModule.java`) — Lets you place blocks in the air in servers that allow it.
  - VI: Cho phép đặt khối trên không ở máy chủ cho phép thao tác này.
- **AntiHunger** (`AntiHungerModule.java`) — Reduces the amount of hunger consumption.
  - VI: Giảm mức tiêu hao thanh đói.
- **AutoShop** (`AutoShopModule.java`) — Automates the server /shop GUI to buy totems, end crystals, or exp bottles.
  - VI: Tự động thao tác GUI /shop của máy chủ để mua totem, End crystal hoặc chai kinh nghiệm.
- **ChestStealer** (`ChestStealerModule.java`) — Automatically steals, dumps, or drops items to and from an open container.
  - VI: Tự động lấy, chuyển hoặc vứt vật phẩm vào/ra khỏi kho chứa đang mở.
- **FastPlace** (`FastPlaceModule.java`) — Allows you to customize the tick delay between using items.
  - VI: Cho phép chỉnh độ trễ tính bằng tick giữa các lần dùng vật phẩm.
- **InventoryCleaner** (`InventoryCleanerModule.java`) — Auto-drops unwanted items from your inventory each tick.
  - VI: Tự động vứt vật phẩm không cần thiết khỏi túi đồ mỗi tick.
- **InventorySorter** (`InventorySorterModule.java`) — Auto-sorts your inventory into the active Rekit kit's layout.
  - VI: Tự động sắp xếp túi đồ theo bố cục kit Rekit đang dùng.
- **KeyAction** (`KeyActionModule.java`) — Keybinds for throwing fireworks, pearls and experience bottles.
  - VI: Phím tắt để dùng pháo hoa, ném ngọc Ender và chai kinh nghiệm.
- **MultiTask** (`MultiTaskModule.java`) — Allows you to interact with blocks while eating or using an item.
  - VI: Cho phép tương tác với khối khi đang ăn hoặc dùng vật phẩm.
- **NoBreakDelay** (`NoBreakDelayModule.java`) — Allows you to customize the delay between breaking blocks.
  - VI: Cho phép chỉnh độ trễ giữa các lần phá khối.
- **NoEntityTrace** (`NoEntityTraceModule.java`) — Allows you to interact with blocks, bypassing the entities between you and the block.
  - VI: Cho phép tương tác với khối, bỏ qua thực thể nằm giữa bạn và khối đó.
- **NoInteract** (`NoInteractModule.java`) — Prevents you from interacting with right-clickable blocks.
  - VI: Ngăn bạn tương tác với các khối có thể nhấn chuột phải.
- **NoRotate** (`NoRotateModule.java`) — Prevents the server from forcing rotations on you.
  - VI: Ngăn máy chủ ép thay đổi rotation của bạn.
- **NoSpamKeyBind** (`NoSpamKeyBindModule.java`) — No EN description
- **Reach** (`ReachModule.java`) — Allows you to modify the distance at which you can interact with blocks.
  - VI: Cho phép chỉnh khoảng cách tương tác với khối.
- **Rekit** (`RekitModule.java`) — Automatically regears from an ender chest shulker using a saved kit.
  - VI: Tự động bổ sung trang bị từ hộp shulker trong rương Ender theo kit đã lưu.
- **Replenish** (`ReplenishModule.java`) — Automatically replenishes stacks in your hotbar with new ones when they meet a specified threshold.
  - VI: Tự động bổ sung các chồng vật phẩm trên hotbar bằng chồng mới khi đạt ngưỡng chỉ định.
- **RotationLock** (`RotationLockModule.java`) — Locks your rotation to a certain yaw and pitch.
  - VI: Khóa rotation ở góc yaw và pitch nhất định.
- **SpeedMine** (`SpeedMineModule.java`) — Automatically mines blocks at a faster speed using packets.
  - VI: Tự động đào khối nhanh hơn bằng packet.
- **Swing** (`SwingModule.java`) — Allows you to modify the swing animation and the hand that will be used for swinging.
  - VI: Cho phép chỉnh hoạt ảnh vung tay và tay dùng để vung.
- **ThrowItem** (`ThrowItemModule.java`) — Throw out items that arent belong to your loaded kit. Useful when you need to loot gears during combat
  - VI: Vứt vật phẩm không thuộc kit đã tải. Hữu ích khi cần nhặt trang bị trong chiến đấu.
- **Timer** (`TimerModule.java`) — Makes your game run at a faster tick speed.
  - VI: Cho trò chơi chạy với tốc độ tick nhanh hơn.
- **XCarry** (`XCarryModule.java`) — Allows you to carry items in your crafting slots.
  - VI: Cho phép chứa vật phẩm trong các ô chế tạo.
#### VISUALS
- **Ambience** (`AmbienceModule.java`) — Modifies the world ambient lighting and atmosphere color.
  - VI: Chỉnh ánh sáng môi trường và màu không khí trong thế giới.
- **ArrowTracers** (`ArrowTracersModule.java`) — Renders arrows towards players who are off screen.
  - VI: Hiển thị mũi tên hướng tới người chơi ngoài màn hình.
- **AspectRatio** (`AspectRatioModule.java`) — Modifies the game's aspect ratio.
  - VI: Chỉnh tỷ lệ khung hình của trò chơi.
- **Atmosphere** (`AtmosphereModule.java`) — Modifies the world's atmosphere, such as time and color.
  - VI: Chỉnh bầu không khí của thế giới, như thời gian và màu sắc.
- **BlockHighlight** (`BlockHighlightModule.java`) — Replaces the default Minecraft block highlight with a more customizable one.
  - VI: Thay đánh dấu khối mặc định của Minecraft bằng kiểu có nhiều tùy chỉnh hơn.
- **BreakHighlight** (`BreakHighlightModule.java`) — Renders blocks that are being mined by other players.
  - VI: Hiển thị các khối đang bị người chơi khác đào.
- **Chams** (`ChamsModule.java`) — Adds a customizable render on top of the default Minecraft rendering.
  - VI: Thêm lớp hiển thị tùy chỉnh lên phần hiển thị mặc định của Minecraft.
- **ChestScan** (`ChestScanModule.java`) — Highlights opened chests by contents (empty/partial/full), with optional hopper-chain inference.
  - VI: Đánh dấu rương đã mở theo lượng đồ (trống/có một phần/đầy), tùy chọn suy luận qua chuỗi hopper.
- **CrystalPlacementFX** (`CrystalPlacementFXModule.java`) — No EN description
- **CrystalSplash** (`CrystalSplashModule.java`) — No EN description
- **CrystalWings** (`CrystalWingsModule.java`) — No EN description
- **DeathEffects** (`DeathEffectsModule.java`) — Renders certain effects on players when they die or disconnect.
  - VI: Hiển thị một số hiệu ứng trên người chơi khi họ chết hoặc ngắt kết nối.
- **ESP** (`ESPModule.java`) — Renders a box ESP around entities that you have selected.
  - VI: Hiển thị khung ESP quanh các thực thể đã chọn.
- **Freecam** (`FreecamModule.java`) — Allows you to move your camera anywhere you want without restriction.
  - VI: Cho phép di chuyển camera tới bất cứ đâu không bị giới hạn.
- **Freeze** (`FreecamV1Module.java`) — No EN description
- **FullBright** (`FullBrightModule.java`) — Gives you the ability to clearly see even when in the dark.
  - VI: Cho phép nhìn rõ ngay cả trong bóng tối.
- **HoleESP** (`HoleESPModule.java`) — Highlights all holes in a specified radius.
  - VI: Đánh dấu mọi hố trong bán kính chỉ định.
- **Icons** (`IconsModule.java`) — Renders icons for specific events.
  - VI: Hiển thị biểu tượng cho các sự kiện cụ thể.
- **LogoutSpot** (`LogoutSpotModule.java`) — Renders a frozen chams model and nametag where players logged out.
  - VI: Hiển thị mô hình chams đứng yên và bảng tên tại nơi người chơi thoát máy chủ.
- **MotionCamera** (`MotionCameraModule.java`) — Smooths camera movement and adds smooth perspective transitions.
  - VI: Làm mượt chuyển động camera và chuyển đổi góc nhìn.
- **NameTags** (`NameTagsModule.java`) — Replaces the default Minecraft NameTag with a more visible and customizable one.
  - VI: Thay bảng tên mặc định của Minecraft bằng kiểu dễ nhìn và có nhiều tùy chỉnh hơn.
- **NoRender** (`NoRenderModule.java`) — Disables the rendering of certain things.
  - VI: Tắt hiển thị một số thứ.
- **Particles** (`ParticlesModule.java`) — Custom particle effects for totem pops and entity hits.
  - VI: Hiệu ứng hạt tùy chỉnh khi totem kích hoạt hoặc thực thể bị đánh.
- **PhaseESP** (`PhaseESPModule.java`) — Renders ESP on blocks which have a safe base.
  - VI: Hiển thị ESP trên các khối có nền an toàn.
- **PopChams** (`PopChamsModule.java`) — Renders chams on a frozen snapshot of the entity's pose the moment they pop a totem.
  - VI: Hiển thị chams giữ nguyên tư thế của thực thể tại thời điểm totem kích hoạt.
- **Shaders** (`ShadersModule.java`) — Overlays specified entities with a customizable shader.
  - VI: Phủ shader tùy chỉnh lên các thực thể chỉ định.
- **StashFinder** (`StashFinderModule.java`) — Scans loaded chunks for loot stashes and storage animals, alerting via chat and Discord webhook.
  - VI: Quét các chunk đã tải để tìm kho đồ và động vật mang đồ, báo qua chat và Discord webhook.
- **TextESP** (`TextESPModule.java`) — Renders text ESP on the world.
  - VI: Hiển thị ESP dạng chữ trong thế giới.
- **Tracers** (`TracersModule.java`) — Renders a line showing where other players are located.
  - VI: Hiển thị đường chỉ vị trí của người chơi khác.
- **Trails** (`TrailsModule.java`) — Renders smooth trails behind projectiles and throwables.
  - VI: Hiển thị vệt mượt phía sau các vật thể bắn và ném.
- **Trajectories** (`TrajectoriesModule.java`) — Draws a predicted trajectory of where throwables will end up when you throw them.
  - VI: Vẽ quỹ đạo dự đoán điểm đến của vật phẩm khi bạn ném.
- **ViewClip** (`ViewClipModule.java`) — Makes your camera clip through walls and allows you to change the camera's distance from yourself.
  - VI: Cho camera xuyên tường và chỉnh khoảng cách camera tới bạn.
- **ViewModel** (`ViewModelModule.java`) — Modifies the position, scale and rotation of the player viewmodel.
  - VI: Chỉnh vị trí, kích thước và rotation của mô hình hiển thị trước mắt người chơi.
- **VoidESP** (`VoidESPModule.java`) — Highlights any non-bedrock blocks that can drop you into the void.
  - VI: Đánh dấu các khối không phải bedrock có thể khiến bạn rơi xuống void.

## Java package map and complete class/file index
Every Java source file is listed below. Method names are available in the detailed local audit file; this GitHub copy prioritizes durable navigation and module mapping.

### `lightning` — 2 files
- `src/main/java/lightning/BuildConstants.java` — BuildConstants
- `src/main/java/lightning/Night.java` — Night
### `lightning.accounts` — 3 files
- `src/main/java/lightning/accounts/Account.java` — Account
- `src/main/java/lightning/accounts/AccountType.java` — AccountType
- `src/main/java/lightning/accounts/MicrosoftAuth.java` — MicrosoftAuth, BrowserLoginSession, AuthResult
### `lightning.auth` — 2 files
- `src/main/java/lightning/auth/AuthGate.java` — AuthGate, AuthResult
- `src/main/java/lightning/auth/AuthOkay.java` — AuthOkay
### `lightning.commands` — 3 files
- `src/main/java/lightning/commands/Command.java` — Command
- `src/main/java/lightning/commands/CommandManager.java` — CommandManager
- `src/main/java/lightning/commands/RegisterCommand.java` — RegisterCommand
### `lightning.commands.impl` — 22 files
- `src/main/java/lightning/commands/impl/AllCommand.java` — AllCommand
- `src/main/java/lightning/commands/impl/BindCommand.java` — BindCommand
- `src/main/java/lightning/commands/impl/ChatNotifyCommand.java` — ChatNotifyCommand
- `src/main/java/lightning/commands/impl/ConfigCommand.java` — ConfigCommand
- `src/main/java/lightning/commands/impl/CoordsCommand.java` — CoordsCommand
- `src/main/java/lightning/commands/impl/DrawnCommand.java` — DrawnCommand
- `src/main/java/lightning/commands/impl/FakePlayerCommand.java` — FakePlayerCommand
- `src/main/java/lightning/commands/impl/FolderCommand.java` — FolderCommand
- `src/main/java/lightning/commands/impl/FriendCommand.java` — FriendCommand
- `src/main/java/lightning/commands/impl/GrabCommand.java` — GrabCommand
- `src/main/java/lightning/commands/impl/HelpCommand.java` — HelpCommand
- `src/main/java/lightning/commands/impl/ItemDropCommand.java` — ItemDropCommand
- `src/main/java/lightning/commands/impl/KitCommand.java` — KitCommand
- `src/main/java/lightning/commands/impl/MacroCommand.java` — MacroCommand
- `src/main/java/lightning/commands/impl/ModuleCommand.java` — ModuleCommand
- `src/main/java/lightning/commands/impl/ModulesCommand.java` — ModulesCommand
- `src/main/java/lightning/commands/impl/PeekCommand.java` — PeekCommand
- `src/main/java/lightning/commands/impl/PrefixCommand.java` — PrefixCommand
- `src/main/java/lightning/commands/impl/SayCommand.java` — SayCommand
- `src/main/java/lightning/commands/impl/StashFinderCommand.java` — StashFinderCommand
- `src/main/java/lightning/commands/impl/ToggleCommand.java` — ToggleCommand
- `src/main/java/lightning/commands/impl/WaypointCommand.java` — WaypointCommand
### `lightning.core` — 3 files
- `src/main/java/lightning/core/AesCrypto.java` — AesCrypto
- `src/main/java/lightning/core/JarClassScanner.java` — JarClassScanner
- `src/main/java/lightning/core/PayloadClassLoader.java` — PayloadClassLoader
### `lightning.events` — 4 files
- `src/main/java/lightning/events/Event.java` — Event
- `src/main/java/lightning/events/EventHandler.java` — EventHandler
- `src/main/java/lightning/events/Listener.java` — Listener, ReflectiveFallbackConsumer
- `src/main/java/lightning/events/SubscribeEvent.java` — SubscribeEvent
### `lightning.events.impl` — 43 files
- `src/main/java/lightning/events/impl/AttackBlockEvent.java` — AttackBlockEvent
- `src/main/java/lightning/events/impl/AttackEntityEvent.java` — AttackEntityEvent
- `src/main/java/lightning/events/impl/BreakBlockEvent.java` — BreakBlockEvent
- `src/main/java/lightning/events/impl/ChangeHandEvent.java` — ChangeHandEvent
- `src/main/java/lightning/events/impl/ChangePitchEvent.java` — ChangePitchEvent
- `src/main/java/lightning/events/impl/ChangeYawEvent.java` — ChangeYawEvent
- `src/main/java/lightning/events/impl/ChatInputEvent.java` — ChatInputEvent
- `src/main/java/lightning/events/impl/ClientConnectEvent.java` — ClientConnectEvent
- `src/main/java/lightning/events/impl/ClientDisconnectEvent.java` — ClientDisconnectEvent
- `src/main/java/lightning/events/impl/ClientRotationEvent.java` — ClientRotationEvent
- `src/main/java/lightning/events/impl/CommandInputEvent.java` — CommandInputEvent
- `src/main/java/lightning/events/impl/ConsumeItemEvent.java` — ConsumeItemEvent
- `src/main/java/lightning/events/impl/DestroyBlockEvent.java` — DestroyBlockEvent
- `src/main/java/lightning/events/impl/EntitySpawnEvent.java` — EntitySpawnEvent
- `src/main/java/lightning/events/impl/EventInput.java` — EventInput
- `src/main/java/lightning/events/impl/GameLoopEvent.java` — GameLoopEvent
- `src/main/java/lightning/events/impl/KeyInputEvent.java` — KeyInputEvent
- `src/main/java/lightning/events/impl/KeyboardTickEvent.java` — KeyboardTickEvent
- `src/main/java/lightning/events/impl/MouseInputEvent.java` — MouseInputEvent
- `src/main/java/lightning/events/impl/PacketReceiveEvent.java` — PacketReceiveEvent
- `src/main/java/lightning/events/impl/PacketSendEvent.java` — PacketSendEvent, Post
- `src/main/java/lightning/events/impl/PlayerConnectEvent.java` — PlayerConnectEvent
- `src/main/java/lightning/events/impl/PlayerDeathEvent.java` — PlayerDeathEvent
- `src/main/java/lightning/events/impl/PlayerDisconnectEvent.java` — PlayerDisconnectEvent
- `src/main/java/lightning/events/impl/PlayerJumpEvent.java` — PlayerJumpEvent, Post
- `src/main/java/lightning/events/impl/PlayerMineEvent.java` — PlayerMineEvent
- `src/main/java/lightning/events/impl/PlayerMoveEvent.java` — PlayerMoveEvent
- `src/main/java/lightning/events/impl/PlayerPopEvent.java` — PlayerPopEvent
- `src/main/java/lightning/events/impl/PlayerTravelEvent.java` — PlayerTravelEvent
- `src/main/java/lightning/events/impl/PlayerUpdateEvent.java` — PlayerUpdateEvent, Peri, Post
- `src/main/java/lightning/events/impl/RemoveFireworkEvent.java` — RemoveFireworkEvent
- `src/main/java/lightning/events/impl/RenderOverlayEvent.java` — RenderOverlayEvent
- `src/main/java/lightning/events/impl/RenderWorldEvent.java` — RenderWorldEvent, Post
- `src/main/java/lightning/events/impl/SendMovementEvent.java` — SendMovementEvent
- `src/main/java/lightning/events/impl/ServerConnectEvent.java` — ServerConnectEvent
- `src/main/java/lightning/events/impl/SettingChangeEvent.java` — SettingChangeEvent
- `src/main/java/lightning/events/impl/TargetDeathEvent.java` — TargetDeathEvent
- `src/main/java/lightning/events/impl/TickEvent.java` — TickEvent, Post
- `src/main/java/lightning/events/impl/ToggleModuleEvent.java` — ToggleModuleEvent
- `src/main/java/lightning/events/impl/UnfilteredKeyInputEvent.java` — UnfilteredKeyInputEvent
- `src/main/java/lightning/events/impl/UnfilteredMouseInputEvent.java` — UnfilteredMouseInputEvent
- `src/main/java/lightning/events/impl/UpdateMovementEvent.java` — UpdateMovementEvent, Post
- `src/main/java/lightning/events/impl/UpdateVelocityEvent.java` — UpdateVelocityEvent
### `lightning.gui` — 15 files
- `src/main/java/lightning/gui/ClickGuiScreen.java` — ClickGuiScreen
- `src/main/java/lightning/gui/ColorGui.java` — ColorGui
- `src/main/java/lightning/gui/DashboardScreen.java` — DashboardScreen, Row
- `src/main/java/lightning/gui/GuiDraw.java` — GuiDraw
- `src/main/java/lightning/gui/HUDEditorScreen.java` — HUDEditorScreen, CustomCategoryButton
- `src/main/java/lightning/gui/HeaderFx.java` — HeaderFx
- `src/main/java/lightning/gui/ImageSelectScreen.java` — ImageSelectScreen
- `src/main/java/lightning/gui/LightningSkin.java` — LightningSkin
- `src/main/java/lightning/gui/ModuleOutline.java` — ModuleOutline
- `src/main/java/lightning/gui/NeonFx.java` — NeonFx
- `src/main/java/lightning/gui/PeekMenu.java` — PeekMenu
- `src/main/java/lightning/gui/PeekScreen.java` — PeekScreen
- `src/main/java/lightning/gui/PingBypassScreen.java` — PingBypassScreen
- `src/main/java/lightning/gui/RefSkin.java` — RefSkin
- `src/main/java/lightning/gui/WhitelistEditorScreen.java` — WhitelistEditorScreen, Entry
### `lightning.gui.api` — 8 files
- `src/main/java/lightning/gui/api/Button.java` — Button
- `src/main/java/lightning/gui/api/DescriptionFrame.java` — DescriptionFrame
- `src/main/java/lightning/gui/api/DescriptionLayout.java` — DescriptionLayout, Rect, Panel
- `src/main/java/lightning/gui/api/ExpandableRow.java` — ExpandableRow
- `src/main/java/lightning/gui/api/Frame.java` — Frame
- `src/main/java/lightning/gui/api/GuiDescriptionTranslations.java` — GuiDescriptionTranslations, Holder, Entry
- `src/main/java/lightning/gui/api/PingBypassFrame.java` — PingBypassFrame
- `src/main/java/lightning/gui/api/SearchFrame.java` — SearchFrame
### `lightning.gui.components` — 1 files
- `src/main/java/lightning/gui/components/AccountButton.java` — AccountButton
### `lightning.gui.impl` — 12 files
- `src/main/java/lightning/gui/impl/BindButton.java` — BindButton
- `src/main/java/lightning/gui/impl/BooleanButton.java` — BooleanButton
- `src/main/java/lightning/gui/impl/CategoryButton.java` — CategoryButton
- `src/main/java/lightning/gui/impl/ColorButton.java` — ColorButton
- `src/main/java/lightning/gui/impl/HudElementButton.java` — HudElementButton
- `src/main/java/lightning/gui/impl/ImageButton.java` — ImageButton
- `src/main/java/lightning/gui/impl/ModeButton.java` — ModeButton
- `src/main/java/lightning/gui/impl/ModuleButton.java` — ModuleButton
- `src/main/java/lightning/gui/impl/NumberButton.java` — NumberButton
- `src/main/java/lightning/gui/impl/ProxyModuleButton.java` — ProxyModuleButton
- `src/main/java/lightning/gui/impl/StringButton.java` — StringButton
- `src/main/java/lightning/gui/impl/WhitelistButton.java` — WhitelistButton, ColoredSegment, Range
### `lightning.gui.screens.account` — 3 files
- `src/main/java/lightning/gui/screens/account/AccountManagerScreen.java` — AccountManagerScreen
- `src/main/java/lightning/gui/screens/account/AddOfflineAccountScreen.java` — AddOfflineAccountScreen
- `src/main/java/lightning/gui/screens/account/MicrosoftLoginScreen.java` — MicrosoftLoginScreen
### `lightning.gui.special` — 1 files
- `src/main/java/lightning/gui/special/MainMenuScreen.java` — MainMenuScreen, Entry
### `lightning.loader` — 5 files
- `src/main/java/lightning/loader/Injector.java` — Injector
- `src/main/java/lightning/loader/LightningLoader.java` — LightningLoader
- `src/main/java/lightning/loader/MemHandler.java` — MemHandler
- `src/main/java/lightning/loader/MemScan.java` — MemScan
- `src/main/java/lightning/loader/Payload.java` — Payload, FetchException
### `lightning.managers` — 19 files
- `src/main/java/lightning/managers/AccountManager.java` — AccountManager
- `src/main/java/lightning/managers/BoostManager.java` — BoostManager
- `src/main/java/lightning/managers/ChatManager.java` — ChatManager
- `src/main/java/lightning/managers/ConfigManager.java` — ConfigManager
- `src/main/java/lightning/managers/FontManager.java` — FontManager
- `src/main/java/lightning/managers/FriendManager.java` — FriendManager
- `src/main/java/lightning/managers/HudElementRegistry.java` — HudElementRegistry, Element
- `src/main/java/lightning/managers/ImageManager.java` — ImageManager, ImageEntry
- `src/main/java/lightning/managers/MacroManager.java` — MacroManager
- `src/main/java/lightning/managers/NightUserManager.java` — NightUserManager
- `src/main/java/lightning/managers/PositionManager.java` — PositionManager
- `src/main/java/lightning/managers/RenderManager.java` — RenderManager, Target
- `src/main/java/lightning/managers/RotationManager.java` — RotationManager
- `src/main/java/lightning/managers/RotationPriorities.java` — RotationPriorities
- `src/main/java/lightning/managers/ServerManager.java` — ServerManager
- `src/main/java/lightning/managers/TargetManager.java` — TargetManager, Target
- `src/main/java/lightning/managers/TaskManager.java` — TaskManager
- `src/main/java/lightning/managers/WaypointManager.java` — WaypointManager, Waypoint
- `src/main/java/lightning/managers/WorldManager.java` — WorldManager
### `lightning.mixins` — 104 files
- `src/main/java/lightning/mixins/AbstractHorseMixin.java` — AbstractHorseMixin
- `src/main/java/lightning/mixins/AbstractSignBlockEntityRendererMixin.java` — AbstractSignBlockEntityRendererMixin
- `src/main/java/lightning/mixins/AddressCheckMixin.java` — AddressCheckMixin
- `src/main/java/lightning/mixins/AirStuckMovementMixin.java` — AirStuckMovementMixin
- `src/main/java/lightning/mixins/ArmorFeatureRendererMixin.java` — ArmorFeatureRendererMixin
- `src/main/java/lightning/mixins/ArmorStandMixin.java` — ArmorStandMixin
- `src/main/java/lightning/mixins/AvatarRendererMixin.java` — AvatarRendererMixin
- `src/main/java/lightning/mixins/BackgroundRendererMixin.java` — BackgroundRendererMixin
- `src/main/java/lightning/mixins/BlindnessFogEnvironmentMixin.java` — BlindnessFogEnvironmentMixin
- `src/main/java/lightning/mixins/BlockBreakingInfoMixin.java` — BlockBreakingInfoMixin
- `src/main/java/lightning/mixins/BlockCollisionsMixin.java` — BlockCollisionsMixin
- `src/main/java/lightning/mixins/BlockEntityLifecycleMixin.java` — BlockEntityLifecycleMixin
- `src/main/java/lightning/mixins/BlockEntityRenderDispatcherMixin.java` — BlockEntityRenderDispatcherMixin
- `src/main/java/lightning/mixins/BlockMixin.java` — BlockMixin
- `src/main/java/lightning/mixins/BossBarHudMixin.java` — BossBarHudMixin
- `src/main/java/lightning/mixins/ButtonWidgetMixin.java` — ButtonWidgetMixin
- `src/main/java/lightning/mixins/CameraMixin.java` — CameraMixin
- `src/main/java/lightning/mixins/ChatComponentDrawingBackgroundMixin.java` — ChatComponentDrawingBackgroundMixin
- `src/main/java/lightning/mixins/ChatComponentDrawingFocusedMixin.java` — ChatComponentDrawingFocusedMixin
- `src/main/java/lightning/mixins/ChatHudLineMixin.java` — ChatHudLineMixin
- `src/main/java/lightning/mixins/ChatHudLineVisibleMixin.java` — ChatHudLineVisibleMixin
- `src/main/java/lightning/mixins/ChatHudMixin.java` — ChatHudMixin
- `src/main/java/lightning/mixins/ChatScreenMixin.java` — ChatScreenMixin
- `src/main/java/lightning/mixins/ClientConnectionMixin.java` — ClientConnectionMixin
- `src/main/java/lightning/mixins/ClientExplosionTrackerMixin.java` — ClientExplosionTrackerMixin
- `src/main/java/lightning/mixins/ClientPlayNetworkHandlerMixin.java` — ClientPlayNetworkHandlerMixin
- `src/main/java/lightning/mixins/ClientPlayerEntityMixin.java` — ClientPlayerEntityMixin
- `src/main/java/lightning/mixins/ClientPlayerInteractionManagerMixin.java` — ClientPlayerInteractionManagerMixin
- `src/main/java/lightning/mixins/ClientWorldMixin.java` — ClientWorldMixin
- `src/main/java/lightning/mixins/CobwebBlockMixin.java` — CobwebBlockMixin
- `src/main/java/lightning/mixins/CommandSuggestionsMixin.java` — CommandSuggestionsMixin
- `src/main/java/lightning/mixins/ConnectScreenMixin.java` — ConnectScreenMixin
- `src/main/java/lightning/mixins/ConnectionSafeReconfigureMixin.java` — ConnectionSafeReconfigureMixin
- `src/main/java/lightning/mixins/CrystalSizeMixin.java` — CrystalSizeMixin
- `src/main/java/lightning/mixins/DarknessFogEnvironmentMixin.java` — DarknessFogEnvironmentMixin
- `src/main/java/lightning/mixins/DisconnectedScreenMixin.java` — DisconnectedScreenMixin
- `src/main/java/lightning/mixins/DiscordConnectionMixin.java` — DiscordConnectionMixin
- `src/main/java/lightning/mixins/DownloadingTerrainScreenMixin.java` — DownloadingTerrainScreenMixin
- `src/main/java/lightning/mixins/EntityMixin.java` — EntityMixin
- `src/main/java/lightning/mixins/EntityRenderDispatcherMixin.java` — EntityRenderDispatcherMixin
- `src/main/java/lightning/mixins/EntityRenderStateMixin.java` — EntityRenderStateMixin
- `src/main/java/lightning/mixins/EntityRendererMixin.java` — EntityRendererMixin
- `src/main/java/lightning/mixins/FeatureRenderDispatcherMixin.java` — FeatureRenderDispatcherMixin
- `src/main/java/lightning/mixins/FireworkRocketEntityMixin.java` — FireworkRocketEntityMixin
- `src/main/java/lightning/mixins/FishingBobberEntityMixin.java` — FishingBobberEntityMixin
- `src/main/java/lightning/mixins/FontMixin.java` — FontMixin
- `src/main/java/lightning/mixins/FramerateLimitTrackerMixin.java` — FramerateLimitTrackerMixin
- `src/main/java/lightning/mixins/FreecamV1CameraMixin.java` — FreecamV1CameraMixin
- `src/main/java/lightning/mixins/FreecamV1KeyboardInputMixin.java` — FreecamV1KeyboardInputMixin
- `src/main/java/lightning/mixins/FreecamV1MouseMixin.java` — FreecamV1MouseMixin
- `src/main/java/lightning/mixins/GameMenuScreenMixin.java` — GameMenuScreenMixin
- `src/main/java/lightning/mixins/GameRendererMixin.java` — GameRendererMixin
- `src/main/java/lightning/mixins/GlDebugMixin.java` — GlDebugMixin
- `src/main/java/lightning/mixins/GlyphMixin.java` — GlyphMixin
- `src/main/java/lightning/mixins/GuiRenderStateMixin.java` — GuiRenderStateMixin
- `src/main/java/lightning/mixins/GuiRendererMixin.java` — GuiRendererMixin
- `src/main/java/lightning/mixins/HandledScreenMixin.java` — HandledScreenMixin
- `src/main/java/lightning/mixins/HudHeartTypeMixin.java` — HudHeartTypeMixin
- `src/main/java/lightning/mixins/HudMixin.java` — HudMixin
- `src/main/java/lightning/mixins/HumanoidMobRendererMixin.java` — HumanoidMobRendererMixin
- `src/main/java/lightning/mixins/InGameHudMixin.java` — InGameHudMixin
- `src/main/java/lightning/mixins/ItemEntityRendererMixin.java` — ItemEntityRendererMixin
- `src/main/java/lightning/mixins/ItemFeatureRendererMixin.java` — ItemFeatureRendererMixin
- `src/main/java/lightning/mixins/ItemInHandRendererMixin.java` — ItemInHandRendererMixin
- `src/main/java/lightning/mixins/JoinMultiplayerScreenMixin.java` — JoinMultiplayerScreenMixin
- `src/main/java/lightning/mixins/KeyboardInputMixin.java` — KeyboardInputMixin
- `src/main/java/lightning/mixins/KeyboardMixin.java` — KeyboardMixin
- `src/main/java/lightning/mixins/LevelExtractorMixin.java` — LevelExtractorMixin
- `src/main/java/lightning/mixins/LevelRendererMixin.java` — LevelRendererMixin
- `src/main/java/lightning/mixins/LightmapTextureManagerMixin.java` — LightmapTextureManagerMixin
- `src/main/java/lightning/mixins/LimbAnimatorMixin.java` — LimbAnimatorMixin
- `src/main/java/lightning/mixins/LivingEntityMixin.java` — LivingEntityMixin
- `src/main/java/lightning/mixins/LivingEntityRendererMixin.java` — LivingEntityRendererMixin
- `src/main/java/lightning/mixins/LoadingOverlayMixin.java` — LoadingOverlayMixin
- `src/main/java/lightning/mixins/LocalPlayerMixin.java` — LocalPlayerMixin
- `src/main/java/lightning/mixins/MinecraftClientMixin.java` — MinecraftClientMixin
- `src/main/java/lightning/mixins/ModelFeatureRendererMixin.java` — ModelFeatureRendererMixin
- `src/main/java/lightning/mixins/ModelMixin.java` — ModelMixin
- `src/main/java/lightning/mixins/MouseMixin.java` — MouseMixin
- `src/main/java/lightning/mixins/MultiPackResourceManagerMixin.java` — MultiPackResourceManagerMixin
- `src/main/java/lightning/mixins/MultiPlayerGameModeMixin.java` — MultiPlayerGameModeMixin
- `src/main/java/lightning/mixins/NetworkStateTransitionHandlerMixin.java` — NetworkStateTransitionHandlerMixin
- `src/main/java/lightning/mixins/OptionsMixin.java` — OptionsMixin
- `src/main/java/lightning/mixins/ParticleManagerMixin.java` — ParticleManagerMixin
- `src/main/java/lightning/mixins/PigMixin.java` — PigMixin
- `src/main/java/lightning/mixins/PlayerEntityMixin.java` — PlayerEntityMixin
- `src/main/java/lightning/mixins/PlayerListEntryMixin.java` — PlayerListEntryMixin
- `src/main/java/lightning/mixins/PlayerListHudMixin.java` — PlayerListHudMixin
- `src/main/java/lightning/mixins/ProjectionMixin.java` — ProjectionMixin
- `src/main/java/lightning/mixins/PropertiesMixin.java` — PropertiesMixin
- `src/main/java/lightning/mixins/RenderPassMixin.java` — RenderPassMixin
- `src/main/java/lightning/mixins/RenderTickCounterDynamicMixin.java` — RenderTickCounterDynamicMixin
- `src/main/java/lightning/mixins/ScreenEffectRendererMixin.java` — ScreenEffectRendererMixin
- `src/main/java/lightning/mixins/ScreenMixin.java` — ScreenMixin
- `src/main/java/lightning/mixins/ScreenshotMixin.java` — ScreenshotMixin
- `src/main/java/lightning/mixins/ServerNameResolverMixin.java` — ServerNameResolverMixin
- `src/main/java/lightning/mixins/SkyRendererMixin.java` — SkyRendererMixin
- `src/main/java/lightning/mixins/SlimeBlockMixin.java` — SlimeBlockMixin
- `src/main/java/lightning/mixins/StriderMixin.java` — StriderMixin
- `src/main/java/lightning/mixins/TextVisitFactoryMixin.java` — TextVisitFactoryMixin
- `src/main/java/lightning/mixins/TitleScreenMixin.java` — TitleScreenMixin
- `src/main/java/lightning/mixins/ToastManagerMixin.java` — ToastManagerMixin
- `src/main/java/lightning/mixins/WeatherMixin.java` — WeatherMixin
- `src/main/java/lightning/mixins/WorldRendererMixin.java` — WorldRendererMixin
### `lightning.mixins.accessors` — 35 files
- `src/main/java/lightning/mixins/accessors/AbstractContainerScreenAccessor.java` — AbstractContainerScreenAccessor
- `src/main/java/lightning/mixins/accessors/AbstractTextureAccessor.java` — AbstractTextureAccessor
- `src/main/java/lightning/mixins/accessors/ChatHudAccessor.java` — ChatHudAccessor
- `src/main/java/lightning/mixins/accessors/ClientInputAccessor.java` — ClientInputAccessor
- `src/main/java/lightning/mixins/accessors/ClientPlayerEntityAccessor.java` — ClientPlayerEntityAccessor
- `src/main/java/lightning/mixins/accessors/ClientPlayerInteractionManagerAccessor.java` — ClientPlayerInteractionManagerAccessor
- `src/main/java/lightning/mixins/accessors/ClientWorldAccessor.java` — ClientWorldAccessor
- `src/main/java/lightning/mixins/accessors/ConnectionAccessor.java` — ConnectionAccessor
- `src/main/java/lightning/mixins/accessors/CreativeInventoryScreenAccessor.java` — CreativeInventoryScreenAccessor
- `src/main/java/lightning/mixins/accessors/CustomPayloadC2SPacketAccessor.java` — CustomPayloadC2SPacketAccessor
- `src/main/java/lightning/mixins/accessors/DisconnectedScreenAccessor.java` — DisconnectedScreenAccessor
- `src/main/java/lightning/mixins/accessors/EntityAccessor.java` — EntityAccessor
- `src/main/java/lightning/mixins/accessors/EntityFlagAccessor.java` — EntityFlagAccessor
- `src/main/java/lightning/mixins/accessors/GameRendererAccessor.java` — GameRendererAccessor
- `src/main/java/lightning/mixins/accessors/GpuDeviceAccessor.java` — GpuDeviceAccessor
- `src/main/java/lightning/mixins/accessors/GuiGraphicsExtractorAccessor.java` — GuiGraphicsExtractorAccessor
- `src/main/java/lightning/mixins/accessors/GuiTextRenderStateAccessor.java` — GuiTextRenderStateAccessor
- `src/main/java/lightning/mixins/accessors/ItemStackRenderStateAccessor.java` — ItemStackRenderStateAccessor
- `src/main/java/lightning/mixins/accessors/KeyboardHandlerAccessor.java` — KeyboardHandlerAccessor
- `src/main/java/lightning/mixins/accessors/LayerRenderStateAccessor.java` — LayerRenderStateAccessor
- `src/main/java/lightning/mixins/accessors/LevelRendererAccessor.java` — LevelRendererAccessor
- `src/main/java/lightning/mixins/accessors/LimbAnimatorAccessor.java` — LimbAnimatorAccessor
- `src/main/java/lightning/mixins/accessors/MinecraftClientAccessor.java` — MinecraftClientAccessor
- `src/main/java/lightning/mixins/accessors/MouseAccessor.java` — MouseAccessor
- `src/main/java/lightning/mixins/accessors/NativeImageAccessor.java` — NativeImageAccessor
- `src/main/java/lightning/mixins/accessors/PlayerListS2CPacketAccessor.java` — PlayerListS2CPacketAccessor
- `src/main/java/lightning/mixins/accessors/PlayerMoveC2SPacketAccessor.java` — PlayerMoveC2SPacketAccessor
- `src/main/java/lightning/mixins/accessors/PlayerPositionAccessor.java` — PlayerPositionAccessor
- `src/main/java/lightning/mixins/accessors/PostEffectProcessorAccessor.java` — PostEffectProcessorAccessor
- `src/main/java/lightning/mixins/accessors/PostPassAccessor.java` — PostPassAccessor
- `src/main/java/lightning/mixins/accessors/RenderPipelinesAccessor.java` — RenderPipelinesAccessor
- `src/main/java/lightning/mixins/accessors/ShulkerBoxProgressAccessor.java` — ShulkerBoxProgressAccessor
- `src/main/java/lightning/mixins/accessors/StyleAccessor.java` — StyleAccessor
- `src/main/java/lightning/mixins/accessors/TextColorAccessor.java` — TextColorAccessor
- `src/main/java/lightning/mixins/accessors/Vec3dAccessor.java` — Vec3dAccessor
### `lightning.modules` — 3 files
- `src/main/java/lightning/modules/Module.java` — Module, Category
- `src/main/java/lightning/modules/ModuleManager.java` — ModuleManager
- `src/main/java/lightning/modules/RegisterModule.java` — RegisterModule
### `lightning.modules.api` — 14 files
- `src/main/java/lightning/modules/api/IAmbienceModule.java` — IAmbienceModule
- `src/main/java/lightning/modules/api/IAutoWalkModule.java` — IAutoWalkModule
- `src/main/java/lightning/modules/api/IFOVModifierModule.java` — IFOVModifierModule
- `src/main/java/lightning/modules/api/IFastClimbModule.java` — IFastClimbModule
- `src/main/java/lightning/modules/api/IFreecamModule.java` — IFreecamModule
- `src/main/java/lightning/modules/api/IFullBrightModule.java` — IFullBrightModule
- `src/main/java/lightning/modules/api/IHoleSnapModule.java` — IHoleSnapModule
- `src/main/java/lightning/modules/api/IMotionCameraModule.java` — IMotionCameraModule
- `src/main/java/lightning/modules/api/INoJumpDelayModule.java` — INoJumpDelayModule
- `src/main/java/lightning/modules/api/IPatchModule.java` — IPatchModule
- `src/main/java/lightning/modules/api/IReachModule.java` — IReachModule
- `src/main/java/lightning/modules/api/ISpeedModule.java` — ISpeedModule
- `src/main/java/lightning/modules/api/ISprintModule.java` — ISprintModule
- `src/main/java/lightning/modules/api/IViewClipModule.java` — IViewClipModule
### `lightning.modules.impl.combat` — 36 files
- `src/main/java/lightning/modules/impl/combat/AntiPhaseModule.java` — AntiPhaseModule — module `AntiPhase` [COMBAT]
- `src/main/java/lightning/modules/impl/combat/AutoArmorModule.java` — AutoArmorModule — module `AutoArmor` [COMBAT]
- `src/main/java/lightning/modules/impl/combat/AutoBowReleaseModule.java` — AutoBowReleaseModule — module `AutoBowRelease` [COMBAT]
- `src/main/java/lightning/modules/impl/combat/AutoCrystalModule.java` — AutoCrystalModule, PlaceTarget — module `AutoCrystal` [COMBAT]
- `src/main/java/lightning/modules/impl/combat/AutoLogModule.java` — AutoLogModule — module `AutoLog` [COMBAT]
- `src/main/java/lightning/modules/impl/combat/AutoMaceModule.java` — AutoMaceModule — module `AutoMace` [COMBAT]
- `src/main/java/lightning/modules/impl/combat/AutoMineModule.java` — AutoMineModule, TerrainPair — module `AutoMine` [COMBAT]
- `src/main/java/lightning/modules/impl/combat/AutoPotModule.java` — AutoPotModule — module `AutoPot` [COMBAT]
- `src/main/java/lightning/modules/impl/combat/AutoTotemModule.java` — AutoTotemModule — module `AutoTotem` [COMBAT]
- `src/main/java/lightning/modules/impl/combat/AutoTrapModule.java` — AutoTrapModule, Target — module `AutoTrap` [COMBAT]
- `src/main/java/lightning/modules/impl/combat/AutoWebModule.java` — AutoWebModule — module `AutoWeb` [COMBAT]
- `src/main/java/lightning/modules/impl/combat/BedAuraModule.java` — BedAuraModule, PlacementCandidate, ExistingBed, JointPlacement — module `BedAura` [COMBAT]
- `src/main/java/lightning/modules/impl/combat/BlockerModule.java` — BlockerModule, Mine, MineType, Position — module `Blocker` [COMBAT]
- `src/main/java/lightning/modules/impl/combat/CombatPlace.java` — CombatPlace — module `CombatPlace` [COMBAT]
- `src/main/java/lightning/modules/impl/combat/CriticalsModule.java` — CriticalsModule — module `Criticals` [COMBAT]
- `src/main/java/lightning/modules/impl/combat/CrystalPlacementHelper.java` — CrystalPlacementHelper, PlacementResult
- `src/main/java/lightning/modules/impl/combat/FeetTrapModule.java` — FeetTrapModule, BreakState, BreakTask
- `src/main/java/lightning/modules/impl/combat/FightLogModule.java` — FightLogModule
- `src/main/java/lightning/modules/impl/combat/HoleFillModule.java` — HoleFillModule, Target — module `HoleFill` [COMBAT]
- `src/main/java/lightning/modules/impl/combat/KillAuraModule.java` — KillAuraModule — module `KillAura` [COMBAT]
- `src/main/java/lightning/modules/impl/combat/KillSayModule.java` — KillSayModule — module `KillSay` [COMBAT]
- `src/main/java/lightning/modules/impl/combat/MaceSpoofModule.java` — MaceSpoofModule — module `MaceSpoof` [COMBAT]
- `src/main/java/lightning/modules/impl/combat/MainhandModule.java` — MainhandModule, PopCandidate — module `KingMCTotem` [COMBAT]
- `src/main/java/lightning/modules/impl/combat/MainhandSlotGuard.java` — MainhandSlotGuard
- `src/main/java/lightning/modules/impl/combat/ObsidianFarmerModule.java` — ObsidianFarmerModule, Phase — module `ObsidianFarmer` [COMBAT]
- `src/main/java/lightning/modules/impl/combat/OpponentScaffold.java` — OpponentScaffold, Target — module `OpponentScaffold` [COMBAT]
- `src/main/java/lightning/modules/impl/combat/PearlCatcher.java` — PearlCatcher — module `PearlCatcher` [COMBAT]
- `src/main/java/lightning/modules/impl/combat/PearlChaseModule.java` — PearlChaseModule, PendingThrow, TrajectorySolution, SimulationResult — module `PearlChase` [COMBAT]
- `src/main/java/lightning/modules/impl/combat/PistonCrystalModule.java` — PistonCrystalModule — module `PistonCrystal` [COMBAT]
- `src/main/java/lightning/modules/impl/combat/PistonKickModule.java` — PistonKickModule, LeverCandidate
- `src/main/java/lightning/modules/impl/combat/SelfBowModule.java` — SelfBowModule — module `SelfBow` [COMBAT]
- `src/main/java/lightning/modules/impl/combat/SelfFillModule.java` — SelfFillModule — module `SelfFill` [COMBAT]
- `src/main/java/lightning/modules/impl/combat/SelfTrapModule.java` — SelfTrapModule — module `SelfTrap` [COMBAT]
- `src/main/java/lightning/modules/impl/combat/SpearKillModule.java` — SpearKillModule — module `SpearKill` [COMBAT]
- `src/main/java/lightning/modules/impl/combat/SuicideModule.java` — SuicideModule — module `Suicide` [COMBAT]
- `src/main/java/lightning/modules/impl/combat/SurroundModule.java` — SurroundModule, MineData — module `Surround` [COMBAT]
### `lightning.modules.impl.core` — 18 files
- `src/main/java/lightning/modules/impl/core/CapesModule.java` — CapesModule — module `Capes` [CORE]
- `src/main/java/lightning/modules/impl/core/ClickGuiModule.java` — ClickGuiModule — module `ClickGui` [CORE]
- `src/main/java/lightning/modules/impl/core/ColorModule.java` — ColorModule — module `Color` [CORE]
- `src/main/java/lightning/modules/impl/core/CommandsModule.java` — CommandsModule — module `Commands` [CORE]
- `src/main/java/lightning/modules/impl/core/FontModule.java` — FontModule — module `Font` [CORE]
- `src/main/java/lightning/modules/impl/core/FriendModule.java` — FriendModule — module `Friend` [CORE]
- `src/main/java/lightning/modules/impl/core/HUDEditorModule.java` — HUDEditorModule — module `HUDEditor` [CORE]
- `src/main/java/lightning/modules/impl/core/HUDModule.java` — HUDModule, SmoothCounter, ModuleEntry, PlayerEntry, PotionEntry — module `HUD` [CORE]
- `src/main/java/lightning/modules/impl/core/HudListStyle.java` — HudListStyle
- `src/main/java/lightning/modules/impl/core/IRCModule.java` — IRCModule, IrcWebSocketListener — module `IRC` [CORE]
- `src/main/java/lightning/modules/impl/core/IgnoreNakedModule.java` — IgnoreNakedModule — module `IgnoreNaked` [CORE]
- `src/main/java/lightning/modules/impl/core/MenuModule.java` — MenuModule — module `Menu` [CORE]
- `src/main/java/lightning/modules/impl/core/NoMiddleClickModule.java` — NoMiddleClickModule — module `NoMiddleClick` [CORE]
- `src/main/java/lightning/modules/impl/core/PatchModule.java` — PatchModule — module `Patch` [CORE]
- `src/main/java/lightning/modules/impl/core/PingBypassModule.java` — PingBypassModule, PendingPayload — module `PingBypass` [CORE]
- `src/main/java/lightning/modules/impl/core/RPCModule.java` — RPCModule — module `RPC` [CORE]
- `src/main/java/lightning/modules/impl/core/RendersModule.java` — RendersModule — module `Renders` [CORE]
- `src/main/java/lightning/modules/impl/core/RotationsModule.java` — RotationsModule — module `Rotations` [CORE]
### `lightning.modules.impl.miscellaneous` — 25 files
- `src/main/java/lightning/modules/impl/miscellaneous/AnnouncerModule.java` — AnnouncerModule — module `Announcer` [MISCELLANEOUS]
- `src/main/java/lightning/modules/impl/miscellaneous/AutoEscapeModule.java` — AutoEscapeModule — module `AutoEscape` [MISCELLANEOUS]
- `src/main/java/lightning/modules/impl/miscellaneous/AutoLoginModule.java` — AutoLoginModule — module `AutoLogin` [MISCELLANEOUS]
- `src/main/java/lightning/modules/impl/miscellaneous/AutoReconnectModule.java` — AutoReconnectModule — module `AutoReconnect` [MISCELLANEOUS]
- `src/main/java/lightning/modules/impl/miscellaneous/AutoRespawnModule.java` — AutoRespawnModule — module `AutoRespawn` [MISCELLANEOUS]
- `src/main/java/lightning/modules/impl/miscellaneous/BetterChatModule.java` — BetterChatModule — module `BetterChat` [MISCELLANEOUS]
- `src/main/java/lightning/modules/impl/miscellaneous/EURoboticsModule.java` — EURoboticsModule, Client, Server
- `src/main/java/lightning/modules/impl/miscellaneous/ExtraTabModule.java` — ExtraTabModule — module `ExtraTab` [MISCELLANEOUS]
- `src/main/java/lightning/modules/impl/miscellaneous/FOVModifierModule.java` — FOVModifierModule — module `FOVModifier` [MISCELLANEOUS]
- `src/main/java/lightning/modules/impl/miscellaneous/FakePlayerModule.java` — FakePlayerModule, RecordState, RecordFrame — module `FakePlayer` [MISCELLANEOUS]
- `src/main/java/lightning/modules/impl/miscellaneous/FastLatencyModule.java` — FastLatencyModule — module `FastLatency` [MISCELLANEOUS]
- `src/main/java/lightning/modules/impl/miscellaneous/FightLogModule.java` — FightLogModule, Listener, Entry — module `FightLog` [MISCELLANEOUS]
- `src/main/java/lightning/modules/impl/miscellaneous/HandshakeModule.java` — HandshakeModule — module `Handshake` [MISCELLANEOUS]
- `src/main/java/lightning/modules/impl/miscellaneous/LagNotifyModule.java` — LagNotifyModule — module `LagNotify` [MISCELLANEOUS]
- `src/main/java/lightning/modules/impl/miscellaneous/MouseFixModule.java` — MouseFixModule — module `MouseFix` [MISCELLANEOUS]
- `src/main/java/lightning/modules/impl/miscellaneous/NoPacketKickModule.java` — NoPacketKickModule — module `NoPacketKick` [MISCELLANEOUS]
- `src/main/java/lightning/modules/impl/miscellaneous/NoSoundLagModule.java` — NoSoundLagModule — module `NoSoundLag` [MISCELLANEOUS]
- `src/main/java/lightning/modules/impl/miscellaneous/NotificationsModule.java` — NotificationsModule — module `Notifications` [MISCELLANEOUS]
- `src/main/java/lightning/modules/impl/miscellaneous/ScaffoldModule.java` — ScaffoldModule — module `Scaffold` [MISCELLANEOUS]
- `src/main/java/lightning/modules/impl/miscellaneous/ScreenshotModule.java` — ScreenshotModule — module `Screenshot` [MISCELLANEOUS]
- `src/main/java/lightning/modules/impl/miscellaneous/ShulkerInfoModule.java` — ShulkerInfoModule — module `ShulkerInfo` [MISCELLANEOUS]
- `src/main/java/lightning/modules/impl/miscellaneous/SoundsModule.java` — SoundsModule — module `Sounds` [MISCELLANEOUS]
- `src/main/java/lightning/modules/impl/miscellaneous/SpammerModule.java` — SpammerModule — module `Spammer` [MISCELLANEOUS]
- `src/main/java/lightning/modules/impl/miscellaneous/TableTrollModule.java` — TableTrollModule
- `src/main/java/lightning/modules/impl/miscellaneous/WelcomerModule.java` — WelcomerModule — module `Welcomer` [MISCELLANEOUS]
### `lightning.modules.impl.movement` — 26 files
- `src/main/java/lightning/modules/impl/movement/AirStuckModule.java` — AirStuckModule — module `AirStuck` [MOVEMENT]
- `src/main/java/lightning/modules/impl/movement/Anchor.java` — Anchor — module `Anchor` [MOVEMENT]
- `src/main/java/lightning/modules/impl/movement/AntiVoidModule.java` — AntiVoidModule — module `AntiVoid` [MOVEMENT]
- `src/main/java/lightning/modules/impl/movement/ArrowControlsModule.java` — ArrowControlsModule — module `ArrowControls` [MOVEMENT]
- `src/main/java/lightning/modules/impl/movement/AutoWalkModule.java` — AutoWalkModule — module `AutoWalk` [MOVEMENT]
- `src/main/java/lightning/modules/impl/movement/ElytraBounceDebugModule.java` — ElytraBounceDebugModule — module `BounceDebug` [MOVEMENT]
- `src/main/java/lightning/modules/impl/movement/ElytraFlyModule.java` — ElytraFlyModule — module `ElytraFly` [MOVEMENT]
- `src/main/java/lightning/modules/impl/movement/EntityControlModule.java` — EntityControlModule — module `EntityControl` [MOVEMENT]
- `src/main/java/lightning/modules/impl/movement/FakeLagModule.java` — FakeLagModule — module `FakeLag` [MOVEMENT]
- `src/main/java/lightning/modules/impl/movement/FastClimbModule.java` — FastClimbModule — module `FastClimb` [MOVEMENT]
- `src/main/java/lightning/modules/impl/movement/FastSwimModule.java` — FastSwimModule — module `FastSwim` [MOVEMENT]
- `src/main/java/lightning/modules/impl/movement/FastWebModule.java` — FastWebModule — module `FastWeb` [MOVEMENT]
- `src/main/java/lightning/modules/impl/movement/HighJumpModule.java` — HighJumpModule — module `HighJump` [MOVEMENT]
- `src/main/java/lightning/modules/impl/movement/HitboxDesyncModule.java` — HitboxDesyncModule — module `HitboxDesync` [MOVEMENT]
- `src/main/java/lightning/modules/impl/movement/HoleSnapModule.java` — HoleSnapModule — module `HoleSnap` [MOVEMENT]
- `src/main/java/lightning/modules/impl/movement/InventoryControlModule.java` — InventoryControlModule — module `InventoryControl` [MOVEMENT]
- `src/main/java/lightning/modules/impl/movement/NoFallModule.java` — NoFallModule — module `NoFall` [MOVEMENT]
- `src/main/java/lightning/modules/impl/movement/NoJumpDelayModule.java` — NoJumpDelayModule — module `NoJumpDelay` [MOVEMENT]
- `src/main/java/lightning/modules/impl/movement/NoSlowModule.java` — NoSlowModule — module `NoSlow` [MOVEMENT]
- `src/main/java/lightning/modules/impl/movement/PhaseModule.java` — PhaseModule — module `Phase` [MOVEMENT]
- `src/main/java/lightning/modules/impl/movement/ReverseStepModule.java` — ReverseStepModule — module `ReverseStep` [MOVEMENT]
- `src/main/java/lightning/modules/impl/movement/SpeedModule.java` — SpeedModule — module `Speed` [MOVEMENT]
- `src/main/java/lightning/modules/impl/movement/SprintModule.java` — SprintModule — module `Sprint` [MOVEMENT]
- `src/main/java/lightning/modules/impl/movement/StepModule.java` — StepModule — module `Step` [MOVEMENT]
- `src/main/java/lightning/modules/impl/movement/TickShiftModule.java` — TickShiftModule — module `TickShift` [MOVEMENT]
- `src/main/java/lightning/modules/impl/movement/VelocityModule.java` — VelocityModule — module `Velocity` [MOVEMENT]
### `lightning.modules.impl.player` — 26 files
- `src/main/java/lightning/modules/impl/player/AirPlaceModule.java` — AirPlaceModule — module `AirPlace` [PLAYER]
- `src/main/java/lightning/modules/impl/player/AntiHungerModule.java` — AntiHungerModule — module `AntiHunger` [PLAYER]
- `src/main/java/lightning/modules/impl/player/AutoShopModule.java` — AutoShopModule, State, PurchaseOrder, AutoControl, ResponseReason, ShopMode, OrderOrigin, ScreenDecision, AutoPhase — module `AutoShop` [PLAYER]
- `src/main/java/lightning/modules/impl/player/AutoShopSync.java` — AutoShopSync
- `src/main/java/lightning/modules/impl/player/ChestStealerModule.java` — ChestStealerModule, Task — module `ChestStealer` [PLAYER]
- `src/main/java/lightning/modules/impl/player/ChorusControlModule.java` — ChorusControlModule
- `src/main/java/lightning/modules/impl/player/FastPlaceModule.java` — FastPlaceModule — module `FastPlace` [PLAYER]
- `src/main/java/lightning/modules/impl/player/InventoryCleanerModule.java` — InventoryCleanerModule — module `InventoryCleaner` [PLAYER]
- `src/main/java/lightning/modules/impl/player/InventorySorterModule.java` — InventorySorterModule — module `InventorySorter` [PLAYER]
- `src/main/java/lightning/modules/impl/player/KeyActionModule.java` — KeyActionModule — module `KeyAction` [PLAYER]
- `src/main/java/lightning/modules/impl/player/MultiStackXPModule.java` — MultiStackXPModule
- `src/main/java/lightning/modules/impl/player/MultiTaskModule.java` — MultiTaskModule — module `MultiTask` [PLAYER]
- `src/main/java/lightning/modules/impl/player/NoBreakDelayModule.java` — NoBreakDelayModule — module `NoBreakDelay` [PLAYER]
- `src/main/java/lightning/modules/impl/player/NoEntityTraceModule.java` — NoEntityTraceModule — module `NoEntityTrace` [PLAYER]
- `src/main/java/lightning/modules/impl/player/NoInteractModule.java` — NoInteractModule — module `NoInteract` [PLAYER]
- `src/main/java/lightning/modules/impl/player/NoRotateModule.java` — NoRotateModule — module `NoRotate` [PLAYER]
- `src/main/java/lightning/modules/impl/player/NoSpamKeyBindModule.java` — NoSpamKeyBindModule — module `NoSpamKeyBind` [PLAYER]
- `src/main/java/lightning/modules/impl/player/ReachModule.java` — ReachModule — module `Reach` [PLAYER]
- `src/main/java/lightning/modules/impl/player/RekitModule.java` — RekitModule, AutoState, KitItem, PickaxePref, ArmorPref — module `Rekit` [PLAYER]
- `src/main/java/lightning/modules/impl/player/ReplenishModule.java` — ReplenishModule — module `Replenish` [PLAYER]
- `src/main/java/lightning/modules/impl/player/RotationLockModule.java` — RotationLockModule — module `RotationLock` [PLAYER]
- `src/main/java/lightning/modules/impl/player/SpeedMineModule.java` — SpeedMineModule, Action, Secondary, Target, Position — module `SpeedMine` [PLAYER]
- `src/main/java/lightning/modules/impl/player/SwingModule.java` — SwingModule — module `Swing` [PLAYER]
- `src/main/java/lightning/modules/impl/player/ThrowItemModule.java` — ThrowItemModule — module `ThrowItem` [PLAYER]
- `src/main/java/lightning/modules/impl/player/TimerModule.java` — TimerModule — module `Timer` [PLAYER]
- `src/main/java/lightning/modules/impl/player/XCarryModule.java` — XCarryModule — module `XCarry` [PLAYER]
### `lightning.modules.impl.visuals` — 34 files
- `src/main/java/lightning/modules/impl/visuals/AmbienceModule.java` — AmbienceModule — module `Ambience` [VISUALS]
- `src/main/java/lightning/modules/impl/visuals/ArrowTracersModule.java` — ArrowTracersModule — module `ArrowTracers` [VISUALS]
- `src/main/java/lightning/modules/impl/visuals/AspectRatioModule.java` — AspectRatioModule — module `AspectRatio` [VISUALS]
- `src/main/java/lightning/modules/impl/visuals/AtmosphereModule.java` — AtmosphereModule — module `Atmosphere` [VISUALS]
- `src/main/java/lightning/modules/impl/visuals/BlockHighlightModule.java` — BlockHighlightModule — module `BlockHighlight` [VISUALS]
- `src/main/java/lightning/modules/impl/visuals/BreakHighlightModule.java` — BreakHighlightModule, Mine — module `BreakHighlight` [VISUALS]
- `src/main/java/lightning/modules/impl/visuals/ChamsModule.java` — ChamsModule — module `Chams` [VISUALS]
- `src/main/java/lightning/modules/impl/visuals/ChestScanModule.java` — ChestScanModule — module `ChestScan` [VISUALS]
- `src/main/java/lightning/modules/impl/visuals/CrystalPlacementFXModule.java` — CrystalPlacementFXModule, Burst, Pending — module `CrystalPlacementFX` [VISUALS]
- `src/main/java/lightning/modules/impl/visuals/CrystalSplashModule.java` — CrystalSplashModule, Splash — module `CrystalSplash` [VISUALS]
- `src/main/java/lightning/modules/impl/visuals/CrystalWingsModule.java` — CrystalWingsModule, Pending — module `CrystalWings` [VISUALS]
- `src/main/java/lightning/modules/impl/visuals/DeathEffectsModule.java` — DeathEffectsModule — module `DeathEffects` [VISUALS]
- `src/main/java/lightning/modules/impl/visuals/ESPModule.java` — ESPModule, FabricChunkEventsHelper — module `ESP` [VISUALS]
- `src/main/java/lightning/modules/impl/visuals/FreecamModule.java` — FreecamModule — module `Freecam` [VISUALS]
- `src/main/java/lightning/modules/impl/visuals/FreecamV1Module.java` — FreecamV1Module — module `Freeze` [VISUALS]
- `src/main/java/lightning/modules/impl/visuals/FullBrightModule.java` — FullBrightModule — module `FullBright` [VISUALS]
- `src/main/java/lightning/modules/impl/visuals/HoleESPModule.java` — HoleESPModule — module `HoleESP` [VISUALS]
- `src/main/java/lightning/modules/impl/visuals/IconsModule.java` — IconsModule, Icon, Type — module `Icons` [VISUALS]
- `src/main/java/lightning/modules/impl/visuals/LogoutSpotModule.java` — LogoutSpotModule, TrackedPlayer, Spot — module `LogoutSpot` [VISUALS]
- `src/main/java/lightning/modules/impl/visuals/MotionCameraModule.java` — MotionCameraModule — module `MotionCamera` [VISUALS]
- `src/main/java/lightning/modules/impl/visuals/NameTagsModule.java` — NameTagsModule — module `NameTags` [VISUALS]
- `src/main/java/lightning/modules/impl/visuals/NoRenderModule.java` — NoRenderModule — module `NoRender` [VISUALS]
- `src/main/java/lightning/modules/impl/visuals/ParticlesModule.java` — ParticlesModule — module `Particles` [VISUALS]
- `src/main/java/lightning/modules/impl/visuals/PhaseESPModule.java` — PhaseESPModule, PhaseType, PhaseBlock — module `PhaseESP` [VISUALS]
- `src/main/java/lightning/modules/impl/visuals/PopChamsModule.java` — PopChamsModule — module `PopChams` [VISUALS]
- `src/main/java/lightning/modules/impl/visuals/ShadersModule.java` — ShadersModule — module `Shaders` [VISUALS]
- `src/main/java/lightning/modules/impl/visuals/StashFinderModule.java` — StashFinderModule, FabricChunkEventsHelper — module `StashFinder` [VISUALS]
- `src/main/java/lightning/modules/impl/visuals/TextESPModule.java` — TextESPModule, Chorus — module `TextESP` [VISUALS]
- `src/main/java/lightning/modules/impl/visuals/TracersModule.java` — TracersModule — module `Tracers` [VISUALS]
- `src/main/java/lightning/modules/impl/visuals/TrailsModule.java` — TrailsModule, TrailPoint — module `Trails` [VISUALS]
- `src/main/java/lightning/modules/impl/visuals/TrajectoriesModule.java` — TrajectoriesModule — module `Trajectories` [VISUALS]
- `src/main/java/lightning/modules/impl/visuals/ViewClipModule.java` — ViewClipModule — module `ViewClip` [VISUALS]
- `src/main/java/lightning/modules/impl/visuals/ViewModelModule.java` — ViewModelModule — module `ViewModel` [VISUALS]
- `src/main/java/lightning/modules/impl/visuals/VoidESPModule.java` — VoidESPModule — module `VoidESP` [VISUALS]
### `lightning.modules.impl.visuals.chestscan` — 2 files
- `src/main/java/lightning/modules/impl/visuals/chestscan/ChestScanChain.java` — ChestScanChain
- `src/main/java/lightning/modules/impl/visuals/chestscan/ChestScanStore.java` — ChestScanStore, Entry, ChestStatus
### `lightning.modules.impl.visuals.stashfinder` — 3 files
- `src/main/java/lightning/modules/impl/visuals/stashfinder/StashFinderStore.java` — StashFinderStore, PersistentData, StashData
- `src/main/java/lightning/modules/impl/visuals/stashfinder/StashWebhook.java` — StashWebhook
- `src/main/java/lightning/modules/impl/visuals/stashfinder/StructureSignature.java` — StructureSignature, Sig
### `lightning.pingbypass` — 3 files
- `src/main/java/lightning/pingbypass/PingBypassConfig.java` — PingBypassConfig
- `src/main/java/lightning/pingbypass/PingBypassFlags.java` — PingBypassFlags
- `src/main/java/lightning/pingbypass/ProtocolTransitionTracker.java` — ProtocolTransitionTracker
### `lightning.pingbypass.handler` — 7 files
- `src/main/java/lightning/pingbypass/handler/PbConfigurationHandler.java` — PbConfigurationHandler
- `src/main/java/lightning/pingbypass/handler/PbHandshakeHandler.java` — PbHandshakeHandler
- `src/main/java/lightning/pingbypass/handler/PbLoginHandler.java` — PbLoginHandler, LoginState
- `src/main/java/lightning/pingbypass/handler/PbPasswordHandler.java` — PbPasswordHandler
- `src/main/java/lightning/pingbypass/handler/PbPlayHandler.java` — PbPlayHandler
- `src/main/java/lightning/pingbypass/handler/PbStatusHandler.java` — PbStatusHandler
- `src/main/java/lightning/pingbypass/handler/PbWaitingHandler.java` — PbWaitingHandler
### `lightning.pingbypass.input` — 1 files
- `src/main/java/lightning/pingbypass/input/ClientInputForwarder.java` — ClientInputForwarder
### `lightning.pingbypass.modules` — 3 files
- `src/main/java/lightning/pingbypass/modules/PbModule.java` — PbModule
- `src/main/java/lightning/pingbypass/modules/PbModuleManager.java` — PbModuleManager
- `src/main/java/lightning/pingbypass/modules/SyncModule.java` — SyncModule
### `lightning.pingbypass.modules.submodules.crystal` — 1 files
- `src/main/java/lightning/pingbypass/modules/submodules/crystal/ServerAutoCrystal.java` — ServerAutoCrystal, PlaceTarget
### `lightning.pingbypass.modules.submodules.totem` — 1 files
- `src/main/java/lightning/pingbypass/modules/submodules/totem/ServerAutoTotem.java` — ServerAutoTotem
### `lightning.pingbypass.protocol` — 4 files
- `src/main/java/lightning/pingbypass/protocol/PbCustomPayload.java` — PbCustomPayload
- `src/main/java/lightning/pingbypass/protocol/PbPacket.java` — PbPacket
- `src/main/java/lightning/pingbypass/protocol/PbPacketHandler.java` — PbPacketHandler
- `src/main/java/lightning/pingbypass/protocol/PbProtocolHandler.java` — PbProtocolHandler
### `lightning.pingbypass.protocol.packets` — 18 files
- `src/main/java/lightning/pingbypass/protocol/packets/C2SFriendSyncPacket.java` — C2SFriendSyncPacket
- `src/main/java/lightning/pingbypass/protocol/packets/C2SInputPacket.java` — C2SInputPacket
- `src/main/java/lightning/pingbypass/protocol/packets/C2SJoinPacket.java` — C2SJoinPacket
- `src/main/java/lightning/pingbypass/protocol/packets/C2SModuleTogglePacket.java` — C2SModuleTogglePacket
- `src/main/java/lightning/pingbypass/protocol/packets/C2SOpenInventoryPacket.java` — C2SOpenInventoryPacket
- `src/main/java/lightning/pingbypass/protocol/packets/C2SPasswordPacket.java` — C2SPasswordPacket
- `src/main/java/lightning/pingbypass/protocol/packets/C2SSettingChangePacket.java` — C2SSettingChangePacket
- `src/main/java/lightning/pingbypass/protocol/packets/C2SStayPacket.java` — C2SStayPacket
- `src/main/java/lightning/pingbypass/protocol/packets/S2CBlockRenderPacket.java` — S2CBlockRenderPacket
- `src/main/java/lightning/pingbypass/protocol/packets/S2CErrorPacket.java` — S2CErrorPacket
- `src/main/java/lightning/pingbypass/protocol/packets/S2CMiningStatePacket.java` — S2CMiningStatePacket
- `src/main/java/lightning/pingbypass/protocol/packets/S2CModuleStatePacket.java` — S2CModuleStatePacket
- `src/main/java/lightning/pingbypass/protocol/packets/S2CPasswordRequestPacket.java` — S2CPasswordRequestPacket
- `src/main/java/lightning/pingbypass/protocol/packets/S2CRenderPositionPacket.java` — S2CRenderPositionPacket
- `src/main/java/lightning/pingbypass/protocol/packets/S2CServerNamePacket.java` — S2CServerNamePacket
- `src/main/java/lightning/pingbypass/protocol/packets/S2CSettingStatePacket.java` — S2CSettingStatePacket
- `src/main/java/lightning/pingbypass/protocol/packets/S2CSlotSyncPacket.java` — S2CSlotSyncPacket
- `src/main/java/lightning/pingbypass/protocol/packets/S2CWindowClickPacket.java` — S2CWindowClickPacket
### `lightning.pingbypass.server` — 9 files
- `src/main/java/lightning/pingbypass/server/LobbyWorldSender.java` — LobbyWorldSender
- `src/main/java/lightning/pingbypass/server/PbSession.java` — PbSession
- `src/main/java/lightning/pingbypass/server/ProxyServer.java` — ProxyServer, Lazy
- `src/main/java/lightning/pingbypass/server/ProxyServerTickListener.java` — ProxyServerTickListener
- `src/main/java/lightning/pingbypass/server/RegistryCache.java` — RegistryCache
- `src/main/java/lightning/pingbypass/server/S2CForwarder.java` — S2CForwarder
- `src/main/java/lightning/pingbypass/server/TransferRehook.java` — TransferRehook
- `src/main/java/lightning/pingbypass/server/WorldStateReplay.java` — WorldStateReplay
- `src/main/java/lightning/pingbypass/server/WorldStateSender.java` — WorldStateSender
### `lightning.settings` — 1 files
- `src/main/java/lightning/settings/Setting.java` — Setting, Visibility
### `lightning.settings.impl` — 10 files
- `src/main/java/lightning/settings/impl/BindSetting.java` — BindSetting, Visibility
- `src/main/java/lightning/settings/impl/BooleanSetting.java` — BooleanSetting, Visibility
- `src/main/java/lightning/settings/impl/CategorySetting.java` — CategorySetting, Visibility
- `src/main/java/lightning/settings/impl/ColorSetting.java` — ColorSetting, Color, Visibility, Target
- `src/main/java/lightning/settings/impl/ImageSetting.java` — ImageSetting
- `src/main/java/lightning/settings/impl/ModeSetting.java` — ModeSetting, Visibility
- `src/main/java/lightning/settings/impl/NumberSetting.java` — NumberSetting, Type, Visibility, Condition
- `src/main/java/lightning/settings/impl/PositionSetting.java` — PositionSetting
- `src/main/java/lightning/settings/impl/StringSetting.java` — StringSetting, Visibility
- `src/main/java/lightning/settings/impl/WhitelistSetting.java` — WhitelistSetting, Type
### `lightning.shaded0.discordipc` — 5 files
- `src/main/java/lightning/shaded0/discordipc/DiscordIPC.java` — DiscordIPC
- `src/main/java/lightning/shaded0/discordipc/IPCUser.java` — IPCUser
- `src/main/java/lightning/shaded0/discordipc/Opcode.java` — Opcode
- `src/main/java/lightning/shaded0/discordipc/Packet.java` — Packet
- `src/main/java/lightning/shaded0/discordipc/RichPresence.java` — RichPresence, Assets, Timestamps
### `lightning.shaded0.discordipc.connection` — 3 files
- `src/main/java/lightning/shaded0/discordipc/connection/Connection.java` — Connection
- `src/main/java/lightning/shaded0/discordipc/connection/UnixConnection.java` — UnixConnection, State
- `src/main/java/lightning/shaded0/discordipc/connection/WinConnection.java` — WinConnection
### `lightning.utils` — 4 files
- `src/main/java/lightning/utils/BlockEntityInstanceTracker.java` — BlockEntityInstanceTracker
- `src/main/java/lightning/utils/EarlyTickHooks.java` — EarlyTickHooks
- `src/main/java/lightning/utils/IMinecraft.java` — IMinecraft
- `src/main/java/lightning/utils/NightBeacon.java` — NightBeacon
### `lightning.utils.animations` — 4 files
- `src/main/java/lightning/utils/animations/AnimateUtil.java` — AnimateUtil
- `src/main/java/lightning/utils/animations/Animation.java` — Animation
- `src/main/java/lightning/utils/animations/Easing.java` — Easing, Method
- `src/main/java/lightning/utils/animations/Smoother.java` — Smoother
### `lightning.utils.annotations` — 1 files
- `src/main/java/lightning/utils/annotations/AllowedTypes.java` — AllowedTypes
### `lightning.utils.chat` — 1 files
- `src/main/java/lightning/utils/chat/ChatUtils.java` — ChatUtils
### `lightning.utils.color` — 1 files
- `src/main/java/lightning/utils/color/ColorUtils.java` — ColorUtils
### `lightning.utils.font` — 3 files
- `src/main/java/lightning/utils/font/FontRenderer.java` — FontRenderer, DrawEntry
- `src/main/java/lightning/utils/font/Glyph.java` — Glyph
- `src/main/java/lightning/utils/font/GlyphMap.java` — GlyphMap
### `lightning.utils.graphics` — 23 files
- `src/main/java/lightning/utils/graphics/ChamsVertexConsumer.java` — ChamsVertexConsumer
- `src/main/java/lightning/utils/graphics/ClickGuiBackground.java` — ClickGuiBackground, BgTexture
- `src/main/java/lightning/utils/graphics/CrystalPlacementMath.java` — CrystalPlacementMath
- `src/main/java/lightning/utils/graphics/CrystalWingsMath.java` — CrystalWingsMath, Mesh
- `src/main/java/lightning/utils/graphics/CrystalWingsState.java` — CrystalWingsState
- `src/main/java/lightning/utils/graphics/CustomImageTexture.java` — CustomImageTexture
- `src/main/java/lightning/utils/graphics/EspShader.java` — EspShader, Settings
- `src/main/java/lightning/utils/graphics/Glint.java` — Glint, GlintParams, TexturedVertexCollection, TexturedVertex
- `src/main/java/lightning/utils/graphics/GuiQuadRenderState.java` — GuiQuadRenderState
- `src/main/java/lightning/utils/graphics/HotbarCache.java` — HotbarCache, SlotEntry
- `src/main/java/lightning/utils/graphics/KillEffectMemeRenderer.java` — KillEffectMemeRenderer, MemeInstance
- `src/main/java/lightning/utils/graphics/LoadingClock.java` — LoadingClock
- `src/main/java/lightning/utils/graphics/LoadingGlow.java` — LoadingGlow
- `src/main/java/lightning/utils/graphics/LoadingText.java` — LoadingText
- `src/main/java/lightning/utils/graphics/MenuShader.java` — MenuShader, MenuTexture
- `src/main/java/lightning/utils/graphics/NeekeriFill.java` — NeekeriFill, PatternTexture
- `src/main/java/lightning/utils/graphics/NightPackResources.java` — NightPackResources
- `src/main/java/lightning/utils/graphics/ParticleManager.java` — ParticleManager, BouncyParticle, FrictionParticle, Particle, BaseParticle
- `src/main/java/lightning/utils/graphics/Renderer2D.java` — Renderer2D
- `src/main/java/lightning/utils/graphics/Renderer3D.java` — Renderer3D, VertexCollection, Vertex
- `src/main/java/lightning/utils/graphics/SkyShader.java` — SkyShader
- `src/main/java/lightning/utils/graphics/StarCapture.java` — StarCapture
- `src/main/java/lightning/utils/graphics/TextGlowShader.java` — TextGlowShader
### `lightning.utils.input` — 1 files
- `src/main/java/lightning/utils/input/KeyboardUtils.java` — KeyboardUtils
### `lightning.utils.minecraft` — 14 files
- `src/main/java/lightning/utils/minecraft/BaritoneUtils.java` — BaritoneUtils
- `src/main/java/lightning/utils/minecraft/DamageUtils.java` — DamageUtils
- `src/main/java/lightning/utils/minecraft/EChestMemory.java` — EChestMemory
- `src/main/java/lightning/utils/minecraft/EnchantmentUtils.java` — EnchantmentUtils
- `src/main/java/lightning/utils/minecraft/EntityUtils.java` — EntityUtils, SpeedUnit
- `src/main/java/lightning/utils/minecraft/GrimUtils.java` — GrimUtils
- `src/main/java/lightning/utils/minecraft/HoleUtils.java` — HoleUtils, HoleSafety, Hole, HoleType
- `src/main/java/lightning/utils/minecraft/IdentifierUtils.java` — IdentifierUtils
- `src/main/java/lightning/utils/minecraft/InventoryUtils.java` — InventoryUtils, Frame
- `src/main/java/lightning/utils/minecraft/MovementUtils.java` — MovementUtils
- `src/main/java/lightning/utils/minecraft/NetworkUtils.java` — NetworkUtils, SequencedPacketCreator
- `src/main/java/lightning/utils/minecraft/PistonHelper.java` — PistonHelper
- `src/main/java/lightning/utils/minecraft/PositionUtils.java` — PositionUtils
- `src/main/java/lightning/utils/minecraft/WorldUtils.java` — WorldUtils, PredictedPlacement, DirectionCandidate
### `lightning.utils.miscellaneous` — 2 files
- `src/main/java/lightning/utils/miscellaneous/ListUtils.java` — ListUtils
- `src/main/java/lightning/utils/miscellaneous/RenderPosition.java` — RenderPosition
### `lightning.utils.mixins` — 6 files
- `src/main/java/lightning/utils/mixins/HandsRenderState.java` — HandsRenderState
- `src/main/java/lightning/utils/mixins/IChamsCapture.java` — IChamsCapture
- `src/main/java/lightning/utils/mixins/IChatHudLine.java` — IChatHudLine
- `src/main/java/lightning/utils/mixins/IChatHudLineVisible.java` — IChatHudLineVisible
- `src/main/java/lightning/utils/mixins/ISelfState.java` — ISelfState
- `src/main/java/lightning/utils/mixins/NoopVertexConsumer.java` — NoopVertexConsumer
### `lightning.utils.rotations` — 3 files
- `src/main/java/lightning/utils/rotations/LegacyRotation.java` — LegacyRotation
- `src/main/java/lightning/utils/rotations/Rotation.java` — Rotation
- `src/main/java/lightning/utils/rotations/RotationUtils.java` — RotationUtils
### `lightning.utils.system` — 7 files
- `src/main/java/lightning/utils/system/Counter.java` — Counter
- `src/main/java/lightning/utils/system/FileUtils.java` — FileUtils
- `src/main/java/lightning/utils/system/ImageTransferable.java` — ImageTransferable
- `src/main/java/lightning/utils/system/MathUtils.java` — MathUtils
- `src/main/java/lightning/utils/system/ThreadExecutor.java` — ThreadExecutor, OneTimeThread
- `src/main/java/lightning/utils/system/Timer.java` — Timer
- `src/main/java/lightning/utils/system/ZeroTimer.java` — ZeroTimer
### `lightning.utils.text` — 2 files
- `src/main/java/lightning/utils/text/CustomFormatting.java` — CustomFormatting
- `src/main/java/lightning/utils/text/FormattingUtils.java` — FormattingUtils

## Non-Java file inventory (complete path list)
- `build.gradle` — 1,209 bytes; SHA-256 `51bd7a70d01f7e6965dafe4a7b8948468e8200caf8508dc3543cf1667d281b53`
- `gradle.properties` — 244 bytes; SHA-256 `42ad8c2d28c54b1dfb1a625770a2ba655959dbf549e4f54dcb7a26a94804483d`
- `settings.gradle` — 239 bytes; SHA-256 `47553ba3d184ca66637ecdaf6745a331025fd4183cf1079e4cb3d8b0c07727b9`
- `src/main/java/summary.txt` — 363 bytes; SHA-256 `2aadb9dbeff514b10636e0090f6ea5823a80c7daa4d82c8d9eeacd31529dd381`
- `src/main/resources/assets/lightning/fonts/LightningRound.ttf` — 23,540 bytes; SHA-256 `3461edbd592a420d6f5504c066589f0f9ead3fdfd2ea48fc0c24276017d122d2`
- `src/main/resources/assets/lightning/fonts/README_font.txt` — 183 bytes; SHA-256 `a6365d3d23cb9be55b2cc1ac37c1a86a9b1191cfd3c5d2b2aecf6c0f11ae45e5`
- `src/main/resources/assets/lightning/gui/module-descriptions-vi.json` — 30,930 bytes; SHA-256 `76d4f6dc6d17d93be7125126a4b87ea6fec51c4864fea096e1e023bc7c2d9fef`
- `src/main/resources/assets/lightning/icon.png` — 125,289 bytes; SHA-256 `76895c2d68ea958a6d6829b4be802745279775d5990b8ce1b50f047aad44e42a`
- `src/main/resources/assets/lightning/post_effect/clickgui_bg.json` — 611 bytes; SHA-256 `8cae48fd08424134282e99b7410ec6302f3bfdeafa34cc45a0496976053707aa`
- `src/main/resources/assets/lightning/post_effect/glow_blur.json` — 496 bytes; SHA-256 `f3133f4b163981d11553937630e3b0f7f1d62bf5ab1b0f682957d61ec4e51189`
- `src/main/resources/assets/lightning/post_effect/menu_bg.json` — 509 bytes; SHA-256 `3abc5aee017f23dbf19dd4eec3812116f59af43c04031911c68817ad5eeaa7a3`
- `src/main/resources/assets/lightning/post_effect/neekeri_ui.json` — 502 bytes; SHA-256 `c5273fd87560bd6246f65bd0f27f2f81cbcab3f4d93b115db877ad0256e15fff`
- `src/main/resources/assets/lightning/post_effect/outline_bloom.json` — 1,137 bytes; SHA-256 `76c6fa42e28a4b9136d03ae74275d7f58b7149582e287cbe96f37267ad271f87`
- `src/main/resources/assets/lightning/post_effect/outline_both_100.json` — 2,475 bytes; SHA-256 `db2cb4ea365068af187be4ee3ce251607e510270aa1d6f71778631d3f63d9e4e`
- `src/main/resources/assets/lightning/post_effect/outline_both_20.json` — 2,475 bytes; SHA-256 `25c275f06758b7282b0c2d80123e31bed083d0b681d95611c179a8d95308e2c7`
- `src/main/resources/assets/lightning/post_effect/outline_both_40.json` — 2,475 bytes; SHA-256 `215bab4328bafbdd4adf57c6237f27fc7fb48ec53d5628de108c873299144f38`
- `src/main/resources/assets/lightning/post_effect/outline_both_60.json` — 2,475 bytes; SHA-256 `b8f70c80586a4babe02fe70212df26a6ce5b10936634a2fa0440b1eb31ad4e91`
- `src/main/resources/assets/lightning/post_effect/outline_both_80.json` — 2,475 bytes; SHA-256 `817e1acf2439be8962cedaccce219b1add5ffa4b2356adbd47b6df849e86950c`
- `src/main/resources/assets/lightning/post_effect/outline_fill_100.json` — 2,475 bytes; SHA-256 `3e28a727cb33cb06428f807856ad5c8bca13584837a7231f4141c7d24665ef19`
- `src/main/resources/assets/lightning/post_effect/outline_fill_20.json` — 2,475 bytes; SHA-256 `7fe16dbf0b03552fdc42302f8ec3417ab460c9818833a163e12aba346518bf60`
- `src/main/resources/assets/lightning/post_effect/outline_fill_40.json` — 2,475 bytes; SHA-256 `503cef8dfec5853bc47312558aebd9d32ea4e8bae177890c0f13c8d459a7b2e8`
- `src/main/resources/assets/lightning/post_effect/outline_fill_60.json` — 2,475 bytes; SHA-256 `0ba382458621439ddbf76a9274efcaf0a5e4a4ebb3fa776d15d5343f7bef9d4b`
- `src/main/resources/assets/lightning/post_effect/outline_fill_80.json` — 2,475 bytes; SHA-256 `3e6bd7cc9ef34c49a4492f699df66d047d66320d51fa9b3297ae346d6556b0e3`
- `src/main/resources/assets/lightning/post_effect/outline_glow.json` — 2,224 bytes; SHA-256 `5e9bbb1da6c4bffe71f59c0d6f66ce105a90af826983332e845f57a1f99d6660`
- `src/main/resources/assets/lightning/post_effect/outline_outline.json` — 2,475 bytes; SHA-256 `13d8af371e2231d8c69b629048d60ccbad5104b09a6152f9362d5e7490baec89`
- `src/main/resources/assets/lightning/post_effect/star_glow.json` — 1,399 bytes; SHA-256 `6810d1d4491190e8f99e5712a394cd63f709de5a01ef471e5865b834454e43dc`
- `src/main/resources/assets/lightning/shaders/core/esp.fsh` — 18,784 bytes; SHA-256 `781c6ec0d797de741551f113f310cccc4d8b5bb0ca73282201e825688b4bfdcd`
- `src/main/resources/assets/lightning/shaders/core/killeffect_meme.fsh` — 1,099 bytes; SHA-256 `187465386197743856f430465749a1f05a973a53439adcbd2f4a8091a80b4eda`
- `src/main/resources/assets/lightning/shaders/core/menu_shader.fsh` — 7,103 bytes; SHA-256 `2155a24071c73f2c0e659c0d76c05994cf1b294537a8315cb9e5125af2d9133f`
- `src/main/resources/assets/lightning/shaders/core/sky.fsh` — 7,020 bytes; SHA-256 `412b64686433e969d533ce74c8da83053de7b62e40c2e5bcf59b7883f4835bd7`
- `src/main/resources/assets/lightning/shaders/core/text_glow.fsh` — 3,607 bytes; SHA-256 `f54efcbd4b112a768d21d4c11c41562a97cc584c8aab718922f1ec8a25292d42`
- `src/main/resources/assets/lightning/shaders/program/clickgui_bg.fsh` — 8,659 bytes; SHA-256 `325e976cda46607b31eafba231d12e39112a0f04810383da14839c393b863b83`
- `src/main/resources/assets/lightning/shaders/program/glow_blur.fsh` — 1,230 bytes; SHA-256 `9ab7268e20e8d4e2d768a054810c6fe3d82695b2b40fca09b00b14026fda8011`
- `src/main/resources/assets/lightning/shaders/program/menu_bg.fsh` — 7,103 bytes; SHA-256 `2155a24071c73f2c0e659c0d76c05994cf1b294537a8315cb9e5125af2d9133f`
- `src/main/resources/assets/lightning/shaders/program/neekeri_ui.fsh` — 16,789 bytes; SHA-256 `03592f974ee781de35bc7afa7354230656562757f28627b579fa0e6ad87f5c10`
- `src/main/resources/assets/lightning/shaders/program/outline.fsh` — 22,260 bytes; SHA-256 `7dcaac4f86c607c4544d3e1aa1af5febe386689b906bba76625bcffc89394a36`
- `src/main/resources/assets/lightning/shaders/program/outline_bloom.fsh` — 5,727 bytes; SHA-256 `26a52d89021d690505dddce10b699a9fa66ab6006ef29323f1e66fca59c1a116`
- `src/main/resources/assets/lightning/shaders/program/outline_glow.fsh` — 23,511 bytes; SHA-256 `e75890961b9064798f5627d86635eba7b1b88e7f3c3ec53c50552a91d3fd552b`
- `src/main/resources/assets/lightning/shaders/program/outline_glow_blur.fsh` — 2,263 bytes; SHA-256 `9c8553c7a9635fb04d03f352028624ce142152f9658cc151c8327ffec65dabf1`
- `src/main/resources/assets/lightning/shaders/program/sky/screen_blit.vsh` — 155 bytes; SHA-256 `dffef6446849b5b15b1f1e4de48f44911799019be62538b1cc9f0b1a831fbf46`
- `src/main/resources/assets/lightning/shaders/program/sky/sky_shader.fsh` — 1,977 bytes; SHA-256 `64fa4a8655a4b2d8f91926a85c52b5542dae6d4a6a7da6e91950ab4a6dd967eb`
- `src/main/resources/assets/lightning/shaders/program/sky/sky_shader.json` — 506 bytes; SHA-256 `a6da34b4db7f461b07caaab0766cbd74e3d5bfcb6a8c01dd8ef44d48fae82e3a`
- `src/main/resources/assets/lightning/shaders/program/sky/sky_shader.vsh` — 95 bytes; SHA-256 `1b264c059e4b8ff7a37f0f31a69b5eb5f8a5e43e434c0133aa7b8331d6437263`
- `src/main/resources/assets/lightning/shaders/program/smoke/smoke.fsh` — 1,439 bytes; SHA-256 `7aa9544bc03e5a71fd9f0683c45e9ec7a7f0c572e1c8d397aef48a2efade961d`
- `src/main/resources/assets/lightning/shaders/program/smoke/smoke.json` — 586 bytes; SHA-256 `46e4e830619488029a9800533a532c4a9e6f402aea3210e6235e4b03bab7b230`
- `src/main/resources/assets/lightning/shaders/program/smoke/smoke.vsh` — 95 bytes; SHA-256 `1b264c059e4b8ff7a37f0f31a69b5eb5f8a5e43e434c0133aa7b8331d6437263`
- `src/main/resources/assets/lightning/shaders/program/star_glow.fsh` — 2,463 bytes; SHA-256 `eea3fc6ece3f3ed320f8efbe4ab3b835d3863da6d36b85568c2bcf52bb622556`
- `src/main/resources/assets/lightning/shaders/program/star_glow_blur.fsh` — 935 bytes; SHA-256 `fa8991e1ed3ab5a6ab3ded81f4306d807e88a7f3e1cc3ac275d2065c7e4683e0`
- `src/main/resources/assets/lightning/sounds.json` — 102 bytes; SHA-256 `31d188b26325f06906440d242ab9822d354a6184beac2f8f5280b6fe36b60fd9`
- `src/main/resources/assets/lightning/sounds/vine.ogg` — 28,420 bytes; SHA-256 `bc8291414ee6f03f9209d021849275aa7aefc373726e3e2ff4905f1addc6c2e8`
- `src/main/resources/assets/lightning/splash.txt` — 936 bytes; SHA-256 `9aea198566494a0fcd9cb641c76802af1ded1a5fe87b8a876dfc359c7072c18a`
- `src/main/resources/assets/lightning/textures/cape.png` — 526,899 bytes; SHA-256 `3a84bf29271334565f5b0684d760d0e775a661a1de9b0a67a7ed0e4a8349c69a`
- `src/main/resources/assets/lightning/textures/chorus.png` — 3,861 bytes; SHA-256 `703ee1a79d5e3ef8949d445bdbedbe199652c4b8528b63cdc164516ae8450c69`
- `src/main/resources/assets/lightning/textures/crystal.png` — 4,750 bytes; SHA-256 `85d04209aaac2ed02d9c129aa2aa479ba10f2076a679a8b189fa6ba559c98d74`
- `src/main/resources/assets/lightning/textures/custom_image.png` — 70 bytes; SHA-256 `c2153f77e11087fcb078ae38527fa83bef29791e3700e30cc87fec4405a66d0f`
- `src/main/resources/assets/lightning/textures/effect/custom_image.png` — 70 bytes; SHA-256 `c2153f77e11087fcb078ae38527fa83bef29791e3700e30cc87fec4405a66d0f`
- `src/main/resources/assets/lightning/textures/effect/meme_arrow.png` — 40,664 bytes; SHA-256 `e3cd64fab7aaa814d0113476ec6d14cba0276455735552aeef4e53bcc7b1d95d`
- `src/main/resources/assets/lightning/textures/effect/meme_circle.png` — 84,269 bytes; SHA-256 `985001a8a8cdf335880cebbc40b58f7c44e8469b644ecf1c40415ef42b9f5abe`
- `src/main/resources/assets/lightning/textures/gear.png` — 21,765 bytes; SHA-256 `fb25161bdc23e56c9d26140b59e5f4edaa778e5dfe08aebad0b5409e90f02e7e`
- `src/main/resources/assets/lightning/textures/glint.png` — 15,192 bytes; SHA-256 `39d0f2b4bfc47a2821006c73671c9abb6d9d4285dc0f1e90963de8d09e2045ca`
- `src/main/resources/assets/lightning/textures/gui/logo.png` — 38,309 bytes; SHA-256 `d8cdfada7fb29e4d8846f188680f789f50353fecac9401193577c4ac14683d48`
- `src/main/resources/assets/lightning/textures/gui/logo_mask.png` — 596 bytes; SHA-256 `0530769857edf36a604f0d233c9bc9639801d08067320163ed0644b12bb4b1e2`
- `src/main/resources/assets/lightning/textures/gui/logo_menu.png` — 37,796 bytes; SHA-256 `51aa5c21d724e96146f129bdca5891ec0ad34cf72cbcb2690f78eae146206099`
- `src/main/resources/assets/lightning/textures/gui/moonlight_bg.png` — 1,549,253 bytes; SHA-256 `dc4d62e2e4e3067ceaad552821e10df196e7440733f227f75fb11e24962a6d3e`
- `src/main/resources/assets/lightning/textures/gui/moonlight_lg.png` — 91 bytes; SHA-256 `9c3fa26ef2eec6bae60e386221fd6121632cc8e224a339365bb7da9030a6945d`
- `src/main/resources/assets/lightning/textures/gui/nametag_bolt.png` — 47,895 bytes; SHA-256 `320719595f6856bbf75dd82f0099baf6caaa160d4470e92569a577a694b7e634`
- `src/main/resources/assets/lightning/textures/pearl.png` — 5,678 bytes; SHA-256 `cdf5a43f66df82e20205347ceccc0e5a3bac36795b5396778794a6ea4ebc8b1c`
- `src/main/resources/fabric.mod.json` — 826 bytes; SHA-256 `c99611fcd5ca4f51aab4731386e0b36cf7ff2a8a832bafb0ef2a0cf12970eb62`
- `src/main/resources/lightning.accesswidener` — 2,013 bytes; SHA-256 `9e0021af1bfddac586f9576aecbf4a8fb2893d35f4dfb22873e5f825d14a0515`
- `src/main/resources/lightning.mixins.json` — 4,462 bytes; SHA-256 `ffacfb9b1afa58de530963028c7609cabb422d437f02e013753f3c770c5b4407`

## Architecture map
- Bootstrap: `lightning.Night`, `lightning.loader`, `lightning.core`.
- Modules: `lightning.modules`, `lightning.modules.api`, `lightning.modules.impl.*`.
- Settings: `lightning.settings`, `lightning.settings.impl`.
- Events: `lightning.events`, `lightning.events.impl`.
- Commands: `lightning.commands`, `lightning.commands.impl`.
- GUI/HUD: `lightning.gui*`, `ClickGuiModule`, `HUDEditorModule`, `HUDModule`.
- Managers: `lightning.managers`.
- Mixin/accessors: `lightning.mixins`, `lightning.mixins.accessors`.
- Network: `lightning.pingbypass*` (protocol packets, handlers, server and submodules).
- Account/auth/RPC: `lightning.accounts`, `lightning.auth`, Discord IPC shaded package.
- Utilities: Minecraft/world/inventory/rotation/render/graphics/text/color/input/system helpers.
- Visual assets include PNG textures/icons, GLSL shaders, post-effect JSON, font TTF and OGG audio.

## Next audit queue
1. Reproduce Gradle build with Java 25 and exact Minecraft 26.2 toolchain; add wrapper and CI if appropriate.
2. Fix/verify dependency and version metadata inconsistencies and missing license file reference.
3. Validate every Mixin injection target and accessor.
4. Audit all registered modules for real runtime effect, bounds, lifecycle/unsubscribe, disable cleanup, world transitions, packet ordering, null safety, and inter-module conflicts.
5. Audit combat/movement packet behavior and server correction handling.
6. Audit rendering/shader resource lifecycle, GUI focus/resize/scaling, and GPU cleanup.
7. Audit PingBypass protocol parsing, threading, reconnect, timeouts, and malformed input.
8. Review account/auth/RPC secret storage and log redaction.
9. Verify asset/font/sound provenance and license compatibility.
10. Add unit/integration tests and perform actual client, single-player, multiplayer, and device testing.

## Verification status
- Source inventory: completed for all files in supplied ZIP.
- Static module registry extraction: completed.
- Build: not run.
- Game launch: not tested.
- Multiplayer/server behavior: not tested.
- GUI visual inspection: not tested.
- No claims of feature correctness are made from class names/descriptions alone.

## Reproducibility
- Preserve the original `LightningClient-FullSource.zip` next to this report; this report is a navigation/audit document, not a replacement for the source archive.
- Full local audit with public/protected method-name inventory: `LightningClient-FullSource-Audit.md`.