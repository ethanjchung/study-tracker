package model;

import java.util.ArrayList;
import java.util.List;

import org.json.JSONArray;
import org.json.JSONObject;

import persistence.Writable;

// Represents a study tracker that has a list of all users
public class StudyTracker implements Writable {

    private List<User> users;
    
    public StudyTracker() {
        users = new ArrayList<>();
    }

    //MODIFIES: this
    //EFFECTS: adds user to the system
    public void addUser(User user) {
        users.add(user);
        EventLog.getInstance().logEvent(
            new Event("Added user: " + user.getDisplayName() + " @" + user.getUserId()));
    }

    //returns user with given User ID, null if not found
    public User findUser(String userId) {
        for (User u : users) {
            if (u.getUserId().equals(userId)) {
                return u;
            }
        }
        return null;
    }

    //EFFECTS: returns all users in the system
    public List<User> getUsers() {
        return users;
    }

    public JSONObject toJson() {
        JSONObject json = new JSONObject();
        json.put("users", usersToJson());
        return json;
    }

    private JSONArray usersToJson() {
        JSONArray jsonArray = new JSONArray();
        for (User u : users) {
            jsonArray.put(u.toJson());
        }
        return jsonArray;
    }
}


