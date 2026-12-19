package model;

/**
 * Movie - dieu bienvot mot dong trong bang "movies".
 * Phuc vu: Lan (quan ly phim).
 */
public class Movie {
    private int movieId;
    private String title;
    private String genre;
    private int durationMin;
    private int releaseYear;
    private String description;

    /** Constructor rong - dung de tao rong, doc du lieu trong DAO. */
    public Movie() {
    }

    /** Constructor day du - dung khi tao phim moi. */
    public Movie(int movieId, String title, String genre,
                 int durationMin, int releaseYear, String description) {
        this.movieId = movieId;
        this.title = title;
        this.genre = genre;
        this.durationMin = durationMin;
        this.releaseYear = releaseYear;
        this.description = description;
    }

    public int getMovieId() { return movieId; }
    public void setMovieId(int movieId) { this.movieId = movieId; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getGenre() { return genre; }
    public void setGenre(String genre) { this.genre = genre; }

    public int getDurationMin() { return durationMin; }
    public void setDurationMin(int durationMin) { this.durationMin = durationMin; }

    public int getReleaseYear() { return releaseYear; }
    public void setReleaseYear(int releaseYear) { this.releaseYear = releaseYear; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    /** Hien thi trong JComboBox va cac danh sach: "1. Ten phim (nam) - the loai". */
    @Override
    public String toString() {
        return movieId + ". " + title + " (" + releaseYear + ") - " + genre;
    }
}
