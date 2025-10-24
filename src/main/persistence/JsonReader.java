package persistence;

import model.StudyTracker;
import model.User;

import java.io.IOException;

import org.json.*;

// Referenced from the demo given in phase 2
// https://github.students.cs.ubc.ca/CPSC210/JsonSerializationDemo.git

// Represents a reader that reads studysession from JSON data stored in file
public class JsonReader {

    // EFFECTS: constructs reader to read from source file
    public JsonReader(String source) {
        //stub
    }

    // EFFECTS: reads workroom from file and returns it;
    // throws IOException if an error occurs reading data from file
    public StudyTracker read() throws IOException {
        return null;
    }

    // EFFECTS: reads source file as string and returns it
    private String readFile(String source) throws IOException {
        return null;
    }

    // EFFECTS: parses study tracker from JSON object and returns it
    private StudyTracker parseStudyTracker(JSONObject jsonObject) {
        return null;
    }

    // MODIFIES: tracker
    // EFFECTS: parses users from JSON object and adds them to study tracker
    private void addUsers(StudyTracker tracker, JSONObject jsonObject) {
        //stub
    }

    // MODIFIES: tracker
    // EFFECTS: parses user from JSON object and adds it to study tracker
    private void addUser(StudyTracker tracker, JSONObject jsonObject) {
        //stub
    }

    // MODIFIES: user
    // EFFECTS: parses sessions from JSON object and adds them to user
    private void addSessions(User user, JSONObject jsonObject) {
        //stub
    }

    // MODIFIES: user
    // EFFECTS: parses session from JSON object and adds it to user
    private void addSession(User user, JSONObject jsonObject) {
        //stub
    }
}
