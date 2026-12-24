package ui.theme;

import com.formdev.flatlaf.FlatDarkLaf;
import java.awt.Color;
import java.awt.Font;
import java.awt.GradientPaint;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RadialGradientPaint;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.border.TitledBorder;
import javax.swing.UIManager;

/**
 * ThemeManager - quan ly giao dien "Dark Cinema" cho toan bo ung dung.
 *
 * Cach dung: goi ThemeManager.apply() MOT LAN truoc khi tao Swing component
 * (da duoc lam trong Main.java). Sau do cac panel chi can goi cac phuong thuc
 * tu chinh nhat thoi (styleButton, titleBorder) khi co mau sac that trong
 * code cua ban - FlatLaf tu dong ap dung cho phan con lai.
 *
 * Quy uoc: TOAN BO ma sac cua theme nam o day - khong tan rat ra cac file khac.
 */
public final class ThemeManager {

    // ---- Ban mau Dark Cinema (chu khoan 16 bit) ----
    public static final Color BACKGROUND = new Color(0x17191F); // nen chinh
    public static final Color PANEL_BG   = new Color(0x22252D); // nen panel / table
    public static final Color SUBTLE_BG  = new Color(0x2B2F38); // nen phu / button
    public static final Color TEXT_MAIN  = new Color(0xF5F5F5); // chu chinh
    public static final Color TEXT_SUB   = new Color(0xA5AAB4); // chu phu
    public static final Color ACCENT     = new Color(0xE53945); // diem nhan do dien anh
    public static final Color HOVER      = new Color(0xFF525D); // hover
    public static final Color BORDER_C   = new Color(0x3B404B); // duong vien
    public static final Color SUCCESS    = new Color(0x43A047);
    public static final Color WARNING    = new Color(0xF9A825);

    private static boolean applied = false;

    private ThemeManager() {
    }

    /**
     * Ap dung theme Dark Cinema: FlatLaf Dark + ban mau custom.
     * Bat buoc goi TRUOC khi tao Swing component. Goi nhieu lan van an toan
     * (chi co lan dau tien co hieu luc).
     */
    public static void apply() {
        if (applied) return;
        applied = true;

        FlatDarkLaf.setup();
        applyCinemaColors();
    }

    /**
     * Tu chinh 1 button (JButton da duoc set mau that o code, vd xanh la
     * trong Matisse) ve mau Dark Cinema: nen trung tinh, chu sang.
     */
    public static void styleButton(JButton b) {
        b.setBackground(SUBTLE_BG);
        b.setForeground(TEXT_MAIN);
        b.setFocusPainted(false);
    }

    /**
     * Tu chinh button nhac chu y (primary): nen do accent, chu tran.
     */
    public static void stylePrimaryButton(JButton b) {
        b.setBackground(ACCENT);
        b.setForeground(Color.WHITE);
        b.setFocusPainted(false);
    }

    /**
     * Tieu de khung (thay the TitledBorder mau tim that trong Matisse).
     */
    public static TitledBorder titleBorder(String text) {
        return BorderFactory.createTitledBorder(null, text,
                TitledBorder.CENTER, TitledBorder.DEFAULT_POSITION,
                new Font("Segoe UI", Font.BOLD, 18), ACCENT);
    }

    /**
     * Ve nen banner dien anh (Java2D) trong panel:
     * gradient toi + quang do goi nhan goc phai tren + dong phim duoi.
     * Goi trong paintComponent() CUA PANEL, SAU khi goi super:
     *   protected void paintComponent(Graphics g) {
     *       super.paintComponent(g);
     *       ThemeManager.paintBanner(g, getWidth(), getHeight());
     *   }
     * Khong can file anh - nhan dan, khong lo het bo nho hay loi tai.
     */
    public static void paintBanner(Graphics g, int w, int h) {
        if (w <= 0 || h <= 0) return;
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(java.awt.RenderingHints.KEY_ANTIALIASING,
                java.awt.RenderingHints.VALUE_ANTIALIAS_ON);

        // 1) Nền tối: gradient từ trên (BACKGROUND) xuống dưới (chàm hơi đỏ)
        g2.setPaint(new GradientPaint(0, 0, BACKGROUND, 0, h, new Color(26, 18, 22)));
        g2.fillRect(0, 0, w, h);

        // 2) Vệt sáng đỏ nhạt góc phải trên (ánh đèn rạp)
        g2.setPaint(new RadialGradientPaint(
                w * 0.85f, 30f, Math.max(140f, w * 0.35f),
                new float[]{0f, 1f},
                new Color[]{new Color(ACCENT.getRed(), ACCENT.getGreen(), ACCENT.getBlue(), 80),
                            new Color(0, 0, 0, 0)},
                java.awt.MultipleGradientPaint.CycleMethod.NO_CYCLE));
        g2.fillRect(0, 0, w, h);

        // 3) Dải "răng phim" trang trí đáy panel
        int stripH = 18;
        g2.setColor(new Color(16, 17, 22, 200));
        g2.fillRect(0, h - stripH, w, stripH);
        g2.setColor(new Color(ACCENT.getRed(), ACCENT.getGreen(), ACCENT.getBlue(), 150));
        for (int x = 10; x < w - 26; x += 34) {
            g2.fillRoundRect(x, h - stripH / 2 - 4, 18, 8, 4, 4);
        }
        g2.dispose();
    }

