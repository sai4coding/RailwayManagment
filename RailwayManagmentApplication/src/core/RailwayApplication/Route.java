package core.RailwayApplication;


public class Route {
    private String source;
    private String destination;
    private Train[] trains;

    public Route(String source, String destination, Train[] trains) {
        this.source = source;
        this.destination = destination;
        this.trains = trains;
    }

    public Train[] getTrains() { return trains; }

    public void displayAvailableTrains() {
        System.out.println("Available trains from " + source + " to " + destination + ":");
        for (Train train : trains) {
            System.out.println(train);
        }
    }
}

