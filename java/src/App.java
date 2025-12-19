import javax.swing.*;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableRowSorter;
import java.awt.*;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;

public class App extends JFrame {

    private List<Attendee> attendees;
    private List<Presenter> presenters;
    private List<Event> events;
    private List<Session> sessions;
    private List<Ticket> tickets;
    private JTabbedPane tabbedPane;

    public App() {
        setTitle("Event Management System");
        setSize(1100, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        attendees = new ArrayList<>();
        presenters = new ArrayList<>();
        events = new ArrayList<>();
        sessions = new ArrayList<>();
        tickets = new ArrayList<>();

        seedData();

        tabbedPane = new JTabbedPane();
        tabbedPane.add("Attendees", createAttendeePanel());
        tabbedPane.add("Presenters", createPresenterPanel());
        tabbedPane.add("Events", createEventPanel());
        tabbedPane.add("Sessions", createSessionPanel());
        tabbedPane.add("Tickets", createTicketPanel());

        add(tabbedPane);
        setVisible(true);
    }

    private void seedData() {
        attendees.add(new Attendee("A001", "John Doe", LocalDate.of(1980,1,15), "john@rmit.edu.vn"));
        attendees.add(new Attendee("A002", "Linh Tran", LocalDate.of(1992,5,20), "linh@rmit.edu.vn"));
        attendees.add(new Attendee("A003", "Sarah Kim", LocalDate.of(1988,9,3), "sarah@rmit.edu.vn"));
        attendees.add(new Attendee("A004", "David Wong", LocalDate.of(1975,12,12), "david@rmit.edu.vn"));
        attendees.add(new Attendee("A005", "Emma Watson", LocalDate.of(1990,4,1), "emma@rmit.edu.vn"));
        attendees.add(new Attendee("A006", "Hiro Tanaka", LocalDate.of(1985,7,7), "hiro@rmit.edu.vn"));
        attendees.add(new Attendee("A007", "Maria Lopez", LocalDate.of(1993,3,14), "maria@rmit.edu.vn"));
        attendees.add(new Attendee("A008", "Tom Hardy", LocalDate.of(1982,8,25), "tom@rmit.edu.vn"));
        attendees.add(new Attendee("A009", "Julia Becker", LocalDate.of(1979,11,2), "julia@rmit.edu.vn"));
        attendees.add(new Attendee("A010", "Chen Wei", LocalDate.of(1991,6,30), "chen@rmit.edu.vn"));
        attendees.add(new Attendee("A011", "Adam Smith", LocalDate.of(1987,2,18), "asmith@rmit.edu.vn"));
        attendees.add(new Attendee("A012", "Tuan Anh", LocalDate.of(1995,10,10), "tuananh@rmit.edu.vn"));
        attendees.add(new Attendee("A013", "Grace Lee", LocalDate.of(1994,12,5), "grace@rmit.edu.vn"));
        attendees.add(new Attendee("A014", "Carlos Diaz", LocalDate.of(1986,1,28), "carlos@rmit.edu.vn"));
        attendees.add(new Attendee("A015", "Anna Petrova", LocalDate.of(1989,9,19), "anna@rmit.edu.vn"));

        presenters.add(new Presenter("P001", "Dr. Alice Brown", LocalDate.of(1970,3,2), "alice@rmit.edu.vn", "AI Research"));
        presenters.add(new Presenter("P002", "Prof. Mark Liu", LocalDate.of(1968,6,6), "mark@rmit.edu.vn", "Cybersecurity"));
        presenters.add(new Presenter("P003", "Dr. Jane Foster", LocalDate.of(1975,8,18), "jane@rmit.edu.vn", "Cloud Computing"));
        presenters.add(new Presenter("P004", "Dr. Lee Min", LocalDate.of(1980,11,11), "min@rmit.edu.vn", "Blockchain"));
        presenters.add(new Presenter("P005", "Prof. Huy Nguyen", LocalDate.of(1978,2,22), "huy@rmit.edu.vn", "Data Science"));
        presenters.add(new Presenter("P006", "Dr. Susan Park", LocalDate.of(1982,4,4), "susan@rmit.edu.vn", "NLP"));
        presenters.add(new Presenter("P007", "Dr. Robert King", LocalDate.of(1969,9,9), "robert@rmit.edu.vn", "Robotics"));
        presenters.add(new Presenter("P008", "Prof. Minh Pham", LocalDate.of(1977,7,7), "minhp@rmit.edu.vn", "Human-Computer Interaction"));

        events.add(new Event("E001", "Tech Summit 2025", "Conference", LocalDate.of(2025,2,10), "Hanoi", 8));
        events.add(new Event("E002", "AI Expo 2025", "Expo", LocalDate.of(2025,3,20), "Ho Chi Minh City", 6));
        events.add(new Event("E003", "CyberSec Forum", "Forum", LocalDate.of(2025,4,12), "Da Nang", 4));
        events.add(new Event("E004", "Cloud Connect", "Workshop", LocalDate.of(2025,5,5), "Hanoi", 5));
        events.add(new Event("E005", "Blockchain World", "Seminar", LocalDate.of(2025,6,15), "HCMC", 3));
        events.add(new Event("E006", "DataFest", "Conference", LocalDate.of(2025,7,8), "Hue", 7));

        sessions.add(new Session("S001", "E001", "AI Basics", "Introduction to AI", LocalDateTime.of(2025,2,10,9,0), 90, "Room A", 50));
        sessions.add(new Session("S002", "E001", "Deep Learning", "Neural nets overview", LocalDateTime.of(2025,2,10,11,0), 90, "Room A", 50));
        sessions.add(new Session("S003", "E003", "Cyber Threats", "Security landscape", LocalDateTime.of(2025,4,12,10,0), 60, "Room B", 40));
        sessions.add(new Session("S004", "E004", "Cloud Architecture", "Design patterns", LocalDateTime.of(2025,5,5,9,30), 90, "Room C", 60));
        sessions.add(new Session("S005", "E005", "Blockchain 101", "Basics", LocalDateTime.of(2025,6,15,14,0), 60, "Room D", 45));
        sessions.add(new Session("S006", "E002", "NLP Intro", "Language models", LocalDateTime.of(2025,3,20,10,0), 75, "Room E", 50));
        sessions.add(new Session("S007", "E006", "Robotics Trends", "Robotics", LocalDateTime.of(2025,7,8,9,0), 60, "Room F", 30));
        sessions.add(new Session("S008", "E006", "Data Visualization", "Viz techniques", LocalDateTime.of(2025,7,8,11,0), 60, "Room F", 30));
        sessions.add(new Session("S009", "E001", "HCI Workshop", "Designing UX", LocalDateTime.of(2025,2,10,14,0), 120, "Room G", 25));
        sessions.add(new Session("S010", "E004", "Cloud Security", "Securing cloud", LocalDateTime.of(2025,5,5,13,30), 75, "Room C", 40));

        tickets.add(new Ticket("T001", "General", 50.0, "Paid", "A001", "E001"));
        tickets.add(new Ticket("T002", "VIP", 150.0, "Paid", "A002", "E001"));
        tickets.add(new Ticket("T003", "General", 50.0, "Pending", "A003", "E002"));
        tickets.add(new Ticket("T004", "Premium", 100.0, "Paid", "A004", "E003"));
        tickets.add(new Ticket("T005", "General", 50.0, "Paid", "A005", "E002"));
        tickets.add(new Ticket("T006", "General", 50.0, "Paid", "A006", "E004"));
        tickets.add(new Ticket("T007", "VIP", 150.0, "Pending", "A007", "E005"));
        tickets.add(new Ticket("T008", "General", 50.0, "Paid", "A008", "E006"));
        tickets.add(new Ticket("T009", "General", 50.0, "Paid", "A009", "E001"));
        tickets.add(new Ticket("T010", "Premium", 100.0, "Paid", "A010", "E003"));
        tickets.add(new Ticket("T011", "General", 50.0, "Paid", "A011", "E002"));
        tickets.add(new Ticket("T012", "VIP", 150.0, "Paid", "A012", "E004"));
        tickets.add(new Ticket("T013", "General", 50.0, "Pending", "A013", "E005"));
        tickets.add(new Ticket("T014", "General", 50.0, "Paid", "A014", "E006"));
        tickets.add(new Ticket("T015", "General", 50.0, "Paid", "A015", "E001"));
    }

    public List<Attendee> getAttendees() { return attendees; }
    public List<Presenter> getPresenters() { return presenters; }
    public List<Event> getEvents() { return events; }
    public List<Session> getSessions() { return sessions; }
    public List<Ticket> getTickets() { return tickets; }

    private void addSearchFieldAndSorter(DefaultTableModel model, JTable table, JPanel panel) {
        TableRowSorter<DefaultTableModel> sorter = new TableRowSorter<>(model);
        table.setRowSorter(sorter);

        JPanel topPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JLabel lbl = new JLabel("Search: ");
        JTextField searchField = new JTextField(25);

        searchField.getDocument().addDocumentListener(new DocumentListener() {
            private void filter() {
                String text = searchField.getText().trim();
                if (text.length() == 0) {
                    sorter.setRowFilter(null);
                } else {
                    try {
                        sorter.setRowFilter(RowFilter.regexFilter("(?i)" + text));
                    } catch (java.util.regex.PatternSyntaxException ex) {
                        sorter.setRowFilter(RowFilter.regexFilter("(?i)" + java.util.regex.Pattern.quote(text)));
                    }
                }
            }
            @Override public void insertUpdate(DocumentEvent e) { filter(); }
            @Override public void removeUpdate(DocumentEvent e) { filter(); }
            @Override public void changedUpdate(DocumentEvent e) { filter(); }
        });

        topPanel.add(lbl);
        topPanel.add(searchField);
        panel.add(topPanel, BorderLayout.NORTH);
    }

    private void deleteSelectedRow(JTable table, DefaultTableModel model, Runnable refreshCallback, Consumer<String> onDelete) {
        int viewRow = table.getSelectedRow();
        if (viewRow < 0) {
            JOptionPane.showMessageDialog(this, "Select a row to delete!");
            return;
        }
        int modelRow = table.convertRowIndexToModel(viewRow);
        String id = String.valueOf(model.getValueAt(modelRow, 0));

        int confirm = JOptionPane.showConfirmDialog(this, "Are you sure you want to delete ID: " + id + " ?", "Confirm Delete", JOptionPane.YES_NO_OPTION);
        if (confirm != JOptionPane.YES_OPTION) return;

        try {
            onDelete.accept(id);
            refreshCallback.run();
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Delete failed: " + ex.getMessage());
            ex.printStackTrace();
        }
    }

    private JPanel createAttendeePanel() {
        JPanel panel = new JPanel(new BorderLayout());
        String[] columns = {"ID", "Name", "DOB", "Contact", "Sessions", "Tickets"};
        DefaultTableModel model = new DefaultTableModel(columns, 0) {
            @Override public boolean isCellEditable(int row, int column) { return false; }
        };
        JTable table = new JTable(model);
        refreshAttendeeTable(model);

        addSearchFieldAndSorter(model, table, panel);

        JButton addBtn = new JButton("Add Attendee");
        JButton viewBtn = new JButton("View/Edit Attendee");
        JButton registerBtn = new JButton("Register to Session");
        JButton deleteBtn = new JButton("Delete Attendee");

        addBtn.addActionListener(e -> {
            AttendeeForm form = new AttendeeForm(this, null);
            form.setVisible(true);
            refreshAttendeeTable(model);
        });

        viewBtn.addActionListener(e -> {
            int row = table.getSelectedRow();
            if (row >= 0) {
                int modelRow = table.convertRowIndexToModel(row);
                String id = (String) model.getValueAt(modelRow, 0);
                Attendee a = attendees.stream().filter(att -> att.getId().equals(id)).findFirst().orElse(null);
                if (a != null) {
                    AttendeeForm form = new AttendeeForm(this, a);
                    form.setVisible(true);
                    refreshAttendeeTable(model);
                }
            } else JOptionPane.showMessageDialog(this, "Select an attendee!");
        });

        registerBtn.addActionListener(e -> {
            int row = table.getSelectedRow();
            if (row >= 0) {
                int modelRow = table.convertRowIndexToModel(row);
                String aid = (String) model.getValueAt(modelRow, 0);
                Attendee a = attendees.stream().filter(att -> att.getId().equals(aid)).findFirst().orElse(null);

                Object[] sessionIds = sessions.stream().map(Session::getSessionId).toArray();
                String sid = (String) JOptionPane.showInputDialog(this, "Select Session", "Register", JOptionPane.PLAIN_MESSAGE, null, sessionIds, null);

                if (a != null && sid != null) {
                    Session s = sessions.stream().filter(sess -> sess.getSessionId().equals(sid)).findFirst().orElse(null);
                    if (s != null) {
                        if (s.addAttendee(a.getId())) {
                            a.registerSession(s.getSessionId());
                            JOptionPane.showMessageDialog(this, "Registered successfully!");
                            refreshAttendeeTable(model);
                        } else {
                            JOptionPane.showMessageDialog(this, "Session full!");
                        }
                    }
                }
            } else JOptionPane.showMessageDialog(this, "Select an attendee!");
        });

        deleteBtn.addActionListener(e -> {
            deleteSelectedRow(table, model,
                    () -> refreshAttendeeTable(model),
                    id -> {
                        attendees.removeIf(a -> a.getId().equals(id));
                        for (Session s : sessions) {
                            s.getAttendeeIds().removeIf(aid -> aid.equals(id));
                        }
                    });
        });

        JPanel btnPanel = new JPanel();
        btnPanel.add(addBtn);
        btnPanel.add(viewBtn);
        btnPanel.add(registerBtn);
        btnPanel.add(deleteBtn);

        panel.add(new JScrollPane(table), BorderLayout.CENTER);
        panel.add(btnPanel, BorderLayout.SOUTH);
        return panel;
    }

    private void refreshAttendeeTable(DefaultTableModel model) {
        model.setRowCount(0);
        DateTimeFormatter dateFmt = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        for (Attendee a : attendees) {
            String dobStr = "";
            try { dobStr = (a.getDob() != null) ? a.getDob().format(dateFmt) : ""; } catch (Exception ex) { dobStr = String.valueOf(a.getDob()); }
            String contact = "";
            try { contact = a.getContactInfo(); } catch (Exception ex) { contact = ""; }
            String regs = "";
            try { regs = String.join(";", a.getRegisteredSessions()); } catch (Exception ex) { regs = ""; }
            String tks = "";
            try { tks = String.join(";", a.getTickets()); } catch (Exception ex) { tks = ""; }

            model.addRow(new Object[]{
                    a.getId(), a.getFullName(), dobStr, contact, regs, tks
            });
        }
    }

    private JPanel createPresenterPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        String[] columns = {"ID", "Name", "DOB", "Contact", "Role", "Sessions"};
        DefaultTableModel model = new DefaultTableModel(columns, 0) {
            @Override public boolean isCellEditable(int row, int column) { return false; }
        };
        JTable table = new JTable(model);
        refreshPresenterTable(model);

        addSearchFieldAndSorter(model, table, panel);

        JButton addBtn = new JButton("Add Presenter");
        JButton viewBtn = new JButton("View/Edit Presenter");
        JButton deleteBtn = new JButton("Delete Presenter");

        addBtn.addActionListener(e -> {
            PresenterForm form = new PresenterForm(this, null);
            form.setVisible(true);
            refreshPresenterTable(model);
        });

        viewBtn.addActionListener(e -> {
            int row = table.getSelectedRow();
            if (row >= 0) {
                int modelRow = table.convertRowIndexToModel(row);
                String id = (String) model.getValueAt(modelRow, 0);
                Presenter p = presenters.stream().filter(pr -> pr.getId().equals(id)).findFirst().orElse(null);
                if (p != null) {
                    PresenterForm form = new PresenterForm(this, p);
                    form.setVisible(true);
                    refreshPresenterTable(model);
                }
            } else JOptionPane.showMessageDialog(this, "Select a presenter!");
        });

        deleteBtn.addActionListener(e -> {
            deleteSelectedRow(table, model,
                    () -> refreshPresenterTable(model),
                    id -> {
                        presenters.removeIf(p -> p.getId().equals(id));
                        for (Session s : sessions) {
                            s.getPresenterIds().removeIf(pid -> pid.equals(id));
                        }
                    });
        });

        JPanel btnPanel = new JPanel();
        btnPanel.add(addBtn);
        btnPanel.add(viewBtn);
        btnPanel.add(deleteBtn);

        panel.add(new JScrollPane(table), BorderLayout.CENTER);
        panel.add(btnPanel, BorderLayout.SOUTH);
        return panel;
    }

