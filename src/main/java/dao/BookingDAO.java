package dao;

import connection.DBConnection;
import model.Booking;
import model.Movie;
import model.Showtime;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/** DAO đặt vé (Hùng) và quản lý/tìm kiếm/hủy vé (Khải). */
public class BookingDAO {

    // ======================== PHẦN HÙNG: ĐẶT VÉ ========================

    /** Chỉ trả về ghế còn được giữ bởi vé chưa hủy. */
    public List<String> getBookedSeats(int showtimeId) {
        List<String> seats = new ArrayList<>();
        String sql = "SELECT seat_number FROM bookings WHERE showtime_id = ? AND status = 'CONFIRMED'";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, showtimeId);
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) seats.add(rs.getString("seat_number"));
            }
        } catch (SQLException e) {
            System.err.println("Lỗi lấy ghế đã đặt: " + e.getMessage());
        }
        return seats;
    }

    /** Tạo vé mới; vé mới có trạng thái CONFIRMED theo mặc định của CSDL. */
    public boolean bookTicket(Booking booking) {
        if (booking == null || booking.getShowtime() == null) return false;
        String sql = "INSERT INTO bookings (showtime_id, customer_name, customer_phone, seat_number) VALUES (?, ?, ?, ?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, booking.getShowtime().getShowtimeId());
            stmt.setString(2, booking.getCustomerName());
            stmt.setString(3, booking.getCustomerPhone());
            stmt.setString(4, booking.getSeatNumber());
            return stmt.executeUpdate() == 1;
        } catch (SQLException e) {
            System.err.println("Lỗi đặt vé (có thể ghế đã được đặt): " + e.getMessage());
            return false;
        }
    }

    // ================= PHẦN KHẢI: QUẢN LÝ & HỦY VÉ =================

    private static final String SELECT_BOOKINGS =
        "SELECT b.booking_id, b.customer_name, b.customer_phone, b.seat_number, b.booked_at, b.status, " +
        "st.showtime_id, st.room_code, st.show_date, st.start_time, st.price, " +
        "m.movie_id, m.title, m.genre, m.duration_min, m.release_year, m.description " +
        "FROM bookings b JOIN showtimes st ON b.showtime_id = st.showtime_id " +
        "JOIN movies m ON st.movie_id = m.movie_id ";

    /** Lấy toàn bộ vé, cả vé đã hủy để nhân viên tra cứu lịch sử. */
    public List<Booking> getAllBookings() {
        return queryBookings(SELECT_BOOKINGS + "ORDER BY b.booked_at DESC, b.booking_id DESC", null);
    }

    /** Tìm theo mã vé, tên khách, số điện thoại hoặc tên phim. */
    public List<Booking> searchBookings(String keyword) {
        String key = keyword == null ? "" : keyword.trim();
        if (key.isEmpty()) return getAllBookings();
        String sql = SELECT_BOOKINGS +
            "WHERE CAST(b.booking_id AS CHAR) LIKE ? OR b.customer_name LIKE ? " +
            "OR COALESCE(b.customer_phone, '') LIKE ? OR m.title LIKE ? " +
            "ORDER BY b.booked_at DESC, b.booking_id DESC";
        String pattern = "%" + key + "%";
        return queryBookings(sql, stmt -> {
            for (int i = 1; i <= 4; i++) stmt.setString(i, pattern);
        });
    }

    /** Lọc trạng thái: "Tất cả", "CONFIRMED" hoặc "CANCELLED". */
    public List<Booking> getBookingsByStatus(String status) {
        if (status == null || status.equalsIgnoreCase("Tất cả")) return getAllBookings();
        String sql = SELECT_BOOKINGS + "WHERE b.status = ? ORDER BY b.booked_at DESC, b.booking_id DESC";
        return queryBookings(sql, stmt -> stmt.setString(1, status));
    }

    /** Kết hợp tìm kiếm và lọc trạng thái. */
    public List<Booking> searchBookings(String keyword, String status) {
        String key = keyword == null ? "" : keyword.trim();
        boolean filterStatus = status != null && !status.equalsIgnoreCase("Tất cả");
        StringBuilder sql = new StringBuilder(SELECT_BOOKINGS);
        if (!key.isEmpty() || filterStatus) sql.append("WHERE ");
        List<String> conditions = new ArrayList<>();
        if (!key.isEmpty()) conditions.add("(CAST(b.booking_id AS CHAR) LIKE ? OR b.customer_name LIKE ? OR COALESCE(b.customer_phone, '') LIKE ? OR m.title LIKE ?)");
        if (filterStatus) conditions.add("b.status = ?");
        sql.append(String.join(" AND ", conditions));
        sql.append(" ORDER BY b.booked_at DESC, b.booking_id DESC");
        String pattern = "%" + key + "%";
        return queryBookings(sql.toString(), stmt -> {
            int index = 1;
            if (!key.isEmpty()) for (int i = 0; i < 4; i++) stmt.setString(index++, pattern);
            if (filterStatus) stmt.setString(index, status);
        });
    }

    /** Hủy mềm: giữ lịch sử vé và giải phóng ghế để có thể đặt lại. */
    public boolean cancelBooking(int bookingId) {
        String sql = "UPDATE bookings SET status = 'CANCELLED' WHERE booking_id = ? AND status = 'CONFIRMED'";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, bookingId);
            return stmt.executeUpdate() == 1;
        } catch (SQLException e) {
            System.err.println("Lỗi hủy vé: " + e.getMessage());
            return false;
        }
    }

    @FunctionalInterface
    private interface Binder { void bind(PreparedStatement stmt) throws SQLException; }

    private List<Booking> queryBookings(String sql, Binder binder) {
        List<Booking> list = new ArrayList<>();
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            if (binder != null) binder.bind(stmt);
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    Movie movie = new Movie(rs.getInt("movie_id"), rs.getString("title"),
                        rs.getString("genre"), rs.getInt("duration_min"),
                        rs.getInt("release_year"), rs.getString("description"));
                    Showtime showtime = new Showtime(rs.getInt("showtime_id"), movie,
                        rs.getString("room_code"), rs.getDate("show_date"),
                        rs.getTime("start_time"), rs.getBigDecimal("price"));
                    list.add(new Booking(rs.getInt("booking_id"), showtime,
                        rs.getString("customer_name"), rs.getString("customer_phone"),
                        rs.getString("seat_number"), rs.getTimestamp("booked_at"),
                        rs.getString("status")));
                }
            }
        } catch (SQLException e) {
            System.err.println("Lỗi truy vấn danh sách vé: " + e.getMessage());
        }
        return list;
    }
}
