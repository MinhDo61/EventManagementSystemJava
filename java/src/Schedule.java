
import java.time.LocalDateTime;
import java.util.List;

public class Schedule {
    public static boolean hasPresenterConflict(List<Session> sessions, Session newSession, Presenter presenter) {
        for (Session s : sessions) {
            if (s.getPresenterIds().contains(presenter.getId())) {
                if (overlap(s.getScheduled(), s.getEndTime(), newSession.getScheduled(), newSession.getEndTime())) return true;
            }
        }
        return false;
    }

    public static boolean hasAttendeeConflict(List<Session> sessions, Session newSession, Attendee attendee) {
        for (Session s : sessions) {
            if (s.getAttendeeIds().contains(attendee.getId())) {
                if (overlap(s.getScheduled(), s.getEndTime(), newSession.getScheduled(), newSession.getEndTime())) return true;
            }
        }
        return false;
    }

    private static boolean overlap(LocalDateTime aStart, LocalDateTime aEnd, LocalDateTime bStart, LocalDateTime bEnd) {
        return !(aEnd.isEqual(bStart) || aEnd.isBefore(bStart) || bEnd.isEqual(aStart) || bEnd.isBefore(aStart));
    }
}