    private void refreshPresenterTable(DefaultTableModel model) {
        model.setRowCount(0);
        DateTimeFormatter dateFmt = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        for (Presenter p : presenters) {
            String dobStr = "";
            try { dobStr = (p.getDob() != null) ? p.getDob().format(dateFmt) : ""; } catch (Exception ex) { dobStr = String.valueOf(p.getDob()); }
            String contact = "";
            try { contact = p.getContactInfo(); } catch (Exception ex) { contact = ""; }
            String role = "";
            try { role = p.getRole(); } catch (Exception ex) { role = ""; }
            String sess = "";
            try { sess = String.join(";", p.getSessionIds()); } catch (Exception ex) { sess = ""; }

            model.addRow(new Object[]{
                    p.getId(), p.getFullName(), dobStr, contact, role, sess
            });
        }
    }

    private JPanel createEventPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        String[] columns = {"ID", "Name", "Type", "Date", "Location", "Duration", "Sessions"};
        DefaultTableModel model = new DefaultTableModel(columns, 0) {
            @Override public boolean isCellEditable(int row, int column) { return false; }
        };
        JTable table = new JTable(model);
        refreshEventTable(model);

        addSearchFieldAndSorter(model, table, panel);

        JButton addBtn = new JButton("Add Event");
        JButton viewBtn = new JButton("View/Edit Event");
        JButton deleteBtn = new JButton("Delete Event");

