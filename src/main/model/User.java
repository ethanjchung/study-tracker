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
}
