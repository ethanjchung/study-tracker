package persistence;

import model.User;
import model.StudySession;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.List;

import ca.ubc.cs.ExcludeFromJacocoGeneratedReport;

@ExcludeFromJacocoGeneratedReport

public class JsonTest {
    protected void checkUser(String userId, String displayName, List<StudySession> sessions, User user) {
        assertEquals(userId, user.getUserId());
        assertEquals(displayName, user.getDisplayName());
        assertEquals(sessions, user.getSessions());
        assertEquals("User ID: " + userId + ", Name: " + displayName
                + ", Total Hours: " + String.format("%.2f", user.getTotalHours()),  user.toString());
    }
}
