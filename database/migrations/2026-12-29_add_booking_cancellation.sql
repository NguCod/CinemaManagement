-- Chạy MỘT LẦN trên database cinema_schedule ĐÃ TỒN TẠI.
-- Nếu bạn tạo database mới bằng cinema_schedule.sql thì KHÔNG cần chạy file migration này.
USE cinema_schedule;

ALTER TABLE bookings
  DROP INDEX uk_seat,
  ADD COLUMN status VARCHAR(20) NOT NULL DEFAULT 'CONFIRMED' AFTER booked_at,
  ADD COLUMN active_seat VARCHAR(10)
    GENERATED ALWAYS AS (CASE WHEN status = 'CONFIRMED' THEN seat_number ELSE NULL END) STORED,
  ADD UNIQUE KEY uk_active_seat (showtime_id, active_seat);
