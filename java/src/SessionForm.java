import javax.swing.*;
import java.awt.*;
import java.time.LocalDateTime;

public class SessionForm extends JDialog {
    private JTextField idField, eventIdField, titleField, descField, dateTimeField, durationField, venueField, capacityField;
    private JButton saveBtn, cancelBtn;
    private App app;
    private Session session;

    public SessionForm(App app, Session session) {
        super(app, "Session Form", true);
        this.app = app;
        this.session = session;

        setLayout(new GridLayout(9, 2, 10, 10));
        setSize(400, 450);
        setLocationRelativeTo(app);

        add(new JLabel("ID:")); idField = new JTextField(); add(idField);
        add(new JLabel("Event ID:")); eventIdField = new JTextField(); add(eventIdField);
        add(new JLabel("Title:")); titleField = new JTextField(); add(titleField);
        add(new JLabel("Description:")); descField = new JTextField(); add(descField);
        add(new JLabel("DateTime (yyyy-mm-ddTHH:mm):")); dateTimeField = new JTextField(); add(dateTimeField);
        add(new JLabel("Duration (minutes):")); durationField = new JTextField(); add(durationField);
        add(new JLabel("Venue:")); venueField = new JTextField(); add(venueField);
        add(new JLabel("Capacity:")); capacityField = new JTextField(); add(capacityField);

        saveBtn = new JButton("Save"); cancelBtn = new JButton("Cancel"); add(saveBtn); add(cancelBtn);

        if (session != null) {
            idField.setText(session.getSessionId()); idField.setEditable(false);
            eventIdField.setText(session.getEventId());
            titleField.setText(session.getTitle());
            descField.setText(session.getDescription());
            dateTimeField.setText(session.getScheduled().toString());
            durationField.setText(String.valueOf(session.getDurationMinutes()));
            venueField.setText(session.getVenue());
            capacityField.setText(String.valueOf(session.getCapacity()));
        }

        saveBtn.addActionListener(e -> saveSession());
        cancelBtn.addActionListener(e -> dispose());
    }

    private void saveSession() {
        try {
            String id = idField.getText().trim();
            String eventId = eventIdField.getText().trim();
            String title = titleField.getText().trim();
            String desc = descField.getText().trim();
            LocalDateTime dateTime = LocalDateTime.parse(dateTimeField.getText().trim());
            int duration = Integer.parseInt(durationField.getText().trim());
            String venue = venueField.getText().trim();
            int capacity = Integer.parseInt(capacityField.getText().trim());

            if (session == null) {
                Session s = new Session(id, eventId, title, desc, dateTime, duration, venue, capacity);
                app.getSessions().add(s);
            } else {
                session.setEventId(eventId);
                session.setTitle(title);
                session.setDescription(desc);
                session.setScheduled(dateTime);
                session.setDurationMinutes(duration);
                session.setVenue(venue);
                session.setCapacity(capacity);
            }
            dispose();
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
        }
    }
}
