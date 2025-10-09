package model;

import java.util.List;

public class User {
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
       return 0.0;
       //stub
    }

    //EFFECTS: returns the longest study session for this user, null if there are no sessions
    public StudySession getLongestSession() {
       return null;
       //stub
    }

    //MODIFIES: this
    //EFFECTS: removes given study session from user's history
    public void removeSession(StudySession s) {
        //stub
    }

    //EFFECTS: gets average duration of all the user's study sessions, returns 0 if there are 0 sessions.
    public double getAverageDuration() {
       return 0.0;
       //stub
    }

    @Override
    public String toString() {
        return "";
        //stub
    }

}
