package ui;

import model.StudyTracker;
import model.User;
import model.StudySession;

import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Scanner;

import persistence.JsonReader;
import persistence.JsonWriter;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.file.Paths;

import ca.ubc.cs.ExcludeFromJacocoGeneratedReport;

// Represents a Study tracker application
@ExcludeFromJacocoGeneratedReport
public class StudyTrackerApp {
    private StudyTracker tracker;
    private Scanner input;
    private LocalDate date;
    private LocalTime startTime;
    private LocalTime endTime;
    private static final String JSON_STORE = Paths.get("data", "studytracker.json").toString();
    private JsonWriter jsonWriter;
    private JsonReader jsonReader;

    // EFFECTS: runs the study tracker application
    public StudyTrackerApp() {
        runApp();
    }

    // MODIFIES: this
    // EFFECTS: initializes tracker and input, then processes user input until user quits
    private void runApp() {
        boolean keepGoing = true;
        String command;

        init();

        while (keepGoing) {
            displayMenu();
            command = input.next().trim().toLowerCase();
            if (command.equals("q")) {
                keepGoing = false;
            } else {
                processCommand(command);
            }
        }
        System.out.println("\nGoodbye!");
    }

    // MODIFIES: this
    // EFFECTS: initializes tracker and scanner
    private void init() {
        tracker = new StudyTracker();
        input = new Scanner(System.in);
        input.useDelimiter("\r?\n|\r");
        jsonWriter = new JsonWriter(JSON_STORE);
        jsonReader = new JsonReader(JSON_STORE);
    }

    // EFFECTS: displays menu of options to user
    //  au     -> add user
    //  lsu    -> list users
    //  as     -> add study session
    //  ls     -> list sessions for a user
    //  stats  -> view user stats (avg hours/day, total hours)
    //  topsubj-> most studied subject
    //  toploc -> most frequent location
    //  lb     -> leaderboard
    //  q      -> quit
    private void displayMenu() {
        System.out.println("\nSelect from:");
        System.out.println("\tau  -> add user");
        System.out.println("\tlsu -> list users");
        System.out.println("\tas  -> add study session");
        System.out.println("\tls  -> list sessions for a user");
        System.out.println("\tstats -> view user stats (avg hours/day, total hours)");
        System.out.println("\ttopsubj -> most studied subject for a user");
        System.out.println("\ttoploc  -> most frequent study location for a user");
        System.out.println("\tlb   -> leaderboard (by total hours)");
        System.out.println("\ts    -> save all to file");
        System.out.println("\tl    -> load all from file");
        System.out.println("\tq    -> quit");
        System.out.print("> ");
    }

    // MODIFIES: this
    // EFFECTS: processes user's command
    private void processCommand(String command) {
        if (command.equals("au")) {
            doAddUser();
        } else if (command.equals("lsu")) {
            doListUsers();
        } else if (command.equals("as")) {
            doAddSession();
        } else if (command.equals("ls")) {
            doListSessions();
        } else if (command.equals("stats")) {
            doShowStats();
        } else if (command.equals("topsubj")) {
            doMostStudiedSubject();
        } else if (command.equals("toploc")) {
            doMostFrequentLocation();
        } else if (command.equals("lb")) {
            doLeaderboard();
        } else if (command.equals("s")) {
            saveTracker();
        } else if (command.equals("l")) {
            loadTracker();
        } else {
            System.out.println("Selection not valid! Try again.");
        }
    }

    // MODIFIES: tracker
    // EFFECTS: prompts for userId + displayName, then adds a new User to tracker
    private void doAddUser() {
        System.out.print("Enter userId: ");
        String userId = input.next().trim();
        if (userId.isEmpty()) {
            System.out.println("userId cannot be empty.");
            return;
        }
        if (tracker.findUser(userId) != null) {
            System.out.println("User already exists: " + userId);
            return;
        }

        System.out.print("Enter display name: ");
        String displayName = input.next().trim();
        if (displayName.isEmpty()) {
            System.out.println("Display name cannot be empty.");
            return;
        }

        User u = new User(userId, displayName, new ArrayList<>());
        tracker.addUser(u);
        System.out.println("Added user: " + displayName + " (@" + userId + ")");
    }

    // EFFECTS: prints a numbered list of users
    private void doListUsers() {
        ArrayList<User> users = (ArrayList<User>) tracker.getUsers();

        if (users.isEmpty()) {
            System.out.println("No users in the system.");
            return;
        }
        
        System.out.println("\nUsers:");
        for (int i = 0; i < users.size(); i++) {
            User u = users.get(i);
            System.out.printf("%2d. %s (@%s) - sessions: %d - totalHours: %.2f\n",
                    i + 1, u.getDisplayName(), u.getUserId(), u.getSessions().size(), u.getTotalHours());
        }
    }

