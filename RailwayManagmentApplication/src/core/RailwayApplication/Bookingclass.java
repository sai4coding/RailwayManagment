package core.RailwayApplication;

import java.util.UUID;

public class Bookingclass {
    private String bookingId;
    private User user;
    private Train train;
    private String travelDate;
    private String bookingStatus;
    private double totalAmount;
    private String bookingDate;

    public Bookingclass(User user, Train train, String travelDate) {
        this.bookingId = UUID.randomUUID().toString().substring(0, 8);
        this.user = user;
        this.train = train;
        this.travelDate = travelDate;
        this.bookingStatus = train.bookSeat() ? "Confirmed" : "Waitlist";
        this.totalAmount = train.getTicketPrice();
        this.bookingDate = java.time.LocalDate.now().toString();
    }

    // Add getters
    public String getBookingId() { return bookingId; }
    public User getUser() { return user; }
    public Train getTrain() { return train; }
    public String getTravelDate() { return travelDate; }
    public String getBookingStatus() { return bookingStatus; }
    public double getTotalAmount() { return totalAmount; }
    public String getBookingDate() { return bookingDate; }

    public void cancelBooking() {
        if (bookingStatus.equals("Confirmed")) {
            train.cancelSeat();
            bookingStatus = "Cancelled";
        }
    }

    @Override
    public String toString() {
        return String.format("Booking ID: %s\nPassenger: %s\nTrain: %s\nTravel Date: %s\nStatus: %s\nAmount: ₹%.2f",
            bookingId, user.getUsername(), train.getTrainName(), travelDate, bookingStatus, totalAmount);
    }
}