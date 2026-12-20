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

## Quy ước GUI Builder (NetBeans Swing GUI Forms / Matisse)

**Đã xác nhận thực tế (NetBeans 32, 20/12/2026):** GUI Builder hoạt động được trên project Maven này. Mỗi Form gồm 2 file cùng tên: `TênClass.java` + `TênClass.form`. Code layout do Matisse sinh nằm trong vùng *Generated Code* (`initComponents()` + `GroupLayout`). **Không cần thêm dependency vào `pom.xml`.**

Quy định bắt buộc cho cả nhóm:

1. **Phạm vi:** Matisse chỉ quản lý phần *thiết kế giao diện* (các class trong package `ui`). DAO, Model, `DBConnection` và logic nghiệp vụ vẫn viết Java thủ công như quy tắc hiện hành.
2. **Không sửa tay vùng *Generated Code*** (phần `initComponents()` và khai báo biến do Matisse quản lý, đánh dấu bằng comment `<editor-fold>`). Mọi thay đổi layout phải làm trong tab **Design**.
3. **Giữ nguyên tích hợp:** constructor không-tham-số, tên class và các phương thức công khai của panel không được đổi — để `MainFrame` và các thành viên khác không bị vỡ.
4. **Mỗi Form có đúng 1 người phụ trách** (theo phân công ở trên). Không chỉnh sửa Form thuộc trách nhiệm của thành viên khác; tránh nhiều người cùng sửa 1 Form.
5. **Commit Form:** commit CẢ 2 file `.java` và `.form` trong cùng một commit.
6. **Toàn nhóm dùng NetBeans 32** để tránh khác biệt định dạng file `.form` giữa các máy.
