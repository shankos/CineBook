package Controller;

import Model.Movies;
import java.util.ArrayList;

public class MovieData {

    public static ArrayList<Movies> movieList = new ArrayList<>();

    static {
        movieList.add(new Movies("Inception", "Sci-Fi", 148, "4:00 - 6:30", 12.99));
        movieList.add(new Movies("Avatar", "Adventure", 162, "6:30 - 9:00", 14.99));
    }
}