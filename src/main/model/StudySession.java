package model;

import java.time.Duration;
import java.time.LocalDateTime;

import org.json.JSONObject;

import persistence.Writable;

// Represents a study session with a subject, start time, end time, and location
public class StudySession implements Writable {
    private String subject;
    private LocalDateTime startTime;
    private LocalDateTime endTime;
    private String location;

    public StudySession(String subject, LocalDateTime startTime, LocalDateTime endTime, String location) {
        this.subject = subject;
        this.endTime = endTime;
        this.startTime = startTime;
        this.location = location;
    }

    //EFFECTS: returns the study session's subject
    public String getSubject() {
        return this.subject;
    }

    //EFFECTS: returns the study session's duration (in minutes)
    public int getDuration() {
        return (int) Duration.between(startTime, endTime).toMinutes();
    }
    
    //EFFECTS: returns the study session's start time
    public LocalDateTime getStartTime() {
        return this.startTime;
    }

    //EFFECTS: returns the study session's end time
    public LocalDateTime getEndTime() {
        return this.endTime;
    }

    //EFFECTS: returns the study session's location
    public String getLocation() {
        return this.location;
    }

    public JSONObject toJson() {
        JSONObject json = new JSONObject();
        json.put("subject", subject);
        json.put("startTime", startTime);
        json.put("endTime", endTime);
        json.put("location", location);
        return json;
    }

}
