import java.io.IOException;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        try {
            List<Attendee> attendees = FileUtil.readAttendees("data/attendees.csv");
            System.out.println("Attendees loaded: " + attendees.size());

            List<Presenter> presenters = FileUtil.readPresenters("data/presenters.csv");
            System.out.println("Presenters loaded: " + presenters.size());

            List<Event> events = FileUtil.readEvents("data/events.csv");
            System.out.println("Events loaded: " + events.size());

            List<Session> sessions = FileUtil.readSessions("data/sessions.csv");
            System.out.println("Sessions loaded: " + sessions.size());

            List<Ticket> tickets = FileUtil.readTickets("data/tickets.csv");
            System.out.println("Tickets loaded: " + tickets.size());

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
