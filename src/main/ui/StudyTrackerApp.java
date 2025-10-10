package ui;

import model.StudyTracker;
import model.User;
import model.StudySession;

import java.time.Duration;
import java.time.LocalDateTime;
import java.util.Scanner;

// Study tracker application
public class StudyTrackerApp {
    private StudyTracker tracker;
    private Scanner input;

    // EFFECTS: runs the study tracker application
    public StudyTrackerApp() {
        runApp(); // stub
    }

    // MODIFIES: this
    // EFFECTS: initializes tracker and input, then processes user input until user quits
    private void runApp() {
        // stub
    }

    // MODIFIES: this
    // EFFECTS: initializes tracker and scanner
    private void init() {
        // stub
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
        // stub
    }

    // MODIFIES: this
    // EFFECTS: processes user's command
    private void processCommand(String command) {
        // stub
    }

    // MODIFIES: tracker
    // EFFECTS: prompts for userId + displayName, then adds a new User to tracker
    private void doAddUser() {
        // stub
    }

    // EFFECTS: prints a numbered list of users
    private void doListUsers() {
        // stub
    }

    // MODIFIES: selected user
    // EFFECTS: prompts for userId, subject, location, date, start time, end time;
    // then constructs StudySession and adds to that user's sessions
    private void doAddSession() {
        // stub
    }

    // EFFECTS: prompts for userId; prints all sessions for that user in a readable format
    private void doListSessions() {
        // stub
    }

    // EFFECTS: prompts for userId and prints total hours and average hours per day
    private void doShowStats() {
        // stub
    }

    // EFFECTS: prompts for userId and prints the most studied subject (name + hours)
    private void doMostStudiedSubject() {
        // stub
    }

    // EFFECTS: prompts for userId and prints the most frequent location (label + count)
    private void doMostFrequentLocation() {
        // stub
    }

    // EFFECTS: prints leaderboard across all users sorted by total hours descending
    private void doLeaderboard() {
        // stub
    }

    // EFFECTS: prompts for a userId with the given message; returns the User if found, otherwise
    //          prints "No such user: <id>" and returns null
    private User promptUser(String message) {
        // stub
        return null;
    }

    // EFFECTS: returns average hours per day over the calendar span [minDate..maxDate] of the user's sessions
    private double computeAverageHoursPerDay(User u) {
        // stub
        return 0.0;
    }

    // EFFECTS: returns a 2-element array [subjectName, minutesAsInt] for most studied subject;
    private Object[] mostStudiedSubject(User u) {
        // stub
        return null;
    }

    // EFFECTS: returns a 2-element array [locationLabel, countAsInt] for most frequent location;
    private Object[] mostFrequentLocation(User u) {
        // stub
        return null;
    }

    // EFFECTS: computes total hours across all sessions for the given user
    // NOTE: If your User already has getTotalHours(), you can call that instead.
    private double computeTotalHours(User u) {
        // stub
        return 0.0;
    }

    // EFFECTS: parses "YYYY-MM-DD" and "HH:MM" into a LocalDateTime
    private LocalDateTime parseDateTime(String date, String time) {
        // stub
        return null;
    }

    // EFFECTS: returns a readable string for duration
    private String formatDuration(Duration d) {
        // stub
        return "";
    }

    // EFFECTS: prints one session in a single-line format
    private void printSession(StudySession s, int indexOneBased) {
        // stub
    }
}
