
package ui;

import dao.StatisticsDAO;
import ui.theme.ThemeManager;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.math.BigDecimal;
import java.text.NumberFormat;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.function.Consumer;

/**
 * Dashboard thong ke rap chieu phim.
 * Phu trach: Tu.
 */
public class StatisticsPanel extends JPanel {

    private final StatisticsDAO statisticsDAO = new StatisticsDAO();

    private final JLabel lblMovies = new JLabel("0", JLabel.CENTER);
    private final JLabel lblShowtimes = new JLabel("0", JLabel.CENTER);
    private final JLabel lblBookings = new JLabel("0", JLabel.CENTER);
    private final JLabel lblRevenue = new JLabel("0 VND", JLabel.CENTER);

    private final JPanel containerPanel = new JPanel(new CardLayout());
    private final JPanel dashboardContent = new JPanel();
    private Consumer<Integer> tabSwitchCallback;

    private static final NumberFormat NF =
            NumberFormat.getNumberInstance(new Locale("vi", "VN"));

    public StatisticsPanel() {
        setLayout(new BorderLayout());
        setBorder(new EmptyBorder(16, 16, 16, 16));
        setBackground(ThemeManager.PANEL_BG);

        containerPanel.setOpaque(false);
        containerPanel.add(createMainStatsPanel(), "MAIN");

        add(containerPanel, BorderLayout.CENTER);
        loadStatistics();
    }

    public void setTabSwitchCallback(Consumer<Integer> cb) {
        this.tabSwitchCallback = cb;
    }

    // ================= DASHBOARD TONG QUAN =================

    private JPanel createMainStatsPanel() {
        JPanel panel = new JPanel(new BorderLayout(12, 14));
        panel.setOpaque(false);

        JPanel header = new JPanel(new BorderLayout());
        header.setOpaque(false);

        JLabel title = new JLabel("DASHBOARD THONG KE RAP CHIEU PHIM");
        title.setFont(new Font("Segoe UI", Font.BOLD, 23));
        title.setForeground(ThemeManager.TEXT_MAIN);
        header.add(title, BorderLayout.WEST);

        JButton btnRefresh = new JButton("Lam moi du lieu");
        ThemeManager.stylePrimaryButton(btnRefresh);
        btnRefresh.setPreferredSize(new Dimension(170, 40));
        btnRefresh.addActionListener(e -> loadStatistics());
        header.add(btnRefresh, BorderLayout.EAST);

        panel.add(header, BorderLayout.NORTH);

        dashboardContent.setLayout(new BoxLayout(dashboardContent, BoxLayout.Y_AXIS));
        dashboardContent.setOpaque(false);
        dashboardContent.setBorder(new EmptyBorder(4, 2, 10, 2));

        JScrollPane scroll = new JScrollPane(dashboardContent);
        scroll.setBorder(null);
        scroll.setOpaque(false);
        scroll.getViewport().setOpaque(false);
        scroll.getVerticalScrollBar().setUnitIncrement(18);

        panel.add(scroll, BorderLayout.CENTER);

        return panel;
    }

    private JPanel createOverviewCards() {
        JPanel cards = new JPanel(new GridLayout(1, 4, 16, 0));
        cards.setOpaque(false);
        cards.setMaximumSize(new Dimension(Integer.MAX_VALUE, 145));

        cards.add(createCard("TONG SO PHIM", lblMovies, () -> {
            if (tabSwitchCallback != null) tabSwitchCallback.accept(0);
        }));

        cards.add(createCard("TONG SUAT CHIEU", lblShowtimes, () -> {
            if (tabSwitchCallback != null) tabSwitchCallback.accept(1);
        }));

        cards.add(createCard("TONG VE DA DAT", lblBookings,
                this::showTicketDetailView));

        cards.add(createCard("TONG DOANH THU", lblRevenue,
                this::showRevenueDetailView));

        return cards;
    }

