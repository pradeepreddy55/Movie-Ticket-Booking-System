package com.movie.model;

public class Show {
    private int showId;
    private String movieName;
    private String theatreName;
    private String showTime;
    private double ticketPrice;


    public Show(int showId, String movieName, String theatreName,
                String showTime, double ticketPrice) {
        this.showId = showId;
        this.movieName = movieName;
        this.theatreName = theatreName;
        this.showTime = showTime;
        this.ticketPrice = ticketPrice;
    }

    public int getShowId() {
        return showId;
    }

    public void setShowId(int showId) {
        this.showId = showId;
    }

    public String getMovieName() {
        return movieName;
    }

    public void setMovieName(String movieName) {
        this.movieName = movieName;
    }

    public String getTheatreName() {
        return theatreName;
    }

    public void setTheatreName(String theatreName) {
        this.theatreName = theatreName;
    }

    public String getShowTime() {
        return showTime;
    }

    public void setShowTime(String showTime) {
        this.showTime = showTime;
    }

    public double getTicketPrice() {
        return ticketPrice;
    }

    public void setTicketPrice(double ticketPrice) {
        this.ticketPrice = ticketPrice;
    }

    @Override
    public String toString() {
        return "Show{" +
                "showId=" + showId +
                ", movieName='" + movieName + '\'' +
                ", theatreName='" + theatreName + '\'' +
                ", showTime='" + showTime + '\'' +
                ", ticketPrice=" + ticketPrice +
                '}';
    }
}
