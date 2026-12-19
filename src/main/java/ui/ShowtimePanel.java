package ui;

import javax.swing.*;
import java.awt.*;

/**
 * ShowtimePanel - Giao dien quan ly suat chieu.
 * Phuc vu: Quốc.
 */
public class ShowtimePanel extends JPanel {
    public ShowtimePanel() {
        setLayout(new BorderLayout());
        JLabel lbl = new JLabel("QUẢN LÝ SUẤT CHIẾU (Phụ trách: Quốc)", JLabel.CENTER);
        lbl.setFont(new Font("Arial", Font.BOLD, 16));
        add(lbl, BorderLayout.CENTER);
        
        // TODO: Thêm JTable hiển thị suất chiếu, JComboBox chọn phim, form thêm/sửa/xóa suất chiếu
    }
}
