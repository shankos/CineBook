package Model;

public class Movies {

    private int movieId;
    private String name;
    private String genre;
    private String duration;   // CHANGED
    private String time;
    private double price;

    public Movies(int movieId, String name, String genre, String duration, String time, double price) {
        this.movieId = movieId;
        this.name = name;
        this.genre = genre;
        this.duration = duration;
        this.time = time;
        this.price = price;
    }

    public int getMovieId() {
        return movieId;
    }

    public String getName() {
        return name;
    }

    public String getGenre() {
        return genre;
    }

    public String getDuration() {
        return duration;
    }

    public String getTime() {
        return time;
    }

    public double getPrice() {
        return price;
    }

    public void setMovieId(int movieId) {
        this.movieId = movieId;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setGenre(String genre) {
        this.genre = genre;
    }

    public void setDuration(String duration) {
        this.duration = duration;
    }

    public void setTime(String time) {
        this.time = time;
    }

    public void setPrice(double price) {
        this.price = price;
    }
}