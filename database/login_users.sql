-- =====================================================
-- Bang tai khoan dang nhap (users) - Cinema Management
-- RUN SAU khi da co database cinema_schedule (cinema_schedule.sql)
--
-- Thiet ke:
-- - Mat khau luu SHA-256 (64 ky tu hex nho), KHONG luu mat khau tho
-- - username UNIQUE -> trung lap se gap loi SQL 1062
--   (xuu ly hien thi: SqlErrors.friendly - "Du lieu trung lap")
-- =====================================================

USE cinema_schedule;

CREATE TABLE IF NOT EXISTS users (
    user_id       INT AUTO_INCREMENT PRIMARY KEY,
    username      VARCHAR(50)  NOT NULL UNIQUE,
    full_name     VARCHAR(100) NOT NULL,
    password_hash CHAR(64)     NOT NULL,
    created_at    TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- Tai khoan dau tien: username "admin" / mat khau "admin123"
-- SHA2('...', 256) cua MySQL 8 tu tinh hash, khong can tinh tay
INSERT INTO users (username, full_name, password_hash)
VALUES ('admin', 'Quan tri vien', SHA2('admin123', 256));
