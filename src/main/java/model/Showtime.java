package model;

import java.math.BigDecimal;
import java.sql.Date;
import java.sql.Time;

/**
 * Showtime - dieu bienvot mot dong trong bang "showtimes".
 * Phuc vu: Quoc (quan ly suat chieu), Hung (dat ve), Khai (quan ly ve).
 */
public class Showtime {
    private int showtimeId;
    private Movie movie;          // tham chieu phim (DAO set sau khi JOIN)
    private String roomCode;
    private Date showDate;
    private Time startTime;
    private BigDecimal price;

    public Showtime() {
    }

    public Showtime(int showtimeId, Movie movie, String roomCode,
                    Date showDate, Time startTime, BigDecimal price) {
        this.showtimeId = showtimeId;
        this.movie = movie;
        this.roomCode = roomCode;
        this.showDate = showDate;
        this.startTime = startTime;
        this.price = price;
    }

    public int getShowtimeId() { return showtimeId; }
    public void setShowtimeId(int showtimeId) { this.showtimeId = showtimeId; }

    public Movie getMovie() { return movie; }
    public void setMovie(Movie movie) { this.movie = movie; }

    public String getRoomCode() { return roomCode; }
    public void setRoomCode(String roomCode) { this.roomCode = roomCode; }

    public Date getShowDate() { return showDate; }
    public void setShowDate(Date showDate) { this.showDate = showDate; }

    public Time getStartTime() { return startTime; }
    public void setStartTime(Time startTime) { this.startTime = startTime; }

    public BigDecimal getPrice() { return price; }
    public void setPrice(BigDecimal price) { this.price = price; }

    /** Hien thi trong JComboBox dat ve: "1. Oppenheimer - PHONG 1 - 21/12/2026 20:00 (70.000.00 VND)". */
    @Override
    public String toString() {
        String date = (showDate != null) ? showDate.toString() : "";
        String time = (startTime != null) ? startTime.toString() : "";
        String priceText = (price != null) ? price.toPlainString() + " VND" : "";
        return showtimeId + ". " + (movie != null ? movie.getTitle() : "")
                + " - " + roomCode + " - " + date + " " + time + " (" + priceText + ")";
    }
}
