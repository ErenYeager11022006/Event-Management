public class Event {
    private static int counter = 1;
    private int id;
    private String name;
    private String date;
    private double ticketPrice;
    private int capacity;
    private int bookedSeats = 0;

    public Event(String name, String date, double ticketPrice, int capacity) {
        this.id = counter++;
        this.name = name;
        this.date = date;
        this.ticketPrice = ticketPrice;
        this.capacity = capacity;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public String getDate() { return date; }
    public double getTicketPrice() { return ticketPrice; }

    public void bookSeat() {
        if (bookedSeats < capacity) bookedSeats++;
        else System.out.println("⚠️ Event is full!");
    }
}