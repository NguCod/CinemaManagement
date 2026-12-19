# Hướng dẫn đóng góp (Contributing Guidelines)

Quy tắc làm việc nhóm cho dự án **Cinema Management System**:

1. **Không commit mật khẩu:** Tuyệt đối không đưa file chứa thông tin đăng nhập database thật lên GitHub. Sử dụng `.gitignore` đúng quy định.
2. **Không sửa file dùng chung khi chưa thống nhất:**
   - File dùng chung quan trọng: `BookingDAO.java` (Hùng và Khải cùng phụ trách).
   - Hùng và Khải phải thống nhất tên phương thức trước khi viết code.
3. **Quy tắc Git Branch:**
   - Tuyệt đối không commit trực tiếp lên nhánh `main`.
   - Mỗi thành viên làm việc trên nhánh `feature/<ten-chuc-nang>` xuất phát từ `develop`.
   - Tạo Pull Request vào `develop` sau khi hoàn thành và test kỹ.
4. **Quy tắc JDBC:**
   - Bắt buộc dùng `PreparedStatement` chống SQL Injection.
   - Luôn dùng `try-with-resources` để tự động đóng kết nối.
   - Không viết câu SQL trực tiếp trong các lớp giao diện (UI).
5. **Quy tắc đặt tên:**
   - Package viết thường (`model`, `dao`, `ui`, `connection`).
   - Tên Class viết hoa chữ cái đầu mỗi từ (`MovieDAO`, `MainFrame`).
   - Tên phương thức/biến theo chuẩn camelCase (`getAllMovies`, `customerName`).