        addBtn.addActionListener(e -> {
            EventForm form = new EventForm(this, null);
            form.setVisible(true);
            refreshEventTable(model);
        });

        viewBtn.addActionListener(e -> {
            int row = table.getSelectedRow();
            if (row >= 0) {
                int modelRow = table.convertRowIndexToModel(row);
                String id = (String) model.getValueAt(modelRow, 0);
                Event selectedEvent = events.stream().filter(ev -> ev.getEventId().equals(id)).findFirst().orElse(null);
                if (selectedEvent != null) {
                    EventForm form = new EventForm(this, selectedEvent);
                    form.setVisible(true);
                    refreshEventTable(model);
                }
            } else JOptionPane.showMessageDialog(this, "Select an event!");
        });

        deleteBtn.addActionListener(e -> {
            deleteSelectedRow(table, model,
                    () -> refreshEventTable(model),
                    id -> {
                        events.removeIf(ev -> ev.getEventId().equals(id));
                        sessions.removeIf(s -> s.getEventId().equals(id));
                        tickets.removeIf(t -> t.getEventId().equals(id));
                    });
        });

        JPanel btnPanel = new JPanel();
        btnPanel.add(addBtn);
        btnPanel.add(viewBtn);
        btnPanel.add(deleteBtn);

        panel.add(new JScrollPane(table), BorderLayout.CENTER);
        panel.add(btnPanel, BorderLayout.SOUTH);
        return panel;
    }

    private void refreshEventTable(DefaultTableModel model) {
        model.setRowCount(0);
        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        for (Event e : events) {
            String dateStr = "";
            try { dateStr = e.getDate().format(fmt); } catch (Exception ex) { dateStr = String.valueOf(e.getDate()); }
            String sess = "";
            try { sess = String.join(";", e.getSessionIds()); } catch (Exception ex) { sess = ""; }
            String type = "";
            try { type = e.getType(); } catch (Exception ex) { type = ""; }
            String loc = "";
            try { loc = e.getLocation(); } catch (Exception ex) { loc = ""; }
            String dur = "";
            try { dur = String.valueOf(e.getDurationHours()); } catch (Exception ex) { dur = ""; }

            model.addRow(new Object[]{
                    e.getEventId(), e.getName(), type, dateStr, loc, dur, sess
            });
        }
    }

    private JPanel createSessionPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        String[] columns = {"ID", "Event ID", "Title", "Description", "DateTime", "Duration",
                "Venue", "Capacity", "Presenters", "Attendees"};
        DefaultTableModel model = new DefaultTableModel(columns, 0) {
            @Override public boolean isCellEditable(int row, int column) { return false; }
        };
        JTable table = new JTable(model);
        refreshSessionTable(model);

        addSearchFieldAndSorter(model, table, panel);

        JButton addBtn = new JButton("Add Session");
        JButton viewBtn = new JButton("View/Edit Session");
        JButton assignPresenterBtn = new JButton("Assign Presenter");
        JButton assignAttendeeBtn = new JButton("Assign Attendee");
        JButton deleteBtn = new JButton("Delete Session");

        addBtn.addActionListener(e -> {
            SessionForm form = new SessionForm(this, null);
            form.setVisible(true);
            refreshSessionTable(model);
        });

        viewBtn.addActionListener(e -> {
            int row = table.getSelectedRow();
            if (row >= 0) {
                int modelRow = table.convertRowIndexToModel(row);
                String id = (String) model.getValueAt(modelRow, 0);
                Session s = sessions.stream().filter(sess -> sess.getSessionId().equals(id)).findFirst().orElse(null);
                if (s != null) {
                    SessionForm form = new SessionForm(this, s);
                    form.setVisible(true);
                    refreshSessionTable(model);
                }
            } else JOptionPane.showMessageDialog(this, "Select a session!");
        });

        assignPresenterBtn.addActionListener(e -> {
            int row = table.getSelectedRow();
            if (row >= 0) {
                int modelRow = table.convertRowIndexToModel(row);
                String sid = (String) model.getValueAt(modelRow, 0);
                Session s = sessions.stream().filter(sess -> sess.getSessionId().equals(sid)).findFirst().orElse(null);
                if (s != null) {
                    Object[] presenterIds = presenters.stream().map(Presenter::getId).toArray();
                    String pid = (String) JOptionPane.showInputDialog(this, "Select Presenter", "Assign", JOptionPane.PLAIN_MESSAGE, null, presenterIds, null);
                    if (pid != null) {
                        s.addPresenter(pid);
                        Presenter p = presenters.stream().filter(pr -> pr.getId().equals(pid)).findFirst().orElse(null);
                        if (p != null) p.assignSession(s.getSessionId());
                        refreshSessionTable(model);
                    }
                }
            } else JOptionPane.showMessageDialog(this, "Select a session!");
        });

        assignAttendeeBtn.addActionListener(e -> {
            int row = table.getSelectedRow();
            if (row >= 0) {
                int modelRow = table.convertRowIndexToModel(row);
                String sid = (String) model.getValueAt(modelRow, 0);
                Session s = sessions.stream().filter(sess -> sess.getSessionId().equals(sid)).findFirst().orElse(null);
                if (s != null) {
                    Object[] attendeeIds = attendees.stream().map(Attendee::getId).toArray();
                    String aid = (String) JOptionPane.showInputDialog(this, "Select Attendee", "Assign", JOptionPane.PLAIN_MESSAGE, null, attendeeIds, null);
                    if (aid != null) {
                        if (s.addAttendee(aid)) {
                            Attendee a = attendees.stream().filter(at -> at.getId().equals(aid)).findFirst().orElse(null);
                            if (a != null) a.registerSession(s.getSessionId());
                            refreshSessionTable(model);
                        } else {
                            JOptionPane.showMessageDialog(this, "Session full!");
                        }
                    }
                }
            } else JOptionPane.showMessageDialog(this, "Select a session!");
        });

        deleteBtn.addActionListener(e -> {
            deleteSelectedRow(table, model,
                    () -> refreshSessionTable(model),
                    id -> {
                        sessions.removeIf(s -> s.getSessionId().equals(id));
                        for (Presenter p : presenters) p.getSessionIds().removeIf(sid -> sid.equals(id));
                        for (Attendee a : attendees) a.getRegisteredSessions().removeIf(sid -> sid.equals(id));
                        tickets.removeIf(t -> t.getEventId().equals(id));
                    });
        });

        JPanel btnPanel = new JPanel();
        btnPanel.add(addBtn);
        btnPanel.add(viewBtn);
        btnPanel.add(assignPresenterBtn);
        btnPanel.add(assignAttendeeBtn);
        btnPanel.add(deleteBtn);

        panel.add(new JScrollPane(table), BorderLayout.CENTER);
        panel.add(btnPanel, BorderLayout.SOUTH);
        return panel;
    }

    private void refreshSessionTable(DefaultTableModel model) {
        model.setRowCount(0);
        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
        for (Session s : sessions) {
            String sched = "";
            try { sched = s.getScheduled().format(fmt); } catch (Exception ex) { sched = String.valueOf(s.getScheduled()); }
            String presentersStr = "";
            try { presentersStr = String.join(";", s.getPresenterIds()); } catch (Exception ex) { presentersStr = ""; }
            String attendeesStr = "";
            try { attendeesStr = String.join(";", s.getAttendeeIds()); } catch (Exception ex) { attendeesStr = ""; }

            model.addRow(new Object[]{
                    s.getSessionId(), s.getEventId(), s.getTitle(), s.getDescription(),
                    sched, s.getDurationMinutes(), s.getVenue(), s.getCapacity(),
                    presentersStr, attendeesStr
            });
        }
    }

    private JPanel createTicketPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        String[] columns = {"ID", "Type", "Price", "Payment", "Attendee", "Event"};
        DefaultTableModel model = new DefaultTableModel(columns, 0) {
            @Override public boolean isCellEditable(int row, int column) { return false; }
        };
        JTable table = new JTable(model);
        refreshTicketTable(model);

        addSearchFieldAndSorter(model, table, panel);

        JButton addBtn = new JButton("Add Ticket");
        JButton viewBtn = new JButton("View/Edit Ticket");
        JButton deleteBtn = new JButton("Delete Ticket");

        addBtn.addActionListener(e -> {
            TicketForm form = new TicketForm(this, null);
            form.setVisible(true);
            refreshTicketTable(model);
        });

        viewBtn.addActionListener(e -> {
            int row = table.getSelectedRow();
            if (row >= 0) {
                int modelRow = table.convertRowIndexToModel(row);
                String tid = (String) model.getValueAt(modelRow, 0);
                Ticket t = tickets.stream().filter(tc -> tc.getTicketId().equals(tid)).findFirst().orElse(null);
                if (t != null) {
                    TicketForm form = new TicketForm(this, t);
                    form.setVisible(true);
                    refreshTicketTable(model);
                }
            } else JOptionPane.showMessageDialog(this, "Select a ticket!");
        });

        deleteBtn.addActionListener(e -> {
            deleteSelectedRow(table, model,
                    () -> refreshTicketTable(model),
                    id -> {
                        tickets.removeIf(t -> t.getTicketId().equals(id));
                        for (Attendee a : attendees) a.getTickets().removeIf(tid -> tid.equals(id));
                    });
        });

        JPanel btnPanel = new JPanel();
        btnPanel.add(addBtn);
        btnPanel.add(viewBtn);
        btnPanel.add(deleteBtn);

        panel.add(new JScrollPane(table), BorderLayout.CENTER);
        panel.add(btnPanel, BorderLayout.SOUTH);
        return panel;
    }

    private void refreshTicketTable(DefaultTableModel model) {
        model.setRowCount(0);
        for (Ticket t : tickets) {
            model.addRow(new Object[]{
                    t.getTicketId(), t.getTicketType(), t.getPrice(), t.getPaymentStatus(),
                    t.getAttendeeId(), t.getEventId()
            });
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(App::new);
    }
}
