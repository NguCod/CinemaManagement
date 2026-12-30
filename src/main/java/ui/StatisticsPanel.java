package ui;

import dao.StatisticsDAO;
import ui.theme.ThemeManager;

import javax.swing.*;
import java.awt.*;
import java.math.BigDecimal;
import java.text.NumberFormat;
import java.util.Locale;

/**
 * StatisticsPanel - Giao dien thong ke doanh thu va so lieu.
 * Phu trach: Tu.
 */
public class StatisticsPanel extends JPanel {

    private final StatisticsDAO statisticsDAO = new StatisticsDAO();

    private final JLabel lblMovies = new JLabel("0", JLabel.CENTER);
    private final JLabel lblShowtimes = new JLabel("0", JLabel.CENTER);
    private final JLabel lblBookings = new JLabel("0", JLabel.CENTER);
    private final JLabel lblRevenue = new JLabel("0 VND", JLabel.CENTER);

    public StatisticsPanel() {
        setLayout(new BorderLayout(12, 12));
        setBorder(BorderFactory.createEmptyBorder(16, 16, 16, 16));
        setBackground(ThemeManager.PANEL_BG);

        JLabel title = new JLabel("THỐNG KÊ DOANH THU", JLabel.CENTER);
        title.setFont(new Font("Segoe UI", Font.BOLD, 22));
        title.setForeground(ThemeManager.TEXT_MAIN);
        add(title, BorderLayout.NORTH);

        JPanel content = new JPanel(new GridLayout(2, 2, 15, 15));
        content.setOpaque(false);

        content.add(createCard("TỔNG SỐ PHIM", lblMovies));
        content.add(createCard("TỔNG SUẤT CHIẾU", lblShowtimes));
        content.add(createCard("TỔNG SỐ VÉ ĐÃ ĐẶT", lblBookings));
        content.add(createCard("TỔNG DOANH THU", lblRevenue));

        add(content, BorderLayout.CENTER);

        JButton btnRefresh = new JButton("LÀM MỚI DỮ LIỆU");
        ThemeManager.stylePrimaryButton(btnRefresh);
        btnRefresh.setPreferredSize(new Dimension(0, 40));
        btnRefresh.addActionListener(e -> loadStatistics());
        
        JPanel southPanel = new JPanel(new BorderLayout());
        southPanel.setOpaque(false);
        southPanel.setBorder(BorderFactory.createEmptyBorder(10, 0, 0, 0));
        southPanel.add(btnRefresh, BorderLayout.CENTER);
        add(southPanel, BorderLayout.SOUTH);

        loadStatistics();
    }

    private JPanel createCard(String title, JLabel valueLabel) {
        JPanel card = new JPanel(new BorderLayout(5, 10));
        card.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(ThemeManager.BORDER_C),
                BorderFactory.createEmptyBorder(20, 10, 20, 10)
        ));
        card.setBackground(ThemeManager.SUBTLE_BG);

        JLabel titleLabel = new JLabel(title, JLabel.CENTER);
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 15));
        titleLabel.setForeground(ThemeManager.TEXT_SUB);

        valueLabel.setFont(new Font("Segoe UI", Font.BOLD, 24));
        valueLabel.setForeground(ThemeManager.ACCENT);

        card.add(titleLabel, BorderLayout.NORTH);
        card.add(valueLabel, BorderLayout.CENTER);

        return card;
    }

    private void loadStatistics() {
        int totalMovies = statisticsDAO.getTotalMovies();
        int totalShowtimes = statisticsDAO.getTotalShowtimes();
        int totalBookings = statisticsDAO.getTotalBookings();
        BigDecimal totalRevenue = statisticsDAO.getTotalRevenue();

        NumberFormat numberFormat =
                NumberFormat.getIntegerInstance(new Locale("vi", "VN"));

        lblMovies.setText(numberFormat.format(totalMovies));
        lblShowtimes.setText(numberFormat.format(totalShowtimes));
        lblBookings.setText(numberFormat.format(totalBookings));
        lblRevenue.setText(numberFormat.format(totalRevenue) + " VND");
    }
}
