package Controller;

import Model.Movies;
import Model.Booking;
import java.util.ArrayList;
import java.util.Stack;
import java.util.Queue;
import java.util.LinkedList;

public class MovieData {

    // ===================== DATA STRUCTURES =====================

    // Main movie storage
    private static ArrayList<Movies> movieList = new ArrayList<>();

    // Booking storage
    private static ArrayList<Booking> bookingList = new ArrayList<>();

    // Stack for undo booking (LIFO)
    private static Stack<Booking> bookingStack = new Stack<>();

    // Queue for Admin Home Page (FIFO – recent 5 movies)
    private static Queue<Movies> recentMovieQueue = new LinkedList<>();

    private static final int QUEUE_LIMIT = 5;

    // ===================== DEFAULT MOVIES =====================

    static {
        movieList.add(new Movies(1, "Inception", "Sci-Fi", "148 mins", "4:00 - 6:30", 12.99));
        movieList.add(new Movies(2, "Avatar", "Adventure", "162 mins", "6:30 - 9:00", 14.99));
        movieList.add(new Movies(3, "Interstellar", "Sci-Fi", "169 mins", "1:00 - 4:00", 13.99));
        movieList.add(new Movies(4, "The Dark Knight", "Action", "152 mins", "9:00 - 11:45", 11.99));
        movieList.add(new Movies(5, "Titanic", "Romance", "195 mins", "12:00 - 3:30", 10.99));

        // Initialize queue with first 5 movies
        for (Movies m : movieList) {
            recentMovieQueue.offer(m);   // ENQUEUE

            if (recentMovieQueue.size() > QUEUE_LIMIT) {
                recentMovieQueue.poll(); // DEQUEUE (safety)
            }
        }
    }

    // ===================== MOVIE METHODS =====================

    public static ArrayList<Movies> getMovieList() {
        return movieList;
    }

    // Add movie + update queue (FIFO)
    public static boolean addMovie(Movies movie) {

        for (Movies m : movieList) {
            if (m.getMovieId() == movie.getMovieId()) {
                return false;
            }
            if (m.getName().equalsIgnoreCase(movie.getName())) {
                return false;
            }
        }

        movieList.add(movie);

        // ===== QUEUE LOGIC =====
        recentMovieQueue.offer(movie); // ENQUEUE newest

        if (recentMovieQueue.size() > QUEUE_LIMIT) {
            recentMovieQueue.poll(); // DEQUEUE oldest
        }

        return true;
    }

    public static Movies findMovieById(int movieId) {
        for (Movies m : movieList) {
            if (m.getMovieId() == movieId) {
                return m;
            }
        }
        return null;
    }

    public static boolean deleteMovieById(int movieId) {
        Movies movie = findMovieById(movieId);

        if (movie == null) {
            return false;
        }

        movieList.remove(movie);
        recentMovieQueue.remove(movie); // keep queue consistent

        return true;
    }

    // ===================== BOOKING METHODS (STACK) =====================

    public static boolean addBooking(Booking booking) {
        if (booking == null) {
            return false;
        }

        bookingList.add(booking);
        bookingStack.push(booking); // PUSH (LIFO)

        return true;
    }

    public static boolean undoLastBooking() {
        if (bookingStack.isEmpty()) {
            return false; // Underflow
        }

        Booking lastBooking = bookingStack.pop(); // POP
        bookingList.remove(lastBooking);

        return true;
    }

    public static ArrayList<Booking> getBookingList() {
        return bookingList;
    }

    // ===================== QUEUE ACCESS =====================

    public static Queue<Movies> getRecentMovies() {
        return recentMovieQueue;
    }
}