    private static void applyCinemaColors() {
        // --- Co so ---
        UIManager.put("Panel.background", PANEL_BG);
        UIManager.put("Component.accentColor", ACCENT);
        UIManager.put("Component.focusColor", ACCENT);
        UIManager.put("Label.foreground", TEXT_MAIN);
        UIManager.put("Label.disabledForeground", TEXT_SUB);
        UIManager.put("Separator.foreground", BORDER_C);
        UIManager.put("Component.font", new Font("Segoe UI", Font.PLAIN, 14));

        // --- Nút (bo goc nhu ban mau tham khao) ---
        UIManager.put("Button.arc", 14);
        UIManager.put("Button.background", SUBTLE_BG);
        UIManager.put("Button.foreground", TEXT_MAIN);
        UIManager.put("Button.hoverBackground", BORDER_C);
        UIManager.put("Button.default.background", ACCENT);
        UIManager.put("Button.default.foreground", Color.WHITE);
        UIManager.put("Button.default.hoverBackground", HOVER);
        UIManager.put("Button.disabledBackground", new Color(0x33373F));
        UIManager.put("Button.disabledForeground", new Color(0x6B7078));

        // --- Input ---
        UIManager.put("TextField.background", BACKGROUND);
        UIManager.put("TextField.foreground", TEXT_MAIN);
        UIManager.put("TextField.caretForeground", ACCENT);
        UIManager.put("TextArea.background", BACKGROUND);
        UIManager.put("TextArea.foreground", TEXT_MAIN);
        UIManager.put("TextArea.caretForeground", ACCENT);
        UIManager.put("ComboBox.background", SUBTLE_BG);
        UIManager.put("ComboBox.foreground", TEXT_MAIN);
        UIManager.put("List.background", BACKGROUND);
        UIManager.put("List.foreground", TEXT_MAIN);
        UIManager.put("List.selectionBackground", ACCENT);
        UIManager.put("List.selectionForeground", Color.WHITE);

        // --- Table ---
        UIManager.put("Table.rowHeight", 32);
        UIManager.put("Table.background", PANEL_BG);
        UIManager.put("Table.foreground", TEXT_MAIN);
        UIManager.put("Table.zebraBackground", SUBTLE_BG);
        UIManager.put("Table.selectionBackground", ACCENT);
        UIManager.put("Table.selectionForeground", Color.WHITE);
        UIManager.put("Table.gridColor", BORDER_C);
        UIManager.put("TableHeader.background", SUBTLE_BG);
        UIManager.put("TableHeader.foreground", TEXT_MAIN);
        UIManager.put("TableHeader.separatorColor", BORDER_C);

        // --- Tab (MainFrame) ---
        UIManager.put("TabbedPane.background", BACKGROUND);
        UIManager.put("TabbedPane.underlineColor", ACCENT);
        UIManager.put("TabbedPane.selectedBackground", PANEL_BG);
        UIManager.put("TabbedPane.selectedForeground", TEXT_MAIN);
        UIManager.put("TabbedPane.inactiveForeground", TEXT_SUB);
        UIManager.put("TabbedPane.hoverBackground", SUBTLE_BG);

        // --- Cuon, hop thoai, tooltip ---
        UIManager.put("ScrollPane.background", PANEL_BG);
        UIManager.put("ScrollPane.viewportBackground", BACKGROUND);
        UIManager.put("OptionPane.buttonAreaBackground", SUBTLE_BG);
        UIManager.put("ToolTip.background", SUBTLE_BG);
        UIManager.put("ToolTip.foreground", TEXT_MAIN);

        // --- Menu / Frame ---
        UIManager.put("Menu.background", PANEL_BG);
        UIManager.put("Menu.foreground", TEXT_MAIN);
        UIManager.put("MenuBar.background", PANEL_BG);
        UIManager.put("MenuBar.foreground", TEXT_MAIN);
        UIManager.put("Window.background", PANEL_BG);
    }
}
