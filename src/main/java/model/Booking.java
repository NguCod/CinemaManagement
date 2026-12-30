package model;

import java.sql.Timestamp;

/** Một vé đặt trong bảng bookings. */
public class Booking {
    private int bookingId;
    private Showtime showtime;
    private String customerName;
    private String customerPhone;
    private String seatNumber;
    private Timestamp bookedAt;
    private String status = "CONFIRMED";

    public Booking() { }

    /** Constructor giữ tương thích với phần Đặt vé hiện tại của Hùng. */
    public Booking(int bookingId, Showtime showtime, String customerName,
                   String customerPhone, String seatNumber, Timestamp bookedAt) {
        this(bookingId, showtime, customerName, customerPhone, seatNumber, bookedAt, "CONFIRMED");
    }

    public Booking(int bookingId, Showtime showtime, String customerName,
                   String customerPhone, String seatNumber, Timestamp bookedAt, String status) {
        this.bookingId = bookingId;
        this.showtime = showtime;
        this.customerName = customerName;
        this.customerPhone = customerPhone;
        this.seatNumber = seatNumber;
        this.bookedAt = bookedAt;
        this.status = status == null ? "CONFIRMED" : status;
    }

    public int getBookingId() { return bookingId; }
    public void setBookingId(int bookingId) { this.bookingId = bookingId; }
    public Showtime getShowtime() { return showtime; }
    public void setShowtime(Showtime showtime) { this.showtime = showtime; }
    public String getCustomerName() { return customerName; }
    public void setCustomerName(String customerName) { this.customerName = customerName; }
    public String getCustomerPhone() { return customerPhone; }
    public void setCustomerPhone(String customerPhone) { this.customerPhone = customerPhone; }
    public String getSeatNumber() { return seatNumber; }
    public void setSeatNumber(String seatNumber) { this.seatNumber = seatNumber; }
    public Timestamp getBookedAt() { return bookedAt; }
    public void setBookedAt(Timestamp bookedAt) { this.bookedAt = bookedAt; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    @Override
    public String toString() {
        return bookingId + " - " + customerName + " - ghế " + seatNumber;
    }
}
