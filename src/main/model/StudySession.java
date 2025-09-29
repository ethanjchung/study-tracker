package model;

import java.time.LocalDateTime;

public class StudySession {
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
        //stub
        return null; 
    }

    //EFFECTS: returns the study session's duration (in minutes)
    public int getDuration() {
        //stub
        return -1;
    }

    //EFFECTS: returns the study session's start time
    public LocalDateTime getStartTime() {
        //stub
        return null;
    }

    //EFFECTS: returns the study session's end time
    public LocalDateTime getEndTime() {
        //stub
        return null;
    }

    //EFFECTS: returns the study session's location
    public String getLocation() {
        //stub
        return null;
    }
}
