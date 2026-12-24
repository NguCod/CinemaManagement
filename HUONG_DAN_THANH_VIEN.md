# 📖 HƯỚNG DẪN CÀI ĐẶT VÀ VẬN HÀNH DỰ ÁN CHO THÀNH VIÊN
## Đồ án: Cinema Management System (Quản lý Suất chiếu Phim và Đặt vé)

**Công nghệ sử dụng:** Java, Java Swing, JDBC, MySQL, Apache NetBeans, Maven, Git & GitHub  
**Quy mô nhóm:** 5 thành viên (Lân, Quốc, Hùng, Khải, Tú)  

---

> ⚠️ **LƯU Ý QUAN TRỌNG:** 
> Tài liệu này được biên soạn theo hình thức **cầm tay chỉ việc** dành cho các thành viên mới bắt đầu. Hãy đọc kỹ và thực hiện lần lượt từng bước, tuyệt đối không bỏ qua các bước kiểm tra (verify).

---

## 📑 MỤC LỤC
- [PHẦN A – Chuẩn bị và cài đặt JDK 21](#phần-a--chuẩn-bị-và-cài-đặt-jdk-21)
- [PHẦN B – Cài đặt Apache Maven 3.10.3](#phần-b--cài-đặt-apache-maven-3103)
- [PHẦN C – Cài đặt và cấu hình Apache NetBeans](#phần-c--cài-đặt-và-cấu-hình-apache-netbeans)
- [PHẦN D – Cài đặt MySQL Server 8 và MySQL Workbench](#phần-d--cài-đặt-mysql-server-8-và-mysql-workbench)
- [PHẦN E – Tạo Cơ sở dữ liệu từ file SQL](#phần-e--tạo-cơ-sở-dữ-liệu-từ-file-sql)
- [PHẦN F – Tìm hiểu về JDBC và MySQL Connector/J trong Maven](#phần-f--tìm-hiểu-về-jdbc-và-mysql-connectorj-trong-maven)
- [PHẦN G – Cấu hình tệp kết nối local (`db-local.properties`)](#phần-g--cấu-hình-tệp-kết-nối-local-db-localproperties)
- [PHẦN H – Kiểm tra kết nối Java với MySQL](#phần-h--kiểm-tra-kết-nối-java-với-mysql)
- [PHẦN I – Kiểm tra và Build project bằng Maven](#phần-i--kiểm-tra-và-build-project-bằng-maven)
- [PHẦN J – Chạy ứng dụng Java Swing](#phần-j--chạy-ứng-dụng-java-swing)
- [PHẦN K – Quy ước thiết kế giao diện bằng GUI Builder (Matisse)](#phần-k--quy-ước-thiết-kế-giao-diện-bằng-gui-builder-matisse)
- [PHẦN L – Quy trình làm việc nhóm qua Git & GitHub & Phân công Branch](#phần-l--quy-trình-làm-việc-nhóm-qua-git--github--phân-công-branch)
- [PHẦN N – Giao diện "Dark Cinema" & Sử dụng `ThemeManager`](#phần-n--giao-diện-dark-cinema--sử-dụng-thememanager)
- [PHẦN O – Checklist hoàn thành](#phần-o--checklist-hoàn-thành)

---

## PHẦN A – Chuẩn bị và cài đặt JDK 21

Dự án sử dụng **JDK 21** làm môi trường phát triển chính và biên dịch mã nguồn tương thích với chuẩn Java 17.

1. **Tải bộ cài JDK 21:**
   - Truy cập trang chính thức: [Oracle JDK 21 Downloads](https://www.oracle.com/java/technologies/downloads/#java21).
   - Chọn tab **Windows**, tải xuống tệp cài đặt **Windows x64 Installer** (ví dụ: `jdk-21_windows-x64_bin.exe`).
2. **Cài đặt:**
   - Nhấp đúp vào tệp vừa tải và làm theo hướng dẫn (Next ➔ Next).
   - Ghi nhớ thư mục cài đặt mặc định hoặc đổi sang thư mục riêng của bạn (ví dụ: `F:\jdk21`).
3. **Cấu hình biến môi trường (Environment Variables trên Windows):**
   - Nhấn phím Windows, gõ tìm kiếm `Environment Variables` chọn *Edit the system environment variables*.
   - Nhấn nút **Environment Variables...** ở góc dưới bên phải.
   - Tại mục *System variables*, nhấn **New...** để tạo biến môi trường mới:
     - Variable name: `JAVA_HOME`
     - Variable value: `F:\jdk21` *(Thay bằng đường dẫn thực tế trên máy bạn)*
   - Tìm biến `Path` trong danh sách System variables, nhấn **Edit...**, chọn **New** và thêm dòng sau vào:
     `%JAVA_HOME%\bin`
   - Nhấn **OK** để lưu lại tất cả các cửa sổ.
4. **Kiểm tra trên PowerShell:**
   - Mở một cửa sổ **PowerShell mới** (nếu đang mở sẵn PowerShell cũ, hãy tắt đi mở lại) và nhập các lệnh sau:
     ```powershell
     java -version
     javac -version
     where.exe java
     $env:JAVA_HOME
     ```
   - **Kết quả mong đợi:** Hiển thị phiên bản Java 21 (`java version "21..."`), đường dẫn `where.exe` trỏ đúng vào thư mục cài đặt và `$env:JAVA_HOME` trả về đúng đường dẫn.
   - *Lưu ý:* Nếu máy bạn có cài phiên bản Java cũ hơn, hãy kiểm tra thứ tự trong `Path` (đưa dòng `%JAVA_HOME%\bin` lên trên cùng). Nếu cần thay đổi tạm thời trong cửa sổ PowerShell hiện tại, chạy lệnh:
     ```powershell
     $env:Path = "$env:JAVA_HOME\bin;$env:Path"
     ```

---

## PHẦN B – Cài đặt Apache Maven 3.10.3

Maven giúp quản lý thư viện tự động (như driver MySQL) mà không cần thủ công copy tệp JAR.

1. **Tải Apache Maven:**
   - Truy cập trang chính thức: [Apache Maven Download](https://maven.apache.org/download.cgi).
   - Tìm mục *Files*, tải xuống tệp **Binary zip archive** (ví dụ: `apache-maven-3.10.3-bin.zip`). *Không* tải tệp Source.
2. **Cài đặt:**
   - Giải nén tệp zip vừa tải vào một thư mục trên máy tính (ví dụ: `F:\apache-maven-3.10.3`).
3. **Cấu hình biến môi trường:**
   - Mở lại cửa sổ *Environment Variables*.
   - Nhấn **New...** tại System variables:
     - Variable name: `MAVEN_HOME`
     - Variable value: `F:\apache-maven-3.10.3` *(Thay bằng đường dẫn thực tế)*
   - Chỉnh sửa biến `Path`, thêm dòng mới:
     `%MAVEN_HOME%\bin`
   - Nhấn **OK** để lưu.
4. **Kiểm tra trên PowerShell:**
   - Mở cửa sổ **PowerShell mới** và nhập:
     ```powershell
     mvn -version
     ```
   - **Kết quả mong đợi:** Hiển thị thông tin phiên bản Apache Maven 3.10.3, Java version 21, và `Maven home` trỏ đúng đến thư mục giải nén.

---

## PHẦN C – Cài đặt và cấu hình Apache NetBeans

NetBeans là IDE được khuyên dùng để phát triển giao diện Java Swing trong đồ án.

1. **Tải và cài đặt NetBeans:**
   - Tải **NetBeans 32** (phiên bản đã xác nhận chạy được GUI Builder trên project Maven này): [Apache NetBeans Download](https://netbeans.apache.org/front/main/download/nb32/).
   - Nếu NetBeans của bạn đã có sẵn, đảm bảo **cùng phiên bản 32** với cả nhóm (xem PHẦN K).
2. **Cấu hình Java Platform trong NetBeans:**
   - Khởi động NetBeans.
   - Trên thanh menu, chọn **Tools** ➔ **Java Platforms**.
   - Nhấn nút **Add Platform...**, chọn **Java Standard Edition**, nhấn *Next*.
   - Trỏ đường dẫn đến thư mục cài đặt JDK 21 của bạn (`F:\jdk21`), nhấn *Finish*.
3. **Mở project trong NetBeans:**
   - Chọn **File** ➔ **Open Project...**, duyệt đến thư mục dự án `CinemaManagement` (ví dụ `F:\JavaCuoiKy`), nhấn *Open Project*.
   - NetBeans sẽ nhận diện đây là project Maven, tự động đọc `pom.xml` và tải về thư viện cần thiết.
   - Nhấp chuột phải vào tên project chọn **Properties** ➔ mục *Libraries* (hoặc *Build* ➔ *Compile*), đảm bảo **Java Platform** đang chọn là JDK 21.
   - *Lưu ý quan trọng:* `pom.xml` của project được cấu hình target release là Java 17 (`<maven.compiler.release>17</maven.compiler.release>`), cho phép chạy ổn định trên JDK 17 trở lên mà không cần thay đổi gì.

---

## PHẦN D – Cài đặt MySQL Server 8 và MySQL Workbench

1. **Tải MySQL Installer:**
   - Truy cập: [MySQL Community Downloads](https://dev.mysql.com/downloads/installer/).
   - Tải xuống tệp cài đặt cho Windows (chọn bản có dung lượng lớn hơn để có sẵn bộ cài offline).
2. **Các bước cài đặt qua MySQL Installer:**
   - Chạy tệp cài đặt.
   - Tại màn hình *Setup Type*, chọn **Full** (để cài đặt đầy đủ MySQL Server, MySQL Workbench và các công cụ hỗ trợ).
   - Nhấn *Next* qua các bước kiểm tra yêu cầu và tiến hành *Execute* để cài đặt các gói phần mềm.
   - Tới bước cấu hình (Configuration):
     - *Config Type:* Chọn **Development Computer**.
     - *TCP/IP:* Giữ nguyên cổng mặc định **3306**.
     - *Authentication Method:* Chọn **Use Strong Password Encryption for Authentication**.
     - *Accounts and Roles:* Đặt mật khẩu cho tài khoản quản trị **root** (ví dụ: `javacuoiky` hoặc mật khẩu riêng của bạn). **Hãy ghi nhớ mật khẩu này!**
     - *Windows Service:* Đặt tên dịch vụ là `MySQL80`, chọn *Start the MySQL Server at System Startup*, chọn *Standard System Account*.
   - Nhấn *Execute* để hoàn tất áp dụng cấu hình.
3. **Kiểm tra dịch vụ trên Windows:**
   - Nhấn `Win + R`, gõ `services.msc`, nhấn Enter.
   - Tìm đến dịch vụ có tên **MySQL80** và đảm bảo trạng thái đang là **Running**.

---

## PHẦN E – Tạo Cơ sở dữ liệu từ file SQL

1. Mở **MySQL Workbench**.
2. Tại màn hình trang chủ, nhấp vào kết nối **Local instance MySQL80**.
3. Nhập mật khẩu tài khoản `root` mà bạn đã thiết lập ở Phần D.
4. Trên thanh menu, chọn **File** ➔ **Open Script...**, trỏ đến tệp `database/cinema_schedule.sql` nằm trong thư mục dự án của bạn (`F:\JavaCuoiKy\database\cinema_schedule.sql`).
5. Nhấn vào biểu tượng **Sét (Execute)** hoặc nhấn phím `Ctrl + Shift + Enter` để chạy toàn bộ script.
6. Quan sát khung *Action Output* ở bên dưới để đảm bảo không có thông báo lỗi.
7. Tại khung *Navigator* bên trái, nhấp chuột phải vào vùng trống và chọn **Refresh All**. Bạn sẽ thấy xuất hiện cơ sở dữ liệu **`cinema_schedule`**.
8. Mở cửa sổ SQL Query mới và chạy lệnh kiểm tra nhanh:
   ```sql
   USE cinema_schedule;
   SHOW TABLES;
   ```
   **Kết quả mong đợi:** Trả về danh sách 3 bảng:
   - `movies` (Bảng quản lý phim)
   - `showtimes` (Bảng quản lý suất chiếu)
   - `bookings` (Bảng quản lý vé đặt)

---

## PHẦN F – Tìm hiểu về JDBC và MySQL Connector/J trong Maven

- **JDBC (Java Database Connectivity):** Là API chuẩn của Java giúp ứng dụng kết nối và thực thi câu lệnh SQL với các hệ quản trị cơ sở dữ liệu quan hệ.
- **MySQL Connector/J:** Là thư viện driver cung cấp mã nguồn hiện thực hóa JDBC cho MySQL.
- Trong dự án này, thư viện đã được cấu hình tự động thông qua Maven tại tệp `pom.xml`:
  ```xml
  <dependency>
      <groupId>com.mysql</groupId>
      <artifactId>mysql-connector-j</artifactId>
      <version>8.0.33</version>
  </dependency>
  ```
  Bạn **không cần** phải tự tải tệp `.jar` bên ngoài hay add thủ công vào NetBeans. Maven sẽ tự động tải về thư mục cục bộ khi mở project.

---

## PHẦN G – Cấu hình tệp kết nối local (`db-local.properties`)

Lớp `connection.DBConnection.java` trong project hỗ trợ cơ chế cấu hình linh hoạt theo thứ tự ưu tiên:
1. **Biến môi trường:** `CINEMA_DB_USER` và `CINEMA_DB_PASSWORD`.
2. **Tệp cấu hình:** `db-local.properties` đặt tại thư mục gốc của project (được tạo bản sao từ tệp mẫu `db-local.properties.example`).
3. **Giá trị mặc định:** `root` và mật khẩu rỗng `""`.

### Hướng dẫn thành viên thực hiện cấu hình local:
1. Mở thư mục gốc project (`F:\JavaCuoiKy`).
2. Tìm tệp mẫu có tên **`db-local.properties.example`**.
3. Sao chép (Copy) tệp này và đổi tên bản sao thành **`db-local.properties`**.
4. Mở tệp `db-local.properties` bằng trình soạn thảo (Notepad, VS Code, NetBeans).
5. Điền `db.user` và `db.password` MySQL của máy cá nhân theo đúng tên thuộc tính trong file mẫu:
   ```properties
   db.user=root
   db.password=Mật_khẩu_MySQL_của_bạn
   ```
6. Lưu tệp lại.
7. **Lưu ý quan trọng:** 
   - Không được sửa trực tiếp mật khẩu bên trong mã nguồn `DBConnection.java`.
   - Tuyệt đối không commit tệp `db-local.properties` lên GitHub (tệp này đã được `.gitignore` bảo vệ).
   - API `DBConnection.getConnection()` được giữ nguyên hoàn toàn, các DAO không phải sửa đổi gì.

---

## PHẦN H – Kiểm tra kết nối Java với MySQL

Lớp `connection.DBConnection.java` cung cấp phương thức `main()` để kiểm tra nhanh kết nối.

1. Mở tệp `src/main/java/connection/DBConnection.java` trong NetBeans.
2. Nhấp chuột phải vào vùng soạn thảo mã nguồn, chọn **Run File** (hoặc nhấn phím `Shift + F6`).
3. Quan sát cửa sổ **Output** bên dưới NetBeans.
4. **Kết quả thành công mong đợi:**
   ```text
   Dang kiem tra ket noi database 'cinema_schedule'...
   Ket noi THANH CONG! Database: cinema_schedule
   ```
5. **Nếu gặp lỗi phổ biến:**
   - *Access denied for user 'root'@'localhost':* Sai mật khẩu trong `db-local.properties`. Hãy kiểm tra lại mật khẩu MySQL của bạn.
   - *Communications link failure:* Dịch vụ MySQL80 chưa được khởi động. Hãy kiểm tra lại `services.msc`.
   - *Unknown database 'cinema_schedule':* Chưa chạy tệp script `database/cinema_schedule.sql` ở Phần E.

---

## PHẦN I – Kiểm tra và Build project bằng Maven

1. Mở cửa sổ **PowerShell** và chuyển đến thư mục gốc của project:
   ```powershell
   cd F:\JavaCuoiKy
   ```
2. Chạy lệnh làm sạch và biên dịch project:
   ```powershell
   mvn clean compile
   ```
3. **Kết quả mong đợi:**
   ```text
   [INFO] ------------------------------------------------------------------------
   [INFO] BUILD SUCCESS
   [INFO] ------------------------------------------------------------------------
   ```
   Thông báo này xác nhận toàn bộ 15 tệp nguồn Java trong project đã được biên dịch thành công mà không có lỗi cú pháp hay thiếu thư viện.

---

## PHẦN J – Chạy ứng dụng Java Swing

1. Trong NetBeans, mở tệp `src/main/java/Main.java`.
2. Nhấp chuột phải chọn **Run File** (hoặc nhấn `Shift + F6`), hoặc nhấn nút **Run Project (F6)** trên thanh công cụ.
3. Cửa sổ giao diện chính **`MainFrame`** sẽ xuất hiện, bao gồm 5 tab chức năng được phân công cho 5 thành viên:
   - Tab 1: 🎬 Quản lý Phim (Lân)
   - Tab 2: 🕒 Quản lý Suất chiếu (Quốc)
   - Tab 3: 🎟️ Đặt vé (Hùng)
   - Tab 4: 📋 Quản lý & Hủy vé (Khải)
   - Tab 5: 📊 Thống kê (Tú)

---

## PHẦN K – Quy ước thiết kế giao diện bằng GUI Builder (Matisse)

> **Đã xác nhận thực tế (20/12/2026):** GUI Builder của NetBeans (Swing GUI Forms / Matisse) **hoạt động được trên project Maven này**. Mỗi Form gồm 2 file cùng tên: `TenClass.java` + `TenClass.form`. **Không cần thêm dependency vào `pom.xml`.**
> Tuy nhiên, mỗi panel (MoviePanel, ShowtimePanel, ...) vẫn đang là Java code thủ công. **Việc chuyển panel sang Form là TỰ NGUYỆN từng người / từng panel**, không bắt buộc cả project. Xem quy định trong `QuyUoc.md` (mục *Quy ước GUI Builder*).

### 1. Tạo một JPanel Form mới
1. Mở NetBeans, cây project, trỏ đến package `ui` (đường dẫn `src/main/java/ui`).
2. Chuột phải vào thư mục `ui` ➔ **New** ➔ **Java Swing** ➔ chọn **JPanel** ➔ nhập tên (ví dụ `MyFormPanel`) ➔ nhấn *Finish*.
3. NetBeans tạo **cùng lúc** 2 file: `MyFormPanel.java` + `MyFormPanel.form` nằm cạnh nhau trong package `ui`.
4. *Với class panel ĐANG CÓ SẴN* (ví dụ `MoviePanel.java`): chuột phải vào file `.java` ➔ **Create Form for Class...** (nếu menu có) để thêm file `.form` tương ứng.

### 2. Chuyển đổi giữa tab Design và Source
- Trên cùng editor, đầu màn hình có 2 tab: **Design** (khung kéo-thả) và **Source** (code Java).
- Nhấn **Design** để kéo-thả component, nhấn **Source** để viết code xử lý.
- Mọi thay đổi trong Design sẽ tự sinh lại vùng *Generated Code* trong Source — **đó là lý do không được sửa tay vùng này**.

### 3. Kéo-thả các component
- Thanh công cụ component nằm ở **phải màn hình** (Component Palette): nhóm *Basic*, *Buttons*, *Tables*...
- Kéo component thả lên canvas:
  - **JLabel** – ghi chú/nhãn tiêu đề (vd `lblTitle`).
  - **JTextField** – nhập 1 dòng (vd `txtMovieName`).
  - **JButton** – nút bấm (vd `btnAdd`).
  - **JTable** – bảng dữ liệu (vd `tblMovies`). *Mẹo: luôn bọc JTable trong một **JScrollPane** (kéo JScrollPane lên, kéo JTable vào trong nó) để có thanh cuộn khi dữ liệu dài.*
  - Các component khác: **JComboBox** (chọn phim, chọn suất chiếu), **JCheckBox**, **JTextArea** (mô tả dài), **JDateChooser** không có sẵn – dùng JTextField cho ngày.

### 4. Đặt tên biến component (BẮT BUỘC)
Tên biến = tiền tố loại component + camelCase, để đọc code không cần nhìn lại Form:

| Tiền tố | Component | Ví dụ |
|---|---|---|
| `lbl` | JLabel | `lblMovieName` |
| `txt` | JTextField | `txtMovieName` |
| `btn` | JButton | `btnAdd`, `btnSearch` |
| `tbl` | JTable | `tblMovies` |
| `cbo` | JComboBox | `cboMovies` |
| `pan` | JPanel | `panForm` |
| `chk` | JCheckBox | `chkAvailable` |

Khi đặt tên: nhấn đúp vào component trên canvas (tab Design) ➔ đổi tên ở khung *Properties* bên phải (trường *Name*) ➔ tên này chính là tên biến Java được sinh ra.

### 5. Xử lý sự kiện nút bấm
1. Trong tab **Design**, nhấn **đúp chuột** lên nút (vd `btnAdd`) ➔ NetBeans tự sinh method `btnAddActionPerformed(ActionEvent e)` và chèn vào class.
2. Bên trong method đó, viết logic của bạn (gọi DAO, kiểm tra dữ liệu...):
   ```java
   private void btnAddActionPerformed(java.awt.event.ActionEvent evt) {
       // 1. Validate đầu vào
       if (txtMovieName.getText().isBlank()) {
           JOptionPane.showMessageDialog(this, "Tên phim không được để trống!");
           return;
       }
       // 2. Gọi DAO (KHÔNG viết SQL ở đây)
       Movie m = new Movie(0, txtMovieName.getText(), txtGenre.getText(),
               Integer.parseInt(txtDuration.getText()),
               Integer.parseInt(txtYear.getText()), txtDesc.getText());
       new MovieDAO().insertMovie(m);
       // 3. Làm mới bảng
       refreshTable();
   }
   ```
3. *Lưu ý:* method sự kiện này được Matisse sinh ra nhưng **bạn tự viết nội dung bên trong** — nó nằm ngoài vùng *Generated Code*.

### 6. Quy tắc vàng cho GUI Builder (đọc kỹ!)
- ⛔ **KHÔNG** tự chỉnh sửa thủ công vùng *Generated Code* (đoạn `initComponents()` và các khai báo biến có đánh dấu `<editor-fold defaultstate="collapsed" desc="Generated Code">`) — thay đổi layout phải làm trong tab **Design**, Matisse sẽ sinh lại code.
- ✅ **Commit cả 2 file** `.java` **và** `.form` cùng 1 commit (thiếu 1 file, máy người khác sẽ vỡ Form).
- ✅ **Toàn nhóm dùng NetBeans 32** để tránh khác biệt định dạng file `.form` giữa các máy.
- ✅ **Mỗi Form có đúng 1 người phụ trách** (theo phân công ở PHẦN L). Không chỉnh sửa Form của người khác.
- ✅ **Phạm vi:** Matisse chỉ quản lý *thiết kế giao diện*. DAO, Model, `DBConnection`, logic nghiệp vụ **vẫn viết Java thủ công** như quy tắc hiện hành.
- ✅ **Giữ nguyên** constructor không-tham-số, tên class và các phương thức công khai của panel để `MainFrame` và các thành viên khác không bị vỡ tích hợp.

---

## PHẦN L – Quy trình làm việc nhóm qua Git & GitHub & Phân công Branch

Để đảm bảo không xảy ra xung đột (conflict) mã nguồn giữa 5 thành viên, nhóm tuân thủ nghiêm ngặt quy trình làm việc với Git và phân công branch cụ thể:

### 1. Phân công Branch cho 5 thành viên:
- **Lân:** Nhánh **`feature/movie`** (Quản lý Phim)
- **Quốc:** Nhánh **`feature/showtime`** (Quản lý Suất chiếu)
- **Hùng:** Nhánh **`feature/booking`** (Đặt vé & chọn ghế)
- **Khải:** Nhánh **`feature/booking-management`** (Quản lý & Hủy vé)
- **Tú:** Nhánh **`feature/statistics`** (Kết nối, MainFrame & Thống kê)

### 2. Các bước thao tác Git hàng ngày:
1. **Clone hoặc Pull code mới nhất từ nhánh `develop`:**
   ```powershell
   git switch develop
   git pull origin develop
   ```
2. **Chuyển sang nhánh tính năng cá nhân của bạn (ví dụ Lân):**
   ```powershell
   git switch feature/movie
   git merge develop
   ```
3. **Thực hiện code, kiểm tra `mvn clean compile`, sau đó commit và push:**
   ```powershell
   git status
   git add .
   git commit -m "feat(movie): hoàn thành giao diện quản lý phim"
   git push origin feature/movie
   ```
    - *Nếu bạn có dùng GUI Builder (Matisse):* `git add .` phải bao gồm **cả** file `.java` **và** `.form` của Form — kiểm tra bằng `git status` trước khi commit. Không bao giờ commit chỉ 1 trong 2.

4. **Tạo Pull Request:** Truy cập GitHub và tạo PR từ nhánh cá nhân của bạn vào nhánh `develop` để nhóm review trước khi gộp code.

---

## PHẦN N – Giao diện "Dark Cinema" & Sử dụng `ThemeManager`

Toàn bộ ứng dụng sử dụng chung phong cách giao diện **Dark Cinema** (nền tối, điểm nhấn đỏ điện ảnh, bảng màu đồng bộ qua FlatLaf 3.8). 

### 1. `ThemeManager` hoạt động như thế nào?
- **Nằm tại:** `src/main/java/ui/theme/ThemeManager.java`.
- **Nguyên tắc tập trung:** Toàn bộ màu sắc (`BACKGROUND`, `PANEL_BG`, `ACCENT`...) được cấu hình tại một nơi duy nhất. Các component chuẩn của Swing (TextField, Button, Table, Tab, ScrollPane, OptionPane...) tự động nhận diện thông qua cơ chế `UIManager` của FlatLaf.
- **Khởi tạo ở đâu?** Trong `Main.java`, phương thức `ThemeManager.apply()` **phải được gọi đầu tiên** trước khi khởi tạo bất kỳ cửa sổ hay component Swing nào.

### 2. Hướng dẫn dành cho thành viên khi tạo panel mới (vd ShowtimePanel, BookingPanel...)
Bạn **không cần** tự viết code cấu hình màu sắc cho từng nút hay ô nhập. FlatLaf và `ThemeManager` đã lo sẵn cho bạn. 

#### a) Sử dụng Button chuẩn
Khi kéo thả button trong Matisse hoặc tạo code thủ công, nút sẽ tự động có bo góc (`Button.arc = 14`), màu nền tối sang trọng và hiệu ứng hover. Nếu bạn muốn làm nổi bật nút chính (ví dụ nút *Thêm*, *Xác nhận*):
```java
// Đặt màu nhấn đỏ điện ảnh cho nút quan trọng
ThemeManager.stylePrimaryButton(btnConfirm);

// Các nút phụ (Sửa, Xóa, Làm mới) giữ màu trung tính
ThemeManager.styleButton(btnEdit);
```

#### b) Tiêu đề khung (Border)
Thay vì dùng viền mặc định của NetBeans (thường có màu tím hoặc xanh sáng không hợp tông), hãy dùng tiêu đề khung chuẩn Dark Cinema:
```java
panForm.setBorder(ThemeManager.titleBorder("THÔNG TIN SUẤT CHIẾU"));
```

#### c) Vẽ banner điện ảnh (Java2D đơn giản)
Nếu panel của bạn cần một không gian trực quan hơn ở nền, bạn có thể gọi helper vẽ banner gradient kết hợp ánh đèn rạp trực tiếp trong phương thức `paintComponent` của JPanel (không cần tệp ảnh ngoài):
```java
@Override
protected void paintComponent(Graphics g) {
    super.paintComponent(g);
    ThemeManager.paintBanner(g, getWidth(), getHeight());
}
```

### 3. Ví dụ mẫu cho một Panel chuẩn Dark Cinema
```java
package ui;

import ui.theme.ThemeManager;
import java.awt.Graphics;

public class ShowtimePanel extends javax.swing.JPanel {
    public ShowtimePanel() {
        initComponents(); // Do NetBeans Matisse sinh ra
        
        // Tùy chỉnh nhẹ ngoài vùng Generated Code
        panShowtime.setBorder(ThemeManager.titleBorder("QUẢN LÝ SUẤT CHIẾU"));
        ThemeManager.stylePrimaryButton(btnAddShowtime);
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        ThemeManager.paintBanner(g, getWidth(), getHeight());
    }
    
    // ... các sự kiện và logic DAO khác ...
}
```

> **Lưu ý quan trọng:** Tuyệt đối **không** sửa thủ công vùng *Generated Code* (`initComponents()`) do NetBeans Matisse sinh ra trong file `.java`. Mọi tùy chỉnh màu sắc, font chữ hãy thực hiện qua `ThemeManager` hoặc gọi trong phần constructor **sau** dòng `initComponents();`.

### 4. Ba điểm khác cần biết (đã có sẵn trong repo, không phải làm lại)

1. **FlatLaf 3.8** đã được khai báo trong `pom.xml`. Khi bạn chạy `mvn clean compile` lần đầu, Maven tự tải thư viện về — không cần cài đặt thủ công.
2. **Lỗi "Public Key Retrieval is not allowed"** khi kết nối MySQL 8: đã được xử lý sẵn trong `DBConnection.java` (thêm `allowPublicKeyRetrieval=true` vào JDBC URL). Nếu vẫn gặp lỗi, kiểm tra lại `db-local.properties` (xem PHẦN G) và đảm bảo MySQL đang chạy — **không** tự xóa tham số này.
3. **Kích thước cửa sổ chính**: `MainFrame.java` cố định **1253 × 804** và khóa không cho đổi kích thước (`setResizable(false)`), tự canh giữa màn hình. Khi phát triển panel mới, **không** đổi kích thước cửa sổ này — nó đã được chỉnh để khớp layout của bảng `MoviePanel`.

> **Quy ước chung cho mọi panel mới:** Sau `initComponents()`, gọi `ThemeManager.stylePrimaryButton(...)` / `styleButton(...)` / `titleBorder(...)` cho các component của bạn, và ghi đè `paintComponent` để vẽ banner như ví dụ ở mục 3. Phần `.form` và vùng *Generated Code* giữ nguyên.

---

## PHẦN O – Checklist hoàn thành

Đánh dấu `[x]` vào các ô bên dưới sau khi bạn đã hoàn thành từng bước:

- [ ] Đã cài đặt JDK 21 và cấu hình biến môi trường `JAVA_HOME`.
- [ ] Đã cài đặt Apache Maven và cấu hình `MAVEN_HOME`.
- [ ] Đã cài đặt NetBeans và thiết lập Java Platform JDK 21.
- [ ] Đã cài đặt MySQL Server 8 và MySQL Workbench thành công.
- [ ] Đã chạy file `database/cinema_schedule.sql` tạo thành công DB `cinema_schedule`.
- [ ] Đã tạo tệp `db-local.properties` từ tệp mẫu `db-local.properties.example` và điền đúng mật khẩu local.
- [ ] Đã chạy thử `DBConnection.java` và nhận thông báo kết nối thành công.
- [ ] Đã chạy lệnh `mvn clean compile` đạt kết quả `BUILD SUCCESS`.
- [ ] Đã chạy thử ứng dụng Java Swing `Main.java` hiển thị thành công 5 tab giao diện.
- [ ] *(Nếu dùng GUI Builder)* Đã thiết kế Form bằng NetBeans 32, đặt tên component theo quy ước `lbl/txt/btn/tbl/cbo` và không sửa tay vùng *Generated Code*.
- [ ] *(Nếu dùng GUI Builder)* Đã commit đồng bộ cả 2 file `.java` + `.form` của Form cùng một commit.
