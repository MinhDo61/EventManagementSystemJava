import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Attendee extends Person {
    private List<String> registeredSessions;
    private List<String> tickets;

    public Attendee(String id, String fullName, LocalDate dob, String contactInfo) {
        super(id, fullName, dob, contactInfo);
        this.registeredSessions = new ArrayList<>();
        this.tickets = new ArrayList<>();
    }
    public List<String> getRegisteredSessions() { return registeredSessions; }
    public List<String> getTickets() { return tickets; }

    public void setFullName(String fullName) { super.setFullName(fullName); }
    public void setDob(LocalDate dob) { super.setDob(dob); }
    public void setContactInfo(String contactInfo) { super.setContactInfo(contactInfo); }

    public void registerSession(String sessionId) {
        if (!registeredSessions.contains(sessionId)) registeredSessions.add(sessionId);
    }

    public void addTicket(String ticketId) {
        if (!tickets.contains(ticketId)) tickets.add(ticketId);
    }

    @Override
    public String toString() {
        return "Attendee," + super.toString() + ",sessions=" + registeredSessions + ",tickets=" + tickets;
    }
}
