package com.movie.model;

public class Theatre {
    private int theatreId;
    private String theatreName;
    private String location;
    private int totalSeats;

    public Theatre(int theatreId, String theatreName, String location, int totalSeats) {
        this.theatreId = theatreId;
        this.theatreName = theatreName;
        this.location = location;
        this.totalSeats = totalSeats;
    }

    public int getTheatreId() {
        return theatreId;
    }

    public void setTheatreId(int theatreId) {
        this.theatreId = theatreId;
    }

    public String getTheatreName() {
        return theatreName;
    }

    public void setTheatreName(String theatreName) {
        this.theatreName = theatreName;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public int getTotalSeats() {
        return totalSeats;
    }

    public void setTotalSeats(int totalSeats) {
        this.totalSeats = totalSeats;
    }

    @Override
    public String toString() {
        return "Theatre{" +
                "theatreId=" + theatreId +
                ", theatreName='" + theatreName + '\'' +
                ", location='" + location + '\'' +
                ", totalSeats=" + totalSeats +
                '}';
    }
}
