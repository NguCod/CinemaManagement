-- =====================================================
-- Cinema Management System - file SQL
-- Ten database: cinema_schedule (KHONG doi ten)
-- Chay tu tren xuong duoi trong MySQL Workbench / mysql CLI
--
-- Phan biet 2 khu vuc:
--   (1) Tao database + 3 bang   : dung CREATE TABLE IF NOT EXISTS,
--                                 CHUNG KINH DROP - an toan khi ban chay lai
--   (2) Xoa du lieu cu + them moi: dung DELETE thu tu khoa ngoai
--                                  (bookings -> showtimes -> movies),
--                                  co SET SQL_SAFE_UPDATES = 0 de khang phuc
--                                  loi 1175 (Safe Update Mode) khi DB da co truoc
-- File luu UTF-8 (de du tien Viet co dau).
-- =====================================================

CREATE DATABASE IF NOT EXISTS cinema_schedule
  CHARACTER SET utf8mb4
  COLLATE utf8mb4_unicode_ci;

USE cinema_schedule;

-- =====================================================
-- 1. BANG PHIM (chi tao, khong tao lai neu da co)
-- =====================================================
CREATE TABLE IF NOT EXISTS movies (
  movie_id      INT AUTO_INCREMENT PRIMARY KEY,
  title         VARCHAR(150) NOT NULL,
  genre         VARCHAR(100),
  duration_min  INT,
  release_year  INT,
  description   TEXT
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- =====================================================
-- 2. BANG SUAT CHIEU
-- Moi suat: 1 phim + phong + ngay + gio + gia ve
-- khong cho 2 suat trung (phim, phong, ngay, gio)
-- =====================================================
CREATE TABLE IF NOT EXISTS showtimes (
  showtime_id  INT AUTO_INCREMENT PRIMARY KEY,
  movie_id     INT NOT NULL,
  room_code    VARCHAR(20) NOT NULL,          -- vd: "PHONG 1"
  show_date    DATE NOT NULL,
  start_time   TIME NOT NULL,
  price        DECIMAL(10,2) NOT NULL DEFAULT 50000.00,
  UNIQUE KEY uk_showtime (movie_id, room_code, show_date, start_time),
  CONSTRAINT fk_showtime_movie FOREIGN KEY (movie_id)
    REFERENCES movies (movie_id) ON DELETE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- =====================================================
-- 3. BANG VE DA DAT
-- UNIQUE (showtime_id, seat_number): khong dat trung
-- ghe trong cung mot suat chieu
-- =====================================================
CREATE TABLE IF NOT EXISTS bookings (
  booking_id     INT AUTO_INCREMENT PRIMARY KEY,
  showtime_id    INT NOT NULL,
  customer_name  VARCHAR(100) NOT NULL,
  customer_phone VARCHAR(20),
  seat_number    VARCHAR(10) NOT NULL,          -- vd: "A1"
  booked_at      DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
  UNIQUE KEY uk_seat (showtime_id, seat_number),
  CONSTRAINT fk_booking_showtime FOREIGN KEY (showtime_id)
    REFERENCES showtimes (showtime_id) ON DELETE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- =====================================================
-- 4. XOA DU LIEU CU (thu tu khoa ngoai: bookings -> showtimes -> movies)
--    SET SQL_SAFE_UPDATES = 0 de DELETE khong WHERE duoc phep
--    (xua loi 1175 khi Workbench bat Safe Update Mode);
--    bat lai = 1 ngay sau do.
-- =====================================================
SET SQL_SAFE_UPDATES = 0;
DELETE FROM bookings;
DELETE FROM showtimes;
DELETE FROM movies;
SET SQL_SAFE_UPDATES = 1;

-- =====================================================
-- 5. DU LIEU MAU - 23 PHIM (4 anime da xac nhan ra rap Viet Nam + 19 bom tan)
--    ID xac dinh truc tiep de du lieu showtimes/bookings
--    luon gan khop, khong phu thuoc auto_increment hien tai.
--    Thoi luong/nam theo thong tin phat hanh co that.
-- =====================================================
INSERT INTO movies (movie_id, title, genre, duration_min, release_year, description) VALUES
(1,  'One Piece Film: Red',                   'Hoạt hình - Hành động', 118, 2023, 'Uta, nữ ca sĩ bí ẩn, dùng âm nhạc che giấu huyết thống Shirogane; Luffy cùng đồng đội ra tay bảo vệ cô.'),
(2,  'Bảy Viên Ngọc Rồng: Huyền Thoại Broly', 'Hoạt hình - Chiến đấu',  100, 2019, 'Goku và Vegeta đối đầu với Super Saiyan huyền thoại Broly bị Frieza kích hoạt.'),
(3,  'Your Name - Tên cậu là gì?',            'Hoạt hình - Lãng mạn',   107, 2016, 'Thiếu niên thành phố và cô gái vùng quê bỗng dưng hoán đổi cơ thể, cùng nhau tìm lại bản thân.'),
(4,  'Doremon: Nobita và thế giới trong tranh','Hoạt hình - Gia đình',  95, 2024, 'Nobita và Doremon chui vào thế giới của bức tranh, hợp tác với nhân vật trong tranh để trở về.'),
(5,  'Phong Vân Kỳ Hưu 2',                    'Khoa học viễn tưởng',   149, 2023, 'Loài người kéo Trái Đất chạy trốn Mặt Trời đang suy tàn, đối mặt hiểm họa từ Mặt Trăng.'),
(6,  'Avatar: The Way of Water',              'Khoa học viễn tưởng',   193, 2022, 'Gia đình Sully phải rời Pandora khi quân RDA chuẩn bị quay lại phá cây linh hồn, buộc bộ tộc Na''Vi di cư ra biển.'),
(7,  'Oppenheimer',                           'Chiến tranh - Chính kịch', 180, 2023, 'Lịch sử Robert Oppenheimer, người đứng sau dự án Manhattan chế tạo bom nguyên tử.'),
(8,  'Barbie',                                 'Hài - Gia đình',        114, 2023, 'Barbie bị lạc vào thế giới thật để tìm ý nghĩa sự tồn tại của mình.'),
(9,  'Avengers: Endgame',                       'Siêu anh hùng',        181, 2019, 'Các Avengers tập hợp lần cuối, dùng du hành thời gian để đảo ngược thảm họa của Thanos.'),
(10, 'Spider-Man: No Way Home',                 'Siêu anh hùng',        148, 2021, 'Peter Parker nhờ Doctor Strange mở đa vũ trụ, vô tình kéo các phản diện từ những vũ trụ khác đến New York.'),
(11, 'Dune: Part Two',                          'Khoa học viễn tưởng',  166, 2024, 'Paul Atreides liên kết người Fremen để trả thù nhà Harkonnen.'),
(12, 'The Super Mario Bros. Movie',             'Hoạt hình - Gia đình',  96, 2023, 'Princess Peach bị Bowser bắt cóc, Mario và Luigi chui vào Thế giới Nấm để giải cứu.'),
(13, 'Inside Out 2',                            'Hoạt hình - Gia đình',  95, 2024, 'Khi Riley vào tuổi thiếu niên, cảm xúc mới "Lo âu" xuất hiện làm đảo lộn trung tâm điều khiển.'),
(14, 'Deadpool & Wolverine',                    'Siêu anh hùng',        128, 2024, 'Deadpool và Wolverine hợp tác cứu vũ trụ khỏi tay TVA.'),
(15, 'The Incredibles 2',                       'Hoạt hình - Hành động', 118, 2018, 'Gia đình siêu anh hùng đối mặt nữ phản diện The Screenwriter.'),
(16, 'Frozen 2',                                'Hoạt hình - Gia đình',  103, 2019, 'Elsa và Anna hành trình khám phá nguồn gốc sức mạnh băng giá.'),
(17, 'The Lion King',                           'Hoạt hình - Gia đình',  118, 2019, 'Simba trở về lấy lại ngai vua từ tay Scar.'),
(18, 'Black Panther',                           'Siêu anh hùng',        134, 2018, 'T''Challa trở thành vua mới của Wakanda, đối mặt mối đe dọa từ nội bộ và ngoại bang.'),
(19, 'The Batman',                              'Hành động - Trinh thám', 176, 2022, 'Batman năm thứ hai lần theo Riddler và loạt vụ án liên quan tầng lớp thượng lưu Gotham.'),
(20, 'Top Gun: Maverick',                       'Hành động - Chiến tranh', 130, 2022, 'Maverick đào tạo phi công mới để thực hiện nhiệm vụ mà máy bay không người lái không đảm đương nổi.'),
(21, 'The Dark Knight',                         'Hành động - Siêu anh hùng', 152, 2008, 'Batman đối mặt Joker, kẻ đẩy Gotham vào hỗn loạn.'),
(22, 'Inception',                                'Khoa học viễn tưởng - Trinh thám', 148, 2010, 'Cobb thực hiện nhiệm vụ cấy ý tưởng vào giấc ngủ của mục tiêu, trong các tầng giấc mơ chồng chất.'),
(23, 'Lord of the Rings: The Return of the King','Kỳ ảo - Chiến tranh',   201, 2003, 'Frodo và Sam bước lên núi lửa hủy diệt Nhẫn Độc; Aragorn dẫn đại quân tới trận chiến Pelennor Fields.');

-- =====================================================
-- 6. DU LIEU MAU - SUAT CHIEU (10 suat, du khoa ngoai + unique)
-- =====================================================
INSERT INTO showtimes (showtime_id, movie_id, room_code, show_date, start_time, price) VALUES
(1,  1,  'PHONG 1', '2026-12-26', '14:00:00', 55000.00),
(2,  1,  'PHONG 2', '2026-12-26', '17:30:00', 60000.00),
(3,  3,  'PHONG 1', '2026-12-26', '20:00:00', 75000.00),
(4,  7,  'PHONG 3', '2026-12-27', '19:00:00', 80000.00),
(5,  9,  'PHONG 1', '2026-12-27', '21:00:00', 90000.00),
(6,  12, 'PHONG 2', '2026-12-28', '09:30:00', 50000.00),
(7,  4,  'PHONG 3', '2027-01-02', '10:00:00', 50000.00),
(8,  11, 'PHONG 1', '2027-01-03', '15:00:00', 70000.00),
(9,  14, 'PHONG 2', '2027-01-03', '18:00:00', 85000.00),
(10, 20, 'PHONG 3', '2027-01-04', '20:30:00', 90000.00);

-- =====================================================
-- 7. DU LIEU MAU - VE DA DAT (6 ve, du unique (showtime, ghe))
-- =====================================================
INSERT INTO bookings (booking_id, showtime_id, customer_name, customer_phone, seat_number) VALUES
(1, 1, 'Nguyen Van A', '0901000001', 'A1'),
(2, 1, 'Tran Thi B',   '0902000002', 'A2'),
(3, 2, 'Le Van C',     '0903000003', 'B5'),
(4, 3, 'Pham Thi D',   '0904000004', 'C3'),
(5, 5, 'Hoang Van E',  '0905000005', 'D7'),
(6, 9, 'Vo Thi G',     '0906000006', 'A5');

-- =====================================================
-- 8. Kiem tra toan vien du lieu (chay xong phan 7)
-- =====================================================
SELECT COUNT(*) AS so_phim      FROM movies;
SELECT COUNT(*) AS so_suat      FROM showtimes;
SELECT COUNT(*) AS so_ve_dat    FROM bookings;
-- Ket qua mong muon: so_phim = 23, so_suat = 10, so_ve_dat = 6
-- Suat chieu tham chieu phim khong ton tai (khong phai bang 0):
SELECT COUNT(*) AS suat_orphan
FROM showtimes s LEFT JOIN movies m ON s.movie_id = m.movie_id
WHERE m.movie_id IS NULL;
-- Ghe trung trong cung mot suat (khong phai bang 0):
SELECT COUNT(*) AS ghe_trung FROM (
  SELECT showtime_id, seat_number, COUNT(*) c
  FROM bookings GROUP BY showtime_id, seat_number HAVING c > 1
) x;
