# Android Web Load Lab

Bộ công cụ kiểm tra tải nhỏ, chạy trên Termux. Bản này chỉ gửi request tới `localhost` hoặc `127.0.0.1`; không dùng để kiểm tra website công khai.

## Cài trên Android

```bash
pkg update && pkg install nodejs git -y
git clone https://github.com/chickken1010-bit/GTP-Client.git
cd GTP-Client/tools/android-web-load-lab
node server.js
```

Mở Chrome: `http://127.0.0.1:3000`.

## Giới hạn an toàn

- Chỉ chấp nhận đích localhost/127.0.0.1.
- Tối đa 30 virtual users, 20 giây mỗi lượt.
- Có 5 lượt chạy tối đa trong một lần tiến trình hoạt động; khởi động lại sẽ reset bộ đếm.
- Không tự chạy khi mở trang; người dùng phải bấm Run.

Để kiểm tra website của người khác, phải có ủy quyền rõ ràng và giới hạn tải do chủ website xác nhận. Bản này chưa bật kiểm tra website công khai.
