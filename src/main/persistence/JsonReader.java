package persistence;

import model.StudySession;
import model.StudyTracker;
import model.User;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.stream.Stream;

import org.json.*;

// Referenced from the demo given in phase 2
// https://github.students.cs.ubc.ca/CPSC210/JsonSerializationDemo.git

// Represents a reader that reads studysession from JSON data stored in file
public class JsonReader {
    
    private String source;

    // EFFECTS: constructs reader to read from source file
    public JsonReader(String source) {
        this.source = source;
    }

    // EFFECTS: reads workroom from file and returns it;
    // throws IOException if an error occurs reading data from file
    public StudyTracker read() throws IOException {
        String jsonData = readFile(source);
        JSONObject jsonObject = new JSONObject(jsonData);
        return parseStudyTracker(jsonObject);
    }

    // EFFECTS: reads source file as string and returns it
    private String readFile(String source) throws IOException {
        StringBuilder contentBuilder = new StringBuilder();

        try (Stream<String> stream = Files.lines(Paths.get(source), StandardCharsets.UTF_8)) {
            stream.forEach(s -> contentBuilder.append(s));
        }

        return contentBuilder.toString();
    }

    // EFFECTS: parses study tracker from JSON object and returns it
    private StudyTracker parseStudyTracker(JSONObject jsonObject) {
        StudyTracker tracker = new StudyTracker();
        addUsers(tracker, jsonObject);
        return tracker;
    }

    // MODIFIES: tracker
    // EFFECTS: parses users from JSON object and adds them to study tracker
    private void addUsers(StudyTracker tracker, JSONObject jsonObject) {
        JSONArray jsonArray = jsonObject.getJSONArray("users");
        for (Object json : jsonArray) {
            JSONObject nextUser = (JSONObject) json;
            addUser(tracker, nextUser);
        }
    }

    // MODIFIES: tracker
    // EFFECTS: parses user from JSON object and adds it to study tracker
    private void addUser(StudyTracker tracker, JSONObject jsonObject) {
        String userId = jsonObject.getString("userId");
        String displayName = jsonObject.getString("displayName");
        User user = new User(userId, displayName, new ArrayList<>());
        addSessions(user, jsonObject);
        tracker.addUser(user);
    }

    // MODIFIES: user
    // EFFECTS: parses sessions from JSON object and adds them to user
    private void addSessions(User user, JSONObject jsonObject) {
        JSONArray jsonArray = jsonObject.getJSONArray("sessions");
        for (Object json : jsonArray) {
            JSONObject nextSession = (JSONObject) json;
            addSession(user, nextSession);
        }
    }

    // MODIFIES: user
    // EFFECTS: parses session from JSON object and adds it to user
    private void addSession(User user, JSONObject jsonObject) {
        String subject = jsonObject.getString("subject");
        String location = jsonObject.getString("location");
        LocalDateTime startTime = LocalDateTime.parse(jsonObject.getString("startTime"));
        LocalDateTime endTime   = LocalDateTime.parse(jsonObject.getString("endTime"));
        StudySession session = new StudySession(subject, startTime, endTime, location);
        user.addSession(session);
    }
}
