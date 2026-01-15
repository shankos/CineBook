/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model;

/**
 *
 * @author sashank
 */
public class Booking {

    private String userName;
    private String movieName;
    private String movieTime;
    private double price;

    public Booking(String userName, String movieName, String movieTime, double price) {
        this.userName = userName;
        this.movieName = movieName;
        this.movieTime = movieTime;
        this.price = price;
    }

    public String getUserName() {
        return userName;
    }

    public String getMovieName() {
        return movieName;
    }

    public String getMovieTime() {
        return movieTime;
    }

    public double getPrice() {
        return price;
    }
}

