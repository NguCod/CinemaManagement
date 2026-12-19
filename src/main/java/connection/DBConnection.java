package connection;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * DBConnection - Lop ket noi Database MySQL cho toan bo project.
 * Phuc vu: Tu (ket noi database) va cac thanh vien viet DAO.
 *
 * CAU HINH:
 * - Thay doi URL, USER, PASS phu hop voi may ca nhan cua ban.
 * - Khuyen khich dung bien moi truong hoac khong commit file chua mat khau len git.
 */
public class DBConnection {
    // URL ket noi toi database "cinema_schedule" da tao trong MySQL
    private static final String URL = "jdbc:mysql://localhost:3306/cinema_schedule?useSSL=false&serverTimezone=UTC&characterEncoding=UTF-8";
    
    // Mat khau va tai khoan mac dinh XAMPP/WAMP (thay doi neu can)
    private static final String USER = "root";
    private static final String PASS = "";

    /**
     * Lay doi tuong Connection thong qua DriverManager.getConnection().
     * Tat ca DAO phai dung phuong thuc nay, kem try-with-resources.
     */
    public static Connection getConnection() throws SQLException {
        // Tu dong nap driver neu can (JDBC 4.0+ tu nap, nhung goi cho chac)
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            System.err.println("Chua tim thay MySQL JDBC Driver! Kiem tra lai pom.xml.");
        }
        return DriverManager.getConnection(URL, USER, PASS);
    }

    /**
     * Ham main phu de kiem tra ket noi truc quan.
     * Chay thu: mvn compile exec:java -Dexec.mainClass="connection.DBConnection"
     */
    public static void main(String[] args) {
        System.out.println("Dang kiem tra ket noi toi MySQL...");
        try (Connection conn = getConnection()) {
            if (conn != null && !conn.isClosed()) {
                System.out.println("KET NOI THANH CONG toi database 'cinema_schedule'!");
            } else {
                System.out.println("Ket noi bi dong hoac loi khong ro.");
            }
        } catch (SQLException e) {
            System.err.println("KET NOI THAT BAI! Hay chac chan:");
            System.err.println("1. MySQL server dang chay.");
            System.err.println("2. Da tao database 'cinema_schedule' bang file 'database/cinema_schedule.sql'.");
            System.err.println("3. Tai khoan (root) va mat khau trong DBConnection.java chinh xac.");
            System.err.println("Chi tiet loi: " + e.getMessage());
        }
    }
}
