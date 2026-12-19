package ui;

import javax.swing.*;
import java.awt.*;

/**
 * MoviePanel - Giao dien quan ly phim (CRUD phim).
 * Phuc vu: Lân.
 */
public class MoviePanel extends JPanel {
    public MoviePanel() {
        setLayout(new BorderLayout());
        JLabel lbl = new JLabel("QUẢN LÝ PHIM (Phụ trách: Lân)", JLabel.CENTER);
        lbl.setFont(new Font("Arial", Font.BOLD, 16));
        add(lbl, BorderLayout.CENTER);
        
        // TODO: Thêm JTable hiển thị danh sách phim, các JTextField, JButton Thêm/Sửa/Xóa
    }
}
