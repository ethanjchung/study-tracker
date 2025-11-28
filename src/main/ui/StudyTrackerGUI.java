package ui;

import model.StudyTracker;
import model.User;
import model.EventLog;
import model.StudySession;
import persistence.JsonReader;
import persistence.JsonWriter;
import model.Event;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.time.Duration;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Comparator;


// GUI version of the StudyTracker application.
public class StudyTrackerGUI {

    private static final String JSON_STORE = "./data/studytracker.json";
    private static final Color BG_COLOR = new Color(177, 156, 217);

    private StudyTracker tracker;
    private JsonWriter jsonWriter;
    private JsonReader jsonReader;

    private JFrame frame;
    private JList<String> userList;
    private DefaultListModel<String> userListModel;

    private JTable sessionTable;
    private DefaultTableModel sessionTableModel;

    //creates and displays GUI
    public StudyTrackerGUI() {
        tracker = new StudyTracker();
        jsonWriter = new JsonWriter(JSON_STORE);
        jsonReader = new JsonReader(JSON_STORE);

        setupFrame();
        buildUi();
        //loadTracker(); // loads tracker from previous session (can comment out)
        refreshUserList();
        refreshSessionsForSelectedUser();
        showSpashScreen();

        frame.setVisible(true);
    }

    // FRAMES + LAYOUT  ----------------------------------------------------------

    // MODIFIES: this
    // EFFECTS: sets up main window frame
    private void setupFrame() {
        frame = new JFrame("Study Tracker");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(900, 600);
        frame.setLocationRelativeTo(null);
        frame.setLayout(new BorderLayout());

        ImageIcon icon = new ImageIcon("StudyTrackerLogo.png");
        frame.setIconImage(icon.getImage());
        frame.getContentPane().setBackground(new Color(177, 156, 217));

        frame.addWindowListener(new java.awt.event.WindowAdapter() {
            @Override
            public void windowClosing(java.awt.event.WindowEvent e) {
                printEventLog();
            }
        });
    }

    // MODIFIES: this
    // EFFECTS: builds and adds main UI panels to frame
    private void buildUi() {
        frame.add(createUserPanel(), BorderLayout.WEST);
        frame.add(createSessionPanel(), BorderLayout.CENTER);
        frame.add(createButtonPanel(), BorderLayout.SOUTH);
    }

