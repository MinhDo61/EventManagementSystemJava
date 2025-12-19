import javax.swing.*;
import java.awt.*;
import java.time.LocalDate;

public class AttendeeForm extends JDialog {
    private JTextField idField, nameField, dobField, contactField;
    private JButton saveBtn, cancelBtn;
    private Attendee attendee;
    private App app;

    public AttendeeForm(App app, Attendee attendee) {
        super(app, "Attendee Form", true);
        this.app = app;
        this.attendee = attendee;

        setLayout(new GridLayout(5, 2, 10, 10));
        setSize(400, 250);
        setLocationRelativeTo(app);

        add(new JLabel("ID:"));
        idField = new JTextField();
        add(idField);

        add(new JLabel("Full Name:"));
        nameField = new JTextField();
        add(nameField);

        add(new JLabel("DOB (yyyy-mm-dd):"));
        dobField = new JTextField();
        add(dobField);

        add(new JLabel("Contact Info:"));
        contactField = new JTextField();
        add(contactField);

        saveBtn = new JButton("Save");
        cancelBtn = new JButton("Cancel");
        add(saveBtn);
        add(cancelBtn);

        if (attendee != null) {
            idField.setText(attendee.getId());
            idField.setEditable(false);
            nameField.setText(attendee.getFullName());
            dobField.setText(attendee.getDob().toString());
            contactField.setText(attendee.getContactInfo());
        }

        saveBtn.addActionListener(e -> saveAttendee());
        cancelBtn.addActionListener(e -> dispose());
    }

    private void saveAttendee() {
        String id = idField.getText().trim();
        String name = nameField.getText().trim();
        String dob = dobField.getText().trim();
        String contact = contactField.getText().trim();

        try {
            if (attendee == null) {
                Attendee newAttendee = new Attendee(id, name, LocalDate.parse(dob), contact);
                app.getAttendees().add(newAttendee);
            } else {
                attendee.setFullName(name);
                attendee.setDob(LocalDate.parse(dob));
                attendee.setContactInfo(contact);
            }
            dispose();
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
        }
    }
}