    // MODIFIES: selected user
    // EFFECTS: prompts for userId, subject, location, date, start time, end time;
    // then constructs StudySession and adds to that user's sessions
    private void doAddSession() {
        User u = promptUser("Enter userId to add a session to");
        if (u == null) {
            return;
        }
        System.out.print("Subject (e.g., Math 200): ");
        String subject = input.next().trim();
        System.out.print("Location (e.g., UBC Library): ");
        String location = input.next().trim();
        System.out.print("Date (YYYY-MM-DD): ");
        String dateStr = input.next().trim();
        System.out.print("Start time (HH:MM, 24h): ");
        String startStr = input.next().trim();
        System.out.print("End time (HH:MM, 24h): ");
        String endStr = input.next().trim();

        try {
            date = LocalDate.parse(dateStr);
            startTime = LocalTime.parse(startStr);
            endTime = LocalTime.parse(endStr);
        } catch (Exception e) {
            System.out.println("Invalid date/time format.");
            return;
        }

        LocalDateTime start = LocalDateTime.of(date, startTime);
        LocalDateTime end = LocalDateTime.of(date, endTime);

        if (!end.isAfter(start)) {
            System.out.println("End must be after start.");
            return;
        }

        StudySession s = new StudySession(subject, start, end, location);
        u.addSession(s);

        long mins = Duration.between(start, end).toMinutes();
        System.out.printf("Added session: %s @ %s for %.2f hours\n", subject, location, mins / 60.0);
        System.out.printf("New total hours for %s: %.2f\n", u.getDisplayName(), u.getTotalHours());
    }

    // EFFECTS: prompts for userId; prints all sessions for that user in a readable format
    private void doListSessions() {
        User u = promptUser("Enter userId to list sessions");
        if (u == null) {
            return;
        }
        ArrayList<StudySession> sessions = (ArrayList<StudySession>) u.getSessions();
        if (sessions.isEmpty()) {
            System.out.println("No sessions for @" + u.getUserId());
            return;
        }

        System.out.println("\nSessions for " + u.getDisplayName() + " (@" + u.getUserId() + "):");
        int i = 1;
        for (StudySession s : sessions) {
            long mins = Duration.between(s.getStartTime(), s.getEndTime()).toMinutes();
            System.out.printf("%2d. %s - %s to %s - %s - %.2f h\n",
                    i++,
                    s.getSubject(),
                    s.getStartTime(),
                    s.getEndTime().toLocalTime(),
                    s.getLocation(),
                    mins / 60.0);
        }
    }

    // EFFECTS: prompts for userId and prints total hours and average hours per day
    private void doShowStats() {
        User u = promptUser("Enter userId to view stats");
        if (u == null) {
            return;
        }

        double totalHours = u.getTotalHours();
        double avgPerDay = computeAverageHoursPerDay(u);

        System.out.printf("Stats for %s (@" + u.getUserId() + ")\n", u.getDisplayName());
        System.out.printf("  Total hours: %.2f\n", totalHours);
        System.out.printf("  Average hours per day: %.2f\n", avgPerDay);
    }

    // EFFECTS: prompts for userId and prints the most studied subject (name + hours)
    private void doMostStudiedSubject() {
        User u = promptUser("Enter userId to compute most studied subject");
        if (u == null) {
            return;
        }
        System.out.println(mostStudiedSubject(u));
    }

    // EFFECTS: prompts for userId and prints the most frequent location (label + count)
    private void doMostFrequentLocation() {
        User u = promptUser("Enter userId to compute top location");
        if (u == null) {
            return;
        }
        System.out.println(mostFrequentLocation(u));
    }

    // EFFECTS: prints leaderboard across all users sorted by total hours descending
    private void doLeaderboard() {
        ArrayList<User> users = new ArrayList<>(tracker.getUsers());
        if (users.isEmpty()) {
            System.out.println("No users.");
            return;
        }
        users.sort(Comparator.comparingDouble(User::getTotalHours).reversed());

        System.out.println("\nLeaderboard (by total hours):");
        int rank = 1;
        for (User u : users) {
            System.out.printf("%2d. %s (@%s) - %.2f h\n",
                    rank++, u.getDisplayName(), u.getUserId(), u.getTotalHours());
        }
    }

    // EFFECTS: prompts for a userId with the given message; returns the User if found, otherwise
    //          prints "No such user: <id>" and returns null
    private User promptUser(String prompt) {
        System.out.print(prompt + ": ");
        String userId = input.next().trim().toLowerCase();
        User u = tracker.findUser(userId);
        if (u == null) {
            System.out.println("No such user: " + userId);
        }
        return u;
    }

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
            int mins = (int) Math.max(0, Duration.between(s.getStartTime(), s.getEndTime()).toMinutes());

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

        return String.format("Most studied subject: %s (%.2f hours)", bestSubject, totalMinutes / 60.0);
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

    // EFFECTS: saves the tracker to file
    private void saveTracker() {
        try {
            jsonWriter.open();
            jsonWriter.write(tracker);
            jsonWriter.close();
            System.out.println("Saved " + tracker.getUsers().size() + " users to " + JSON_STORE);
        } catch (FileNotFoundException e) {
            System.out.println("Unable to write to file: " + JSON_STORE);
        }
    }

    // EFFECTS: loads the tracker from file
    private void loadTracker() {
        try {
            tracker = jsonReader.read();
            System.out.println("Loaded " + tracker.getUsers().size() + " users from " + JSON_STORE);
        } catch (IOException e) {
            System.out.println("Unable to read from file: " + JSON_STORE);
        }
    }
}
