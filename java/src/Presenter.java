import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Presenter extends Person {
    private String role;
    private List<String> sessionIds;

    public Presenter(String id, String fullName, LocalDate dob, String contactInfo, String role) {
        super(id, fullName, dob, contactInfo);
        this.role = role;
        this.sessionIds = new ArrayList<>();
    }

    // Getters
    public String getRole() { return role; }
    public List<String> getSessionIds() { return sessionIds; }

    // Setters
    public void setRole(String role) { this.role = role; }

    // Assign session
    public void assignSession(String sessionId) {
        if (!sessionIds.contains(sessionId)) sessionIds.add(sessionId);
    }

    @Override
    public String toString() {
        return "Presenter," + super.toString() + ",role=" + role + ",sessions=" + sessionIds;
    }
}
