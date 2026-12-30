package dao;

import connection.DBConnection;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

/**
 * StatisticsDAO - Truy van thong kê doanh thu, so luong ve.
 * Phuc vu: Tú (tích hợp thống kê).
 */
public class StatisticsDAO {

    /** Tong so phim trong he thong. */
    public int getTotalMovies() {
        String sql = "SELECT COUNT(*) FROM movies";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            if (rs.next()) return rs.getInt(1);
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return 0;
    }

    /** Tong so suat chieu. */
    public int getTotalShowtimes() {
        String sql = "SELECT COUNT(*) FROM showtimes";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            if (rs.next()) return rs.getInt(1);
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return 0;
    }

    /** Tong so ve da dat (chi tinh ve status='CONFIRMED', loai ve da huy). */
    public int getTotalBookings() {
        String sql = "SELECT COUNT(*) FROM bookings WHERE status = 'CONFIRMED'";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            if (rs.next()) return rs.getInt(1);
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return 0;
    }

    /** Tong doanh thu (chi tinh ve status='CONFIRMED', loai ve da huy). */
    public BigDecimal getTotalRevenue() {
        String sql = "SELECT SUM(st.price) FROM bookings b JOIN showtimes st ON b.showtime_id = st.showtime_id WHERE b.status = 'CONFIRMED'";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            if (rs.next()) {
                BigDecimal sum = rs.getBigDecimal(1);
                return sum != null ? sum : BigDecimal.ZERO;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return BigDecimal.ZERO;
    }
}
