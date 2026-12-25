package dao;

import connection.DBConnection;
import model.Movie;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * MovieDAO - Thao tac CRUD va tim kiếm phim trong bang "movies".
 * Phuc vu: Lân (quản lý phim).
 *
 * TẤT CẢ DAO PHẢI TUÂN THỦ:
 * - Dùng PreparedStatement và dấu ?
 * - Dùng try-with-resources cho Connection, PreparedStatement, ResultSet
 * - Không viết câu SQL trong UI
 */
public class MovieDAO {

    /** Lay tat ca phim trong bang movies. */
    public List<Movie> getAllMovies() {
        List<Movie> list = new ArrayList<>();
        String sql = "SELECT movie_id, title, genre, duration_min, release_year, description FROM movies";
        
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
                list.add(m);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    /** Tim kiem phim theo ten (LIKE %keyword%). */
    public List<Movie> searchMovies(String keyword) {
        List<Movie> list = new ArrayList<>();
        String sql = "SELECT * FROM movies WHERE title LIKE ? OR genre LIKE ?";
        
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
                    list.add(m);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    /** Them phim moi. Tra ve true neu thanh cong. */
    public boolean insertMovie(Movie movie) {
        String sql = "INSERT INTO movies (title, genre, duration_min, release_year, description) VALUES (?, ?, ?, ?, ?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, movie.getTitle());
            stmt.setString(2, movie.getGenre());
            stmt.setInt(3, movie.getDurationMin());
            stmt.setInt(4, movie.getReleaseYear());
            stmt.setString(5, movie.getDescription());
            
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace(); // stack trace de debug
            System.err.println("[MovieDAO] " + SqlErrors.friendly(e));
            return false;
        }
    }

    /** Cap nhat thong tin phim. */
    public boolean updateMovie(Movie movie) {
        String sql = "UPDATE movies SET title = ?, genre = ?, duration_min = ?, release_year = ?, description = ? WHERE movie_id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, movie.getTitle());
            stmt.setString(2, movie.getGenre());
            stmt.setInt(3, movie.getDurationMin());
            stmt.setInt(4, movie.getReleaseYear());
            stmt.setString(5, movie.getDescription());
            stmt.setInt(6, movie.getMovieId());
            
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            System.err.println("[MovieDAO] " + SqlErrors.friendly(e));
            return false;
        }
    }

    /** Xoa phim theo ID. */
    public boolean deleteMovie(int movieId) {
        String sql = "DELETE FROM movies WHERE movie_id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, movieId);
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            System.err.println("[MovieDAO] " + SqlErrors.friendly(e));
            return false;
        }
    }
}
