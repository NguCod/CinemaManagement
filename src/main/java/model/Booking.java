package model;

import java.sql.Timestamp;

/**
 * Booking - dieu bienvot mot dong trong bang "bookings".
 * Phuc vu: Hung (dat ve), Khai (tinh kiem, huy ve).
 */
public class Booking {
    private int bookingId;
    private Showtime showtime;    // tham chieu suat chieu (DAO set sau khi JOIN)
    private String customerName;
    private String customerPhone;
    private String seatNumber;
    private Timestamp bookedAt;

    public Booking() {
    }

    public Booking(int bookingId, Showtime showtime, String customerName,
                  String customerPhone, String seatNumber, Timestamp bookedAt) {
        this.bookingId = bookingId;
        this.showtime = showtime;
        this.customerName = customerName;
        this.customerPhone = customerPhone;
        this.seatNumber = seatNumber;
        this.bookedAt = bookedAt;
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

    @Override
    public String toString() {
        return bookingId + ". " + (showtime != null ? showtime.toString() : "")
                + " - " + customerName + " - ghe " + seatNumber;
    }
}
