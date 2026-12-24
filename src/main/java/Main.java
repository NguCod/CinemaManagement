import javax.swing.SwingUtilities;
import ui.MainFrame;
import ui.theme.ThemeManager;

/**
 * Diem khoi chay ung dung - Quan suat chieu va dat ve.
 *
 * Chu y: moi giao dich Swing deu phai chay tren EDT (Event Dispatch Thread)
 * nen dung SwingUtilities.invokeLater.
 */
public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            ThemeManager.apply();              // Dark Cinema - TRUOC khi tao component
            MainFrame frame = new MainFrame();
            frame.setVisible(true);
        });
    }
}
