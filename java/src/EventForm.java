import javax.swing.*;
import java.awt.*;
import java.time.LocalDate;

public class EventForm extends JDialog {
    private JTextField idField, nameField, typeField, dateField, locationField, durationField;
    private JButton saveBtn, cancelBtn;
    private App app;
    private Event event;

    public EventForm(App app, Event event) {
        super(app, "Event Form", true);
        this.app = app;
        this.event = event;

        setLayout(new GridLayout(7, 2, 10, 10));
        setSize(400, 350);
        setLocationRelativeTo(app);

        add(new JLabel("ID:"));
        idField = new JTextField();
        add(idField);

        add(new JLabel("Name:"));
        nameField = new JTextField();
        add(nameField);

        add(new JLabel("Type:"));
        typeField = new JTextField();
        add(typeField);

        add(new JLabel("Date (yyyy-mm-dd):"));
        dateField = new JTextField();
        add(dateField);

        add(new JLabel("Location:"));
        locationField = new JTextField();
        add(locationField);

        add(new JLabel("Duration (hours):"));
        durationField = new JTextField();
        add(durationField);

        saveBtn = new JButton("Save");
        cancelBtn = new JButton("Cancel");
        add(saveBtn);
        add(cancelBtn);

        if (event != null) {
            idField.setText(event.getEventId());
            idField.setEditable(false);
            nameField.setText(event.getName());
            typeField.setText(event.getType());
            dateField.setText(event.getDate().toString());
            locationField.setText(event.getLocation());
            durationField.setText(String.valueOf(event.getDurationHours()));
        }

        saveBtn.addActionListener(e -> saveEvent());
        cancelBtn.addActionListener(e -> dispose());
    }

    private void saveEvent() {
        try {
            String id = idField.getText().trim();
            String name = nameField.getText().trim();
            String type = typeField.getText().trim();
            String date = dateField.getText().trim();
            String location = locationField.getText().trim();
            int duration = Integer.parseInt(durationField.getText().trim());

            if (event == null) {
                Event ev = new Event(id, name, type, LocalDate.parse(date), location, duration);
                app.getEvents().add(ev);
            } else {
                event.setName(name);
                event.setType(type);
                event.setDate(LocalDate.parse(date));
                event.setLocation(location);
                event.setDurationHours(duration);
            }
            dispose();
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
        }
    }
}
