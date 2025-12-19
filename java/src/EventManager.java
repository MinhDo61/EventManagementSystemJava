
import java.util.List;

public interface EventManager {
    void addEvent(Event event);
    void addSession(Session session);
    void addAttendee(Attendee attendee);
    void addPresenter(Presenter presenter);
    void addTicket(Ticket ticket);

    List<Event> getEvents();
    List<Session> getSessions();
    List<Attendee> getAttendees();
    List<Presenter> getPresenters();
    List<Ticket> getTickets();

    boolean registerAttendeeToSession(String attendeeId, String sessionId);
    boolean assignPresenterToSession(String presenterId, String sessionId);
}
