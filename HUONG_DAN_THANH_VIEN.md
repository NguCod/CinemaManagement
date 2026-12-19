# 📖 HƯỚNG DẪN THỰC HÀNH & LÀM VIỆC NHÓM
## Đồ án: Cinema Management System (Quản lý Suất chiếu Phim và Đặt vé)
**Công nghệ:** Java, Java Swing, JDBC, MySQL, Apache NetBeans, Maven, Git & GitHub  
**Quy mô nhóm:** 5 thành viên (Lân, Quốc, Hùng, Khải, Tú)  

---

> ⚠️ **LƯU Ý QUAN TRỌNG CHO TẤT CẢ THÀNH VIÊN:**
> - Tài liệu này là cẩm nang bắt buộc phải đọc kỹ trước khi bắt tay vào viết code.
> - Đồ án sử dụng mô hình 3 lớp (UI ➔ DAO ➔ Database) thông qua JDBC.
> - Tuyệt đối **không** viết câu lệnh SQL trực tiếp trong các lớp giao diện (UI).
> - Phải tuân thủ tuyệt đối quy trình Git và phân công nhiệm vụ để tránh xung đột mã nguồn (conflict).

---

## 📌 PHẦN I – CHUẨN BỊ MÔI TRƯỜNG CHO TẤT CẢ THÀNH VIÊN

Trước khi clone project, mọi thành viên phải cài đặt đầy đủ các phần mềm sau trên máy tính cá nhân (Windows 10/11):