    // EFFECTS: creates and returns the user list panel
    private JPanel createUserPanel() {
        userListModel = new DefaultListModel<>();
        userList = new JList<>(userListModel);
        userList.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        userList.addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                refreshSessionsForSelectedUser();
            }
        });

        JPanel panel = new JPanel(new BorderLayout());
        JLabel label = new JLabel("Users (userId)");
        
        panel.add(label, BorderLayout.NORTH);
        panel.add(new JScrollPane(userList), BorderLayout.CENTER);
        panel.setPreferredSize(new Dimension(200, 0));

        // color
        userList.setBackground(BG_COLOR);
        userList.setForeground(Color.BLACK);
        panel.setBackground(BG_COLOR); 
        label.setOpaque(true);
        label.setBackground(BG_COLOR);

        return panel;
    }

    // EFFECTS: creates and returns the study session panel
    private JPanel createSessionPanel() {
        String[] cols = { "Subject", "Date", "Start", "End", "Location", "Hours" };
        sessionTableModel = new DefaultTableModel(cols, 0);
        sessionTable = new JTable(sessionTableModel);
        sessionTable.setRowHeight(22);

        JPanel panel = new JPanel(new BorderLayout());
        JLabel label = new JLabel("Study Sessions");
        panel.add(label, BorderLayout.NORTH);
        panel.add(new JScrollPane(sessionTable), BorderLayout.CENTER);

        panel.setBackground(BG_COLOR); 
        label.setOpaque(true);
        label.setBackground(BG_COLOR);

        return panel;
    }

    // EFFECTS: creates and returns the bottom button panels and attaches all listeners
    private JPanel createButtonPanel() {
        JPanel panel = new JPanel();

        JButton addUserBtn = new JButton("Add User");
        JButton addSessBtn = new JButton("Add Session");
        JButton statsBtn = new JButton("Stats");
        JButton topSubjBtn = new JButton("Top Subject");
        JButton topLocBtn = new JButton("Top Location");
        JButton lbBtn = new JButton("Leaderboard");
        JButton saveBtn = new JButton("Save");
        JButton loadBtn = new JButton("Load");
        JButton quitBtn = new JButton("Quit");

        panel.add(addUserBtn); // adds button to panel
        panel.add(addSessBtn);
        panel.add(statsBtn);
        panel.add(topSubjBtn);
        panel.add(topLocBtn);
        panel.add(lbBtn);
        panel.add(saveBtn);
        panel.add(loadBtn);
        panel.add(quitBtn);

        addUserBtn.addActionListener(e -> handleAddUser()); //action listeners
        addSessBtn.addActionListener(e -> handleAddSession());
        statsBtn.addActionListener(e -> handleStats());
        topSubjBtn.addActionListener(e -> handleTopSubject());
        topLocBtn.addActionListener(e -> handleTopLocation());
        lbBtn.addActionListener(e -> handleLeaderboard());
        saveBtn.addActionListener(e -> saveTracker());
        loadBtn.addActionListener(e -> {
            loadTracker();
            refreshUserList();
            refreshSessionsForSelectedUser(); // loads Tracker and updates GUI
        });
        quitBtn.addActionListener(e -> {
            int res = JOptionPane.showConfirmDialog(
                    frame,
                    "Save before quitting?",
                    "Quit",
                    JOptionPane.YES_NO_CANCEL_OPTION
            );
            if (res == JOptionPane.CANCEL_OPTION) {
                return;
            }
            if (res == JOptionPane.YES_OPTION) {
                saveTracker();
            }
            printEventLog();

            frame.dispose();
        });

        panel.setBackground(BG_COLOR); 

        return panel;
    }

    // ALL BUTTONS  ----------------------------------------------------------

    // Add User (equivalent to au)
    // MODIFIES: this, tracker
    // EFFECTS: prompts user for new user info and adds user to tracker; 
    // does nothing if cancelled or duplicate
    private void handleAddUser() {
        String userId = JOptionPane.showInputDialog(frame, "Enter userId:");
        if (userId == null) {
            return;
        }
        userId = userId.trim();
        if (userId.isEmpty()) {
            return;
        }
        if (tracker.findUser(userId) != null) {
            JOptionPane.showMessageDialog(frame, "User already exists: " + userId);
            return;
        }

        String displayName = JOptionPane.showInputDialog(frame, "Enter display name:");
        if (displayName == null) {
            return;
        }
        displayName = displayName.trim();
        if (displayName.isEmpty()) {
            return;
        }

        User u = new User(userId, displayName, new ArrayList<>());
        tracker.addUser(u);
        refreshUserList();
    }

    // Add StudySession (equivalent to as)
    // EFFECTS: prompts for session details and adds a study session to the selected user;
    // shows error if invalid or no user selected
    private void handleAddSession() {
        String userId = userList.getSelectedValue();
        if (userId == null) {
            JOptionPane.showMessageDialog(frame, "Select a user first.");
            return;
        }
        User u = tracker.findUser(userId);

        String subject = JOptionPane.showInputDialog(frame, "Subject (e.g., Math 200):");
        if (subject == null || subject.trim().isEmpty()) {
            return;
        }

        String location = JOptionPane.showInputDialog(frame, "Location (e.g., UBC Library):");
        if (location == null || location.trim().isEmpty()) {
            return;
        }

        String dateStr = JOptionPane.showInputDialog(frame, "Date (YYYY-MM-DD):");
        String startStr = JOptionPane.showInputDialog(frame, "Start time (HH:MM, 24h):");
        String endStr = JOptionPane.showInputDialog(frame, "End time (HH:MM, 24h):");

        try {
            var date = java.time.LocalDate.parse(dateStr.trim());
            var startTime = java.time.LocalTime.parse(startStr.trim());
            var endTime = java.time.LocalTime.parse(endStr.trim());

            var start = java.time.LocalDateTime.of(date, startTime);
            var end = java.time.LocalDateTime.of(date, endTime);

            if (!end.isAfter(start)) {
                JOptionPane.showMessageDialog(frame, "End must be after start.");
                return;
            }

            StudySession s = new StudySession(subject.trim(), start, end, location.trim());
            u.addSession(s);

            long mins = Duration.between(start, end).toMinutes();
            JOptionPane.showMessageDialog(
                    frame,
                    String.format("Added session: %.2f hours\nNew total: %.2f hours",
                            mins / 60.0, u.getTotalHours())
            );
            refreshSessionsForSelectedUser();

        } catch (Exception e) {
            JOptionPane.showMessageDialog(frame, "Invalid date/time format.");
        }
    }

    // stats
    // EFFECTS: displays total and average study statistics for the selected user,
    // or shows error if none selected
    private void handleStats() {
        String userId = userList.getSelectedValue();
        if (userId == null) {
            JOptionPane.showMessageDialog(frame, "Select a user first.");
            return;
        }
        User u = tracker.findUser(userId);

        double totalHours = u.getTotalHours();
        double avgPerDay = computeAverageHoursPerDay(u);

        String msg = String.format(
                "Stats for %s (@%s)\nTotal hours: %.2f\nAverage hours/day: %.2f",
                u.getDisplayName(), u.getUserId(), totalHours, avgPerDay
        );
        JOptionPane.showMessageDialog(frame, msg);
    }

    // Top Subject (equivalent to topsubj)
    // EFFECTS: displays the most studied subject for the selected user,
    // or error if none selected
    private void handleTopSubject() {
        String userId = userList.getSelectedValue();
        if (userId == null) {
            JOptionPane.showMessageDialog(frame, "Select a user first.");
            return;
        }
        User u = tracker.findUser(userId);
        JOptionPane.showMessageDialog(frame, mostStudiedSubject(u));
    }

    // Top Location (equivalent to toploc)
    // EFFECTS: displays the most frequent study location for the selected user,
    // or error if none selected
    private void handleTopLocation() {
        String userId = userList.getSelectedValue();
        if (userId == null) {
            JOptionPane.showMessageDialog(frame, "Select a user first.");
            return;
        }
        User u = tracker.findUser(userId);
        JOptionPane.showMessageDialog(frame, mostFrequentLocation(u));
    }

    // leaderboard (equivalent to lb)
    // EFFECTS: displays a leaderboard of all users by total study hours
    private void handleLeaderboard() {
        ArrayList<User> users = new ArrayList<>(tracker.getUsers());
        if (users.isEmpty()) {
            JOptionPane.showMessageDialog(frame, "No users.");
            return;
        }
        users.sort(Comparator.comparingDouble(User::getTotalHours).reversed()); //reverses the order to largest to least

        StringBuilder sb = new StringBuilder("Leaderboard (by total hours):\n");
        int rank = 1;
        for (User u : users) {
            sb.append(String.format(
                    "%2d. %s (@%s) - %.2f h\n",
                    rank++, u.getDisplayName(), u.getUserId(), u.getTotalHours()
            ));
        }
        JOptionPane.showMessageDialog(frame, sb.toString());
    }

    // UPDATES  ----------------------------------------------------------

    // MODIFIES: this
    // EFFECTS: reloads the JList of userIds based on the current tracker data
    private void refreshUserList() {
        userListModel.clear();
        for (User u : tracker.getUsers()) {
            userListModel.addElement(u.getUserId());
        }
        if (!userListModel.isEmpty() && userList.getSelectedIndex() == -1) {
            userList.setSelectedIndex(0);
        }
    }

    // MODIFIES: this
    // EFFECTS: reloads the session table for the currently selected user
    private void refreshSessionsForSelectedUser() {
        sessionTableModel.setRowCount(0);
        String userId = userList.getSelectedValue();
        if (userId == null) {
            return;
        }
        User u = tracker.findUser(userId);
        if (u == null) {
            return;
        }

        for (StudySession s : u.getSessions()) {
            long mins = Duration.between(s.getStartTime(), s.getEndTime()).toMinutes();
            sessionTableModel.addRow(new Object[] {
                    s.getSubject(),
                    s.getStartTime().toLocalDate(),
                    s.getStartTime().toLocalTime(),
                    s.getEndTime().toLocalTime(),
                    s.getLocation(),
                    String.format("%.2f", mins / 60.0)
            });
        }
    }

    // PERSISTENCE CLASSES  ----------------------------------------------------------

    //EFFECTS: saves the tracker to file
    private void saveTracker() {
        try {
            jsonWriter.open();
            jsonWriter.write(tracker);
            jsonWriter.close();
            JOptionPane.showMessageDialog(frame,
                    "Saved " + tracker.getUsers().size() + " users to " + JSON_STORE);
        } catch (FileNotFoundException e) {
            JOptionPane.showMessageDialog(frame,
                    "Unable to write to file: " + JSON_STORE);
        }
    }

    //EFFECTS: loads the tracker to file
    private void loadTracker() {
        try {
            tracker = jsonReader.read();
        } catch (IOException e) {
            JOptionPane.showMessageDialog(frame,
                    "Unable to read from file: " + JSON_STORE);
        }
    }

    // HELPERS (copied from StudyTrackerApp) ----------------------------------------

    // EFFECTS: returns average hours per day over the calendar span [minDate..maxDate] of the user's sessions
    private double computeAverageHoursPerDay(User u) {
        ArrayList<StudySession> sessions = (ArrayList<StudySession>) u.getSessions();
        if (sessions.isEmpty()) {
            return 0.0;
        }

        LocalDate minD = null;
        LocalDate maxD = null;
        long totalMinutes = 0;
        for (StudySession s : sessions) {
            LocalDate d = s.getStartTime().toLocalDate();
            if (minD == null || d.isBefore(minD)) {
                minD = d;
            }
            if (maxD == null || d.isAfter(maxD)) {
                maxD = d;
            }
            totalMinutes += Duration.between(s.getStartTime(), s.getEndTime()).toMinutes();
        }
        long days = (maxD.toEpochDay() - minD.toEpochDay()) + 1;
        if (days <= 0) {
            return 0.0;
        }
        return (totalMinutes / 60.0) / days;
    }

    // EFFECTS: returns a message about most studied subject of user
    private String mostStudiedSubject(User u) {
        ArrayList<StudySession> sessions = (ArrayList<StudySession>) u.getSessions();
        if (sessions.isEmpty()) {
            return "No sessions found.";
        }

        ArrayList<String> subjects = new ArrayList<>();
        ArrayList<Integer> minutesList = new ArrayList<>();

        for (StudySession s : sessions) {
            String subject = s.getSubject();
            if (subject == null || subject.isEmpty()) {
                continue;
            }
            int mins = (int) Math.max(0,
                    Duration.between(s.getStartTime(), s.getEndTime()).toMinutes());

            int index = subjects.indexOf(subject);
            if (index == -1) {
                subjects.add(subject);
                minutesList.add(mins);
            } else {
                minutesList.set(index, minutesList.get(index) + mins);
            }
        }
        if (subjects.isEmpty()) {
            return "No valid subjects found.";
        }
        int maxIndex = 0;
        for (int i = 1; i < subjects.size(); i++) {
            if (minutesList.get(i) > minutesList.get(maxIndex)) {
                maxIndex = i;
            }
        }
        String bestSubject = subjects.get(maxIndex);
        int totalMinutes = minutesList.get(maxIndex);

        return String.format("Most studied subject: %s (%.2f hours)",
                bestSubject, totalMinutes / 60.0);
    }

    // EFFECTS: returns a message about most frequent location
    private String mostFrequentLocation(User u) { 
        ArrayList<StudySession> sessions = (ArrayList<StudySession>) u.getSessions();
        if (sessions.isEmpty()) {
            return "No sessions found.";
        }
        ArrayList<String> locations = new ArrayList<>();
        ArrayList<Integer> counts = new ArrayList<>();

        for (StudySession s : sessions) {
            String location = s.getLocation();
            if (location == null || location.isEmpty()) {
                continue;
            }
            int index = locations.indexOf(location);
            if (index == -1) {
                locations.add(location);
                counts.add(1);
            } else {
                counts.set(index, counts.get(index) + 1);
            }
        }
        if (locations.isEmpty()) {
            return "No valid locations found.";
        }
        int maxIndex = 0;
        for (int i = 1; i < locations.size(); i++) {
            if (counts.get(i) > counts.get(maxIndex)) {
                maxIndex = i;
            }
        }
        String bestLocation = locations.get(maxIndex);
        int count = counts.get(maxIndex);
        return String.format("Most frequent location: %s (%d sessions)", bestLocation, count);
    }

    // SPLASH SCREEN -------------------------------------------------------

    //EFFECTS: displays a splash screen with a logo and a welcome message
    private void showSpashScreen() {
        ImageIcon splash = new ImageIcon("./data/StudyTrackerLogo.png");
        JLabel splashLabel = new JLabel(splash);

        JOptionPane.showMessageDialog(
                null,
                splashLabel,
                "Welcome to your Study Tracker!",
                JOptionPane.PLAIN_MESSAGE);
    }

    // EVENT LOG ------------------------------------------------------------

    private void printEventLog() {
        for (Event e : EventLog.getInstance()) {
            System.out.println(e.toString());
            System.out.println("---------------------------------------------------------------");
        }
    }
}
