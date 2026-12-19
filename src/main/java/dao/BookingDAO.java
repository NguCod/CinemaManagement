package dao;

import connection.DBConnection;
import model.Booking;
import model.Movie;
import model.Showtime;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * BookingDAO - Quan ly dat ve va huy ve.
 * PHAN CONG DAC BIET:
 * - Hùng phụ trách: Đặt vé (bookTicket) và lấy danh sách ghế đã đặt cho suất chiếu (getBookedSeats).
 * - Khải phụ trách: Liệt kê, tìm kiếm vé (getAllBookings, searchBookings) và Hủy vé (cancelBooking).
 */
public class BookingDAO {

    // ==========================================
    // PHAN CUA HÙNG: Đặt vé & Lấy ghế đã đặt
    // ==========================================

    /**
     * Hùng: Lấy danh sách các số ghế (vd: "A1", "A2") đã được đặt cho một suất chiếu cụ thể.
     * Dùng để tô màu đỏ hoặc disable ghế trong giao diện chọn ghế.
     */
    public List<String> getBookedSeats(int showtimeId) {
        List<String> bookedSeats = new ArrayList<>();
        String sql = "SELECT seat_number FROM bookings WHERE showtime_id = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, showtimeId);
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    bookedSeats.add(rs.getString("seat_number"));
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return bookedSeats;
    }

    /**
     * Hùng: Thực hiện đặt vé mới (Insert vào bang bookings).
     * Bắt Unique Constraint (showtime_id, seat_number) nếu ghế đã có người đặt.
     */
    public boolean bookTicket(Booking booking) {
        String sql = "INSERT INTO bookings (showtime_id, customer_name, customer_phone, seat_number) VALUES (?, ?, ?, ?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, booking.getShowtime().getShowtimeId());
            stmt.setString(2, booking.getCustomerName());
            stmt.setString(3, booking.getCustomerPhone());
            stmt.setString(4, booking.getSeatNumber());

            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            // Có thể do vi phạm unique key (ghế đã được đặt trước đó)
            System.err.println("Loi dat ve (co the da trung ghe): " + e.getMessage());
            return false;
        }
    }


    // ==========================================
    // PHAN CUA KHẢI: Quản lý & Hủy vé
    // ==========================================

    /**
     * Khải: Lấy tất cả các vé đã đặt (JOIN suat chieu va phim de hien thi day du).
     */
    public List<Booking> getAllBookings() {
        List<Booking> list = new ArrayList<>();
        String sql = "SELECT b.booking_id, b.customer_name, b.customer_phone, b.seat_number, b.booked_at, " +
                     "st.showtime_id, st.room_code, st.show_date, st.start_time, st.price, " +
                     "m.movie_id, m.title, m.genre, m.duration_min, m.release_year, m.description " +
                     "FROM bookings b " +
                     "JOIN showtimes st ON b.showtime_id = st.showtime_id " +
                     "JOIN movies m ON st.movie_id = m.movie_id " +
                     "ORDER BY b.booked_at DESC";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                Movie m = new Movie(
                    rs.getInt("movie_id"),
                    rs.getString("title"),
                    rs.getString("genre"),
                    rs.getInt("duration_min"),
                    rs.getInt("release_year"),
                    rs.getString("description")
                );

                Showtime st = new Showtime(
                    rs.getInt("showtime_id"),
                    m,
                    rs.getString("room_code"),
                    rs.getDate("show_date"),
                    rs.getTime("start_time"),
                    rs.getBigDecimal("price")
                );

                Booking bk = new Booking(
                    rs.getInt("booking_id"),
                    st,
                    rs.getString("customer_name"),
                    rs.getString("customer_phone"),
                    rs.getString("seat_number"),
                    rs.getTimestamp("booked_at")
                );
                list.add(bk);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    /**
     * Khải: Tìm kiếm vé theo tên khách hàng hoặc số điện thoại.
     */
    public List<Booking> searchBookings(String keyword) {
        List<Booking> list = new ArrayList<>();
        String sql = "SELECT b.booking_id, b.customer_name, b.customer_phone, b.seat_number, b.booked_at, " +
                     "st.showtime_id, st.room_code, st.show_date, st.start_time, st.price, " +
                     "m.movie_id, m.title, m.genre, m.duration_min, m.release_year, m.description " +
                     "FROM bookings b " +
                     "JOIN showtimes st ON b.showtime_id = st.showtime_id " +
                     "JOIN movies m ON st.movie_id = m.movie_id " +
                     "WHERE b.customer_name LIKE ? OR b.customer_phone LIKE ? " +
                     "ORDER BY b.booked_at DESC";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            String pattern = "%" + keyword + "%";
            stmt.setString(1, pattern);
            stmt.setString(2, pattern);

            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    Movie m = new Movie(
                        rs.getInt("movie_id"),
                        rs.getString("title"),
                        rs.getString("genre"),
                        rs.getInt("duration_min"),
                        rs.getInt("release_year"),
                        rs.getString("description")
                    );

                    Showtime st = new Showtime(
                        rs.getInt("showtime_id"),
                        m,
                        rs.getString("room_code"),
                        rs.getDate("show_date"),
                        rs.getTime("start_time"),
                        rs.getBigDecimal("price")
                    );

                    Booking bk = new Booking(
                        rs.getInt("booking_id"),
                        st,
                        rs.getString("customer_name"),
                        rs.getString("customer_phone"),
                        rs.getString("seat_number"),
                        rs.getTimestamp("booked_at")
                    );
                    list.add(bk);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    /**
     * Khải: Hủy vé đã đặt dựa vào booking_id.
     */
    public boolean cancelBooking(int bookingId) {
        String sql = "DELETE FROM bookings WHERE booking_id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, bookingId);
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}
