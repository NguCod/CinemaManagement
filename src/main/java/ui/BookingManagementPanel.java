package ui;

import javax.swing.*;
import java.awt.*;

/**
 * BookingManagementPanel - Giao dien quan ly va huy ve da dat.
 * Phuc vu: Khải.
 */
public class BookingManagementPanel extends JPanel {
    public BookingManagementPanel() {
        setLayout(new BorderLayout());
        JLabel lbl = new JLabel("QUẢN LÝ & HỦY VÉ (Phụ trách: Khải)", JLabel.CENTER);
        lbl.setFont(new Font("Arial", Font.BOLD, 16));
        add(lbl, BorderLayout.CENTER);
        
        // TODO: JTable danh sách vé đã đặt, ô tìm kiếm theo tên/SĐT khách hàng, nút Hủy vé
    }
}
