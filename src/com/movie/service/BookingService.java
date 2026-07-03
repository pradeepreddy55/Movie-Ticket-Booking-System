package com.movie.service;

import com.movie.data.DataStore;
import com.movie.model.Booking;
import com.movie.model.Show;
import com.movie.service.TicketService;

import java.util.Scanner;
public class BookingService {
    Scanner sc = new Scanner(System.in);
    PaymentService paymentService = new PaymentService();
    TicketService ticketService = new TicketService();

    //method
    public void bookTicket() {
        if (DataStore.shows.isEmpty()) {
            System.out.println("No Shows Available!");
            return;
        }
        System.out.println("========= AVAILABLE SHOWS =========");
        for (Show show : DataStore.shows) {
            System.out.println(show);
        }
        System.out.print("Enter Show ID : ");
        int showId = sc.nextInt();
        Show selectedShow = null;
        for (Show show : DataStore.shows) {
            if (show.getShowId() == showId) {
                selectedShow = show;
                break;
            }
        }
        if (selectedShow == null) {
            System.out.println("Invalid Show ID!");
            return;
        }
        System.out.println("\nSelected Show");
        System.out.println(selectedShow);
        sc.nextLine();
        System.out.print("Enter Customer Name : ");
        String customerName = sc.nextLine();
        System.out.print("Enter Number of Tickets : ");
        int numberOfTickets = sc.nextInt();
        double totalAmount = numberOfTickets * selectedShow.getTicketPrice();
        System.out.println("Total Amount : ₹" + totalAmount);
        int bookingId = 0;
        paymentService.makePayment(bookingId, totalAmount);
        ticketService.generateTicket(
                bookingId,
                customerName,
                selectedShow.getMovieName(),
                selectedShow.getTheatreName(),
                selectedShow.getShowTime(),
                "Regular",
                numberOfTickets,
                totalAmount
        );
        viewSeats();
        System.out.print("Enter Seat Row (0-4): ");
        int row = sc.nextInt();

        System.out.print("Enter Seat Column (0-4): ");
        int column = sc.nextInt();
        if (DataStore.seats[row][column]) {

            System.out.println("Seat Already Booked!");
            return;

        }
        DataStore.seats[row][column] = true;
        System.out.println("Seat Booked Successfully!");


        bookingId = DataStore.bookings.size() + 1;
        Booking booking = new Booking(
                bookingId,
                customerName,
                selectedShow.getShowId(),
                numberOfTickets,
                totalAmount
        );
        DataStore.bookings.add(booking);
        ;
        System.out.println("\n=================================");
        System.out.println("Booking Successful!");
        System.out.println("Booking ID : " + bookingId);
        System.out.println("Customer Name : " + customerName);
        System.out.println("Movie : " + selectedShow.getMovieName());
        System.out.println("Theatre : " + selectedShow.getTheatreName());
        System.out.println("Tickets : " + numberOfTickets);
        System.out.println("Total Amount : ₹" + totalAmount);
        System.out.println("=================================");

    }

    //method
    public void viewBookingHistory() {
        if (DataStore.bookings.isEmpty()) {

            System.out.println("No Bookings Available!");
            return;

        }
        System.out.println("\n========= BOOKING HISTORY =========");
        for (Booking booking : DataStore.bookings) {

            System.out.println(booking);

        }

    }
    //method
    public void cancelTicket() {
        if (DataStore.bookings.isEmpty()) {

            System.out.println("No Bookings Found!");
            return;

        }
        System.out.println("\n========= BOOKING HISTORY =========");

        for (Booking booking : DataStore.bookings) {

            System.out.println(booking);

        }
        System.out.print("Enter Booking ID to Cancel : ");
        int bookingId = sc.nextInt();
        Booking bookingToRemove = null;
        for (Booking booking : DataStore.bookings) {
            if (booking.getBookingId() == bookingId) {
                bookingToRemove = booking;
                break;
            }
        }
        if (bookingToRemove != null) {
            DataStore.bookings.remove(bookingToRemove);
            System.out.println("Ticket Cancelled Successfully!");
        } else {
            System.out.println("Booking ID Not Found!");
        }

    }

    //method
    public void viewSeats() {
        System.out.println("\n========= SEAT STATUS =========");
        for (int i = 0; i < DataStore.seats.length; i++) {
            for (int j = 0; j < DataStore.seats[i].length; j++) {
                if (DataStore.seats[i][j]) {
                    System.out.print("[X] ");
                } else {
                    System.out.print("[O] ");
                }
            }
            System.out.println();
        }
    }

}