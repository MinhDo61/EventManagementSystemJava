import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class Session {
    private String sessionId;
    private String eventId;
    private String title;
    private String description;
    private LocalDateTime scheduled;
    private int durationMinutes;
    private String venue;
    private int capacity;
    private List<String> presenterIds;
    private List<String> attendeeIds;

    public Session(String sessionId, String eventId, String title, String description,
                   LocalDateTime scheduled, int durationMinutes, String venue, int capacity) {
        this.sessionId = sessionId;
        this.eventId = eventId;
        this.title = title;
        this.description = description;
        this.scheduled = scheduled;
        this.durationMinutes = durationMinutes;
        this.venue = venue;
        this.capacity = capacity;
        this.presenterIds = new ArrayList<>();
        this.attendeeIds = new ArrayList<>();
    }

    // Getters
    public String getSessionId() { return sessionId; }
    public String getEventId() { return eventId; }
    public String getTitle() { return title; }
    public String getDescription() { return description; }
    public LocalDateTime getScheduled() { return scheduled; }
    public int getDurationMinutes() { return durationMinutes; }
    public LocalDateTime getEndTime() { return scheduled.plusMinutes(durationMinutes); }
    public String getVenue() { return venue; }
    public int getCapacity() { return capacity; }
    public List<String> getPresenterIds() { return presenterIds; }
    public List<String> getAttendeeIds() { return attendeeIds; }

    // Setters
    public void setEventId(String eventId) { this.eventId = eventId; }
    public void setTitle(String title) { this.title = title; }
    public void setDescription(String description) { this.description = description; }
    public void setScheduled(LocalDateTime scheduled) { this.scheduled = scheduled; }
    public void setDurationMinutes(int durationMinutes) { this.durationMinutes = durationMinutes; }
    public void setVenue(String venue) { this.venue = venue; }
    public void setCapacity(int capacity) { this.capacity = capacity; }

    // Add presenters or attendees
    public void addPresenter(String presenterId) {
        if (!presenterIds.contains(presenterId)) presenterIds.add(presenterId);
    }

    public boolean addAttendee(String attendeeId) {
        if (attendeeIds.size() >= capacity) return false;
        if (!attendeeIds.contains(attendeeId)) attendeeIds.add(attendeeId);
        return true;
    }

    @Override
    public String toString() {
        return sessionId + "," + eventId + "," + title + "," + description + "," + scheduled +
                ",duration=" + durationMinutes + "," + venue + "," + capacity +
                ",presenters=" + presenterIds + ",attendees=" + attendeeIds;
    }
}
