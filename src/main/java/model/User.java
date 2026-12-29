package model;

/**
 * User - dieu bienvot mot tai khoan dang nhap (mot dong trong bang "users").
 * Chuc nang: Dang nhap.
 */
public class User {
    private int userId;
    private String username;
    private String fullName;

    /** Constructor rong - dung de tao rong, doc du lieu trong DAO. */
    public User() {
    }

    /** Constructor day du. */
    public User(int userId, String username, String fullName) {
        this.userId = userId;
        this.username = username;
        this.fullName = fullName;
    }

    public int getUserId() { return userId; }
    public void setUserId(int userId) { this.userId = userId; }

    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }

    public String getFullName() { return fullName; }
    public void setFullName(String fullName) { this.fullName = fullName; }
}