### 1. JDK 17 (Java Development Kit)
- **Công dụng:** Môi trường biên dịch và chạy mã nguồn Java.
- **Link tải:** [Oracle JDK 17](https://www.oracle.com/java/technologies/downloads/#java17) hoặc [Eclipse Temurin JDK 17](https://adoptium.net/).
- **Cách cài:** Chạy file cài đặt, chọn mặc định. Đảm bảo biến môi trường `JAVA_HOME` đã trỏ tới thư mục cài đặt JDK và `PATH` chứa `%JAVA_HOME%\bin`.
- **Kiểm tra trên CMD / PowerShell:**
  ```bash
  java -version
  javac -version
  ```
  *(Phải hiển thị phiên bản `17.x.x`)*.

### 2. Apache NetBeans (Ưu tiên bản 17 hoặc 20+)
- **Công dụng:** IDE chính để viết code Java Swing và quản lý dự án Maven.
- **Link tải:** [Apache NetBeans Releases](https://netbeans.apache.org/front/main/download/).
- **Cách cài:** Cài đặt xong, khởi động NetBeans và cấu hình trỏ tới đường dẫn JDK 17 nếu chưa nhận diện tự động.

### 3. Git for Windows
- **Công dụng:** Quản lý mã nguồn phiên bản (Version Control).
- **Link tải:** [Git for Windows](https://git-scm.com/download/win).
- **Cách cài:** Cài đặt theo các bước mặc định (Next -> Next), chọn `Git from the command line and also from 3rd-party software`.
- **Kiểm tra trên CMD / PowerShell:**
  ```bash
  git --version
  ```

### 4. MySQL Server 8.x & MySQL Workbench
- **Công dụng:** Hệ quản trị cơ sở dữ liệu lưu trữ phim, suất chiếu, vé đã đặt.
- **Link tải:** [MySQL Community Server](https://dev.mysql.com/downloads/mysql/) & [MySQL Workbench](https://dev.mysql.com/downloads/workbench/).
- **Cách cài:** Cài đặt MySQL Server (ghi nhớ mật khẩu tài khoản `root`, cổng mặc định `3306`) và MySQL Workbench để quản lý trực quan.

### 5. Apache Maven
- **Công dụng:** Quản lý thư viện tự động (như MySQL JDBC Driver).
- *Lưu ý trong dự án:* NetBeans đã tích hợp sẵn Maven bên trong, tuy nhiên bạn cũng có thể cài Maven rời nếu muốn chạy lệnh qua Terminal.
- **Kiểm tra trên CMD / PowerShell:**
  ```bash
  mvn -version
  ```

---

## 📌 PHẦN II – CLONE PROJECT VÀ THIẾT LẬP LẦN ĐẦU

1. Đăng nhập tài khoản GitHub cá nhân và kiểm tra email xác nhận lời mời tham gia repository riêng tư: **`NguCod/CinemaManagement`**.
2. Mở **Command Prompt (CMD)** hoặc **PowerShell**, trỏ đến thư mục bạn muốn lưu đồ án (ví dụ `F:\`).
3. Clone project về máy:
   ```bash
   git clone https://github.com/NguCod/CinemaManagement.git
   cd CinemaManagement
   ```
4. **Mở project bằng NetBeans:**
   - Mở NetBeans ➔ Chọn **File** ➔ **Open Project...** ➔ Chọn thư mục `CinemaManagement`.
   - NetBeans sẽ nhận diện đây là project Maven và tự động tải thư viện `mysql-connector-j` khai báo trong `pom.xml`.
5. **Kiểm tra build dự án qua Terminal/CMD:**
   ```bash
   mvn clean compile
   ```
   Nếu màn hình hiển thị `BUILD SUCCESS`, môi trường của bạn đã chuẩn bị hoàn tất!

---

## 📌 PHẦN III – THIẾT LẬP MYSQL VÀ DATABASE

1. Khởi động **MySQL Server**.
2. Mở **MySQL Workbench**, kết nối tới localhost (`root` / mật khẩu của bạn).
3. Mở file `database/cinema_schedule.sql` có sẵn trong project.
4. Chạy toàn bộ script (`Ctrl + Shift + Enter`) để tạo cơ sở dữ liệu **`cinema_schedule`** cùng 3 bảng: `movies`, `showtimes`, `bookings` và dữ liệu mẫu.
5. **Cấu hình kết nối trên máy cá nhân:**
   - Mở file: `src/main/java/connection/DBConnection.java`.
   - Kiểm tra thông số kết nối:
     ```java
     private static final String URL = "jdbc:mysql://localhost:3306/cinema_schedule?useSSL=false&serverTimezone=UTC&characterEncoding=UTF-8";
     private static final String USER = "root";
     private static final String PASS = ""; // Đổi thành mật khẩu MySQL của bạn nếu có
     ```
   - **Tuyệt đối không** commit mật khẩu thật lên GitHub. File `DBConnection.java` mặc định để pass rỗng hoặc `root`, nếu máy bạn có mật khẩu riêng, hãy sửa để chạy thử nhưng **không commit** thay đổi này lên nhánh chung nếu không cần thiết.

---

## 📌 PHẦN IV – QUY TRÌNH GIT CHUNG CHO NHÓM

### 1. Giải thích nhanh các thuật ngữ Git
- **Repository (Repo):** Kho chứa toàn bộ mã nguồn của dự án trên GitHub.
- **Branch (Nhánh):** Các phiên bản làm việc độc lập.
- **Commit:** Lưu lại một mốc thay đổi mã nguồn kèm thông điệp (message).
- **Push:** Đẩy code từ máy cá nhân lên GitHub.
- **Pull:** Tải code mới nhất từ GitHub về máy cá nhân.
- **Pull Request (PR):** Đề nghị gộp code từ nhánh cá nhân vào nhánh chung (`develop`).
- **Conflict (Xung đột):** Khi 2 người cùng sửa chung 1 dòng code trong cùng 1 file, Git không tự gộp được và cần con người giải quyết.

### 2. Cấu trúc các nhánh trong dự án
- **`main`**: Nhánh sản phẩm chính thức, luôn chạy ổn định (không ai code trực tiếp vào đây).
- **`develop`**: Nhánh tích hợp chính. Mọi tính năng sau khi viết xong sẽ đưa vào đây để kiểm tra.
- **Nhánh tính năng riêng cho từng thành viên:**
  - Lân: `feature/movie`
  - Quốc: `feature/showtime`
  - Hùng: `feature/booking`
  - Khải: `feature/booking-management`
  - Tú: `feature/statistics`

### 3. Quy trình làm việc hàng ngày của mỗi thành viên
Trước khi bắt đầu code mỗi ngày, hãy cập nhật code mới nhất từ nhóm:
```bash
git switch develop
git pull origin develop

# Chuyển sang nhánh cá nhân của bạn (ví dụ của Lân):
git switch feature/movie
git merge develop
```

Sau khi viết xong code và test chạy thử thành công:
```bash
git status
git add .
git commit -m "feat(movie): hoan thien chuc nang them sua xoa phim"
git push origin feature/movie
```

Sau khi push lên GitHub, truy cập vào đường dẫn repository trên web, tạo một **Pull Request** từ nhánh `feature/movie` vào `develop`, mô tả rõ công việc đã làm và đợi nhóm trưởng / thành viên khác review rồi bấm **Merge**.

---

## 📌 PHẦN V – HƯỚNG DẪN CHI TIẾT CHO TỪNG THÀNH VIÊN

---

### 1. Lân – Quản lý Phim
- **Nhiệm vụ:** Xây dựng tính năng quản lý danh sách phim (Thêm, Sửa, Xóa, Tìm kiếm).
- **Các file phụ trách:**
  - `src/main/java/model/Movie.java`
  - `src/main/java/dao/MovieDAO.java`
  - `src/main/java/ui/MoviePanel.java`
- **Các bước thực hiện:**
  1. Đọc cấu trúc bảng `movies` trong `database/cinema_schedule.sql`.
  2. Kiểm tra `Movie.java` (đã có model cơ bản, bổ sung nếu cần).
  3. Hoàn thiện các câu lệnh SQL sử dụng `PreparedStatement` trong `MovieDAO.java` (`getAllMovies`, `searchMovies`, `insertMovie`, `updateMovie`, `deleteMovie`).
  4. Thiết kế giao diện `MoviePanel.java` (dùng `JTable` hiển thị danh sách, các ô nhập liệu `JTextField`, các nút `JButton`: Thêm, Sửa, Xóa, Tìm kiếm).
  5. Viết sự kiện (ActionListener) cho các nút, kiểm tra dữ liệu đầu vào (validate không để trống, thời lượng phải là số nguyên dương).
  6. Kiểm thử giao diện và thao tác với MySQL.
  7. Commit và push lên nhánh `feature/movie`.
- **Phối hợp:** Cần thông báo cho Quốc vì Quốc cần danh sách phim (`Movie`) để hiển thị combobox trong Quản lý Suất chiếu.

---

### 2. Quốc – Quản lý Suất chiếu
- **Nhiệm vụ:** Xây dựng tính năng quản lý suất chiếu phim (Thêm, Sửa, Xóa suất chiếu, kiểm tra trùng lịch phòng chiếu).
- **Các file phụ trách:**
  - `src/main/java/model/Showtime.java`
  - `src/main/java/dao/ShowtimeDAO.java`
  - `src/main/java/ui/ShowtimePanel.java`
- **Các bước thực hiện:**
  1. Đọc cấu trúc bảng `showtimes` và quan hệ khóa ngoại với `movies`.
  2. Tham khảo `MovieDAO` để lấy danh sách phim đưa vào `JComboBox` chọn phim.
  3. Hoàn thiện `ShowtimeDAO.java` các thao tác CRUD và câu lệnh JOIN lấy tên phim.
  4. Thiết kế giao diện `ShowtimePanel.java` gồm bảng suất chiếu, combobox phim, ô nhập phòng chiếu (`room_code`), ngày chiếu (`show_date`), giờ chiếu (`start_time`), giá vé (`price`).
  5. Viết logic kiểm tra dữ liệu và gọi DAO.
  6. Kiểm thử và push lên nhánh `feature/showtime`.
- **Phối hợp:** Phối hợp với Lân (lấy danh sách phim) và Hùng (cung cấp danh sách suất chiếu cho màn hình đặt vé).

---

### 3. Hùng – Đặt vé
- **Nhiệm vụ:** Xây dựng giao diện chọn suất chiếu, sơ đồ ghế ngồi và thực hiện đặt vé.
- **Các file phụ trách:**
  - `src/main/java/model/Booking.java`
  - `src/main/java/ui/BookingPanel.java`
  - Phụ trách một phần `src/main/java/dao/BookingDAO.java` (phương thức `getBookedSeats` và `bookTicket`).
- **Các bước thực hiện:**
  1. Đọc bảng `bookings` trong CSDL.
  2. Thiết kế giao diện `BookingPanel.java`:
     - Chọn suất chiếu từ JComboBox (lấy từ `ShowtimeDAO`).
     - Sơ đồ ghế ngồi (ví dụ: các nút bấm A1-A6, B1-B6...).
  3. Viết phương thức `getBookedSeats(int showtimeId)` trong `BookingDAO` để lấy danh sách ghế đã được đặt (tự động đổi màu ghế đã đặt thành màu đỏ/disable trên giao diện).
  4. Viết phương thức `bookTicket(Booking booking)` để lưu vé vào CSDL khi khách hàng chọn ghế, nhập tên và số điện thoại.
  5. Kiểm thử đặt vé thành công và chặn đặt trùng ghế (bắt lỗi Unique Constraint từ CSDL).
  6. Push lên nhánh `feature/booking`.
- **⚠️ CỰC KỲ QUAN TRỌNG:** Hùng và Khải cùng làm chung file `BookingDAO.java`. Hùng chỉ được sửa/thêm phương thức đặt vé (`bookTicket`, `getBookedSeats`), tuyệt đối không xóa hoặc sửa đè phần code của Khải.

---

### 4. Khải – Quản lý và Hủy vé
- **Nhiệm vụ:** Hiển thị danh sách toàn bộ vé đã đặt, tìm kiếm vé theo tên/SĐT khách hàng và thực hiện hủy vé.
- **Các file phụ trách:**
  - `src/main/java/ui/BookingManagementPanel.java`
  - Phụ trách phần còn lại của `src/main/java/dao/BookingDAO.java` (`getAllBookings`, `searchBookings`, `cancelBooking`).
- **Các bước thực hiện:**
  1. Thống nhất với Hùng về chữ ký (signature) các phương thức trong `BookingDAO.java`.
  2. Viết các phương thức `getAllBookings()`, `searchBookings(String keyword)`, và `cancelBooking(int bookingId)` trong `BookingDAO.java`.
  3. Thiết kế giao diện `BookingManagementPanel.java`:
     - JTable hiển thị danh sách vé (Mã vé, Tên khách, SĐT, Tên phim, Suất chiếu, Ghế, Thời gian đặt).
     - Ô nhập tìm kiếm và nút "Hủy vé".
  4. Viết sự kiện nút Hủy vé (có hộp thoại `JOptionPane.showConfirmDialog` xác nhận trước khi xóa).
  5. Kiểm thử tính năng tìm kiếm và hủy vé (ghế sau khi hủy phải được giải phóng).
  6. Push lên nhánh `feature/booking-management`.

---

### 5. Tú – Kết nối database, Khung chính & Thống kê
- **Nhiệm vụ:** Đảm bảo kết nối database thông suốt, xây dựng khung giao diện chính (`MainFrame` với `JTabbedPane` chứa 5 tab của 5 thành viên) và module Thống kê doanh thu.
- **Các file phụ trách:**
  - `src/main/java/connection/DBConnection.java`
  - `src/main/java/Main.java`
  - `src/main/java/ui/MainFrame.java`
  - `src/main/java/dao/StatisticsDAO.java`
  - `src/main/java/ui/StatisticsPanel.java`
- **Các bước thực hiện:**
  1. Hoàn thiện và kiểm tra `DBConnection.java`, hướng dẫn cả nhóm test kết nối MySQL.
  2. Hoàn thiện `Main.java` và `MainFrame.java` tích hợp 5 panel của 5 thành viên vào 5 tab giao diện.
  3. Viết `StatisticsDAO.java` truy vấn tổng số phim, tổng suất chiếu, tổng vé đã bán và tổng doanh thu (`SUM(price)`).
  4. Thiết kế `StatisticsPanel.java` hiển thị các số liệu thống kê trực quan.
  5. Hỗ trợ các thành viên tích hợp và xử lý lỗi chung.
  6. Push lên nhánh `feature/statistics`.
- **Lưu ý:** Tú không được tự ý chỉnh sửa logic nghiệp vụ trong các panel của Lân, Quốc, Hùng, Khải mà chỉ làm nhiệm vụ tích hợp vào khung chính.

---

## 📌 PHẦN VI – THỨ TỰ TRIỂN KHAI TOÀN NHÓM (TIMELINE)

- **Giai đoạn 1 (Ngày 1): Khởi động & Môi trường**
  - Tất cả cài đặt xong JDK 17, NetBeans, MySQL.
  - Clone project, chạy script SQL tạo database, build thử `mvn clean compile` thành công.
- **Giai đoạn 2 (Ngày 2 - 3): Phát triển độc lập trên nhánh cá nhân**
  - Lân (`feature/movie`), Quốc (`feature/showtime`), Hùng (`feature/booking`), Khải (`feature/booking-management`), Tú (`feature/statistics`) đồng loạt code phần việc của mình.
- **Giai đoạn 3 (Ngày 4): Tích hợp & Kiểm tra**
  - Lần lượt tạo Pull Request gộp các nhánh `feature/*` vào `develop`.
  - Tú kiểm tra tích hợp toàn bộ 5 tab trên `MainFrame`.
- **Giai đoạn 4 (Ngày 5): Kiểm thử tổng thể & Bàn giao**
  - Chạy thử toàn bộ luồng ứng dụng từ thêm phim ➔ tạo suất chiếu ➔ đặt vé ➔ quản lý/hủy vé ➔ xem thống kê.
  - Sửa lỗi phát sinh (bug fix) trên nhánh `develop` trước khi merge vào `main`.

---

## 📌 PHẦN VII – QUY TẮC CODE CHUNG (CODING STANDARDS)

1. **Tuyệt đối không viết câu lệnh SQL trong UI:** Mọi truy vấn cơ sở dữ liệu phải nằm trong các lớp DAO (`MovieDAO`, `ShowtimeDAO`, `BookingDAO`, `StatisticsDAO`).
2. **Luôn sử dụng `PreparedStatement`:** Để chống lỗi SQL Injection và xử lý tham số an toàn:
   ```java
   String sql = "SELECT * FROM movies WHERE title = ?";
   try (Connection conn = DBConnection.getConnection();
        PreparedStatement stmt = conn.prepareStatement(sql)) {
       stmt.setString(1, keyword);
       ResultSet rs = stmt.executeQuery();
       // ...
   } catch (SQLException e) {
       e.printStackTrace();
   }
   ```
3. **Luôn sử dụng `try-with-resources`:** Đảm bảo tự động đóng `Connection`, `PreparedStatement`, `ResultSet` để tránh rò rỉ tài nguyên kết nối cơ sở dữ liệu.
4. **Không đặt mật khẩu cá nhân** hoặc thông tin nhạy cảm vào mã nguồn công khai.
5. **Tuân thủ quy tắc đặt tên:**
   - Package: Viết thường (`model`, `dao`, `ui`, `connection`).
   - Class: Viết hoa chữ cái đầu mỗi từ (`MovieDAO`, `MainFrame`).
   - Phương thức / Biến: Chuẩn camelCase (`getAllMovies`, `customerName`).

---

## 📌 PHẦN VIII – CÁC LỖI THƯỜNG GẶP VÀ CÁCH XỬ LÝ

1. **`java is not recognized` hoặc lỗi phiên bản JDK:**
   - *Nguyên nhân:* Chưa cấu hình đúng biến môi trường `JAVA_HOME` hoặc NetBeans đang dùng nhầm JDK cũ.
   - *Cách giải quyết:* Kiểm tra lại biến môi trường hoặc cấu hình Java Platform trong NetBeans trỏ đúng JDK 17.
2. **`Communications link failure` hoặc `Access denied for user root`:**
   - *Nguyên nhân:* MySQL Server chưa bật, hoặc sai username/password trong `DBConnection.java`.
   - *Cách giải quyết:* Bật XAMPP/MySQL service, kiểm tra lại mật khẩu `root` trong file kết nối.
3. **`Unknown database 'cinema_schedule'`:**
   - *Nguyên nhân:* Chưa chạy file script SQL tạo cơ sở dữ liệu.
   - *Cách giải quyết:* Mở MySQL Workbench và chạy file `database/cinema_schedule.sql`.
4. **`Duplicate entry ... for key 'uk_seat'` khi đặt vé:**
   - *Nguyên nhân:* Ghế ngồi này đã có người khác đặt trong cùng suất chiếu (Do vi phạm ràng buộc `UNIQUE` trong database).
   - *Cách giải quyết:* Hiển thị thông báo `JOptionPane` nhắc khách hàng chọn ghế khác. Đây là hành vi đúng của hệ thống.
5. **Git Push bị từ chối (`rejected - non-fast-forward`):**
   - *Nguyên nhân:* Trên GitHub có code mới hơn code trên máy bạn.
   - *Cách giải quyết:* Chạy lệnh `git pull origin <ten-nhanh>` để đồng bộ code về máy trước khi push lên.

---

## 📌 PHẦN IX – CHECKLIST TRƯỚC KHI NỘP ĐỒ ÁN

- [ ] Tất cả các thành viên đã chạy thử thành công project trên NetBeans.
- [ ] Lệnh `mvn clean compile` chạy hoàn tất không có lỗi cảnh báo nghiêm trọng.
- [ ] Cơ sở dữ liệu MySQL đã có đầy đủ bảng và chạy được dữ liệu mẫu.
- [ ] Không có file chứa mật khẩu cá nhân nào bị đưa lên GitHub.
- [ ] Các Pull Request đã được review và gộp hoàn tất vào nhánh `develop` và `main`.
