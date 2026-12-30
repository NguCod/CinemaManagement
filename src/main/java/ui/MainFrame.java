package ui;

import ui.theme.ThemeManager;
import javax.swing.*;
import java.awt.*;

/**
 * MainFrame - Cua so chinh cua ung dung, chua JTabbedPane gom 5 tab chuc nang.
 */
public class MainFrame extends JFrame {

    private JTabbedPane tabbedPane;

    public MainFrame() {
        setTitle("Cinema Management System - Ứng dụng Quản lý Suất chiếu Phim và Đặt vé");
        setSize(1253, 804);
        setLocationRelativeTo(null); // Can giua man hinh
        setResizable(false);        // Khoa kich thuoc
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        initComponents();
    }

    private void initComponents() {
        setLayout(new BorderLayout());

        tabbedPane = new JTabbedPane();

        MoviePanel moviePanel = new MoviePanel();
        ShowtimePanel showtimePanel = new ShowtimePanel();
        BookingPanel bookingPanel = new BookingPanel();
        BookingManagementPanel bookingMgmtPanel = new BookingManagementPanel();
        StatisticsPanel statsPanel = new StatisticsPanel();

        // Gán callback chuyển tab cho Thống kê (Card 1 -> Phim, Card 2 -> Suất chiếu)
        statsPanel.setTabSwitchCallback(idx -> tabbedPane.setSelectedIndex(idx));

        // V. Đổi tên các tab (Xóa tên thành viên)
        tabbedPane.addTab("🎬 Quản lý Phim", moviePanel);
        tabbedPane.addTab("🕒 Quản lý Suất chiếu", showtimePanel);
        tabbedPane.addTab("🎟️ Đặt vé", bookingPanel);
        tabbedPane.addTab("📋 Quản lý & Hủy vé", bookingMgmtPanel);
        tabbedPane.addTab("📊 Thống kê", statsPanel);

        // VI. Nut dang xuat NOI len goc phai cua hang tab (JLayeredPane) -
        // khong tham hang rieng, khong ep rong cho tabbedPane.
        JLayeredPane root = new JLayeredPane();
        root.setOpaque(false);
        root.setLayout(null);
        root.add(tabbedPane, JLayeredPane.DEFAULT_LAYER);

        JButton btnLogout = new JButton("Đăng xuất");
        ThemeManager.stylePrimaryButton(btnLogout);
        btnLogout.setBackground(ThemeManager.ACCENT);
        btnLogout.setForeground(Color.WHITE);
        btnLogout.setFocusPainted(false);
        btnLogout.setFont(new Font("Segoe UI", Font.BOLD, 13));
        btnLogout.setPreferredSize(new Dimension(110, 32));
        btnLogout.addActionListener(e -> {
            int confirm = JOptionPane.showConfirmDialog(
                    this,
                    "Bạn có chắc chắn muốn đăng xuất khỏi hệ thống?",
                    "Xác nhận đăng xuất",
                    JOptionPane.YES_NO_OPTION,
                    JOptionPane.QUESTION_MESSAGE
            );
            if (confirm == JOptionPane.YES_OPTION) {
                dispose(); // Đóng MainFrame hiện tại
                java.awt.EventQueue.invokeLater(() -> new LoginForm().setVisible(true)); // Mở lại LoginForm
            }
        });
        root.add(btnLogout, JLayeredPane.POPUP_LAYER);

        // Frame khoa kich thuoc -> chi can canh lai bounds khi root thay doan
        root.addComponentListener(new java.awt.event.ComponentAdapter() {
            @Override
            public void componentResized(java.awt.event.ComponentEvent e) {
                Dimension d = root.getSize();
                tabbedPane.setBounds(0, 0, d.width, d.height);
                Dimension pref = btnLogout.getPreferredSize();
                btnLogout.setBounds(d.width - pref.width - 14, 4, pref.width, pref.height);
            }
        });

        add(root, BorderLayout.CENTER);
    }
}