    private JPanel createCard(String title, JLabel valueLabel, Runnable onClick) {
        JPanel card = new JPanel(new BorderLayout(5, 12));
        card.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(ThemeManager.BORDER_C),
                new EmptyBorder(20, 12, 20, 12)));
        card.setBackground(ThemeManager.SUBTLE_BG);
        card.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));

        JLabel titleLabel = new JLabel(title, JLabel.CENTER);
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 14));
        titleLabel.setForeground(ThemeManager.TEXT_SUB);

        valueLabel.setFont(new Font("Segoe UI", Font.BOLD, 32));
        valueLabel.setForeground(ThemeManager.ACCENT);

        card.add(titleLabel, BorderLayout.NORTH);
        card.add(valueLabel, BorderLayout.CENTER);

        MouseAdapter listener = new MouseAdapter() {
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

        card.addMouseListener(listener);
        titleLabel.addMouseListener(listener);
        valueLabel.addMouseListener(listener);

        return card;
    }

    private void updateDashboard(List<StatisticsDAO.MovieStat> bookings,
                                 List<StatisticsDAO.MovieStat> revenue) {

        dashboardContent.removeAll();

        JPanel cards = createOverviewCards();
        dashboardContent.add(cards);
        dashboardContent.add(Box.createVerticalStrut(22));

        JLabel chartTitle = createSectionTitle("BIEU DO THONG KE THEO PHIM");
        dashboardContent.add(chartTitle);
        dashboardContent.add(Box.createVerticalStrut(10));

        JPanel charts = new JPanel(new GridLayout(1, 2, 16, 0));
        charts.setOpaque(false);
        charts.setPreferredSize(new Dimension(1000, 290));
        charts.setMaximumSize(new Dimension(Integer.MAX_VALUE, 290));

        charts.add(createChartCard("SO VE DA DAT THEO PHIM",
                bookings, "ve"));

        charts.add(createChartCard("DOANH THU THEO PHIM",
                revenue, "VND"));

        dashboardContent.add(charts);
        dashboardContent.add(Box.createVerticalStrut(22));

        dashboardContent.add(createSectionTitle("BANG XEP HANG PHIM"));
        dashboardContent.add(Box.createVerticalStrut(10));

        JTable table = buildOverviewTable(bookings, revenue);
        JScrollPane tableScroll = new JScrollPane(table);
        tableScroll.setBorder(BorderFactory.createLineBorder(ThemeManager.BORDER_C));
        tableScroll.setPreferredSize(new Dimension(1000, 260));
        tableScroll.setMaximumSize(new Dimension(Integer.MAX_VALUE, 260));

        dashboardContent.add(tableScroll);

        dashboardContent.revalidate();
        dashboardContent.repaint();
    }

    private JLabel createSectionTitle(String text) {
        JLabel label = new JLabel(text);
        label.setFont(new Font("Segoe UI", Font.BOLD, 16));
        label.setForeground(ThemeManager.TEXT_MAIN);
        return label;
    }

    private JPanel createChartCard(String title,
                                   List<StatisticsDAO.MovieStat> stats,
                                   String unit) {

        JPanel card = new JPanel(new BorderLayout(0, 8));
        card.setBackground(ThemeManager.SUBTLE_BG);
        card.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(ThemeManager.BORDER_C),
                new EmptyBorder(12, 12, 12, 12)));

        JLabel heading = new JLabel(title);
        heading.setFont(new Font("Segoe UI", Font.BOLD, 13));
        heading.setForeground(ThemeManager.TEXT_SUB);

        card.add(heading, BorderLayout.NORTH);

        BarChartPanel chart = new BarChartPanel(stats, unit);
        JScrollPane scroll = new JScrollPane(chart);
        scroll.setBorder(null);
        scroll.getViewport().setBackground(ThemeManager.SUBTLE_BG);
        scroll.getVerticalScrollBar().setUnitIncrement(15);

        card.add(scroll, BorderLayout.CENTER);
        return card;
    }

    // ================= BANG XEP HANG TONG QUAN =================

    private JTable buildOverviewTable(
            List<StatisticsDAO.MovieStat> bookings,
            List<StatisticsDAO.MovieStat> revenue) {

        Map<String, BigDecimal> bookingMap = new LinkedHashMap<>();
        Map<String, BigDecimal> revenueMap = new LinkedHashMap<>();

        for (StatisticsDAO.MovieStat stat : bookings) {
            bookingMap.put(stat.getTitle(), stat.getValue());
        }

        for (StatisticsDAO.MovieStat stat : revenue) {
            revenueMap.put(stat.getTitle(), stat.getValue());
        }

        List<String> titles = new ArrayList<>(bookingMap.keySet());
        for (String title : revenueMap.keySet()) {
            if (!titles.contains(title)) {
                titles.add(title);
            }
        }

        titles.sort((a, b) ->
                revenueMap.getOrDefault(b, BigDecimal.ZERO)
                        .compareTo(revenueMap.getOrDefault(a, BigDecimal.ZERO)));

        DefaultTableModel model = new DefaultTableModel(
                new String[]{"Hang", "Ten phim", "So ve da dat", "Doanh thu (VND)"}, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        int rank = 1;
        for (String title : titles) {
            model.addRow(new Object[]{
                    rank++,
                    title,
                    NF.format(bookingMap.getOrDefault(title, BigDecimal.ZERO)),
                    NF.format(revenueMap.getOrDefault(title, BigDecimal.ZERO))
            });
        }

        JTable table = new JTable(model);
        table.setRowHeight(34);
        table.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        table.setFillsViewportHeight(true);
        table.setSelectionBackground(ThemeManager.BORDER_C);
        table.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 13));
        table.getTableHeader().setReorderingAllowed(false);

        DefaultTableCellRenderer center = new DefaultTableCellRenderer();
        center.setHorizontalAlignment(SwingConstants.CENTER);

        table.getColumnModel().getColumn(0).setCellRenderer(center);
        table.getColumnModel().getColumn(2).setCellRenderer(center);
        table.getColumnModel().getColumn(3).setCellRenderer(center);

        table.getColumnModel().getColumn(0).setPreferredWidth(70);
        table.getColumnModel().getColumn(1).setPreferredWidth(450);
        table.getColumnModel().getColumn(2).setPreferredWidth(180);
        table.getColumnModel().getColumn(3).setPreferredWidth(220);

        return table;
    }

    // ================= MAN HINH CHI TIET =================

    private void showTicketDetailView() {
        List<StatisticsDAO.MovieStat> stats =
                statisticsDAO.getBookingsPerMovie();

        int total = statisticsDAO.getTotalBookings();

        String topTitle = stats.isEmpty() ? "---" : stats.get(0).getTitle();
        String topValue = stats.isEmpty()
                ? "Chua co ve"
                : NF.format(stats.get(0).getValue()) + " ve";

        JPanel detail = buildDetailView(
                "THONG KE SO VE THEO PHIM",
                new String[]{"TONG SO VE", NF.format(total) + " ve",
                        "Chi tinh ve CONFIRMED"},
                new String[]{"PHIM CAO NHAT", topTitle, topValue},
                "So ve", " ve", stats);

        showDetailCard(detail, "DETAIL_TICKETS");
    }

    private void showRevenueDetailView() {
        List<StatisticsDAO.MovieStat> stats =
                statisticsDAO.getRevenuePerMovie();

        BigDecimal total = statisticsDAO.getTotalRevenue();

        String topTitle = stats.isEmpty() ? "---" : stats.get(0).getTitle();
        String topValue = stats.isEmpty()
                ? "Chua co doanh thu"
                : NF.format(stats.get(0).getValue()) + " VND";

        JPanel detail = buildDetailView(
                "THONG KE DOANH THU THEO PHIM",
                new String[]{"TONG DOANH THU", NF.format(total) + " VND",
                        "Tu ve CONFIRMED"},
                new String[]{"PHIM CAO NHAT", topTitle, topValue},
                "Doanh thu", " VND", stats);

        showDetailCard(detail, "DETAIL_REVENUE");
    }

    private void showDetailCard(JPanel detail, String key) {
        containerPanel.add(detail, key);
        ((CardLayout) containerPanel.getLayout()).show(containerPanel, key);
    }

    private JPanel buildDetailView(String title,
                                   String[] kpi1,
                                   String[] kpi2,
                                   String caption,
                                   String unit,
                                   List<StatisticsDAO.MovieStat> stats) {

        JPanel detail = new JPanel(new BorderLayout(14, 14));
        detail.setBackground(ThemeManager.PANEL_BG);
        detail.setBorder(new EmptyBorder(14, 14, 14, 14));

        JPanel header = new JPanel(new BorderLayout());
        header.setOpaque(false);

        JLabel heading = new JLabel(title);
        heading.setFont(new Font("Segoe UI", Font.BOLD, 20));
        heading.setForeground(ThemeManager.TEXT_MAIN);
        header.add(heading, BorderLayout.WEST);

        JButton btnBack = new JButton("Quay lai tong quan");
        ThemeManager.styleButton(btnBack);
        btnBack.addActionListener(e ->
                ((CardLayout) containerPanel.getLayout()).show(containerPanel, "MAIN"));

        header.add(btnBack, BorderLayout.EAST);
        detail.add(header, BorderLayout.NORTH);

        JPanel center = new JPanel(new BorderLayout(0, 14));
        center.setOpaque(false);

        JPanel kpis = new JPanel(new GridLayout(1, 2, 14, 0));
        kpis.setOpaque(false);
        kpis.add(kpiCard(kpi1));
        kpis.add(kpiCard(kpi2));

        center.add(kpis, BorderLayout.NORTH);

        JPanel body = new JPanel(new BorderLayout(0, 10));
        body.setOpaque(false);

        body.add(createChartCard("BIEU DO SO SANH", stats, unit),
                BorderLayout.NORTH);

        JTable table = buildRankingTable(stats, unit, caption);
        JScrollPane tableScroll = new JScrollPane(table);
        tableScroll.setBorder(BorderFactory.createLineBorder(ThemeManager.BORDER_C));
        body.add(tableScroll, BorderLayout.CENTER);

        center.add(body, BorderLayout.CENTER);
        detail.add(center, BorderLayout.CENTER);

        return detail;
    }

    private JComponent kpiCard(String[] parts) {
        JPanel card = new JPanel(new GridLayout(3, 1, 0, 4));
        card.setBackground(ThemeManager.SUBTLE_BG);
        card.setBorder(new EmptyBorder(14, 18, 14, 18));

        JLabel name = new JLabel(parts[0]);
        name.setFont(new Font("Segoe UI", Font.BOLD, 12));
        name.setForeground(ThemeManager.TEXT_SUB);

        JLabel value = new JLabel(parts[1]);
        value.setFont(new Font("Segoe UI", Font.BOLD, 28));
        value.setForeground(ThemeManager.ACCENT);

        JLabel sub = new JLabel(parts[2]);
        sub.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        sub.setForeground(ThemeManager.TEXT_SUB);

        card.add(name);
        card.add(value);
        card.add(sub);

        return card;
    }

    private JTable buildRankingTable(List<StatisticsDAO.MovieStat> stats,
                                     String unit,
                                     String caption) {

        DefaultTableModel model = new DefaultTableModel(
                new String[]{"Hang", "Ten phim", caption}, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        for (int i = 0; i < stats.size(); i++) {
            StatisticsDAO.MovieStat stat = stats.get(i);
            model.addRow(new Object[]{
                    i + 1,
                    stat.getTitle(),
                    NF.format(stat.getValue()) + unit
            });
        }

        JTable table = new JTable(model);
        table.setRowHeight(32);
        table.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        table.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 13));
        table.setFillsViewportHeight(true);

        DefaultTableCellRenderer center = new DefaultTableCellRenderer();
        center.setHorizontalAlignment(SwingConstants.CENTER);

        table.getColumnModel().getColumn(0).setCellRenderer(center);
        table.getColumnModel().getColumn(2).setCellRenderer(center);

        return table;
    }

    // ================= BIEU DO THANH NGANG =================

    private static class BarChartPanel extends JPanel {

        private final List<StatisticsDAO.MovieStat> stats;
        private final String unit;

        BarChartPanel(List<StatisticsDAO.MovieStat> stats, String unit) {
            this.stats = stats;
            this.unit = unit;
            setOpaque(true);
            setBackground(ThemeManager.SUBTLE_BG);
        }

        @Override
        public Dimension getPreferredSize() {
            int height = Math.max(190, stats.size() * 38 + 20);
            return new Dimension(650, height);
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);

            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                    RenderingHints.VALUE_ANTIALIAS_ON);

            if (stats.isEmpty()) {
                g2.setFont(new Font("Segoe UI", Font.PLAIN, 14));
                g2.setColor(ThemeManager.TEXT_SUB);
                g2.drawString("Chua co du lieu thong ke", 18, 45);
                g2.dispose();
                return;
            }

            BigDecimal max = BigDecimal.ZERO;
            for (StatisticsDAO.MovieStat stat : stats) {
                if (stat.getValue().compareTo(max) > 0) {
                    max = stat.getValue();
                }
            }

            int labelWidth = 170;
            int valueWidth = 115;
            int barX = labelWidth + 8;
            int barWidth = Math.max(40,
                    getWidth() - barX - valueWidth - 15);

            for (int i = 0; i < stats.size(); i++) {
                StatisticsDAO.MovieStat stat = stats.get(i);

                int y = 12 + i * 38;
                int barHeight = 17;

                g2.setFont(new Font("Segoe UI",
                        i == 0 ? Font.BOLD : Font.PLAIN, 12));
                g2.setColor(ThemeManager.TEXT_MAIN);

                String name = stat.getTitle();
                if (name.length() > 22) {
                    name = name.substring(0, 21) + "...";
                }
                g2.drawString(name, 5, y + 15);

                double ratio = max.compareTo(BigDecimal.ZERO) == 0
                        ? 0
                        : stat.getValue().doubleValue() / max.doubleValue();

                int length = (int) (ratio * barWidth);
                if (stat.getValue().compareTo(BigDecimal.ZERO) > 0) {
                    length = Math.max(5, length);
                }

                g2.setColor(i == 0
                        ? ThemeManager.ACCENT
                        : new Color(0x667085));

                g2.fillRoundRect(barX, y, length, barHeight, 8, 8);

                g2.setFont(new Font("Segoe UI", Font.PLAIN, 12));
                g2.setColor(ThemeManager.TEXT_MAIN);

                String value = NF.format(stat.getValue()) + " " + unit;
                g2.drawString(value, barX + barWidth + 8, y + 14);
            }

            g2.dispose();
        }
    }

    // ================= LAM MOI DU LIEU =================

    private void loadStatistics() {
        int totalMovies = statisticsDAO.getTotalMovies();
        int totalShowtimes = statisticsDAO.getTotalShowtimes();
        int totalBookings = statisticsDAO.getTotalBookings();
        BigDecimal totalRevenue = statisticsDAO.getTotalRevenue();

        lblMovies.setText(NF.format(totalMovies));
        lblShowtimes.setText(NF.format(totalShowtimes));
        lblBookings.setText(NF.format(totalBookings));
        lblRevenue.setText(NF.format(totalRevenue) + " VND");

        List<StatisticsDAO.MovieStat> bookings =
                statisticsDAO.getBookingsPerMovie();

        List<StatisticsDAO.MovieStat> revenue =
                statisticsDAO.getRevenuePerMovie();

        updateDashboard(bookings, revenue);
    }
}
