package com.movie.model;

public class Booking {
    private int bookingId;
    private String customerName;
    private int showId;
    private int numberOfTickets;
    private double totalAmount;

    public Booking(int bookingId,
                   String customerName,
                   int showId,
                   int numberOfTickets,
                   double totalAmount
                   ){

        this.bookingId = bookingId;
        this.customerName = customerName;
        this.showId = showId;
        this.numberOfTickets = numberOfTickets;
        this.totalAmount = totalAmount;
    }

    public int getBookingId() {
        return bookingId;
    }

    public void setBookingId(int bookingId) {
        this.bookingId = bookingId;
    }

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public int getShowId() {
        return showId;
    }

    public void setShowId(int showId) {
        this.showId = showId;
    }

    public int getNumberOfTickets() {
        return numberOfTickets;
    }

    public void setNumberOfTickets(int numberOfTickets) {
        this.numberOfTickets = numberOfTickets;
    }

    public double getTotalAmount() {
        return totalAmount;
    }

    public void setTotalAmount(double totalAmount) {
        this.totalAmount = totalAmount;
    }

    @Override
    public String toString() {
        return "Booking{" +
                "bookingId=" + bookingId +
                ", customerName='" + customerName + '\'' +
                ", showId=" + showId +
                ", numberOfTickets=" + numberOfTickets +
                ", totalAmount=" + totalAmount +
                '}';
    }

}
