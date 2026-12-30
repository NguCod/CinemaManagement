package dao;

import connection.DBConnection;
import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class StatisticsDAO {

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

    public List<MovieStat> getBookingsPerMovie() {
        List<MovieStat> list = new ArrayList<>();
        String sql = "SELECT m.title, COUNT(b.booking_id) as cnt " +
                     "FROM movies m JOIN showtimes st ON m.movie_id = st.movie_id " +
                     "JOIN bookings b ON st.showtime_id = b.showtime_id AND b.status = 'CONFIRMED' " +
                     "GROUP BY m.movie_id, m.title ORDER BY cnt DESC";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            while (rs.next()) {
                list.add(new MovieStat(rs.getString("title"), rs.getBigDecimal("cnt")));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    public List<MovieStat> getRevenuePerMovie() {
        List<MovieStat> list = new ArrayList<>();
        String sql = "SELECT m.title, SUM(st.price) as rev " +
                     "FROM movies m JOIN showtimes st ON m.movie_id = st.movie_id " +
                     "JOIN bookings b ON st.showtime_id = b.showtime_id AND b.status = 'CONFIRMED' " +
                     "GROUP BY m.movie_id, m.title ORDER BY rev DESC";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            while (rs.next()) {
                BigDecimal rev = rs.getBigDecimal("rev");
                list.add(new MovieStat(rs.getString("title"), rev != null ? rev : BigDecimal.ZERO));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    public static class MovieStat {
        private final String title;
        private final BigDecimal value;
        public MovieStat(String title, BigDecimal value) {
            this.title = title;
            this.value = value;
        }
        public String getTitle() { return title; }
        public BigDecimal getValue() { return value; }
    }
}
