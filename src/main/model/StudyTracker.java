package model;

import java.util.ArrayList;
import java.util.List;

public class StudyTracker {
    private List<User> users;   
    
    public StudyTracker() {
        users = new ArrayList<>();
    }

    //MODIFIES: this
    //EFFECTS: adds user to the system
    public void addUser(User user) {
        //stub
    }

    //returns user with given User ID, null if not found
    public User findUber(String userId) {
        //stub
        return null;
    }

    //EFFECTS: returns all users in the system
    public List<User> getUsers() {
        return null;
    }
}
