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
    private Consumer<Integer> tabSwitchCallback;

    /** Dinh dang so luong / tien voi dau phan tach hanh nghin (vi_VN). */
    private static final NumberFormat NF = NumberFormat.getNumberInstance(new Locale("vi", "VN"));

    public StatisticsPanel() {
        setLayout(new BorderLayout(12, 12));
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
        JPanel cardBookings = createCard("TỔNG SỐ VÉ ĐÃ ĐẶT", lblBookings, this::showTicketDetailView);
        JPanel cardRevenue = createCard("TỔNG DOANH THU", lblRevenue, this::showRevenueDetailView);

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

        valueLabel.setFont(new Font("Segoe UI", Font.BOLD, 42));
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

    // ================= CHI TIET: so ve theo phim =================

    private void showTicketDetailView() {
        List<StatisticsDAO.MovieStat> stats = statisticsDAO.getBookingsPerMovie();
        int total = statisticsDAO.getTotalBookings();
        String topTitle = stats.isEmpty() ? "—" : stats.get(0).getTitle();
        String topVal = stats.isEmpty() ? "Chưa có vé" : NF.format(stats.get(0).getValue()) + " vé";

        JPanel detail = buildDetailView("THỐNG KÊ SỐ VÉ THEO PHIM",
                "",
                new String[]{"TỔNG SỐ VÉ", NF.format(total) + " vé", "Chỉ tính vé CONFIRMED"},
                new String[]{"PHIM CAO NHẤT", topTitle, topVal},
                "Số vé", " vé", stats);
        showDetailCard(detail, "DETAIL_TICKETS");
    }

    private void showRevenueDetailView() {
        List<StatisticsDAO.MovieStat> stats = statisticsDAO.getRevenuePerMovie();
        BigDecimal total = statisticsDAO.getTotalRevenue();
        String topTitle = stats.isEmpty() ? "—" : stats.get(0).getTitle();
        String topVal = stats.isEmpty() ? "Chưa có doanh thu" : NF.format(stats.get(0).getValue()) + " VND";

        JPanel detail = buildDetailView("THỐNG KÊ DOANH THU THEO PHIM",
                "",
                new String[]{"TỔNG DOANH THU", NF.format(total) + " VND", "Từ vé CONFIRMED"},
                new String[]{"PHIM CAO NHẤT", topTitle, topVal},
                "Doanh thu", " VND", stats);
        showDetailCard(detail, "DETAIL_REVENUE");
    }

    private void showDetailCard(JPanel detail, String cardKey) {
        containerPanel.add(detail, cardKey);
        CardLayout cl = (CardLayout) containerPanel.getLayout();
        cl.show(containerPanel, cardKey);
    }

    /** Xuong khung chung cho 2 man hinh chi tiet: header + KPI + bieu do + bang xep hang. */
    private JPanel buildDetailView(String headerTitle, String subtitle,
                                   String[] kpi1, String[] kpi2,
                                   String valueCaption, String unit,
                                   List<StatisticsDAO.MovieStat> stats) {
        JPanel detail = new JPanel(new BorderLayout(14, 14));
        detail.setBackground(ThemeManager.PANEL_BG);
        detail.setBorder(new EmptyBorder(14, 14, 14, 14));

        // --- Header ---
        JPanel header = new JPanel(new BorderLayout(8, 0));
        header.setOpaque(false);
        JPanel titles = new JPanel(new GridLayout(2, 1, 0, 4));
        titles.setOpaque(false);
        JLabel lblTitle = new JLabel(headerTitle);
        lblTitle.setFont(new Font("Segoe UI", Font.BOLD, 20));
        lblTitle.setForeground(ThemeManager.TEXT_MAIN);
        JLabel lblSub = new JLabel(subtitle);
        lblSub.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        lblSub.setForeground(ThemeManager.TEXT_SUB);
        titles.add(lblTitle);
        titles.add(lblSub);
        header.add(titles, BorderLayout.WEST);

        JButton btnBack = new JButton("Quay lại tổng quan");
        ThemeManager.styleButton(btnBack);
        btnBack.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        btnBack.addActionListener(e -> ((CardLayout) containerPanel.getLayout()).show(containerPanel, "MAIN"));
        header.add(btnBack, BorderLayout.EAST);
        detail.add(header, BorderLayout.NORTH);

        // --- Hang KPI: 2 the so lieu ---
        JPanel kpiRow = new JPanel(new GridLayout(1, 2, 14, 0));
        kpiRow.setOpaque(false);
        kpiRow.add(kpiCard(kpi1));
        kpiRow.add(kpiCard(kpi2));

        // --- Phan giua: Bieu do (tren) + Bang xep hang (duoi) ---
        JPanel body = new JPanel(new BorderLayout(0, 10));
        body.setOpaque(false);

        body.add(chartSection(valueCaption, stats), BorderLayout.NORTH);

        JTable rankTable = buildRankingTable(stats, unit, valueCaption);
        JScrollPane tableScroll = new JScrollPane(rankTable);
        tableScroll.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(ThemeManager.BORDER_C),
                new EmptyBorder(5, 0, 0, 0)));
        body.add(tableScroll, BorderLayout.CENTER);

        JPanel center = new JPanel(new BorderLayout(0, 14));
        center.setOpaque(false);
        center.add(kpiRow, BorderLayout.NORTH);
        center.add(body, BorderLayout.CENTER);
        detail.add(center, BorderLayout.CENTER);

        return detail;
    }

    /** The KPI: nhan (phu) + gia tri (lon, nen do card) + dong phu. */
    private JComponent kpiCard(String[] parts) {
        JPanel card = new JPanel(new GridLayout(3, 1, 0, 4));
        card.setBackground(ThemeManager.SUBTLE_BG);
        card.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(ThemeManager.BORDER_C),
                new EmptyBorder(14, 18, 14, 18)));

        JLabel lblName = new JLabel(parts[0]);
        lblName.setFont(new Font("Segoe UI", Font.BOLD, 12));
        lblName.setForeground(ThemeManager.TEXT_SUB);

        JLabel lblValue = new JLabel(parts[1]);
        lblValue.setFont(new Font("Segoe UI", Font.BOLD, 30));
        lblValue.setForeground(ThemeManager.ACCENT);
        lblValue.setVerticalAlignment(SwingConstants.TOP);

        JLabel lblSub = new JLabel(parts[2]);
        lblSub.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        lblSub.setForeground(ThemeManager.TEXT_SUB);

        card.add(lblName);
        card.add(lblValue);
        card.add(lblSub);
        return card;
    }

    /** Biu do: thanh ngang theo thu giam dan, phim dau co mau nen do. */
    private JComponent chartSection(String caption, List<StatisticsDAO.MovieStat> stats) {
        JPanel sec = new JPanel(new BorderLayout(0, 4));
        sec.setOpaque(false);
        if (!stats.isEmpty()) {
            JLabel lblCap = new JLabel("BIỂU ĐỒ SO SÁNH");
            lblCap.setFont(new Font("Segoe UI", Font.BOLD, 12));
            lblCap.setForeground(ThemeManager.TEXT_SUB);
            sec.add(lblCap, BorderLayout.NORTH);
        }

        BarChartPanel chart = new BarChartPanel(stats, caption.contains("Doanh") ? " VND" : " vé");
        JScrollPane scroll = new JScrollPane(chart,
                JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED, JScrollPane.HORIZONTAL_SCROLLBAR_AS_NEEDED);
        // Thu gon vung hien thi bieu do: hang bar ngan lai, khoi nho hon
        scroll.setPreferredSize(new Dimension(0, stats.isEmpty() ? 60 : Math.min(150, stats.size() * 30 + 20)));
        scroll.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(ThemeManager.BORDER_C),
                new EmptyBorder(6, 8, 6, 8)));
        sec.add(scroll, BorderLayout.CENTER);
        return sec;
    }

    /** Bang xep hang: Hạng | Ten phim | So vé/Doanh thu. Dong dau co mau nen rieng. */
    private JTable buildRankingTable(List<StatisticsDAO.MovieStat> stats, String unit, String caption) {
        String[] cols = {"Hạng", "Tên phim", caption + (unit.contains("VND") ? " (VND)" : " (vé)")};
        DefaultTableModel model = new DefaultTableModel(cols, 0) {
            @Override
            public boolean isCellEditable(int row, int col) {
                return false;
            }
        };
        for (int i = 0; i < stats.size(); i++) {
            StatisticsDAO.MovieStat st = stats.get(i);
            model.addRow(new Object[]{i + 1, st.getTitle(), NF.format(st.getValue()) + unit});
        }

        JTable table = new JTable(model);
        table.setRowHeight(32);
        table.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        table.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 13));
        table.setFillsViewportHeight(true);

        // Hạng: can giua, hang 1 nen do
        table.getColumnModel().getColumn(0).setCellRenderer(new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable t, Object v, boolean sel, boolean foc, int r, int cIdx) {
                Component comp = super.getTableCellRendererComponent(t, v, sel, foc, r, cIdx);
                ((JLabel) comp).setHorizontalAlignment(SwingConstants.CENTER);
                if (r == 0) {
                    comp.setBackground(r == 0 ? ThemeManager.SUBTLE_BG : ThemeManager.PANEL_BG);
                    ((JLabel) comp).setFont(new Font("Segoe UI", Font.BOLD, 14));
                    ((JLabel) comp).setForeground(ThemeManager.ACCENT);
                }
                return comp;
            }
        });
        // Ten phim: hang 1 in dau, ten dai cat chieu "..." (ful text trong tooltip)
        table.getColumnModel().getColumn(1).setCellRenderer(new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable t, Object v, boolean sel, boolean foc, int r, int cIdx) {
                Component comp = super.getTableCellRendererComponent(t, ellipsis(String.valueOf(v), 52), sel, foc, r, cIdx);
                JLabel lbl = (JLabel) comp;
                lbl.setToolTipText(String.valueOf(v));
                if (r == 0) {
                    lbl.setFont(new Font("Segoe UI", Font.BOLD, 13));
                    lbl.setForeground(ThemeManager.TEXT_MAIN);
                    comp.setBackground(ThemeManager.SUBTLE_BG);
                }
                return comp;
            }
        });
        // So lieu: can giua, hang 1 nen do
        table.getColumnModel().getColumn(2).setCellRenderer(new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable t, Object v, boolean sel, boolean foc, int r, int cIdx) {
                Component comp = super.getTableCellRendererComponent(t, v, sel, foc, r, cIdx);
                ((JLabel) comp).setHorizontalAlignment(SwingConstants.CENTER);
                if (r == 0) {
                    ((JLabel) comp).setFont(new Font("Segoe UI", Font.BOLD, 13));
                    ((JLabel) comp).setForeground(ThemeManager.ACCENT);
                    comp.setBackground(ThemeManager.SUBTLE_BG);
                }
                return comp;
            }
        });

        // Do rong cot tuong doi
        table.getColumnModel().getColumn(0).setPreferredWidth(56);
        table.getColumnModel().getColumn(1).setPreferredWidth(420);
        table.getColumnModel().getColumn(2).setPreferredWidth(220);
        table.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);

        return table;
    }

    private static String ellipsis(String s, int max) {
        return s.length() <= max ? s : s.substring(0, Math.max(0, max - 1)) + "…";
    }

    /**
     * Bieu do thanh ngang ve bang Java2D:
     * nhan phim ben trai, thanh tir trai sang phai (phim dau nen do), so lieu can phai.
     */
    private static class BarChartPanel extends JPanel {
        private final List<StatisticsDAO.MovieStat> stats;
        private final String unit;

        BarChartPanel(List<StatisticsDAO.MovieStat> stats, String unit) {
            this.stats = stats;
            this.unit = unit;
            setBackground(ThemeManager.BACKGROUND);
            setOpaque(true);
        }

        @Override
        public Dimension getPreferredSize() {
            int rowH = 30, pad = 10;
            int h = stats.isEmpty() ? 60 : pad * 2 + stats.size() * rowH;
            return new Dimension(0, h);
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

            if (stats.isEmpty()) {
                g2.setColor(ThemeManager.TEXT_SUB);
                g2.setFont(new Font("Segoe UI", Font.PLAIN, 13));
                g2.drawString("Chưa có dữ liệu vé đã xác nhận", 16, 34);
                g2.dispose();
                return;
            }

            int labelW = 340, valueW = 130, pad = 10, rowH = 30;
            int barX = labelW + 8;
            int barW = Math.max(60, getWidth() - barX - valueW - pad);
            int max = 1;
            for (StatisticsDAO.MovieStat s : stats) {
                int v = s.getValue().intValue();
                if (v > max) max = v;
            }

            g2.setFont(new Font("Segoe UI", Font.PLAIN, 13));
            for (int i = 0; i < stats.size(); i++) {
                StatisticsDAO.MovieStat s = stats.get(i);
                int y = pad + i * rowH;
                int barH = 14;
                int by = y + (rowH - barH) / 2;

                // Nhan phim (cat chieu neu dai)
                g2.setColor(i == 0 ? ThemeManager.TEXT_MAIN : ThemeManager.TEXT_SUB);
                g2.setFont(new Font("Segoe UI", i == 0 ? Font.BOLD : Font.PLAIN, 13));
                g2.drawString(ellipsis(s.getTitle(), 44), 12, y + rowH / 2 + 5);

                // Thanh
                int barLen = s.getValue().intValue() == 0 ? 2 : Math.max(8, s.getValue().intValue() * barW / max);
                g2.setColor(i == 0 ? ThemeManager.ACCENT : new Color(0x3B404B)); // phim dau nen do, con lai trung tinh
                g2.fillRoundRect(barX, by, barLen, barH, 8, 8);

                // So lieu ben phai thanh
                String val = NF.format(s.getValue()) + unit;
                g2.setColor(i == 0 ? ThemeManager.TEXT_MAIN : ThemeManager.TEXT_SUB);
                g2.setFont(new Font("Segoe UI", i == 0 ? Font.BOLD : Font.PLAIN, 13));
                int tx = barX + barLen + 10;
                int tw = g2.getFontMetrics().stringWidth(val);
                if (tx + tw > getWidth() - 6) tx = Math.max(barX, getWidth() - valueW); // neu thanh qua dai: dat so ngoai cung phai
                g2.drawString(val, tx, y + rowH / 2 + 5);
            }
            g2.dispose();
        }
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
