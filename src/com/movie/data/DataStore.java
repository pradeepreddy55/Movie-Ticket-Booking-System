package com.movie.data;
import com.movie.model.*;

import java.util.ArrayList;
import java.util.HashMap;
public class DataStore {

    //collection variables
    public static HashMap<String, User> users = new HashMap<>();

    public static ArrayList<Movie> movies = new ArrayList<>();

    public static ArrayList<Theatre> theatres = new ArrayList<>();

    public static ArrayList<Show> shows = new ArrayList<>();

    public static ArrayList<Booking> bookings = new ArrayList<>();

    public static ArrayList<Payment> payments = new ArrayList<>();

    public static boolean[][] seats = new boolean[5][5];
}
