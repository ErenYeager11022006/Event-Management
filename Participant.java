public class Participant {
    private String name;
    private String email;
    private Event event;

    public Participant(String name, String email, Event event) {
        this.name = name;
        this.email = email;
        this.event = event;
    }

    public String getName() { return name; }
    public String getEmail() { return email; }
    public Event getEvent() { return event; }
}