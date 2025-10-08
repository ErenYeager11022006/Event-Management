import java.util.*;

public class EventManager {
    private ArrayList<Event> events = new ArrayList<>();
    private ArrayList<Participant> participants = new ArrayList<>();
    private ArrayList<Vendor> vendors = new ArrayList<>();
    private ArrayList<Venue> venues = new ArrayList<>();
    private ArrayList<Ticket> tickets = new ArrayList<>();

    private Scanner sc = new Scanner(System.in);

    // --- Create Event ---
    public void createEvent() {
        System.out.print("Enter Event Name: ");
        String name = sc.nextLine();
        System.out.print("Enter Date: ");
        String date = sc.nextLine();
        System.out.print("Enter Ticket Price: ");
        double price = sc.nextDouble();
        System.out.print("Enter Capacity: ");
        int capacity = sc.nextInt();
        sc.nextLine();

        Event e = new Event(name, date, price, capacity);
        events.add(e);
        System.out.println("✅ Event Created Successfully!");
    }

    // --- Register Participant ---
    public void registerParticipant() {
        if (events.isEmpty()) {
            System.out.println("⚠️ No events available to register for.");
            return;
        }
        System.out.print("Enter Participant Name: ");
        String name = sc.nextLine();
        System.out.print("Enter Email: ");
        String email = sc.nextLine();

        System.out.println("Available Events:");
        for (Event e : events) {
            System.out.println(e.getId() + ". " + e.getName() + " (" + e.getDate() + ")");
        }
        System.out.print("Enter Event ID to register: ");
        int id = sc.nextInt();
        sc.nextLine();

        Event selected = findEventById(id);
        if (selected != null) {
            Participant p = new Participant(name, email, selected);
            participants.add(p);
            System.out.println("✅ Participant Registered Successfully!");
        } else {
            System.out.println("❌ Invalid Event ID.");
        }
    }

    // --- Book Ticket ---
    public void bookTicket() {
        if (participants.isEmpty()) {
            System.out.println("⚠️ No participants found.");
            return;
        }
        System.out.print("Enter Participant Email: ");
        String email = sc.nextLine();

        Participant p = findParticipantByEmail(email);
        if (p != null) {
            Ticket t = new Ticket(p.getEvent(), p);
            tickets.add(t);
            p.getEvent().bookSeat();
            System.out.println("🎟️ Ticket booked for " + p.getName() + ". Ticket ID: " + t.getTicketId());
        } else {
            System.out.println("❌ Participant not found.");
        }
    }

    // --- Manage Venue ---
    public void manageVenue() {
        System.out.print("Enter Venue Name: ");
        String name = sc.nextLine();
        System.out.print("Enter Capacity: ");
        int capacity = sc.nextInt();
        sc.nextLine();

        Venue v = new Venue(name, capacity);
        venues.add(v);
        System.out.println("✅ Venue Added Successfully!");
    }

    // --- Manage Vendor ---
    public void manageVendor() {
        System.out.print("Enter Vendor Name: ");
        String name = sc.nextLine();
        System.out.print("Enter Service Type (e.g. Food, Sound): ");
        String service = sc.nextLine();

        Vendor vendor = new Vendor(name, service);
        vendors.add(vendor);
        System.out.println("✅ Vendor Added Successfully!");
    }

    // --- Billing ---
    public void generateBill() {
        double totalRevenue = 0;
        for (Ticket t : tickets) {
            totalRevenue += t.getEvent().getTicketPrice();
        }
        System.out.println("💰 Total Revenue: ₹" + totalRevenue);
    }

    // --- Reports ---
    public void showReports() {
        System.out.println("\n====== EVENT REPORT ======");
        System.out.println("Total Events: " + events.size());
        System.out.println("Total Participants: " + participants.size());
        System.out.println("Total Tickets Sold: " + tickets.size());
        double revenue = tickets.stream().mapToDouble(t -> t.getEvent().getTicketPrice()).sum();
        System.out.println("Total Revenue: ₹" + revenue);
        System.out.println("==========================");
    }

    // --- Helper Methods ---
    private Event findEventById(int id) {
        for (Event e : events) if (e.getId() == id) return e;
        return null;
    }

    private Participant findParticipantByEmail(String email) {
        for (Participant p : participants) if (p.getEmail().equalsIgnoreCase(email)) return p;
        return null;
    }
}