package ui;

import dao.MovieDAO;
import dao.ShowtimeDAO;
import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.math.BigDecimal;
import java.sql.Date;
import java.sql.Time;
import java.util.List;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.ListSelectionModel;
import javax.swing.table.DefaultTableModel;
import model.Movie;
import model.Showtime;

/**
 * ShowtimePanel - Giao dien quan ly suat chieu.
 * Phuc vu: Quoc.
 */
public class ShowtimePanel extends JPanel {

    private final ShowtimeDAO showtimeDAO = new ShowtimeDAO();
    private final MovieDAO movieDAO = new MovieDAO();

    private JTextField txtId;
    private JComboBox<Movie> cboMovie;
    private JTextField txtRoomCode;
    private JTextField txtShowDate;
    private JTextField txtStartTime;
    private JTextField txtPrice;
    private JTextField txtSearch;

    private JButton btnAdd;
    private JButton btnUpdate;
    private JButton btnDelete;
    private JButton btnClear;
    private JButton btnSearch;
    private JButton btnRefresh;

    private JTable tblShowtimes;
    private DefaultTableModel tableModel;

    public ShowtimePanel() {
        initComponents();
        bindEvents();
        loadMovies();
        refreshTable();
    }

    private void initComponents() {
        setLayout(new BorderLayout(8, 8));
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // Thanh tim kiem
        JPanel panTop = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 4));
        txtSearch = new JTextField(22);
        btnSearch = new JButton("Tìm kiếm");
        btnRefresh = new JButton("Tải lại");
        panTop.add(new JLabel("Từ khóa (phim/phòng):"));
        panTop.add(txtSearch);
        panTop.add(btnSearch);
        panTop.add(btnRefresh);

        // Bang suat chieu
        String[] columns = {"Mã suất", "Mã phim", "Tên phim", "Mã phòng", "Ngày chiếu", "Giờ bắt đầu", "Giá vé (VND)"};
        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        tblShowtimes = new JTable(tableModel);
        tblShowtimes.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        tblShowtimes.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);
        tblShowtimes.getColumnModel().getColumn(0).setPreferredWidth(65);   // Mã suất
        tblShowtimes.getColumnModel().getColumn(1).setPreferredWidth(65);   // Mã phim
        tblShowtimes.getColumnModel().getColumn(2).setPreferredWidth(320);  // Tên phim (cộng phần tiết kiệm)
        tblShowtimes.getColumnModel().getColumn(3).setPreferredWidth(70);   // Mã phòng (giảm 50%)
        tblShowtimes.getColumnModel().getColumn(4).setPreferredWidth(100);  // Ngày chiếu
        tblShowtimes.getColumnModel().getColumn(5).setPreferredWidth(90);   // Giờ bắt đầu
        tblShowtimes.getColumnModel().getColumn(6).setPreferredWidth(120);  // Giá vé
        JScrollPane scrollPane = new JScrollPane(tblShowtimes);

        // Form nhap lieu + nut thao tac
        JPanel panBottom = new JPanel(new BorderLayout(8, 8));
        JPanel panForm = new JPanel(new GridLayout(3, 4, 8, 8));
        panForm.setBorder(BorderFactory.createTitledBorder("Thông tin suất chiếu"));

        txtId = new JTextField();
        txtId.setEditable(false);
        cboMovie = new JComboBox<>();
        txtRoomCode = new JTextField();
        txtShowDate = new JTextField(); // yyyy-MM-dd
        txtStartTime = new JTextField(); // HH:mm hoac HH:mm:ss
        txtPrice = new JTextField();

        panForm.add(new JLabel("Mã suất:"));
        panForm.add(txtId);
        panForm.add(new JLabel("Chọn phim:"));
        panForm.add(cboMovie);

        panForm.add(new JLabel("Mã phòng:"));
        panForm.add(txtRoomCode);
        panForm.add(new JLabel("Ngày (yyyy-MM-dd):"));
        panForm.add(txtShowDate);

        panForm.add(new JLabel("Giờ (HH:mm):"));
        panForm.add(txtStartTime);
        panForm.add(new JLabel("Giá vé:"));
        panForm.add(txtPrice);

        JPanel panActions = new JPanel(new FlowLayout(FlowLayout.RIGHT, 8, 4));
        btnAdd = new JButton("Thêm");
        btnUpdate = new JButton("Cập nhật");
        btnDelete = new JButton("Xóa");
        btnClear = new JButton("Làm mới form");
        panActions.add(btnAdd);
        panActions.add(btnUpdate);
        panActions.add(btnDelete);
        panActions.add(btnClear);

        panBottom.add(panForm, BorderLayout.CENTER);
        panBottom.add(panActions, BorderLayout.SOUTH);

        add(panTop, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);
        add(panBottom, BorderLayout.SOUTH);
    }

    private void bindEvents() {
        btnAdd.addActionListener(e -> handleAdd());
        btnUpdate.addActionListener(e -> handleUpdate());
        btnDelete.addActionListener(e -> handleDelete());
        btnClear.addActionListener(e -> clearForm());
        btnSearch.addActionListener(e -> handleSearch());
        btnRefresh.addActionListener(e -> {
            txtSearch.setText("");
            loadMovies();
            refreshTable();
        });

        tblShowtimes.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                fillFormFromSelectedRow();
            }
        });
    }

    public void loadMovies() {
        cboMovie.removeAllItems();
        List<Movie> movies = movieDAO.getAllMovies();
        for (Movie m : movies) {
            cboMovie.addItem(m);
        }
    }

    public void refreshTable() {
        loadRows(showtimeDAO.getAllShowtimes());
    }

    private void handleSearch() {
        String kw = txtSearch.getText();
        if (kw == null || kw.isBlank()) {
            refreshTable();
            return;
        }
        loadRows(showtimeDAO.searchShowtimes(kw));
    }

    private void loadRows(List<Showtime> items) {
        tableModel.setRowCount(0);
        for (Showtime s : items) {
            Movie m = s.getMovie();
            String formattedShowtimeId = String.format("%06d", s.getShowtimeId());
            String formattedMovieId = m != null ? String.format("%06d", m.getMovieId()) : "";
            tableModel.addRow(new Object[]{
                formattedShowtimeId,
                formattedMovieId,
                m != null ? m.getTitle() : "",
                s.getRoomCode(),
                s.getShowDate(),
                s.getStartTime(),
                s.getPrice()
            });
        }
    }

    private void fillFormFromSelectedRow() {
        int row = tblShowtimes.getSelectedRow();
        if (row < 0) return;

        txtId.setText(String.valueOf(tableModel.getValueAt(row, 0)));
        int movieId = Integer.parseInt(String.valueOf(tableModel.getValueAt(row, 1)).replaceFirst("^0+", ""));
        for (int i = 0; i < cboMovie.getItemCount(); i++) {
            Movie m = cboMovie.getItemAt(i);
            if (m != null && m.getMovieId() == movieId) {
                cboMovie.setSelectedIndex(i);
                break;
            }
        }
        txtRoomCode.setText(String.valueOf(tableModel.getValueAt(row, 3)));
        txtShowDate.setText(String.valueOf(tableModel.getValueAt(row, 4)));
        txtStartTime.setText(String.valueOf(tableModel.getValueAt(row, 5)));
        txtPrice.setText(String.valueOf(tableModel.getValueAt(row, 6)));
    }

    private void handleAdd() {
        try {
            Showtime s = readForm(0);
            if (showtimeDAO.hasRoomConflict(0, s.getRoomCode(), s.getShowDate(), s.getStartTime())) {
                JOptionPane.showMessageDialog(this, "Phòng chiếu đã có suất chiếu trùng thời điểm!");
                return;
            }
            if (showtimeDAO.insertShowtime(s)) {
                JOptionPane.showMessageDialog(this, "Thêm suất chiếu thành công.");
                refreshTable();
                clearForm();
            } else {
                JOptionPane.showMessageDialog(this, "Thêm suất chiếu thất bại.");
            }
        } catch (IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Dữ liệu không hợp lệ", JOptionPane.WARNING_MESSAGE);
        }
    }

    private void handleUpdate() {
        if (txtId.getText().isBlank()) {
            JOptionPane.showMessageDialog(this, "Vui lòng chọn suất chiếu cần cập nhật.");
            return;
        }
        try {
            int id = Integer.parseInt(txtId.getText().trim());
            Showtime s = readForm(id);
            if (showtimeDAO.hasRoomConflict(id, s.getRoomCode(), s.getShowDate(), s.getStartTime())) {
                JOptionPane.showMessageDialog(this, "Phòng chiếu đã có suất chiếu trùng thời điểm!");
                return;
            }
            if (showtimeDAO.updateShowtime(s)) {
                JOptionPane.showMessageDialog(this, "Cập nhật suất chiếu thành công.");
                refreshTable();
            } else {
                JOptionPane.showMessageDialog(this, "Cập nhật suất chiếu thất bại.");
            }
        } catch (IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Dữ liệu không hợp lệ", JOptionPane.WARNING_MESSAGE);
        }
    }

    private void handleDelete() {
        if (txtId.getText().isBlank()) {
            JOptionPane.showMessageDialog(this, "Vui lòng chọn suất chiếu cần xóa.");
            return;
        }
        int confirm = JOptionPane.showConfirmDialog(this, "Xóa suất chiếu này?", "Xác nhận", JOptionPane.YES_NO_OPTION);
        if (confirm != JOptionPane.YES_OPTION) return;

        int id = Integer.parseInt(txtId.getText().trim());
        if (showtimeDAO.deleteShowtime(id)) {
            JOptionPane.showMessageDialog(this, "Đã xóa suất chiếu.");
            refreshTable();
            clearForm();
        } else {
            JOptionPane.showMessageDialog(this, "Xóa thất bại (suất chiếu có thể đã có vé đặt).");
        }
    }

    private void clearForm() {
        txtId.setText("");
        if (cboMovie.getItemCount() > 0) cboMovie.setSelectedIndex(0);
        txtRoomCode.setText("");
        txtShowDate.setText("");
        txtStartTime.setText("");
        txtPrice.setText("");
        tblShowtimes.clearSelection();
    }

    private Showtime readForm(int showtimeId) {
        Movie selectedMovie = (Movie) cboMovie.getSelectedItem();
        if (selectedMovie == null) {
            throw new IllegalArgumentException("Vui lòng chọn phim.");
        }

        String roomCode = txtRoomCode.getText().trim();
        if (roomCode.isEmpty()) {
            throw new IllegalArgumentException("Mã phòng không được để trống.");
        }

        Date showDate;
        try {
            showDate = Date.valueOf(txtShowDate.getText().trim());
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException("Ngày chiếu phải theo định dạng yyyy-MM-dd.");
        }

        Time startTime;
        try {
            String rawTime = txtStartTime.getText().trim();
            if (rawTime.length() == 5) {
                rawTime += ":00";
            }
            startTime = Time.valueOf(rawTime);
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException("Giờ bắt đầu phải theo định dạng HH:mm hoặc HH:mm:ss.");
        }

        BigDecimal price;
        try {
            price = new BigDecimal(txtPrice.getText().trim());
            if (price.compareTo(BigDecimal.ZERO) <= 0) {
                throw new IllegalArgumentException("Giá vé phải lớn hơn 0.");
            }
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Giá vé không hợp lệ.");
        }

        return new Showtime(showtimeId, selectedMovie, roomCode, showDate, startTime, price);
    }
}
