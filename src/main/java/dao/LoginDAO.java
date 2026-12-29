package dao;

import connection.DBConnection;
import model.User;

import java.security.MessageDigest;
import java.sql.*;

/**
 * LoginDAO - Kiem tra tai khoan dang nhap voi bang "users".
 *
 * Chuan an toan: mat khau trong DB la SHA-256 (64 chu cai hex), khong bao gi
 * luu mat khau tho. Dang nhap = hash cau duoc nhap va so sanh voi hash da luu.
 */
public class LoginDAO {

    /**
     * Kiem tra tai khoan. Tra ve User neu dung, tra ve null neu username hoac
     * mat khau sai. Loi database (ket noi...) duoc NOi len UI de hien thong bao ro rang.
     */
    public User login(String username, String password) throws SQLException {
        String sql = "SELECT user_id, username, full_name FROM users "
                   + "WHERE username = ? AND password_hash = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, username);
            stmt.setString(2, sha256Hex(password));

            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return new User(
                        rs.getInt("user_id"),
                        rs.getString("username"),
                        rs.getString("full_name")
                    );
                }
            }
        }
        return null; // Sai username hoac mat khau
    }

    /**
     * Tinh SHA-256 cua cau noi (hex nho, 64 ky tu) - thu thuc co so, khong can thu vien.
     * Dong dinh dang voi hanh SHA2('...', 256) trong MySQL.
     */
    public static String sha256Hex(String input) {
        try {
            MessageDigest md = MessageDigest.getInstance("SHA-256");
            byte[] hash = md.digest(input.getBytes("UTF-8"));
            StringBuilder sb = new StringBuilder();
            for (byte b : hash) sb.append(String.format("%02x", b));
            return sb.toString();
        } catch (Exception e) {
            // SHA-256 luon ton tai trong Java, chi cho an toan
            throw new RuntimeException("Loi tinh SHA-256", e);
        }
    }
}
