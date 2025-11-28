package model;

import java.util.List;

import org.json.JSONArray;
import org.json.JSONObject;

import persistence.Writable;

// Represents a user with a userID, display name, and a list of study sessions
public class User implements Writable {
    private String userId;
    private String displayName;
    private List<StudySession> sessions;

    public User(String userId, String displayName, List<StudySession> sessions) {
        this.userId = userId;
        this.displayName = displayName;
        this.sessions = sessions;
    }


    //MODIFIES: this
    //EFFECTS: adds study session to this user's history
    public void addSession(StudySession s) {
        sessions.add(s);
        String msg = "Added new study session for " + displayName
                + " (@" + userId + ") at " + s.getLocation();
                
        EventLog.getInstance().logEvent(new Event(msg)); // msg to pass checkstyle
    }

    //EFFECTS: returns the user's ID
    public String getUserId() {
        return userId;
    }

    //EFFECTS: returns the user's display name
    public String getDisplayName() {
        return displayName;
    }

    //EFFECTS: returns all the user's sessions
    public List<StudySession> getSessions() {
        return sessions;
    }

    //EFFECTS: returns total hours studied across all study sessions
    public double getTotalHours() {
        double total = 0;
        for (StudySession s : sessions) {
            total += s.getDuration() / 60.0;
        }
        return total;
    }

    //EFFECTS: returns the longest study session for this user, null if there are no sessions
    public StudySession getLongestSession() {
        if (sessions.isEmpty()) {
            return null;
        }
        StudySession longest = sessions.get(0);
        for (StudySession s : sessions) {
            if (s.getDuration() > longest.getDuration()) {
                longest = s;
            }
        }
        return longest;
    }

    //MODIFIES: this
    //EFFECTS: removes given study session from user's history
    public void removeSession(StudySession s) {
        sessions.remove(s);
    }

    //EFFECTS: gets average duration of all the user's study sessions in hours, returns 0 if there are 0 sessions.
    public double getAverageDuration() {
        if (sessions.isEmpty()) {
            return 0;
        }
        double total = 0;
        for (StudySession s : sessions) {
            total += s.getDuration();
        }
        return (total / sessions.size()) / 60;
    }

    @Override
    public String toString() {
        return "User ID: " + userId + ", Name: " + displayName
            + ", Total Hours: " + String.format("%.2f", getTotalHours());
    }

    public JSONObject toJson() {
        JSONObject json = new JSONObject();
        json.put("userId", userId);
        json.put("displayName", displayName);
        json.put("sessions", sessionsToJson());
        return json;
    }

    // EFFECTS: returns sessions in this user as a JSON array
    private JSONArray sessionsToJson() {
        JSONArray jsonArray = new JSONArray();
        for (StudySession s : sessions) {
            jsonArray.put(s.toJson());
        }
        return jsonArray;
    }
}
