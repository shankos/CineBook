package Model;

public class Movies {

    private String name;
    private String genre;
    private int duration;
    private String time;
    private double price;

    public Movies(String name, String genre, int duration, String time, double price) {
        this.name = name;
        this.genre = genre;
        this.duration = duration;
        this.time = time;
        this.price = price;
    }

    public String getName() { return name; }
    public String getGenre() { return genre; }
    public int getDuration() { return duration; }
    public String getTime() { return time; }
    public double getPrice() { return price; }

    public void setName(String name) { this.name = name; }
    public void setGenre(String genre) { this.genre = genre; }
    public void setDuration(int duration) { this.duration = duration; }
    public void setTime(String time) { this.time = time; }
    public void setPrice(double price) { this.price = price; }
}