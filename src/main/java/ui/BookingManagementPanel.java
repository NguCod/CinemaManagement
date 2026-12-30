package ui;

import dao.BookingDAO;
import model.Booking;
import model.Showtime;
import ui.theme.ThemeManager;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.text.NumberFormat;
import java.text.SimpleDateFormat;
import java.util.List;
import java.util.Locale;

/** Tab 4: tra cứu, lọc và hủy vé đã đặt. */
public class BookingManagementPanel extends JPanel {
    private final BookingDAO bookingDAO = new BookingDAO();
    private final JTextField txtSearch = new JTextField(24);
    private final JComboBox<String> cboStatus = new JComboBox<>(new String[]{"Tất cả", "CONFIRMED", "CANCELLED"});
    private final JTable tblBookings = new JTable();
    private final DefaultTableModel tableModel = new DefaultTableModel(
        new Object[]{"Mã vé", "Khách hàng", "SĐT", "Tên phim", "Ngày chiếu", "Giờ", "Phòng", "Ghế", "Giá vé", "Ngày đặt", "Trạng thái"}, 0) {
        @Override public boolean isCellEditable(int row, int column) { return false; }
    };
    private final JLabel lblCount = new JLabel("Tổng số vé: 0");
    private final JButton btnCancel = new JButton("Hủy vé đã chọn");

    public BookingManagementPanel() {
        setLayout(new BorderLayout(12, 12));
        setBorder(new EmptyBorder(16, 16, 16, 16));
        setBackground(ThemeManager.PANEL_BG);
        buildHeader();
        buildTable();
        buildFooter();
        loadBookings();
    }

