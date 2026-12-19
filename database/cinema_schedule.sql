-- =====================================================
-- Cinema Management System - file SQL
-- Ten database: cinema_schedule (KHONG doi ten)
-- Chay tu tren xuong duoi trong MySQL Workbench / mysql CLI
-- =====================================================

CREATE DATABASE IF NOT EXISTS cinema_schedule
  CHARACTER SET utf8mb4
  COLLATE utf8mb4_unicode_ci;

USE cinema_schedule;

-- Xoa tu duoi len de kham phuc loi khoa ngoai
DROP TABLE IF EXISTS bookings;
DROP TABLE IF EXISTS showtimes;
DROP TABLE IF EXISTS movies;

-- =====================================================
-- 1. BANG PHIM
-- =====================================================
CREATE TABLE movies (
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
CREATE TABLE showtimes (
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
CREATE TABLE bookings (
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
-- DU LIEU MAU (hop le, khong vi pham khoa ngoai/unique)
-- =====================================================
INSERT INTO movies (title, genre, duration_min, release_year, description) VALUES
('The Wandering Earth 2',               'Khoa hieu',     149, 2023, 'Phim lieu thuyen nien dien hinh mau'),
('Oppenheimer',                         'Truyen thu',    180, 2023, 'Lai suot cuoc doi cuu the gi'),
('Doraemon: Nobita va Quoc gia Nhat Ban','Gia dinh',     105, 2020, 'Phim hoat hinh gia dinh');

INSERT INTO showtimes (movie_id, room_code, show_date, start_time, price) VALUES
(1, 'PHONG 1', '2026-12-20', '15:00:00', 55000.00),
(1, 'PHONG 2', '2026-12-20', '18:30:00', 60000.00),
(2, 'PHONG 1', '2026-12-21', '20:00:00', 70000.00),
(3, 'PHONG 2', '2026-12-22', '10:00:00', 45000.00);

INSERT INTO bookings (showtime_id, customer_name, customer_phone, seat_number) VALUES
(1, 'Nguyen Van A',  '0900000001', 'A1'),
(1, 'Tran Thi B',    '0900000002', 'A2'),
(2, 'Le Van C',      '0900000003', 'B5');
