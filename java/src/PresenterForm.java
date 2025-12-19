import javax.swing.*;
import java.awt.*;
import java.time.LocalDate;

public class PresenterForm extends JDialog {
    private JTextField idField, nameField, dobField, contactField, roleField;
    private JButton saveBtn, cancelBtn;
    private App app;
    private Presenter presenter;

    public PresenterForm(App app, Presenter presenter) {
        super(app, "Presenter Form", true);
        this.app = app;
        this.presenter = presenter;

        setLayout(new GridLayout(6, 2, 10, 10));
        setSize(400, 300);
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

        add(new JLabel("Role:"));
        roleField = new JTextField();
        add(roleField);

        saveBtn = new JButton("Save");
        cancelBtn = new JButton("Cancel");
        add(saveBtn);
        add(cancelBtn);

        if (presenter != null) {
            idField.setText(presenter.getId());
            idField.setEditable(false);
            nameField.setText(presenter.getFullName());
            dobField.setText(presenter.getDob().toString());
            contactField.setText(presenter.getContactInfo());
            roleField.setText(presenter.getRole());
        }

        saveBtn.addActionListener(e -> savePresenter());
        cancelBtn.addActionListener(e -> dispose());
    }

    private void savePresenter() {
        try {
            String id = idField.getText().trim();
            String name = nameField.getText().trim();
            String dob = dobField.getText().trim();
            String contact = contactField.getText().trim();
            String role = roleField.getText().trim();

            if (presenter == null) {
                Presenter p = new Presenter(id, name, LocalDate.parse(dob), contact, role);
                app.getPresenters().add(p);
            } else {
                presenter.setFullName(name);
                presenter.setDob(LocalDate.parse(dob));
                presenter.setContactInfo(contact);
                presenter.setRole(role);
            }
            dispose();
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
        }
    }
}
