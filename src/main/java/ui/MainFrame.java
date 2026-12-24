package ui;

import javax.swing.*;
import java.awt.*;

/**
 * MainFrame - Cua so chinh cua ung dung, chua JTabbedPane gom 5 tab chuc nang.
 * Phuc vu: Tú (tích hợp giao diện chính).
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
        tabbedPane = new JTabbedPane();

        // Khoi tao va gan 5 panel cho 5 thanh vien
        MoviePanel moviePanel = new MoviePanel();                      // Lân
        ShowtimePanel showtimePanel = new ShowtimePanel();            // Quốc
        BookingPanel bookingPanel = new BookingPanel();                // Hùng
        BookingManagementPanel bookingMgmtPanel = new BookingManagementPanel(); // Khải
        StatisticsPanel statsPanel = new StatisticsPanel();            // Tú

        tabbedPane.addTab("🎬 Quản lý Phim (Lân)", moviePanel);
        tabbedPane.addTab("🕒 Quản lý Suất chiếu (Quốc)", showtimePanel);
        tabbedPane.addTab("🎟️ Đặt vé (Hùng)", bookingPanel);
        tabbedPane.addTab("📋 Quản lý & Hủy vé (Khải)", bookingMgmtPanel);
        tabbedPane.addTab("📊 Thống kê (Tú)", statsPanel);

        add(tabbedPane, BorderLayout.CENTER);
    }
}
