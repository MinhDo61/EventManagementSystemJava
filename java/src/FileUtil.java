import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

public class FileUtil {

    private static boolean isHeader(Runnable parser) {
        try {
            parser.run();
            return false;
        } catch (Exception e) {
            return true; // parsing failed → header detected
        }
    }

    public static List<Attendee> readAttendees(String path) throws IOException {
        List<Attendee> list = new ArrayList<>();

        BufferedReader br = new BufferedReader(new FileReader(path));
        String line;

        while ((line = br.readLine()) != null) {
            if (line.trim().isEmpty()) continue;

            String[] p = line.split(",");

            if (isHeader(() -> LocalDate.parse(p[2].trim()))) continue;

            Attendee a = new Attendee(
                    p[0].trim(),
                    p[1].trim(),
                    LocalDate.parse(p[2].trim()),
                    p[3].trim()
            );

            list.add(a);
        }

        br.close();
        return list;
    }

    public static List<Presenter> readPresenters(String path) throws IOException {
        List<Presenter> list = new ArrayList<>();

        BufferedReader br = new BufferedReader(new FileReader(path));
        String line;

        while ((line = br.readLine()) != null) {
            if (line.trim().isEmpty()) continue;

            String[] p = line.split(",");

            if (isHeader(() -> LocalDate.parse(p[2].trim()))) continue;

            Presenter pr = new Presenter(
                    p[0].trim(),
                    p[1].trim(),
                    LocalDate.parse(p[2].trim()),
                    p[3].trim(),
                    p[4].trim()
            );

            list.add(pr);
        }

        br.close();
        return list;
    }

    public static List<Event> readEvents(String path) throws IOException {
        List<Event> list = new ArrayList<>();

        BufferedReader br = new BufferedReader(new FileReader(path));
        String line;

        while ((line = br.readLine()) != null) {
            if (line.trim().isEmpty()) continue;

            String[] p = line.split(",");

            if (isHeader(() -> LocalDate.parse(p[3].trim()))) continue;

            Event e = new Event(
                    p[0].trim(),
                    p[1].trim(),
                    p[2].trim(),
                    LocalDate.parse(p[3].trim()),
                    p[4].trim(),
                    Integer.parseInt(p[5].trim())
            );

            list.add(e);
        }

        br.close();
        return list;
    }

    public static List<Session> readSessions(String path) throws IOException {
        List<Session> list = new ArrayList<>();
        DateTimeFormatter formatter = DateTimeFormatter.ISO_LOCAL_DATE_TIME;

        BufferedReader br = new BufferedReader(new FileReader(path));
        String line;

        while ((line = br.readLine()) != null) {
            if (line.trim().isEmpty()) continue;

            String[] p = line.split(",");

            if (isHeader(() -> LocalDateTime.parse(p[4].trim(), formatter))) continue;

            Session s = new Session(
                    p[0].trim(),
                    p[1].trim(),
                    p[2].trim(),
                    p[3].trim(),
                    LocalDateTime.parse(p[4].trim(), formatter),
                    Integer.parseInt(p[5].trim()),
                    p[6].trim(),
                    Integer.parseInt(p[7].trim())
            );

            list.add(s);
        }

        br.close();
        return list;
    }

    public static List<Ticket> readTickets(String path) throws IOException {
        List<Ticket> list = new ArrayList<>();

        BufferedReader br = new BufferedReader(new FileReader(path));
        String line;

        while ((line = br.readLine()) != null) {
            if (line.trim().isEmpty()) continue;

            String[] p = line.split(",");

            if (isHeader(() -> Double.parseDouble(p[2].trim()))) continue;

            Ticket t = new Ticket(
                    p[0].trim(),
                    p[1].trim(),
                    Double.parseDouble(p[2].trim()),
                    p[3].trim(),
                    p[4].trim(),
                    p[5].trim()
            );

            list.add(t);
        }

        br.close();
        return list;
    }
}
