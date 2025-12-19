import javax.swing.*;
import java.awt.*;

public class TicketForm extends JDialog {
    private JTextField idField, typeField, priceField, paymentField, attendeeIdField, eventIdField;
    private JButton saveBtn, cancelBtn;
    private App app;
    private Ticket ticket;

    public TicketForm(App app, Ticket ticket) {
        super(app, "Ticket Form", true);
        this.app = app;
        this.ticket = ticket;

        setLayout(new GridLayout(7, 2, 10, 10));
        setSize(400, 350);
        setLocationRelativeTo(app);

        add(new JLabel("ID:")); idField = new JTextField(); add(idField);
        add(new JLabel("Type:")); typeField = new JTextField(); add(typeField);
        add(new JLabel("Price:")); priceField = new JTextField(); add(priceField);
        add(new JLabel("Payment Status:")); paymentField = new JTextField(); add(paymentField);
        add(new JLabel("Attendee ID:")); attendeeIdField = new JTextField(); add(attendeeIdField);
        add(new JLabel("Event ID:")); eventIdField = new JTextField(); add(eventIdField);

        saveBtn = new JButton("Save"); cancelBtn = new JButton("Cancel"); add(saveBtn); add(cancelBtn);

        if (ticket != null) {
            idField.setText(ticket.getTicketId()); idField.setEditable(false);
            typeField.setText(ticket.getTicketType());
            priceField.setText(String.valueOf(ticket.getPrice()));
            paymentField.setText(ticket.getPaymentStatus());
            attendeeIdField.setText(ticket.getAttendeeId());
            eventIdField.setText(ticket.getEventId());
        }

        saveBtn.addActionListener(e -> saveTicket());
        cancelBtn.addActionListener(e -> dispose());
    }

    private void saveTicket() {
        try {
            String id = idField.getText().trim();
            String type = typeField.getText().trim();
            double price = Double.parseDouble(priceField.getText().trim());
            String payment = paymentField.getText().trim();
            String attendeeId = attendeeIdField.getText().trim();
            String eventId = eventIdField.getText().trim();

            if (ticket == null) {
                Ticket t = new Ticket(id, type, price, payment, attendeeId, eventId);
                app.getTickets().add(t);
            } else {
                ticket.setTicketType(type);
                ticket.setPrice(price);
                ticket.setPaymentStatus(payment);
                ticket.setAttendeeId(attendeeId);
                ticket.setEventId(eventId);
            }
            dispose();
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
        }
    }
}
