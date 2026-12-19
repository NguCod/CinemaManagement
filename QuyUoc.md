# Quy ước dự án – Cinema Management

> ⚠️ **LƯU Ý:** File `QuyUoc.md` gốc CHƯA TỒN TẠI trong thư mục làm việc khi tạo bộ khung dự án (2026-12-19).
> File này là placeholder: nhóm cần copy tài liệu đặc tả chính thức vào đây.
>
> Nếu quy ước gốc khác với thiết kế bộ khung hiện tại (tên bảng, tên trường trong
> `database/cinema_schedule.sql` và các class `model/`), **nhóm phải đối chiếu và cập nhật
> schema + model trước khi bắt đầu code tính năng** — không code xong rồi mới sửa.

## Thiết kế đang dùng trong bộ khung (điểm xuất phát)

- Database: `cinema_schedule` (không đổi tên)
- Bảng: `movies`, `showtimes`, `bookings` (chi tiết trong `database/cinema_schedule.sql`)
- Phân công: Lân (phim), Quốc (suất chiếu), Hùng (đặt vé), Khải (quản lý/hủy vé), Tú (kết nối + giao diện chính + thống kê)
