package dao;

import connection.DBConnection;
import model.Movie;
import model.Showtime;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * ShowtimeDAO - Thao tac voi bang "showtimes" (JOIN voi "movies").
 * Phuc vu: Quốc (quản lý suất chiếu).
 */
public class ShowtimeDAO {

    /** Lay tat ca suat chieu (co JOIN de lay thong tin Movie). */
    public List<Showtime> getAllShowtimes() {
        List<Showtime> list = new ArrayList<>();
        String sql = "SELECT s.showtime_id, s.room_code, s.show_date, s.start_time, s.price, " +
                     "m.movie_id, m.title, m.genre, m.duration_min, m.release_year, m.description " +
                     "FROM showtimes s JOIN movies m ON s.movie_id = m.movie_id " +
                     "ORDER BY s.show_date DESC, s.start_time ASC";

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
                list.add(st);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    /** Them suat chieu moi (kiem tra unique constraint trong DB). */
    public boolean insertShowtime(Showtime st) {
        String sql = "INSERT INTO showtimes (movie_id, room_code, show_date, start_time, price) VALUES (?, ?, ?, ?, ?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, st.getMovie().getMovieId());
            stmt.setString(2, st.getRoomCode());
            stmt.setDate(3, st.getShowDate());
            stmt.setTime(4, st.getStartTime());
            stmt.setBigDecimal(5, st.getPrice());

            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    /** Cap nhat suat chieu. */
    public boolean updateShowtime(Showtime st) {
        String sql = "UPDATE showtimes SET movie_id = ?, room_code = ?, show_date = ?, start_time = ?, price = ? WHERE showtime_id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, st.getMovie().getMovieId());
            stmt.setString(2, st.getRoomCode());
            stmt.setDate(3, st.getShowDate());
            stmt.setTime(4, st.getStartTime());
            stmt.setBigDecimal(5, st.getPrice());
            stmt.setInt(6, st.getShowtimeId());

            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    /** Xoa suat chieu. */
    public boolean deleteShowtime(int showtimeId) {
        String sql = "DELETE FROM showtimes WHERE showtime_id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, showtimeId);
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
        /** Tim kiem suat chieu theo ten phim hoac ma phong. */
    public List<Showtime> searchShowtimes(String keyword) {
        List<Showtime> list = new ArrayList<>();
        String sql = "SELECT s.showtime_id, s.room_code, s.show_date, s.start_time, s.price, "
                + "m.movie_id, m.title, m.genre, m.duration_min, m.release_year, m.description "
                + "FROM showtimes s JOIN movies m ON s.movie_id = m.movie_id "
                + "WHERE m.title LIKE ? OR s.room_code LIKE ? "
                + "ORDER BY s.show_date DESC, s.start_time ASC";
        String pattern = "%" + keyword.trim() + "%";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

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
                    list.add(st);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    /** Kiem tra trung lich phong chieu (bo qua excludeShowtimeId khi cap nhat). */
    public boolean hasRoomConflict(int excludeShowtimeId, String roomCode,
                                   java.sql.Date showDate, java.sql.Time startTime) {
        String sql = "SELECT COUNT(*) FROM showtimes "
                + "WHERE room_code = ? AND show_date = ? AND start_time = ? AND showtime_id <> ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, roomCode);
            stmt.setDate(2, showDate);
            stmt.setTime(3, startTime);
            stmt.setInt(4, excludeShowtimeId);

            try (ResultSet rs = stmt.executeQuery()) {
                return rs.next() && rs.getInt(1) > 0;
            }
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

}
