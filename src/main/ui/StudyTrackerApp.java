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
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

// Study tracker application
public class StudyTrackerApp {
    private StudyTracker tracker;
    private Scanner input;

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

            switch (command) {
                case "q" -> keepGoing = false;
                case "au" -> doAddUser();
                case "lsu" -> doListUsers();
                case "as" -> doAddSession();
                case "ls" -> doListSessions();
                case "stats" -> doShowStats();
                case "topsubj" -> doMostStudiedSubject();
                case "toploc" -> doMostFrequentLocation();
                case "lb" -> doLeaderboard();
                default -> System.out.println("Selection not valid!");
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
        var users = tracker.getUsers();
        if (users.isEmpty()) {
            System.out.println("No users in the system.");
            return;
        }
        System.out.println("\nUsers:");
        for (int i = 0; i < users.size(); i++) {
            User u = users.get(i);
            System.out.printf("%2d. %s (@%s) — sessions: %d — totalHours: %.2f\n",
                    i + 1, u.getDisplayName(), u.getUserId(), u.getSessions().size(), u.getTotalHours());
        }
    }

    // MODIFIES: selected user
    // EFFECTS: prompts for userId, subject, location, date, start time, end time;
    // then constructs StudySession and adds to that user's sessions
    private void doAddSession() {
        User u = promptUser("Enter userId to add a session to");
        if (u == null) return;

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

        LocalDate date;
        LocalTime startTime;
        LocalTime endTime;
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
        var sessions = u.getSessions();
        if (sessions.isEmpty()) {
            System.out.println("No sessions for @" + u.getUserId());
            return;
        }

        System.out.println("\nSessions for " + u.getDisplayName() + " (@" + u.getUserId() + "):");
        int i = 1;
        for (StudySession s : sessions) {
            long mins = Duration.between(s.getStartTime(), s.getEndTime()).toMinutes();
            System.out.printf("%2d. %s — %s to %s — %s — %.2f h\n",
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

        double totalHours = u.getTotalHours(); // provided by your model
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

        var res = mostStudiedSubject(u);
        if (res == null) {
            System.out.println("No sessions found.");
        } else {
            System.out.printf("Most studied subject: %s (%.2f hours)\n", res.subject, res.minutes / 60.0);
        }
    }

    // EFFECTS: prompts for userId and prints the most frequent location (label + count)
    private void doMostFrequentLocation() {
        User u = promptUser("Enter userId to compute top location");
        if (u == null) {
            return;
        }

        var res = mostFrequentLocation(u);
        if (res == null) {
            System.out.println("No sessions found.");
        } else {
            System.out.printf("Most frequent location: %s (%d sessions)\n", res.location, res.count);
        }
    }

    // EFFECTS: prints leaderboard across all users sorted by total hours descending
    private void doLeaderboard() {
        var users = new ArrayList<>(tracker.getUsers());
        if (users.isEmpty()) {
            System.out.println("No users.");
            return;
        }
        users.sort(Comparator.comparingDouble(User::getTotalHours).reversed());

        System.out.println("\nLeaderboard (by total hours):");
        int rank = 1;
        for (User u : users) {
            System.out.printf("%2d. %s (@%s) — %.2f h\n",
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
        var sessions = u.getSessions();
        if (sessions.isEmpty()) return 0.0;

        LocalDate minD = null, maxD = null;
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

    // EFFECTS: returns a 2-element array [subjectName, minutesAsInt] for most studied subject;
    private Object[] mostStudiedSubject(User u) {
        Map<String, Integer> minutesBySubject = new HashMap<>();
        for (StudySession s : u.getSessions()) {
            String key = (s.getSubject() == null ? "" : s.getSubject().trim().toLowerCase());
            int mins = (int) Math.max(0, Duration.between(s.getStartTime(), s.getEndTime()).toMinutes());
            minutesBySubject.merge(key, mins, Integer::sum);
        }
        if (minutesBySubject.isEmpty()) {
            return null;
        }

        String best = null;
        int bestMin = -1;
        for (Map.Entry<String, Integer> e : minutesBySubject.entrySet()) {
            if (e.getValue() > bestMin) {
                best = e.getKey();
                bestMin = e.getValue();
            }
        }
        return new Object[] { best, bestMin };
    }

    // EFFECTS: returns a 2-element array [locationLabel, countAsInt] for most frequent location;
    private Object[] mostFrequentLocation(User u) {
        Map<String, Integer> counts = new HashMap<>();
        for (StudySession s : u.getSessions()) {
            String key = (s.getLocation() == null ? "" : s.getLocation().trim().toLowerCase());
            counts.merge(key, 1, Integer::sum);
        }
        if (counts.isEmpty()) {
            return null;
        }
        String best = null;
        int bestCount = -1;
        for (Map.Entry<String, Integer> e : counts.entrySet()) {
            if (e.getValue() > bestCount) {
                best = e.getKey();
                bestCount = e.getValue();
            }
        }
        return new Object[] {best, bestCount};
    }

    // EFFECTS: computes total hours across all sessions for the given user
    // NOTE: If your User already has getTotalHours(), you can call that instead.
    private double computeTotalHours(User u) {
        long totalMin = 0;
        for (StudySession s : u.getSessions()) {
            totalMin += Math.max(0, Duration.between(s.getStartTime(), s.getEndTime()).toMinutes());
        }
        return totalMin / 60.0;
    }

    // EFFECTS: parses "YYYY-MM-DD" and "HH:MM" into a LocalDateTime
    private LocalDateTime parseDateTime(String date, String time) {
        LocalDate d = LocalDate.parse(date);
        LocalTime t = LocalTime.parse(time);
        return LocalDateTime.of(d, t);
    }

    // EFFECTS: returns a readable string for duration
    private String formatDuration(Duration d) {
        return String.format("%.2f h", d.toMinutes() / 60.0);
    }

    // EFFECTS: prints one session in a single-line format
    private void printSession(StudySession s, int indexOneBased) {
        Duration dur = Duration.between(s.getStartTime(), s.getEndTime());
        System.out.printf("%2d. %s — %s to %s — %s — %s%n",
                indexOneBased,
                s.getSubject(),
                s.getStartTime(),
                s.getEndTime().toLocalTime(),
                s.getLocation(),
                formatDuration(dur));
    }
}
