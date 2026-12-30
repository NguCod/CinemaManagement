package ui;

import dao.BookingDAO;
import dao.ShowtimeDAO;
import model.Booking;
import model.Showtime;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.math.BigDecimal;
import java.text.NumberFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/**
 * BookingPanel - Giao dien chon suat chieu, chon ghe va dat ve.
 * Phu trach: Hung.
 * Moi lan dat tao mot booking cho mot ghe, dung voi cau truc bang bookings.
 */
public class BookingPanel extends JPanel {

    private static final Color CINEMA_BACKGROUND = new Color(0x17191F);
    private static final Color CINEMA_PANEL_BG = new Color(0x22252D);
    private static final Color CINEMA_TEXT_SUB = new Color(0xA5AAB4);
    private static final Color CINEMA_ACCENT = new Color(0xE53945);
    private static final Color CINEMA_BORDER = new Color(0x3B404B);

    private final ShowtimeDAO showtimeDAO = new ShowtimeDAO();
    private final BookingDAO bookingDAO = new BookingDAO();

    private final JComboBox<Showtime> cboShowtimes = new JComboBox<>();
    private final JPanel seatPanel = new JPanel(new GridLayout(5, 10, 8, 8));
    private final JLabel lblSelectedSeat = new JLabel("Chua chon ghe");
    private final JLabel lblPrice = new JLabel("Gia ve: --");
    private final JLabel lblSeatStatus = new JLabel(" ");
    private final JTextField txtCustomerName = new JTextField(18);
    private final JTextField txtCustomerPhone = new JTextField(18);
    private final JButton btnBook = new JButton("XAC NHAN DAT VE");
    private final JButton btnRefresh = new JButton("Tai lai suat chieu");

    private final List<JButton> seatButtons = new ArrayList<>();
    private String selectedSeat;
    private boolean loadingShowtimes;

    private static final Color SEAT_FREE = new Color(67, 160, 71);
    private static final Color SEAT_SELECTED = new Color(229, 57, 69);
    private static final Color SEAT_BOOKED = new Color(85, 89, 98);

    public BookingPanel() {
        setLayout(new BorderLayout(16, 16));
        setBorder(new EmptyBorder(18, 22, 24, 22));
        setBackground(CINEMA_BACKGROUND);
        add(createHeader(), BorderLayout.NORTH);
        add(createMainContent(), BorderLayout.CENTER);
        loadShowtimes();
        updateBookingButton();
    }

    private JComponent createHeader() {
        JPanel header = new JPanel(new BorderLayout(8, 8));
        header.setOpaque(false);

        JLabel title = new JLabel("Äáº¶T VÃ‰ XEM PHIM");
        title.setFont(new Font("Segoe UI", Font.BOLD, 25));
        title.setForeground(CINEMA_ACCENT);

        JLabel subtitle = new JLabel("Chá»n suáº¥t chiáº¿u, chá»n gháº¿ vÃ  nháº­p thÃ´ng tin khÃ¡ch hÃ ng");
        subtitle.setForeground(CINEMA_TEXT_SUB);

        JPanel titleBox = new JPanel();
        titleBox.setOpaque(false);
        titleBox.setLayout(new BoxLayout(titleBox, BoxLayout.Y_AXIS));
        titleBox.add(title);
        titleBox.add(Box.createVerticalStrut(4));
        titleBox.add(subtitle);

        JPanel selector = new JPanel(new BorderLayout(10, 0));
        selector.setOpaque(false);
        JLabel showtimeLabel = new JLabel("SUáº¤T CHIáº¾U:");
        showtimeLabel.setFont(showtimeLabel.getFont().deriveFont(Font.BOLD));
        cboShowtimes.setPreferredSize(new Dimension(650, 38));
        cboShowtimes.addActionListener(e -> {
            if (!loadingShowtimes) {
                clearSelectedSeat();
                loadSeats();
            }
        });
        btnRefresh.addActionListener(e -> loadShowtimes());
        selector.add(showtimeLabel, BorderLayout.WEST);
        selector.add(cboShowtimes, BorderLayout.CENTER);
        selector.add(btnRefresh, BorderLayout.EAST);

        header.add(titleBox, BorderLayout.NORTH);
        header.add(selector, BorderLayout.SOUTH);
        return header;
    }

