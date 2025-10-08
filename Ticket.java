public class Ticket {
    private static int counter = 100;
    private int ticketId;
    private Event event;
    private Participant participant;

    public Ticket(Event event, Participant participant) {
        this.ticketId = counter++;
        this.event = event;
        this.participant = participant;
    }

    public int getTicketId() { return ticketId; }
    public Event getEvent() { return event; }
    public Participant getParticipant() { return participant; }
}