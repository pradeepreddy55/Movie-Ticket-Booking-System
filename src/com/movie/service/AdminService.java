package com.movie.service;

import com.movie.data.DataStore;
import com.movie.model.Movie;
import com.movie.model.Show;
import com.movie.model.Theatre;
import com.movie.model.Payment;
import com.movie.data.DataStore;

import java.util.Scanner;

public class AdminService {

    Scanner sc = new Scanner(System.in);
    public void addMovie() {
        System.out.println("===== Add Movie =====");
        System.out.print("Enter Movie ID : ");
        int movieId = sc.nextInt();
        sc.nextLine();
        System.out.print("Enter Movie Name : ");
        String movieName = sc.nextLine();
        System.out.print("Enter Language : ");
        String language = sc.nextLine();
        System.out.print("Enter Genre : ");
        String genre = sc.nextLine();
        System.out.print("Enter Duration : ");
        String duration = sc.nextLine();
        System.out.print("Enter Rating : ");
        double rating = sc.nextDouble();
        Movie movie = new Movie(movieId, movieName, language, genre, duration, rating);
        DataStore.movies.add(movie);
        System.out.println("\nMovie Added Successfully!");

    }
    //method
    public void viewMovies() {
        if (DataStore.movies.isEmpty()) {
            System.out.println("No Movies Available!");
            return;
        }
        System.out.println("\n========= MOVIE LIST =========");
        for (Movie movie : DataStore.movies) {
            System.out.println(movie);
        }

    }
    //method
    public void addTheatre() {
        System.out.println("===== Add Theatre =====");
        System.out.print("Enter Theatre ID : ");
        int theatreId = sc.nextInt();
        sc.nextLine();
        System.out.print("Enter Theatre Name : ");
        String theatreName = sc.nextLine();
        System.out.print("Enter Theatre Location : ");
        String location = sc.nextLine();
        System.out.print("Enter Total Seats : ");
        int totalSeats = sc.nextInt();
        Theatre theatre = new Theatre(theatreId, theatreName, location, totalSeats);
        DataStore.theatres.add(theatre);
        System.out.println("\nTheatre Added Successfully!");
    }
    //method
    public void viewTheatres() {
        if (DataStore.theatres.isEmpty()) {

            System.out.println("No Theatres Available!");
            return;
        }
        System.out.println("\n========= THEATRE LIST =========");
        for (Theatre theatre : DataStore.theatres) {

            System.out.println(theatre);

        }

    }
    //method
    public void addShow() {
        System.out.println("===== Add Show =====");
        System.out.print("Enter Show ID : ");
        int showId = sc.nextInt();
        sc.nextLine();
        System.out.print("Enter Movie Name : ");
        String movieName = sc.nextLine();
        System.out.print("Enter Theatre Name : ");
        String theatreName = sc.nextLine();
        System.out.print("Enter Show Time : ");
        String showTime = sc.nextLine();
        System.out.print("Enter Ticket Price : ");
        double ticketPrice = sc.nextDouble();
        Show show = new Show(showId, movieName, theatreName, showTime, ticketPrice);
        DataStore.shows.add(show);
        System.out.println("\nShow Added Successfully!");

    }
    //method
    public void viewShows() {
        if (DataStore.shows.isEmpty()) {

            System.out.println("No Shows Available!");
            return;

        }
        System.out.println("\n========= SHOW LIST =========");
        for (Show show : DataStore.shows) {

            System.out.println(show);

        }

    }

    //method
    public void viewPayments() {
        if (DataStore.payments.isEmpty()) {

            System.out.println("No Payments Available!");
            return;

        }
        System.out.println("\n========== PAYMENT HISTORY ==========");
        for (Payment payment : DataStore.payments) {

            System.out.println(payment);

        }
    }

    //method
    public void viewCollections() {
        double totalRevenue = 0;
        for (Payment payment : DataStore.payments) {

            totalRevenue += payment.getAmount();

        }
        System.out.println("\n========== COLLECTION REPORT ==========");

        System.out.println("Total Movies    : " + DataStore.movies.size());

        System.out.println("Total Theatres  : " + DataStore.theatres.size());

        System.out.println("Total Shows     : " + DataStore.shows.size());

        System.out.println("Total Bookings  : " + DataStore.bookings.size());

        System.out.println("Total Payments  : " + DataStore.payments.size());

        System.out.println("Total Revenue   : ₹" + totalRevenue);

        System.out.println("=======================================");


    }

}