    private void buildHeader() {
        JPanel header = new JPanel(new BorderLayout(8, 10));
        header.setOpaque(false);
        JLabel title = new JLabel("QUẢN LÝ & HỦY VÉ");
        title.setFont(new Font("Segoe UI", Font.BOLD, 23));
        title.setForeground(ThemeManager.TEXT_MAIN);
        JLabel subtitle = new JLabel("Tra cứu thông tin vé, theo dõi trạng thái và hủy vé khi cần thiết");
        subtitle.setForeground(ThemeManager.TEXT_SUB);
        JPanel titles = new JPanel(new GridLayout(2, 1, 0, 4));
        titles.setOpaque(false);
        titles.add(title);
        titles.add(subtitle);
        header.add(titles, BorderLayout.NORTH);

        JPanel filters = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 4));
        filters.setOpaque(false);
        
        JLabel lblSearch = new JLabel("Tìm kiếm:");
        lblSearch.setForeground(ThemeManager.TEXT_MAIN);
        filters.add(lblSearch);
        
        txtSearch.setToolTipText("Nhập mã vé, tên khách hàng, số điện thoại hoặc tên phim");
        filters.add(txtSearch);
        
        JLabel lblStatus = new JLabel("Trạng thái:");
        lblStatus.setForeground(ThemeManager.TEXT_MAIN);
        filters.add(lblStatus);
        
        filters.add(cboStatus);
        
        JButton btnSearch = new JButton("Tìm kiếm");
        JButton btnRefresh = new JButton("Làm mới");
        ThemeManager.stylePrimaryButton(btnSearch);
        ThemeManager.styleButton(btnRefresh);
        
        btnSearch.addActionListener(e -> loadBookings());
        btnRefresh.addActionListener(e -> {
            txtSearch.setText("");
            cboStatus.setSelectedIndex(0);
            loadBookings();
        });
        txtSearch.addActionListener(e -> loadBookings());
        cboStatus.addActionListener(e -> loadBookings());
        filters.add(btnSearch);
        filters.add(btnRefresh);
        header.add(filters, BorderLayout.SOUTH);
        add(header, BorderLayout.NORTH);
    }

    private void buildTable() {
        tblBookings.setModel(tableModel);
        tblBookings.setRowHeight(32);
        tblBookings.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        tblBookings.setAutoCreateRowSorter(true);
        tblBookings.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 13));
        tblBookings.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        tblBookings.setFillsViewportHeight(true);
        tblBookings.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);
        tblBookings.getColumnModel().getColumn(0).setPreferredWidth(45);   // Mã vé (giảm 70%)
        tblBookings.getColumnModel().getColumn(1).setPreferredWidth(140);  // Khách hàng
        tblBookings.getColumnModel().getColumn(2).setPreferredWidth(110);  // SĐT
        tblBookings.getColumnModel().getColumn(3).setPreferredWidth(320);  // Tên phim (+70% phần tiết kiệm)
        tblBookings.getColumnModel().getColumn(4).setPreferredWidth(100);  // Ngày chiếu
        tblBookings.getColumnModel().getColumn(5).setPreferredWidth(80);   // Giờ
        tblBookings.getColumnModel().getColumn(6).setPreferredWidth(70);   // Phòng
        tblBookings.getColumnModel().getColumn(7).setPreferredWidth(60);   // Ghế
        tblBookings.getColumnModel().getColumn(8).setPreferredWidth(100);  // Giá vé
        tblBookings.getColumnModel().getColumn(9).setPreferredWidth(140);  // Ngày đặt
        tblBookings.getColumnModel().getColumn(10).setPreferredWidth(110); // Trạng thái
        tblBookings.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) updateCancelButton();
        });
        JScrollPane scroll = new JScrollPane(tblBookings);
        scroll.setBorder(BorderFactory.createLineBorder(ThemeManager.BORDER_C));
        add(scroll, BorderLayout.CENTER);
    }

    private void buildFooter() {
        JPanel footer = new JPanel(new BorderLayout());
        footer.setOpaque(false);
        lblCount.setFont(new Font("Segoe UI", Font.BOLD, 13));
        lblCount.setForeground(ThemeManager.TEXT_MAIN);
        
        ThemeManager.stylePrimaryButton(btnCancel);
        btnCancel.setBackground(ThemeManager.ACCENT);
        btnCancel.setForeground(Color.WHITE);
        btnCancel.setFocusPainted(false);
        btnCancel.addActionListener(e -> cancelSelectedBooking());
        
        footer.add(lblCount, BorderLayout.WEST);
        footer.add(btnCancel, BorderLayout.EAST);
        add(footer, BorderLayout.SOUTH);
    }

    private void loadBookings() {
        String status = (String) cboStatus.getSelectedItem();
        List<Booking> bookings = bookingDAO.searchBookings(txtSearch.getText(), status);
        tableModel.setRowCount(0);
        NumberFormat currency = NumberFormat.getNumberInstance(new Locale("vi", "VN"));
        SimpleDateFormat dateTime = new SimpleDateFormat("dd/MM/yyyy HH:mm");
        SimpleDateFormat date = new SimpleDateFormat("dd/MM/yyyy");
        for (Booking booking : bookings) {
            Showtime st = booking.getShowtime();
            String movie = st != null && st.getMovie() != null ? st.getMovie().getTitle() : "";
            String showDate = st != null && st.getShowDate() != null ? date.format(st.getShowDate()) : "";
            String startTime = st != null && st.getStartTime() != null ? st.getStartTime().toString() : "";
            String room = st != null ? st.getRoomCode() : "";
            String price = st != null && st.getPrice() != null ? currency.format(st.getPrice()) + " đ" : "";
            String bookedAt = booking.getBookedAt() != null ? dateTime.format(booking.getBookedAt()) : "";
            String formattedBookingId = String.format("%03d", booking.getBookingId());
            tableModel.addRow(new Object[]{formattedBookingId, booking.getCustomerName(),
                booking.getCustomerPhone(), movie, showDate, startTime, room,
                booking.getSeatNumber(), price, bookedAt, statusLabel(booking.getStatus())});
        }
        lblCount.setText("Tổng số vé tìm thấy: " + bookings.size());
        updateCancelButton();
    }

    private String statusLabel(String status) {
        return "CANCELLED".equalsIgnoreCase(status) ? "Đã hủy" : "Đã xác nhận";
    }

    private void updateCancelButton() {
        int viewRow = tblBookings.getSelectedRow();
        if (viewRow < 0) {
            btnCancel.setEnabled(false);
            return;
        }
        int row = tblBookings.convertRowIndexToModel(viewRow);
        btnCancel.setEnabled("Đã xác nhận".equals(tableModel.getValueAt(row, 10)));
    }

    private void cancelSelectedBooking() {
        int viewRow = tblBookings.getSelectedRow();
        if (viewRow < 0) {
            JOptionPane.showMessageDialog(this, "Vui lòng chọn vé cần hủy.", "Chưa chọn vé", JOptionPane.WARNING_MESSAGE);
            return;
        }
        int row = tblBookings.convertRowIndexToModel(viewRow);
        int bookingId = Integer.parseInt(tableModel.getValueAt(row, 0).toString());
        String customer = String.valueOf(tableModel.getValueAt(row, 1));
        String seat = String.valueOf(tableModel.getValueAt(row, 7));
        if (!"Đã xác nhận".equals(tableModel.getValueAt(row, 10))) {
            JOptionPane.showMessageDialog(this, "Vé này đã được hủy trước đó.", "Không thể hủy", JOptionPane.INFORMATION_MESSAGE);
            return;
        }
        int answer = JOptionPane.showConfirmDialog(this,
            "Bạn có chắc chắn muốn hủy vé #" + bookingId + " của " + customer + " (ghế " + seat + ")?",
            "Xác nhận hủy vé", JOptionPane.YES_NO_OPTION, JOptionPane.WARNING_MESSAGE);
        if (answer != JOptionPane.YES_OPTION) return;

        if (bookingDAO.cancelBooking(bookingId)) {
            JOptionPane.showMessageDialog(this, "Hủy vé thành công. Ghế " + seat + " đã được giải phóng.",
                "Thành công", JOptionPane.INFORMATION_MESSAGE);
            loadBookings();
        } else {
            JOptionPane.showMessageDialog(this,
                "Không thể hủy vé. Vé có thể đã bị hủy hoặc không còn tồn tại. Hãy làm mới danh sách.",
                "Hủy vé thất bại", JOptionPane.ERROR_MESSAGE);
            loadBookings();
        }
    }
}
