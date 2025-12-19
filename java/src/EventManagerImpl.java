import java.util.ArrayList;
import java.util.List;

public class EventManagerImpl implements EventManager {
    private List<Event> events = new ArrayList<>();
    private List<Session> sessions = new ArrayList<>();
    private List<Attendee> attendees = new ArrayList<>();
    private List<Presenter> presenters = new ArrayList<>();
    private List<Ticket> tickets = new ArrayList<>();

    @Override
    public void addEvent(Event event) { events.add(event); }

    @Override
    public void addSession(Session session) { sessions.add(session); }

    @Override
    public void addAttendee(Attendee attendee) { attendees.add(attendee); }

    @Override
    public void addPresenter(Presenter presenter) { presenters.add(presenter); }

    @Override
    public void addTicket(Ticket ticket) { tickets.add(ticket); }

    @Override
    public List<Event> getEvents() { return events; }

    @Override
    public List<Session> getSessions() { return sessions; }

    @Override
    public List<Attendee> getAttendees() { return attendees; }

    @Override
    public List<Presenter> getPresenters() { return presenters; }

    @Override
    public List<Ticket> getTickets() { return tickets; }

    @Override
    public boolean registerAttendeeToSession(String attendeeId, String sessionId) {
        Attendee attendee = attendees.stream()
                .filter(a -> a.getId().equals(attendeeId))
                .findFirst().orElse(null);
        Session session = sessions.stream()
                .filter(s -> s.getSessionId().equals(sessionId))
                .findFirst().orElse(null);

        if (attendee == null || session == null) return false;
        if (Schedule.hasAttendeeConflict(sessions, session, attendee)) return false;
        if (!session.addAttendee(attendeeId)) return false;

        attendee.registerSession(sessionId);
        return true;
    }

    @Override
    public boolean assignPresenterToSession(String presenterId, String sessionId) {
        Presenter presenter = presenters.stream()
                .filter(p -> p.getId().equals(presenterId))
                .findFirst().orElse(null);
        Session session = sessions.stream()
                .filter(s -> s.getSessionId().equals(sessionId))
                .findFirst().orElse(null);

        if (presenter == null || session == null) return false;
        if (Schedule.hasPresenterConflict(sessions, session, presenter)) return false;

        session.addPresenter(presenterId);
        presenter.assignSession(sessionId); 
        return true;
    }
}
