package core.RailwayApplication;

public class Train {
    private int trainNumber;
    private String trainName;
    private String source;
    private String destination;
    private int seatsAvailable;
    private double ticketPrice;
    private String departureTime;
    private String arrivalTime;
    private boolean isActive;

    public Train(int trainNumber, String trainName, String source, String destination, int seatsAvailable,
                double ticketPrice, String departureTime, String arrivalTime) {
        this.trainNumber = trainNumber;
        this.trainName = trainName;
        this.source = source;
        this.destination = destination;
        this.seatsAvailable = seatsAvailable;
        this.ticketPrice = ticketPrice;
        this.departureTime = departureTime;
        this.arrivalTime = arrivalTime;
        this.isActive = true;
    }

    public Train(int trainNumber, String trainName, String source, String destination, int seatsAvailable) {
        this(trainNumber, trainName, source, destination, seatsAvailable, 500.0, "10:00", "16:00");
    }



    public int getTrainNumber() {
        return trainNumber;
    }
    public String getTrainName() {
        return trainName;
    }
    public String getSource()
    { return source;
    }
    public String getDestination()
    { return destination;
    }
    public int getSeatsAvailable()
    { return seatsAvailable;
    }
    public double getTicketPrice()
    { return ticketPrice;
    }
    public String getDepartureTime()
    { return departureTime;
    }
    public String getArrivalTime()
    { return arrivalTime;
    }
    public boolean isActive()
    { return isActive;
    }

    public void setTicketPrice(double ticketPrice) { this.ticketPrice = ticketPrice; }
    public void setDepartureTime(String departureTime) { this.departureTime = departureTime; }
    public void setArrivalTime(String arrivalTime) { this.arrivalTime = arrivalTime; }
    public void setActive(boolean active) { isActive = active; }

    public boolean bookSeat() {
        if (seatsAvailable > 0) {
            seatsAvailable--;
            return true;
        }
        return false;
    }

    public void cancelSeat() {

        seatsAvailable++;
    }

    @Override
    public String toString() {
        return String.format("%d - %s (%s to %s) - Seats: %d - Price: ₹%.2f - %s to %s",
            trainNumber, trainName, source, destination, seatsAvailable,
            ticketPrice, departureTime, arrivalTime);
    }
}


