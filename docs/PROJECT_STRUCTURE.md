# 📂 Cấu trúc dự án (Project Structure)

Chi tiết ý nghĩa các package và thư mục trong ứng dụng **Cinema Management System**:

- **`connection/`**: Chứa `DBConnection.java` quản lý kết nối JDBC tới MySQL.
- **`model/`**: Chứa các lớp đối tượng thực thể (POJO):
  - `Movie.java`: Đại diện bảng `movies`.
  - `Showtime.java`: Đại diện bảng `showtimes`.
  - `Booking.java`: Đại diện bảng `bookings`.
- **`dao`**: Chứa các lớp Data Access Object thao tác SQL:
  - `MovieDAO.java`: CRUD phim (Lân).
  - `ShowtimeDAO.java`: CRUD suất chiếu (Quốc).
  - `BookingDAO.java`: Đặt vé, lấy ghế đã đặt, tìm kiếm & hủy vé (Hùng & Khải).
  - `StatisticsDAO.java`: Thống kê doanh thu, tổng số liệu (Tú).
- **`ui/`**: Chứa các giao diện Java Swing:
  - `MainFrame.java`: Khung cửa sổ chính với `JTabbedPane`.
  - `MoviePanel.java`: Giao diện quản lý phim.
  - `ShowtimePanel.java`: Giao diện quản lý suất chiếu.
  - `BookingPanel.java`: Giao diện đặt vé.
  - `BookingManagementPanel.java`: Giao diện quản lý và hủy vé.
  - `StatisticsPanel.java`: Giao diện thống kê.
- **`database/`**: Chứa script SQL khởi tạo cơ sở dữ liệu `cinema_schedule.sql`.
- **`docs/`**: Tài liệu hướng dẫn quy trình, phân công nhiệm vụ và cấu trúc.
