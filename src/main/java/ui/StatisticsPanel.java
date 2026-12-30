package ui;

import dao.StatisticsDAO;
import ui.theme.ThemeManager;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.DefaultTableCellRenderer;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.math.BigDecimal;
import java.text.NumberFormat;
import java.util.List;
import java.util.Locale;
import java.util.function.Consumer;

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

    private final JPanel containerPanel = new JPanel(new CardLayout());
    private JPanel mainStatsPanel;
    private Consumer<Integer> tabSwitchCallback;

    public StatisticsPanel() {
        setLayout(new BorderLayout(12, 12));
        setBorder(new EmptyBorder(16, 16, 16, 16));
        setBackground(ThemeManager.PANEL_BG);

        containerPanel.setOpaque(false);
        mainStatsPanel = createMainStatsPanel();
        containerPanel.add(mainStatsPanel, "MAIN");

        add(containerPanel, BorderLayout.CENTER);
        loadStatistics();
    }

    public void setTabSwitchCallback(Consumer<Integer> cb) {
        this.tabSwitchCallback = cb;
    }

    private JPanel createMainStatsPanel() {
        JPanel panel = new JPanel(new BorderLayout(12, 12));
        panel.setOpaque(false);

        JLabel title = new JLabel("THỐNG KÊ DOANH THU & SỐ LIỆU", JLabel.CENTER);
        title.setFont(new Font("Segoe UI", Font.BOLD, 22));
        title.setForeground(ThemeManager.TEXT_MAIN);
        panel.add(title, BorderLayout.NORTH);

        JPanel content = new JPanel(new GridLayout(2, 2, 15, 15));
        content.setOpaque(false);

        JPanel cardMovies = createCard("TỔNG SỐ PHIM", lblMovies, () -> {
            if (tabSwitchCallback != null) tabSwitchCallback.accept(0);
        });
        JPanel cardShowtimes = createCard("TỔNG SUẤT CHIẾU", lblShowtimes, () -> {
            if (tabSwitchCallback != null) tabSwitchCallback.accept(1);
        });
        JPanel cardBookings = createCard("TỔNG SỐ VÉ ĐÃ ĐẶT", lblBookings, () -> {
            showDetailView("THỐNG KÊ SỐ VÉ THEO PHIM", statisticsDAO.getBookingsPerMovie(), " vé");
        });
        JPanel cardRevenue = createCard("TỔNG DOANH THU", lblRevenue, () -> {
            showDetailView("THỐNG KÊ DOANH THU THEO PHIM", statisticsDAO.getRevenuePerMovie(), " VND");
        });

        content.add(cardMovies);
        content.add(cardShowtimes);
        content.add(cardBookings);
        content.add(cardRevenue);

        panel.add(content, BorderLayout.CENTER);

        JButton btnRefresh = new JButton("LÀM MỚI DỮ LIỆU");
        ThemeManager.stylePrimaryButton(btnRefresh);
        btnRefresh.setPreferredSize(new Dimension(0, 40));
        btnRefresh.addActionListener(e -> loadStatistics());

        JPanel southPanel = new JPanel(new BorderLayout());
        southPanel.setOpaque(false);
        southPanel.setBorder(BorderFactory.createEmptyBorder(10, 0, 0, 0));
        southPanel.add(btnRefresh, BorderLayout.CENTER);
        panel.add(southPanel, BorderLayout.SOUTH);

        return panel;
    }

    private JPanel createCard(String title, JLabel valueLabel, Runnable onClick) {
        JPanel card = new JPanel(new BorderLayout(5, 10));
        card.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(ThemeManager.BORDER_C),
                BorderFactory.createEmptyBorder(20, 10, 20, 10)
        ));
        card.setBackground(ThemeManager.SUBTLE_BG);
        card.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));

        JLabel titleLabel = new JLabel(title, JLabel.CENTER);
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 15));
        titleLabel.setForeground(ThemeManager.TEXT_SUB);

        valueLabel.setFont(new Font("Segoe UI", Font.BOLD, 42)); // Tăng cỡ chữ lên gấp đôi
        valueLabel.setForeground(ThemeManager.ACCENT);

        card.add(titleLabel, BorderLayout.NORTH);
        card.add(valueLabel, BorderLayout.CENTER);

        MouseAdapter ma = new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                onClick.run();
            }
            @Override
            public void mouseEntered(MouseEvent e) {
                card.setBackground(ThemeManager.BORDER_C);
            }
            @Override
            public void mouseExited(MouseEvent e) {
                card.setBackground(ThemeManager.SUBTLE_BG);
            }
        };
        card.addMouseListener(ma);
        titleLabel.addMouseListener(ma);
        valueLabel.addMouseListener(ma);

        return card;
    }

    private void showDetailView(String headerText, List<StatisticsDAO.MovieStat> stats, String unit) {
        JPanel detail = new JPanel(new BorderLayout(10, 10));
        detail.setOpaque(false);

        JLabel lblHeader = new JLabel(headerText, JLabel.CENTER);
        lblHeader.setFont(new Font("Segoe UI", Font.BOLD, 20));
        lblHeader.setForeground(ThemeManager.TEXT_MAIN);
        detail.add(lblHeader, BorderLayout.NORTH);

        String[] cols = {"Tên phim", "Số lượng / Giá trị"};
        DefaultTableModel model = new DefaultTableModel(cols, 0) {
            @Override public boolean isCellEditable(int row, int col) { return false; }
        };

        NumberFormat nf = NumberFormat.getIntegerInstance(new Locale("vi", "VN"));
        for (StatisticsDAO.MovieStat st : stats) {
            String valStr = unit.contains("VND") ? nf.format(st.getValue()) + " VND" : nf.format(st.getValue()) + unit;
            model.addRow(new Object[]{st.getTitle(), valStr});
        }

        JTable table = new JTable(model);
        table.setRowHeight(32);
        table.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 13));
        table.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        table.setAutoCreateRowSorter(true);
        // Can giua cot so lieu (số vé / giá tiền)
        DefaultTableCellRenderer center = new DefaultTableCellRenderer();
        center.setHorizontalAlignment(SwingConstants.CENTER);
        table.getColumnModel().getColumn(1).setCellRenderer(center);
        JScrollPane scroll = new JScrollPane(table);
        scroll.setBorder(BorderFactory.createLineBorder(ThemeManager.BORDER_C));
        detail.add(scroll, BorderLayout.CENTER);

        JButton btnBack = new JButton("Quay lại Thống kê tổng quan");
        ThemeManager.styleButton(btnBack);
        btnBack.setPreferredSize(new Dimension(0, 40));
        btnBack.addActionListener(e -> {
            CardLayout cl = (CardLayout) containerPanel.getLayout();
            cl.show(containerPanel, "MAIN");
        });

        JPanel south = new JPanel(new BorderLayout());
        south.setOpaque(false);
        south.setBorder(BorderFactory.createEmptyBorder(10, 0, 0, 0));
        south.add(btnBack, BorderLayout.CENTER);
        detail.add(south, BorderLayout.SOUTH);

        containerPanel.add(detail, "DETAIL");
        CardLayout cl = (CardLayout) containerPanel.getLayout();
        cl.show(containerPanel, "DETAIL");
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
