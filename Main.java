import java.util.*;

public class Main {
    private static Scanner sc = new Scanner(System.in);
    private static EventManager eventManager = new EventManager();

    public static void main(String[] args) {
        int choice;
        do {
            System.out.println("\n======= Event Management System =======");
            System.out.println("1. Create Event");
            System.out.println("2. Register Participant");
            System.out.println("3. Book Ticket");
            System.out.println("4. Manage Venue");
            System.out.println("5. Manage Vendors");
            System.out.println("6. Generate Billing");
            System.out.println("7. View Reports");
            System.out.println("8. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1 -> eventManager.createEvent();
                case 2 -> eventManager.registerParticipant();
                case 3 -> eventManager.bookTicket();
                case 4 -> eventManager.manageVenue();
                case 5 -> eventManager.manageVendor();
                case 6 -> eventManager.generateBill();
                case 7 -> eventManager.showReports();
                case 8 -> System.out.println("Exiting... Thank you!");
                default -> System.out.println("Invalid choice. Try again.");
            }
        } while (choice != 8);
    }
}