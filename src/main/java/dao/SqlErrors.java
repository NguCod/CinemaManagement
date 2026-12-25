package dao;

import java.sql.SQLException;

/**
 * SqlErrors - bien doi ma loi SQL (MySQL) thanh thong bao tieng Viet de hien cho nguoi dung.
 * Dung chung cho cac module: Phim, Suat chieu, Dat ve, Quan ly ve.
 *
 * CACH DUNG TRONG PANEL (khi DAO tra ve that va in ra SQLException):
 *   JOptionPane.showMessageDialog(this, SqlErrors.friendly(e), "Loi", JOptionPane.ERROR_MESSAGE);
 * Thong tin ky thuat (ma loi + stack trace) van duoc in ra console de debug.
 */
public final class SqlErrors {

    private SqlErrors() { // khong khoi tao duoc - chi co phuong thuc static
    }

    /**
     * Thong bao tieng Viet tuong ung voi ma loi SQL trong exception.
     * - 1062: vi pham UNIQUE - du lieu trung lap (da ton tai).
     * - 1451: khong the xoa/sua vi du lieu dang duoc bang khac tham chieu (khoa ngoai).
     * - 1452: du lieu tham chieu khong ton tai (vi pham khoa ngoai).
     * - ma khac: loi tong quat (ket noi, thuc thi...).
     */
    public static String friendly(SQLException e) {
        int code = e.getErrorCode();
        if (code == 1062) {
            return "Dữ liệu trùng lặp: thông tin này đã tồn tại trong hệ thống!";
        }
        if (code == 1451) {
            return "Không thể xóa: dữ liệu đang được các bản ghi khác tham chiếu (khóa ngoại)!";
        }
        if (code == 1452) {
            return "Dữ liệu tham chiếu không tồn tại (vi phạm khóa ngoại)!";
        }
        return "Lỗi cơ sở dữ liệu (mã " + code + "). Vui lòng kiểm tra kết nối MySQL!";
    }
}
