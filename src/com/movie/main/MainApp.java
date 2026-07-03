package com.movie.main;

import com.movie.service.BookingService;
import com.movie.service.UserService;
import com.movie.service.AdminService;
import com.movie.service.PaymentService;
import java.util.Scanner;

public class MainApp {

    public static void main(String[] args) {

        UserService userService = new UserService();
        AdminService adminService = new AdminService();
        BookingService bookingService = new BookingService();
        PaymentService paymentService = new PaymentService();
        Scanner sc = new Scanner(System.in);
        while (true) {
            System.out.println("==================================");
            System.out.println("   MOVIE TICKET BOOKING SYSTEM");
            System.out.println("==================================");
            System.out.println("1. Register User");
            System.out.println("2. Login");
            System.out.println("3. Add Movie (Admin)");
            System.out.println("4. View Movies");
            System.out.println("5. Add Theatre (Admin)");
            System.out.println("6. View Theatre");
            System.out.println("7. Add Show");
            System.out.println("8. View Shows");
            System.out.println("9. Book Ticket");
            System.out.println("10. Booking History");
            System.out.println("11. Cancel Ticket");
            System.out.println("12. View Payments (Admin)");
            System.out.println("13. View Collections");
            System.out.println("14. Exit");
            System.out.print("Enter Your Choice : ");
            int choice = sc.nextInt();

            if (choice == 1) {
                userService.registerUser();
            } else if (choice == 2) {
                userService.loginUser();
            } else if (choice == 3) {
                adminService.addMovie();
            } else if (choice == 4) {
                adminService.viewMovies();
            } else if (choice == 5) {
                adminService.addTheatre();
            } else if (choice == 6) {
                adminService.viewTheatres();
            }else if (choice == 7) {
                adminService.addShow();
            } else if (choice == 8) {
                adminService.viewShows();
            } else if (choice == 9) {
                bookingService.bookTicket();
            } else if (choice == 10) {
                bookingService.viewBookingHistory();
            } else if (choice == 11) {
                bookingService.cancelTicket();
            } else if (choice == 12) {
                adminService.viewPayments();
            } else if (choice == 13) {
                adminService.viewCollections();
            } else if (choice == 14) {
                System.out.println("Thank You! Visit Again.");
                break;
            } else {
                System.out.println("Invalid Choice!");
            }
        }
    }
}