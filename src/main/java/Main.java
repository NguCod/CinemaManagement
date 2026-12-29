import javax.swing.SwingUtilities;
import ui.LoginForm;
import ui.theme.ThemeManager;

/**
 * Diem khoi chay ung dung - Quan suat chieu va dat ve.
 *
 * Luu: chay -> man hinh DANG NHAP (LoginForm) -> sau khi dang nhap
 * thanh cong, LoginForm tu mo ra MainFrame (5 tab chuc nang).
 *
 * Chu y: moi giao dich Swing deu phai chay tren EDT (Event Dispatch Thread)
 * nen dung SwingUtilities.invokeLater.
 */
public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            ThemeManager.apply();              // Dark Cinema - TRUOC khi tao component
            LoginForm login = new LoginForm();
            login.setVisible(true);
        });
    }
}
