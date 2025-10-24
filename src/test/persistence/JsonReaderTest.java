package persistence;

import org.junit.jupiter.api.Test;

import ca.ubc.cs.ExcludeFromJacocoGeneratedReport;
import model.StudySession;
import model.StudyTracker;
import model.User;

import java.io.IOException;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@ExcludeFromJacocoGeneratedReport
public class JsonReaderTest extends JsonTest {

    @Test
    void testReaderNonExistentFile() {
        JsonReader reader = new JsonReader("./data/noSuchFile.json");
        try {
            StudyTracker st = reader.read();
            fail("IOException expected");
        } catch (IOException e) {
            //pass
        }
    }

    @Test
    void testReaderNoUsers() {
        JsonReader reader = new JsonReader("./data/testReaderNoUsers.json");
        try {
            StudyTracker st = reader.read();
            ArrayList<User> expected = new ArrayList<User>();
            assertEquals(expected, st.getUsers());
        } catch (IOException e) {
            fail("Couldn't read from file");
        }
    }

    @Test
    void testReaderGeneralUsers() {
        JsonReader reader = new JsonReader("./data/testReaderGeneralUsers.json");
        try {
            StudyTracker st = reader.read();
            List<User> users = st.getUsers();
            assertEquals(2, users.size());

            User u1 = users.get(0);
            assertEquals("ethanchung", u1.getUserId());
            assertEquals("Ethan", u1.getDisplayName());
            List<model.StudySession> s1 = u1.getSessions();
            assertEquals(1, s1.size());
            StudySession ss1 = s1.get(0);
            assertEquals("CPSC 210", ss1.getSubject());
            assertEquals(LocalDateTime.parse("2025-10-23T15:00"), ss1.getStartTime());
            assertEquals(LocalDateTime.parse("2025-10-23T18:00"), ss1.getEndTime());
            assertEquals("IKB Library", ss1.getLocation());

            User u2 = users.get(1);
            assertEquals("yehnapark", u2.getUserId());
            assertEquals("Yehna", u2.getDisplayName());
            List<model.StudySession> s2 = u2.getSessions();
            assertEquals(1, s2.size());
            StudySession ss2 = s2.get(0);
            assertEquals("JAPN 100", ss2.getSubject());
            assertEquals(LocalDateTime.parse("2025-10-23T16:00"), ss2.getStartTime());
            assertEquals(LocalDateTime.parse("2025-10-23T19:00"), ss2.getEndTime());
            assertEquals("Walter Gage", ss2.getLocation());

        } catch (IOException e) {
            fail("Couldn't read from file");
        }
    }
}
