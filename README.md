# Cinema Management System

Ứng dụng quản lý suất chiếu phim và đặt vé bằng **Java Swing**, **JDBC** và **MySQL**, thiết kế theo cấu trúc chuẩn Maven, phù hợp mở bằng **Apache NetBeans**.

## 👥 Thành viên nhóm (5 người) và Phân công

1. **Lân** – **Quản lý Phim** (`Movie.java`, `MovieDAO.java`, `MoviePanel.java`)
2. **Quốc** – **Quản lý Suất chiếu** (`Showtime.java`, `ShowtimeDAO.java`, `ShowtimePanel.java`)
3. **Hùng** – **Đặt vé** (`Booking.java`, `BookingPanel.java`, phần đặt vé & lấy ghế đã đặt trong `BookingDAO.java`)
4. **Khải** – **Quản lý & Hủy vé** (`BookingManagementPanel.java`, phần liệt kê, tìm kiếm & hủy vé trong `BookingDAO.java`)
5. **Tú** – **Kết nối CSDL, Khung chính & Thống kê** (`DBConnection.java`, `Main.java`, `MainFrame.java`, `StatisticsDAO.java`, `StatisticsPanel.java`, tích hợp toàn hệ thống)

---

## 🛠️ Công nghệ sử dụng
- **Java 17+**
- **Java Swing** (Giao diện desktop)
- **JDBC & MySQL Connector/J 8.0.33** (Kết nối cơ sở dữ liệu)
- **MySQL Server** (Cơ sở dữ liệu `cinema_schedule`)
- **Apache Maven** (Quản lý thư viện và build project)

---

## 📂 Cấu trúc thư mục dự án

```text
CinemaManagement/
├── pom.xml
├── README.md
├── QuyUoc.md
├── .gitignore
├── CONTRIBUTING.md
├── database/
│   └── cinema_schedule.sql
├── docs/
│   ├── PROJECT_STRUCTURE.md
│   ├── GIT_WORKFLOW.md
│   └── MEMBER_TASKS.md
└── src/
    ├── main/java/
    │   ├── connection/DBConnection.java
    │   ├── model/ (Movie.java, Showtime.java, Booking.java)
    │   ├── dao/ (MovieDAO, ShowtimeDAO, BookingDAO, StatisticsDAO)
    │   ├── ui/ (MainFrame, MoviePanel, ShowtimePanel, BookingPanel, BookingManagementPanel, StatisticsPanel)
    │   └── Main.java
    └── test/java/
```

---

## ⚙️ Hướng dẫn cài đặt và chạy project

### Bước 1: Clone project
Clone repository về máy hoặc tải mã nguồn về thư mục làm việc.

### Bước 2: Cấu hình cơ sở dữ liệu MySQL
1. Mở MySQL (XAMPP / MySQL Workbench / Terminal).
2. Chạy toàn bộ script trong file `database/cinema_schedule.sql` để tạo database `cinema_schedule` và dữ liệu mẫu.

### Bước 3: Cấu hình kết nối
Mở file `src/main/java/connection/DBConnection.java` và chỉnh sửa `USER`, `PASS` nếu MySQL của bạn có mật khẩu khác với mặc định (`root` / `""`).

### Bước 4: Mở bằng NetBeans & Build
1. Mở **Apache NetBeans**.
2. Chọn **File -> Open Project**, trỏ tới thư mục `CinemaManagement`.
3. NetBeans sẽ nhận diện project Maven và tự động tải MySQL Connector/J từ `pom.xml`.
4. Nhấn **Run** hoặc chạy lệnh Maven qua terminal:
   ```bash
   mvn clean compile exec:java -Dexec.mainClass="Main"
   ```
