public class Ticket {
    private String ticketId;
    private String ticketType;
    private double price;
    private String paymentStatus;
    private String attendeeId;
    private String eventId;

    public Ticket(String ticketId, String ticketType, double price, String paymentStatus, String attendeeId, String eventId) {
        this.ticketId = ticketId;
        this.ticketType = ticketType;
        this.price = price;
        this.paymentStatus = paymentStatus;
        this.attendeeId = attendeeId;
        this.eventId = eventId;
    }

    // Getters
    public String getTicketId() { return ticketId; }
    public String getTicketType() { return ticketType; }
    public double getPrice() { return price; }
    public String getPaymentStatus() { return paymentStatus; }
    public String getAttendeeId() { return attendeeId; }
    public String getEventId() { return eventId; }

    // Setters
    public void setTicketType(String ticketType) { this.ticketType = ticketType; }
    public void setPrice(double price) { this.price = price; }
    public void setPaymentStatus(String paymentStatus) { this.paymentStatus = paymentStatus; }
    public void setAttendeeId(String attendeeId) { this.attendeeId = attendeeId; }
    public void setEventId(String eventId) { this.eventId = eventId; }

    @Override
    public String toString() {
        return ticketId + "," + ticketType + "," + price + "," + paymentStatus + "," + attendeeId + "," + eventId;
    }
}
