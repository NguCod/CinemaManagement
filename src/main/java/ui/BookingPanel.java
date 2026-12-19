package ui;

import javax.swing.*;
import java.awt.*;

/**
 * BookingPanel - Giao dien dat ve xem phim.
 * Phuc vu: Hùng.
 */
public class BookingPanel extends JPanel {
    public BookingPanel() {
        setLayout(new BorderLayout());
        JLabel lbl = new JLabel("ĐẶT VÉ XEM PHIM (Phụ trách: Hùng)", JLabel.CENTER);
        lbl.setFont(new Font("Arial", Font.BOLD, 16));
        add(lbl, BorderLayout.CENTER);
        
        // TODO: Giao diện chọn suất chiếu, sơ đồ ghế ngồi (A1-A5, B1-B5...), nhập thông tin khách và đặt vé
    }
}