    private JComponent createMainContent() {
        JPanel content = new JPanel(new BorderLayout(18, 0));
        content.setOpaque(false);

        JPanel left = new JPanel(new BorderLayout(10, 12));
        left.setOpaque(false);
        left.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(CINEMA_BORDER),
                new EmptyBorder(14, 14, 14, 14)));

        JLabel screen = new JLabel("MÃ€N HÃŒNH", JLabel.CENTER);
        screen.setOpaque(true);
        screen.setBackground(new Color(65, 70, 82));
        screen.setForeground(Color.WHITE);
        screen.setFont(new Font("Segoe UI", Font.BOLD, 15));
        screen.setBorder(new EmptyBorder(9, 8, 9, 8));

        JPanel seatArea = new JPanel(new BorderLayout(8, 12));
        seatArea.setOpaque(false);
        seatArea.add(screen, BorderLayout.NORTH);
        seatPanel.setOpaque(false);
        seatPanel.setBorder(new EmptyBorder(8, 18, 8, 18));
        createSeatButtons();
        seatArea.add(seatPanel, BorderLayout.CENTER);
        seatArea.add(createLegend(), BorderLayout.SOUTH);
        left.add(seatArea, BorderLayout.CENTER);

        JPanel right = createCustomerPanel();
        right.setPreferredSize(new Dimension(330, 0));
        content.add(left, BorderLayout.CENTER);
        content.add(right, BorderLayout.EAST);
        return content;
    }

    private void createSeatButtons() {
        seatPanel.removeAll();
        seatButtons.clear();
        for (char row = 'A'; row <= 'E'; row++) {
            for (int number = 1; number <= 10; number++) {
                String seat = row + String.valueOf(number);
                JButton button = new JButton(seat);
                button.setFont(new Font("Segoe UI", Font.BOLD, 13));
                button.setFocusPainted(false);
                button.setOpaque(true);
                button.setBorder(BorderFactory.createLineBorder(CINEMA_BORDER));
                button.setPreferredSize(new Dimension(54, 42));
                button.setToolTipText("Gháº¿ " + seat);
                button.addActionListener(e -> selectSeat(seat));
                seatButtons.add(button);
                seatPanel.add(button);
            }
        }
        seatPanel.revalidate();
        seatPanel.repaint();
    }

    private JComponent createLegend() {
        JPanel legend = new JPanel(new FlowLayout(FlowLayout.CENTER, 22, 4));
        legend.setOpaque(false);
        legend.add(legendItem(SEAT_FREE, "CÃ²n trá»‘ng"));
        legend.add(legendItem(SEAT_SELECTED, "Äang chá»n"));
        legend.add(legendItem(SEAT_BOOKED, "ÄÃ£ Ä‘áº·t"));
        return legend;
    }

    private JComponent legendItem(Color color, String text) {
        JPanel item = new JPanel(new FlowLayout(FlowLayout.LEFT, 6, 0));
        item.setOpaque(false);
        JLabel square = new JLabel("   ");
        square.setOpaque(true);
        square.setBackground(color);
        square.setBorder(BorderFactory.createLineBorder(CINEMA_BORDER));
        item.add(square);
        item.add(new JLabel(text));
        return item;
    }

    private JPanel createCustomerPanel() {
        JPanel panel = new JPanel();
        panel.setOpaque(true);
        panel.setBackground(CINEMA_PANEL_BG);
        panel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(CINEMA_BORDER),
                new EmptyBorder(18, 18, 18, 18)));
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));

        JLabel heading = new JLabel("THÃ”NG TIN Äáº¶T VÃ‰");
        heading.setFont(new Font("Segoe UI", Font.BOLD, 17));
        heading.setForeground(CINEMA_ACCENT);
        heading.setAlignmentX(Component.LEFT_ALIGNMENT);

        panel.add(heading);
        panel.add(Box.createVerticalStrut(22));
        panel.add(fieldLabel("Há» vÃ  tÃªn khÃ¡ch hÃ ng"));
        styleInput(txtCustomerName);
        panel.add(txtCustomerName);
        panel.add(Box.createVerticalStrut(16));
        panel.add(fieldLabel("Sá»‘ Ä‘iá»‡n thoáº¡i"));
        styleInput(txtCustomerPhone);
        panel.add(txtCustomerPhone);
        panel.add(Box.createVerticalStrut(24));

        JLabel selectedLabel = new JLabel("Gháº¿ Ä‘Ã£ chá»n:");
        selectedLabel.setForeground(CINEMA_TEXT_SUB);
        panel.add(selectedLabel);
        lblSelectedSeat.setFont(new Font("Segoe UI", Font.BOLD, 22));
        lblSelectedSeat.setForeground(CINEMA_ACCENT);
        panel.add(lblSelectedSeat);
        panel.add(Box.createVerticalStrut(8));
        lblPrice.setFont(new Font("Segoe UI", Font.BOLD, 16));
        panel.add(lblPrice);
        panel.add(Box.createVerticalStrut(8));
        lblSeatStatus.setForeground(CINEMA_TEXT_SUB);
        panel.add(lblSeatStatus);
        panel.add(Box.createVerticalGlue());

        btnBook.setAlignmentX(Component.LEFT_ALIGNMENT);
        btnBook.setMaximumSize(new Dimension(Integer.MAX_VALUE, 46));
        btnBook.setBackground(CINEMA_ACCENT);
        btnBook.setForeground(Color.WHITE);
        btnBook.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btnBook.addActionListener(e -> bookSelectedSeat());
        panel.add(btnBook);
        panel.add(Box.createVerticalStrut(10));

        JButton btnClear = new JButton("XÃ“A THÃ”NG TIN");
        btnClear.setAlignmentX(Component.LEFT_ALIGNMENT);
        btnClear.setMaximumSize(new Dimension(Integer.MAX_VALUE, 40));
        btnClear.addActionListener(e -> clearForm());
        panel.add(btnClear);
        return panel;
    }

    private JLabel fieldLabel(String text) {
        JLabel label = new JLabel(text);
        label.setAlignmentX(Component.LEFT_ALIGNMENT);
        label.setForeground(CINEMA_TEXT_SUB);
        return label;
    }

    private void styleInput(JTextField field) {
        field.setMaximumSize(new Dimension(Integer.MAX_VALUE, 38));
        field.setPreferredSize(new Dimension(260, 38));
        field.setAlignmentX(Component.LEFT_ALIGNMENT);
    }

    private void loadShowtimes() {
        loadingShowtimes = true;
        cboShowtimes.removeAllItems();
        List<Showtime> showtimes = showtimeDAO.getAllShowtimes();
        for (Showtime showtime : showtimes) {
            cboShowtimes.addItem(showtime);
        }
        loadingShowtimes = false;

        clearSelectedSeat();
        if (showtimes.isEmpty()) {
            setSeatsEnabled(false);
            lblSeatStatus.setText("ChÆ°a cÃ³ suáº¥t chiáº¿u hoáº·c khÃ´ng káº¿t ná»‘i Ä‘Æ°á»£c CSDL.");
        } else {
            cboShowtimes.setSelectedIndex(0);
            loadSeats();
        }
    }

    private void loadSeats() {
        Showtime showtime = (Showtime) cboShowtimes.getSelectedItem();
        if (showtime == null) {
            setSeatsEnabled(false);
            return;
        }

        List<String> bookedSeats = bookingDAO.getBookedSeats(showtime.getShowtimeId());
        if (bookedSeats == null) {
            setSeatsEnabled(false);
            lblSeatStatus.setText("KhÃ´ng táº£i Ä‘Æ°á»£c tráº¡ng thÃ¡i gháº¿. HÃ£y kiá»ƒm tra káº¿t ná»‘i MySQL.");
            return;
        }

        for (JButton button : seatButtons) {
            String seat = button.getText();
            boolean booked = bookedSeats.contains(seat);
            button.setEnabled(!booked);
            button.setBackground(booked ? SEAT_BOOKED : SEAT_FREE);
            button.setForeground(Color.WHITE);
            button.setToolTipText(booked ? "Gháº¿ " + seat + " Ä‘Ã£ Ä‘Æ°á»£c Ä‘áº·t" : "Gháº¿ " + seat + " cÃ²n trá»‘ng");
        }
        lblSeatStatus.setText("CÃ²n " + (seatButtons.size() - bookedSeats.size()) + "/" + seatButtons.size() + " gháº¿ trá»‘ng.");
        updatePrice();
    }

    private void selectSeat(String seat) {
        JButton button = findSeatButton(seat);
        if (button == null || !button.isEnabled()) return;

        if (selectedSeat != null) {
            JButton previous = findSeatButton(selectedSeat);
            if (previous != null) previous.setBackground(SEAT_FREE);
        }
        selectedSeat = seat;
        button.setBackground(SEAT_SELECTED);
        lblSelectedSeat.setText(seat);
        updateBookingButton();
    }

    private JButton findSeatButton(String seat) {
        for (JButton button : seatButtons) {
            if (button.getText().equals(seat)) return button;
        }
        return null;
    }

    private void bookSelectedSeat() {
        Showtime showtime = (Showtime) cboShowtimes.getSelectedItem();
        String customerName = txtCustomerName.getText().trim();
        String phone = txtCustomerPhone.getText().trim();

        if (showtime == null) {
            showMessage("Vui lÃ²ng chá»n suáº¥t chiáº¿u.", JOptionPane.WARNING_MESSAGE);
            return;
        }
        if (selectedSeat == null) {
            showMessage("Vui lÃ²ng chá»n má»™t gháº¿ cÃ²n trá»‘ng.", JOptionPane.WARNING_MESSAGE);
            return;
        }
        if (customerName.isEmpty()) {
            showMessage("Vui lÃ²ng nháº­p há» vÃ  tÃªn khÃ¡ch hÃ ng.", JOptionPane.WARNING_MESSAGE);
            txtCustomerName.requestFocus();
            return;
        }
        if (customerName.length() > 100) {
            showMessage("TÃªn khÃ¡ch hÃ ng khÃ´ng Ä‘Æ°á»£c vÆ°á»£t quÃ¡ 100 kÃ½ tá»±.", JOptionPane.WARNING_MESSAGE);
            return;
        }
        if (!phone.isEmpty() && !phone.matches("[0-9+() .-]{8,20}")) {
            showMessage("Sá»‘ Ä‘iá»‡n thoáº¡i chá»‰ gá»“m sá»‘ vÃ  cÃ¡c kÃ½ tá»± + ( ) . -, Ä‘á»™ dÃ i 8â€“20 kÃ½ tá»±.", JOptionPane.WARNING_MESSAGE);
            txtCustomerPhone.requestFocus();
            return;
        }

        Booking booking = new Booking();
        booking.setShowtime(showtime);
        booking.setCustomerName(customerName);
        booking.setCustomerPhone(phone.isEmpty() ? null : phone);
        booking.setSeatNumber(selectedSeat);

        btnBook.setEnabled(false);
        boolean success = bookingDAO.bookTicket(booking);
        btnBook.setEnabled(true);

        if (success) {
            String booked = selectedSeat;
            clearSelectedSeat();
            loadSeats();
            txtCustomerName.setText("");
            txtCustomerPhone.setText("");
            showMessage("Äáº·t vÃ© thÃ nh cÃ´ng!\nGháº¿: " + booked + "\nPhim: "
                    + (showtime.getMovie() == null ? "" : showtime.getMovie().getTitle()),
                    JOptionPane.INFORMATION_MESSAGE);
        } else {
            loadSeats();
            showMessage("Äáº·t vÃ© khÃ´ng thÃ nh cÃ´ng. Gháº¿ cÃ³ thá»ƒ vá»«a Ä‘Æ°á»£c ngÆ°á»i khÃ¡c Ä‘áº·t, hoáº·c káº¿t ná»‘i CSDL gáº·p lá»—i. Vui lÃ²ng kiá»ƒm tra láº¡i.",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    private void updatePrice() {
        Showtime showtime = (Showtime) cboShowtimes.getSelectedItem();
        if (showtime == null || showtime.getPrice() == null) {
            lblPrice.setText("GiÃ¡ vÃ©: --");
            return;
        }
        BigDecimal price = showtime.getPrice();
        NumberFormat formatter = NumberFormat.getNumberInstance(new Locale("vi", "VN"));
        lblPrice.setText("GiÃ¡ vÃ©: " + formatter.format(price) + " VND");
    }

    private void clearSelectedSeat() {
        selectedSeat = null;
        lblSelectedSeat.setText("ChÆ°a chá»n gháº¿");
        for (JButton button : seatButtons) {
            if (button.isEnabled()) button.setBackground(SEAT_FREE);
        }
        updatePrice();
        updateBookingButton();
    }

    private void clearForm() {
        txtCustomerName.setText("");
        txtCustomerPhone.setText("");
        clearSelectedSeat();
    }

    private void setSeatsEnabled(boolean enabled) {
        for (JButton button : seatButtons) {
            button.setEnabled(enabled);
            button.setBackground(enabled ? SEAT_FREE : SEAT_BOOKED);
        }
    }

    private void updateBookingButton() {
        btnBook.setEnabled(selectedSeat != null && cboShowtimes.getSelectedItem() != null);
    }

    private void showMessage(String message, int type) {
        JOptionPane.showMessageDialog(this, message, "Äáº·t vÃ©", type);
    }
}
