package connection;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

/**
 * DBConnection - Lop ket noi duy nhat cua toan bo project.
 * Phuc vu: Tu (ket noi database).
 *
 * CAU HINH MAT KHAU MYSQL (KHUNG COI MAT KHAU THUC SUC LEN GIT):
 * 1. Uy do cao nhat: bien moi truong CINEMA_DB_USER / CINEMA_DB_PASSWORD.
 * 2. File "db-local.properties" tai thu muc goc project
 *    (no ban tu "db-local.properties.example"). File nay DA BI GITIGNORE.
 * 3. Neu khong co ca 2: mac dinh "root" / mat khau rong (may luyen tap local).
 *
 * Khong bao gi in mat khau ra log.
 */
public class DBConnection {

    // allowPublicKeyRetrieval=true: MySQL 8 dung plugin xac thuc caching_sha2_password
    // va ket noi khong SSL - driver phai duoc phep lay khoa cong RSA tu server
    // de ma hoa mat khau (ngua loi "Public Key Retrieval is not allowed").
    // An toan cho may phat trien local (localhost); khong dung cho server xa.
    private static final String URL =
            "jdbc:mysql://localhost:3306/cinema_schedule?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC&characterEncoding=UTF-8";

    private static final Properties LOCAL_CONFIG = loadLocalConfig();

    private static Properties loadLocalConfig() {
        Properties p = new Properties();
        try {
            Path file = Paths.get("db-local.properties").toAbsolutePath();
            if (Files.isReadable(file)) {
                try (var in = Files.newInputStream(file)) {
                    p.load(in);
                }
            }
        } catch (IOException ignored) {
            // File cau hinh local khong ton tai hoac doc duoc -> dung gia mac dinh
        }
        return p;
    }

    private static String user() {
        String u = System.getenv("CINEMA_DB_USER");
        if (u != null && !u.isBlank()) {
            return u;
        }
        return LOCAL_CONFIG.getProperty("db.user", "root");
    }

    private static String password() {
        String p = System.getenv("CINEMA_DB_PASSWORD");
        if (p != null && !p.isEmpty()) {
            return p;
        }
        return LOCAL_CONFIG.getProperty("db.password", "");
    }

    /**
     * Lay Connection de DAO su dung (JDBC URL database cinema_schedule, ho tro UTF-8).
     * DAO phai luon dung try-with-resources khi goi phuong thuc nay.
     * API khong thay doi: cac DAO khong can sua bat ky dong nao.
     */
    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, user(), password());
    }

    /**
     * Kiem tra ket noi don gian: chay truc tiep phuong thuc main() nay.
     * (Khong in mat khau ra terminal.)
     */
    public static void main(String[] args) {
        System.out.println("Dang kiem tra ket noi database 'cinema_schedule'...");
        try (Connection conn = getConnection()) {
            System.out.println("Ket noi THANH CONG! Database: " + conn.getCatalog());
        } catch (SQLException e) {
            System.err.println("Ket noi THAT BAI: " + e.getMessage());
            System.err.println("Goi y: 1) MySQL Server da chay? 2) Da chay database/cinema_schedule.sql? 3) Da cau hinh db-local.properties?");
        }
    }
}
