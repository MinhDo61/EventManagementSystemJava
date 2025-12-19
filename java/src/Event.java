import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Event {
    private String eventId;
    private String name;
    private String type;
    private LocalDate date;
    private String location;
    private int durationHours;
    private List<String> sessionIds;

    public Event(String eventId, String name, String type, LocalDate date, String location, int durationHours) {
        this.eventId = eventId;
        this.name = name;
        this.type = type;
        this.date = date;
        this.location = location;
        this.durationHours = durationHours;
        this.sessionIds = new ArrayList<>();
    }

    // Getters
    public String getEventId() { return eventId; }
    public String getName() { return name; }
    public String getType() { return type; }
    public LocalDate getDate() { return date; }
    public String getLocation() { return location; }
    public int getDurationHours() { return durationHours; }
    public List<String> getSessionIds() { return sessionIds; }

    // Setters
    public void setName(String name) { this.name = name; }
    public void setType(String type) { this.type = type; }
    public void setDate(LocalDate date) { this.date = date; }
    public void setLocation(String location) { this.location = location; }
    public void setDurationHours(int durationHours) { this.durationHours = durationHours; }

    public void addSession(String sessionId) {
        if (!sessionIds.contains(sessionId)) sessionIds.add(sessionId);
    }

    @Override
    public String toString() {
        return eventId + "," + name + "," + type + "," + date + "," + location + "," + durationHours + ",sessions=" + sessionIds;
    }
}
