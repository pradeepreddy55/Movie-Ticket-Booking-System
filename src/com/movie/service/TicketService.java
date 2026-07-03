package com.movie.service;
import java.io.FileWriter;
import java.io.IOException;
public class TicketService {
    public void generateTicket(
            int bookingId,
            String customerName,
            String movieName,
            String theatreName,
            String showTime,
            String seatType,
            int tickets,
            double amount) {
        try {

            FileWriter writer = new FileWriter("MovieTicket.txt");

            writer.write("=====================================\n");
            writer.write("         MOVIE TICKET\n");
            writer.write("=====================================\n\n");

            writer.write("Booking ID      : " + bookingId + "\n");
            writer.write("Customer Name   : " + customerName + "\n");
            writer.write("Movie Name      : " + movieName + "\n");
            writer.write("Theatre Name    : " + theatreName + "\n");
            writer.write("Show Time       : " + showTime + "\n");
            writer.write("Seat Type       : " + seatType + "\n");
            writer.write("Tickets         : " + tickets + "\n");
            writer.write("Total Amount    : ₹" + amount + "\n");
            writer.write("Payment Status  : SUCCESS\n\n");

            writer.write("=====================================\n");
            writer.write("      Enjoy Your Movie!\n");
            writer.write("=====================================\n");

            writer.close();

            System.out.println("Ticket Generated Successfully!");

        }
        catch (IOException e) {

            System.out.println("Error Generating Ticket!");

        }

    }
}
