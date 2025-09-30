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
        //stub
    }

    //EFFECTS: returns the user's ID
    public String getUserId() {
        //stub
        return null;
    }

    //EFFECTS: returns the user's display name
    public String getDisplayName() {
        //stub
        return null;
    }

    //EFFECTS: returns all the user's sessions
    public List<StudySession> getSessions() {
        //stub
        return null;
    }
}
