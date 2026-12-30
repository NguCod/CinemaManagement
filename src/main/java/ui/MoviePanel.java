package ui;

import dao.MovieDAO;
import model.Movie;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import java.awt.Graphics;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.List;
import ui.theme.ThemeManager;

/**
 * MoviePanel - Giao dien quan ly phim (CRUD + tim kiem).
 * Phuc vu: Lân (quan ly phim).
 * Layout: NetBeans GUI Builder (Matisse) - xem file MoviePanel.form.
 * Quy uoc: khong viet SQL trong UI; moi truy van doi thong qua MovieDAO.
 */
public class MoviePanel extends javax.swing.JPanel {

    private final MovieDAO dao = new MovieDAO();
    private DefaultTableModel tableModel;
    private int selectedMovieId = -1;

    /**
     * Creates new form MoviePanel
     */
    public MoviePanel() {
        initComponents();

        // Table 6 cot (Matisse sinh model mac dinh 4 cot "Title 1..4" - thay o day)
        tableModel = new DefaultTableModel(new String[]{
                "Mã phim", "Tên phim", "Thể loại", "Thời lượng", "Năm", "Mô tả"}, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false; // khong sua truc tiep tren bang - dung nut Sua
            }
        };
        tblMovies.setModel(tableModel);

        // Do rong cot - chinh so duong sau day (vi tri: dong nay, khong phai Designer)
        // Nguyen tac: cot phai rong tuong ung ten cot - "Mo ta" > "Nam", "Ten phim" > "Thoi luong"
        // Yeu cau: Tang cot Ten phim them 30% (210 -> 273, lam tron 270), giam bot cot Mo ta (240 -> 180) de can doi
        tblMovies.getColumnModel().getColumn(0).setPreferredWidth(75);   // Mã phim (x3)
        tblMovies.getColumnModel().getColumn(1).setPreferredWidth(370); // Tên phim (+70% phần tiết kiệm)
        tblMovies.getColumnModel().getColumn(2).setPreferredWidth(190); // Thể loại
        tblMovies.getColumnModel().getColumn(3).setPreferredWidth(110); // Thời lượng
        tblMovies.getColumnModel().getColumn(4).setPreferredWidth(80);  // Năm
        tblMovies.getColumnModel().getColumn(5).setPreferredWidth(380); // Mô tả
        // Dinh dang ma phim 6 chu so, thong nhat voi cot Ma phim trong Quan ly suat chieu
        tblMovies.getColumnModel().getColumn(0).setCellRenderer(new javax.swing.table.DefaultTableCellRenderer() {
            @Override
            public java.awt.Component getTableCellRendererComponent(javax.swing.JTable t, Object v, boolean sel, boolean foc, int row, int col) {
                java.awt.Component c = super.getTableCellRendererComponent(t, String.format("%06d", (int) v), sel, foc, row, col);
                if (c instanceof javax.swing.JLabel) ((javax.swing.JLabel) c).setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
                return c;
            }
        });
        // Gioi han cot de do rong tren co hieu luc (khong bi cot cuoi lan toan bo):
        tblMovies.setAutoResizeMode(javax.swing.JTable.AUTO_RESIZE_OFF);
        // .form co gap 0-114px cuoi nhom ngang (Generated Code, khong duoc dong) -> ben phai trong lo banner do.
        // Ep spnTable dien dung chieu rong panel (chinh xac, khong tran mep): listener set min = width panel moi lan resize.
        addComponentListener(new java.awt.event.ComponentAdapter() {
            @Override
            public void componentResized(java.awt.event.ComponentEvent e) {
                int w = getWidth();
                if (w > 0 && spnTable.getMinimumSize().width != w) {
                    spnTable.setMinimumSize(new java.awt.Dimension(w, 0));
                    revalidate();
                }
            }
        });

        tblMovies.addMouseListener(new MouseAdapter() {
            @Override
            public void mousePressed(MouseEvent e) {
                int row = tblMovies.getSelectedRow();
                if (row >= 0) {
                    loadRowToForm(row);
                    setEditButtons(true);   // Dang chon dong -> tran thai "cap nhat": cho phep Sua/Xoa
                } else {
                    resetFormAndSelection(); // Click vung trong -> ve tran thai "them moi"
                }
            }
        });

        refreshTable();

