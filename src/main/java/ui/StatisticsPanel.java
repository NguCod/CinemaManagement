package ui;

import javax.swing.*;
import java.awt.*;

/**
 * StatisticsPanel - Giao dien thong kê doanh thu va so lieu.
 * Phuc vu: Tú.
 */
public class StatisticsPanel extends JPanel {
    public StatisticsPanel() {
        setLayout(new BorderLayout());
        JLabel lbl = new JLabel("THỐNG KÊ DOANH THU (Phụ trách: Tú)", JLabel.CENTER);
        lbl.setFont(new Font("Arial", Font.BOLD, 16));
        add(lbl, BorderLayout.CENTER);
        
        // TODO: Hiển thị các chỉ số tổng số phim, tổng suất chiếu, tổng vé, tổng doanh thu
    }
}
