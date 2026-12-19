# 📋 Phân công nhiệm vụ chi tiết (Member Tasks)

Danh sách công việc cụ thể cho 5 thành viên trong nhóm:

---

### 1. Lân – Quản lý Phim
- **Files phụ trách:**
  - `src/main/java/model/Movie.java` (đã có khung)
  - `src/main/java/dao/MovieDAO.java` (đã có khung CRUD cơ bản)
  - `src/main/java/ui/MoviePanel.java`
- **Nhiệm vụ:**
  - Thiết kế giao diện `MoviePanel` (Bảng danh sách phim, các trường nhập liệu, nút Thêm, Sửa, Xóa, Tìm kiếm).
  - Hoàn thiện các phương thức trong `MovieDAO` nếu cần bổ sung.
  - Viết logic xử lý sự kiện, validate dữ liệu (không để trống tên phim, thời lượng phải > 0).

---

### 2. Quốc – Quản lý Suất chiếu
- **Files phụ trách:**
  - `src/main/java/model/Showtime.java` (đã có khung)
  - `src/main/java/dao/ShowtimeDAO.java` (đã có khung CRUD cơ bản)
  - `src/main/java/ui/ShowtimePanel.java`
- **Nhiệm vụ:**
  - Thiết kế giao diện `ShowtimePanel` (Combobox chọn phim, chọn phòng, ngày, giờ chiếu, giá vé).
  - Hoàn thiện các phương thức trong `ShowtimeDAO`.
  - Đảm bảo kiểm tra ràng buộc không trùng suất chiếu (phòng, ngày, giờ).

---

### 3. Hùng – Đặt vé
- **Files phụ trách:**
  - `src/main/java/model/Booking.java` (đã có khung)
  - `src/main/java/ui/BookingPanel.java`
  - Chia sẻ `src/main/java/dao/BookingDAO.java` (phụ trách `getBookedSeats` và `bookTicket`)
- **Nhiệm vụ:**
  - Thiết kế giao diện chọn suất chiếu và sơ đồ ghế ngồi (ví dụ: các nút bấm A1-A5, B1-B5).
  - Viết logic tải danh sách ghế đã đặt (`getBookedSeats`) để hiển thị ghế nào đã có người mua.
  - Xử lý sự kiện đặt vé (`bookTicket`), nhập tên và số điện thoại khách hàng.

---

### 4. Khải – Quản lý & Hủy vé
- **Files phụ trách:**
  - `src/main/java/ui/BookingManagementPanel.java`
  - Chia sẻ `src/main/java/dao/BookingDAO.java` (phụ trách `getAllBookings`, `searchBookings`, `cancelBooking`)
- **Nhiệm vụ:**
  - Thiết kế giao diện `BookingManagementPanel` với JTable hiển thị toàn bộ vé đã đặt.
  - Tính năng tìm kiếm vé theo tên khách hoặc số điện thoại.
  - Tính năng hủy vé (`cancelBooking`) với hộp thoại xác nhận (Confirm Dialog).

---

### 5. Tú – Kết nối CSDL, Khung chính & Thống kê
- **Files phụ trách:**
  - `src/main/java/connection/DBConnection.java` (đã hoàn thành)
  - `src/main/java/Main.java` & `src/main/java/ui/MainFrame.java` (đã hoàn thành bộ khung 5 tab)
  - `src/main/java/dao/StatisticsDAO.java` (đã có khung)
  - `src/main/java/ui/StatisticsPanel.java`
- **Nhiệm vụ:**
  - Kiểm tra, cấu hình kết nối database chung cho cả nhóm.
  - Hoàn thiện `StatisticsPanel` và `StatisticsDAO` để hiển thị các số liệu thống kê tổng hợp (tổng phim, tổng suất chiếu, tổng vé, tổng doanh thu).
  - Tích hợp toàn bộ 5 panel vào `MainFrame` và hỗ trợ các thành viên trong quá trình chạy thử, build project.