        // Dark Cinema: che mau that cua Matisse (5 nut xanh la + khung tieu de tim)
        // Chan tron o vuong code nay - khong dong vuong Generated Code (Matisse)
        ThemeManager.stylePrimaryButton(btnAdd);
        ThemeManager.styleButton(btnUpdate);
        ThemeManager.styleButton(btnDelete);
        ThemeManager.styleButton(btnRefresh);
        ThemeManager.styleButton(btnSearch);
        panForm.setBorder(ThemeManager.titleBorder("THÔNG TIN PHIM"));
        spnTable.setBorder(ThemeManager.titleBorder("DANH SÁCH PHIM"));

        // Icon Unicode trong nhan nut (khong can file hinh - deu co trong font Segoe UI)
        btnAdd.setText("＋ Thêm");
        btnUpdate.setText("✎ Sửa");
        btnDelete.setText("✕ Xoá");
        btnRefresh.setText("↻ Làm mới");
        btnSearch.setText("⌕ Tìm kiếm");
    }

    // Nen banner dien anh (Java2D, ve do sau cac khung - thu tuc ve trong ThemeManager.paintBanner).
    // Khung panForm/spnTable se ve ben tren nen banner chi thay o khoang tro - du to de trang tri.
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        ThemeManager.paintBanner(g, getWidth(), getHeight());
    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        panForm = new javax.swing.JPanel();
        lblMovieName = new javax.swing.JLabel();
        txtMovieName = new javax.swing.JTextField();
        lblGenre = new javax.swing.JLabel();
        txtGenre = new javax.swing.JTextField();
        lblDuration = new javax.swing.JLabel();
        txtDuration = new javax.swing.JTextField();
        lblYear = new javax.swing.JLabel();
        txtYear = new javax.swing.JTextField();
        lblDescription = new javax.swing.JLabel();
        spnDesc = new javax.swing.JScrollPane();
        txtDescArea = new javax.swing.JTextArea();
        btnAdd = new javax.swing.JButton();
        btnUpdate = new javax.swing.JButton();
        btnDelete = new javax.swing.JButton();
        btnRefresh = new javax.swing.JButton();
        lblSearch = new javax.swing.JLabel();
        txtKeyword = new javax.swing.JTextField();
        btnSearch = new javax.swing.JButton();
        spnTable = new javax.swing.JScrollPane();
        tblMovies = new javax.swing.JTable();

        panForm.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "THÔNG TIN PHIM", javax.swing.border.TitledBorder.CENTER, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Segoe UI", 1, 18), new java.awt.Color(153, 0, 255))); // NOI18N

        lblMovieName.setText("Tên phim:");
        lblMovieName.setName("lblMovieName"); // NOI18N

        txtMovieName.setColumns(20);
        txtMovieName.setName("txtMovieName"); // NOI18N
        txtMovieName.addActionListener(this::txtMovieNameActionPerformed);

        lblGenre.setText("Thể loại:");
        lblGenre.setName("lblGenre"); // NOI18N

        txtGenre.setColumns(20);
        txtGenre.setName("txtGenre"); // NOI18N
        txtGenre.addActionListener(this::txtGenreActionPerformed);

        lblDuration.setText("Thời lượng (phút):");
        lblDuration.setName("lblDuration"); // NOI18N

        txtDuration.setColumns(20);
        txtDuration.setName("txtDuration"); // NOI18N
        txtDuration.addActionListener(this::txtDurationActionPerformed);

        lblYear.setText("Năm phát hành: ");
        lblYear.setName("lblYear"); // NOI18N

        txtYear.setColumns(20);
        txtYear.setName("txtYear"); // NOI18N
        txtYear.addActionListener(this::txtYearActionPerformed);

        lblDescription.setText("Mô tả:");
        lblDescription.setName("lblDescription"); // NOI18N

        txtDescArea.setColumns(20);
        txtDescArea.setRows(5);
        txtDescArea.setName("txtDescArea"); // NOI18N
        spnDesc.setViewportView(txtDescArea);

        btnAdd.setBackground(new java.awt.Color(0, 255, 0));
        btnAdd.setText("Thêm");
        btnAdd.setName("btnAdd"); // NOI18N
        btnAdd.addActionListener(this::btnAddActionPerformed);

        btnUpdate.setBackground(new java.awt.Color(0, 255, 0));
        btnUpdate.setText("Sửa");
        btnUpdate.setName("btnUpdate"); // NOI18N
        btnUpdate.addActionListener(this::btnUpdateActionPerformed);

        btnDelete.setBackground(new java.awt.Color(0, 255, 0));
        btnDelete.setText("Xoá");
        btnDelete.setName("btnDelete"); // NOI18N
        btnDelete.addActionListener(this::btnDeleteActionPerformed);

        btnRefresh.setBackground(new java.awt.Color(0, 255, 0));
        btnRefresh.setText("Làm mới");
        btnRefresh.setName("btnRefresh"); // NOI18N
        btnRefresh.addActionListener(this::btnRefreshActionPerformed);

        lblSearch.setText("Tìm:");
        lblSearch.setName("lblSearch"); // NOI18N

        txtKeyword.setColumns(15);
        txtKeyword.setName("txtKeyword"); // NOI18N

        btnSearch.setBackground(new java.awt.Color(0, 255, 0));
        btnSearch.setText("Tìm kiếm");
        btnSearch.setName("btnSearch"); // NOI18N
        btnSearch.addActionListener(this::btnSearchActionPerformed);

        javax.swing.GroupLayout panFormLayout = new javax.swing.GroupLayout(panForm);
        panForm.setLayout(panFormLayout);
        panFormLayout.setHorizontalGroup(
            panFormLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panFormLayout.createSequentialGroup()
                .addGap(23, 23, 23)
                .addGroup(panFormLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblMovieName)
                    .addComponent(lblGenre)
                    .addGroup(panFormLayout.createSequentialGroup()
                        .addGroup(panFormLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lblDuration)
                            .addComponent(lblYear)
                            .addGroup(panFormLayout.createSequentialGroup()
                                .addGap(90, 90, 90)
                                .addComponent(btnUpdate)))
                        .addGap(18, 18, 18)
                        .addGroup(panFormLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(panFormLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                .addComponent(txtGenre, javax.swing.GroupLayout.DEFAULT_SIZE, 296, Short.MAX_VALUE)
                                .addComponent(txtMovieName))
                            .addGroup(panFormLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                .addGroup(javax.swing.GroupLayout.Alignment.LEADING, panFormLayout.createSequentialGroup()
                                    .addComponent(btnDelete)
                                    .addGap(18, 18, 18)
                                    .addComponent(btnRefresh))
                                .addComponent(txtDuration, javax.swing.GroupLayout.Alignment.LEADING)
                                .addComponent(txtYear, javax.swing.GroupLayout.Alignment.LEADING)))
                        .addGap(18, 18, 18)
                        .addGroup(panFormLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lblSearch)
                            .addComponent(lblDescription)))
                    .addComponent(btnAdd))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(panFormLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(panFormLayout.createSequentialGroup()
                        .addComponent(txtKeyword, javax.swing.GroupLayout.PREFERRED_SIZE, 306, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(btnSearch)
                        .addContainerGap(23, Short.MAX_VALUE))
                    .addGroup(panFormLayout.createSequentialGroup()
                        .addComponent(spnDesc, javax.swing.GroupLayout.PREFERRED_SIZE, 403, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(0, 0, Short.MAX_VALUE))))
        );
        panFormLayout.setVerticalGroup(
            panFormLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panFormLayout.createSequentialGroup()
                .addGap(9, 9, 9)
                .addGroup(panFormLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(panFormLayout.createSequentialGroup()
                        .addGroup(panFormLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(lblMovieName)
                            .addComponent(txtMovieName, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(lblDescription))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(panFormLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(lblGenre)
                            .addComponent(txtGenre, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(panFormLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(txtDuration, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(lblDuration))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(panFormLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(txtYear, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(lblYear)))
                    .addComponent(spnDesc, javax.swing.GroupLayout.PREFERRED_SIZE, 124, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(15, 15, 15)
                .addGroup(panFormLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(panFormLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(btnAdd)
                        .addComponent(btnUpdate)
                        .addComponent(btnDelete)
                        .addComponent(btnRefresh))
                    .addGroup(panFormLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(btnSearch)
                        .addComponent(txtKeyword, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(lblSearch)))
                .addContainerGap(16, Short.MAX_VALUE))
        );

        spnTable.setName(""); // NOI18N

        tblMovies.setAutoCreateRowSorter(true);
        tblMovies.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Title 1", "Title 2", "Title 3", "Title 4"
            }
        ));
        tblMovies.setName("tblMovies"); // NOI18N
        spnTable.setViewportView(tblMovies);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(spnTable)
                    .addComponent(panForm, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addGap(0, 114, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(panForm, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(spnTable, javax.swing.GroupLayout.DEFAULT_SIZE, 469, Short.MAX_VALUE)
                .addContainerGap())
        );
    }// </editor-fold>//GEN-END:initComponents

    private void txtMovieNameActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtMovieNameActionPerformed
    }//GEN-LAST:event_txtMovieNameActionPerformed

    private void txtGenreActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtGenreActionPerformed
    }//GEN-LAST:event_txtGenreActionPerformed

    private void txtYearActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtYearActionPerformed
    }//GEN-LAST:event_txtYearActionPerformed

    private void txtDurationActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtDurationActionPerformed
    }//GEN-LAST:event_txtDurationActionPerformed

    private void btnAddActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAddActionPerformed
        doInsert();
    }//GEN-LAST:event_btnAddActionPerformed

    private void btnUpdateActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnUpdateActionPerformed
        doUpdate();
    }//GEN-LAST:event_btnUpdateActionPerformed

    private void btnDeleteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnDeleteActionPerformed
        doDelete();
    }//GEN-LAST:event_btnDeleteActionPerformed

    private void btnRefreshActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRefreshActionPerformed
        refreshTable();
    }//GEN-LAST:event_btnRefreshActionPerformed

    private void btnSearchActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSearchActionPerformed
        doSearch();
    }//GEN-LAST:event_btnSearchActionPerformed

    // ==================== LOGIC VIET TAY (ngoai vung Generated Code) ====================

    /** Doc du lieu tu form + kiem tra hop le; tra ve null neu loi (da hien thong bao rieng le moi truong). */
    private Movie readForm() {
        // Cac truong bat buoc (trim loi khoang trong dau/cuoi truong)
        String title = txtMovieName.getText().trim();
        String genre = txtGenre.getText().trim();
        if (title.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Tên phim không được để trống!");
            return null;
        }
        if (genre.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Thể loại không được để trống!");
            return null;
        }

        // Thoi luong: so nguyen, hop ly trong khoang 1..600 phut (1 phut < d <= 10 gio)
        int duration;
        try {
            duration = Integer.parseInt(txtDuration.getText().trim());
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Thời lượng phải là số nguyên (ví dụ: 118)!");
            return null;
        }
        if (duration <= 0 || duration > 600) {
            JOptionPane.showMessageDialog(this, "Thời lượng phải từ 1 đến 600 phút!");
            return null;
        }

        // Nam phat hanh: so nguyen, hop ly trong khoang 1895 (bom phim dau tien) .. nam hien tai + 1
        int year;
        try {
            year = Integer.parseInt(txtYear.getText().trim());
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Năm phát hành phải là số nguyên (ví dụ: 2023)!");
            return null;
        }
        int minYear = 1895;
        int maxYear = java.time.Year.now().getValue() + 1;
        if (year < minYear || year > maxYear) {
            JOptionPane.showMessageDialog(this,
                    "Năm phát hành phải từ " + minYear + " đến " + maxYear + "!");
            return null;
        }

        // Mo ta: khong bat buoc (cot description trong DB cho phep NULL)
        return new Movie(0, title, genre, duration, year, txtDescArea.getText().trim());
    }

    private void doInsert() {
        Movie m = readForm();
        if (m == null) return;
        if (dao.insertMovie(m)) {
            JOptionPane.showMessageDialog(this, "Thêm phim thành công!");
            clearForm();
            refreshTable();
        } else {
            JOptionPane.showMessageDialog(this, "Thêm phim thất bại - vui lòng kiểm tra kết nối hoặc dữ liệu!");
        }
    }

    private void doUpdate() {
        if (tblMovies.getSelectedRow() < 0) {
            JOptionPane.showMessageDialog(this, "Hãy chọn 1 phim trong bảng để sửa!");
            return;
        }
        Movie m = readForm();
        if (m == null) return;
        m.setMovieId(selectedMovieId);
        if (dao.updateMovie(m)) {
            JOptionPane.showMessageDialog(this, "Cập nhật phim thành công!");
            clearForm();
            refreshTable();
        } else {
            JOptionPane.showMessageDialog(this, "Cập nhật phim thất bại - vui lòng kiểm tra kết nối hoặc dữ liệu!");
        }
    }

    private void doDelete() {
        if (tblMovies.getSelectedRow() < 0) {
            JOptionPane.showMessageDialog(this, "Hãy chọn 1 phim trong bảng để xóa!");
            return;
        }
        int id = selectedMovieId;
        int confirm = JOptionPane.showConfirmDialog(this,
                "Xóa phim ID = " + id + "?");
        if (confirm == JOptionPane.YES_OPTION) {
            if (dao.deleteMovie(id)) {
                JOptionPane.showMessageDialog(this, "Xóa phim thành công!");
                clearForm();
                refreshTable();
            } else {
                JOptionPane.showMessageDialog(this, "Xóa phim thất bại - vui lòng kiểm tra kết nối hoặc dữ liệu!");
            }
        }
    }

    /** Dong du lieu dong bi chon trong bang vao form de Sua/Xoa. */
    private void loadRowToForm(int row) {
        selectedMovieId = (int) tableModel.getValueAt(row, 0);
        txtMovieName.setText((String) tableModel.getValueAt(row, 1));
        txtGenre.setText((String) tableModel.getValueAt(row, 2));
        
        // Lay gia tri thoi luong (co the la "118 phut" hoac so nguyen cu) -> boc tach lay phan so
        Object durObj = tableModel.getValueAt(row, 3);
        String durStr = durObj != null ? durObj.toString().replaceAll("[^0-9]", "") : "";
        txtDuration.setText(durStr);

        txtYear.setText(String.valueOf(tableModel.getValueAt(row, 4)));
        Object desc = tableModel.getValueAt(row, 5);
        txtDescArea.setText(desc == null ? "" : desc.toString());
    }

    /** Lam moi bang: lay tat ca phim tu DAO. */
    private void refreshTable() {
        tableModel.setRowCount(0);
        List<Movie> movies = dao.getAllMovies();
        for (Movie m : movies) {
            tableModel.addRow(new Object[]{
                    m.getMovieId(), m.getTitle(), m.getGenre(),
                    m.getDurationMin() + " phút", m.getReleaseYear(), m.getDescription()});
        }
        resetFormAndSelection(); // Lam moi = ve tran thai "them moi"
    }

    /** Tim kiem: thay bang bang danh sach phim khop keyword. */
    private void doSearch() {
        tableModel.setRowCount(0);
        List<Movie> movies = dao.searchMovies(txtKeyword.getText().trim());
        for (Movie m : movies) {
            tableModel.addRow(new Object[]{
                    m.getMovieId(), m.getTitle(), m.getGenre(),
                    m.getDurationMin() + " phút", m.getReleaseYear(), m.getDescription()});
        }
        resetFormAndSelection(); // Tim kiem: bo chon dong cu, ve tran thai "them moi"
        if (movies.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Không tìm thấy phim nào khớp \""
                    + txtKeyword.getText().trim() + "\"!");
        }
    }

    /** Xoa du lieu form sau khi them/sua/xoa thanh cong. */
    private void clearForm() {
        txtMovieName.setText("");
        txtGenre.setText("");
        txtDuration.setText("");
        txtYear.setText("");
        txtDescArea.setText("");
        selectedMovieId = -1;
    }

    /** Ve tran thai "them moi": trong form + bo chon dong + khoa nut Sua/Xoa. */
    private void resetFormAndSelection() {
        clearForm();
        tblMovies.clearSelection();
        setEditButtons(false);
    }

    /** Khoi/khoa nut Sua + Xoa: chi mo khi da chon 1 dong (trai thai "cap nhat"). */
    private void setEditButtons(boolean enabled) {
        btnUpdate.setEnabled(enabled);
        btnDelete.setEnabled(enabled);
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnAdd;
    private javax.swing.JButton btnDelete;
    private javax.swing.JButton btnRefresh;
    private javax.swing.JButton btnSearch;
    private javax.swing.JButton btnUpdate;
    private javax.swing.JLabel lblDescription;
    private javax.swing.JLabel lblDuration;
    private javax.swing.JLabel lblGenre;
    private javax.swing.JLabel lblMovieName;
    private javax.swing.JLabel lblSearch;
    private javax.swing.JLabel lblYear;
    private javax.swing.JPanel panForm;
    private javax.swing.JScrollPane spnDesc;
    private javax.swing.JScrollPane spnTable;
    private javax.swing.JTable tblMovies;
    private javax.swing.JTextArea txtDescArea;
    private javax.swing.JTextField txtDuration;
    private javax.swing.JTextField txtGenre;
    private javax.swing.JTextField txtKeyword;
    private javax.swing.JTextField txtMovieName;
    private javax.swing.JTextField txtYear;
    // End of variables declaration//GEN-END:variables
}
