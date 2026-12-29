
package ui;

import dao.StatisticsDAO;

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
        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JLabel title = new JLabel(
                "THONG KE DOANH THU",
                JLabel.CENTER
        );
        title.setFont(new Font("Arial", Font.BOLD, 22));
        add(title, BorderLayout.NORTH);

        JPanel content = new JPanel(new GridLayout(2, 2, 15, 15));

        content.add(createCard("TONG SO PHIM", lblMovies));
        content.add(createCard("TONG SUAT CHIEU", lblShowtimes));
        content.add(createCard("TONG SO VE DA DAT", lblBookings));
        content.add(createCard("TONG DOANH THU", lblRevenue));

        add(content, BorderLayout.CENTER);

        JButton btnRefresh = new JButton("LAM MOI DU LIEU");
        btnRefresh.addActionListener(e -> loadStatistics());
        add(btnRefresh, BorderLayout.SOUTH);

        loadStatistics();
    }

    private JPanel createCard(String title, JLabel valueLabel) {
        JPanel card = new JPanel(new BorderLayout(5, 10));
        card.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(Color.GRAY),
                BorderFactory.createEmptyBorder(20, 10, 20, 10)
        ));
        card.setBackground(new Color(245, 245, 245));

        JLabel titleLabel = new JLabel(title, JLabel.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 15));

        valueLabel.setFont(new Font("Arial", Font.BOLD, 24));
        valueLabel.setForeground(new Color(0, 102, 153));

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
