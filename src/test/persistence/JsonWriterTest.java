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
public class JsonWriterTest extends JsonTest {

    @Test
    void testWriterInvalidFile() {
        try {
            JsonWriter writer = new JsonWriter("./data/my\0illegal:fileName.json");
            writer.open();
            fail("IOException was expected");
        } catch (IOException e) {
            //pass
        }
    }

    @Test 
    void testWriterNoUsers() {
        try {
            StudyTracker st = new StudyTracker();
            JsonWriter writer = new JsonWriter("./data/testWriterNoUsers.json");
            writer.open();
            writer.write(st);
            writer.close();

            JsonReader reader = new JsonReader("./data/testWriterNoUsers.json");
            st = reader.read();
            ArrayList<User> expected = new ArrayList<User>();
            assertEquals(expected, st.getUsers());
        } catch (IOException e) {
            fail("Exception should not have been thrown");
        }
    }

    @Test
    void testWriterGeneralUsers() {
        try {
            StudyTracker st = new StudyTracker();
            JsonWriter writer = new JsonWriter("./data/testWriterGeneralUsers.json");
            
            User user1 = new User("ethanchung", "Ethan", new ArrayList<StudySession>());
            User user2 = new User("yehnapark", "Yehna", new ArrayList<StudySession>());
            StudySession session1 = new StudySession("CPSC 210", LocalDateTime.of(2025, 10, 23, 15, 0), 
                    LocalDateTime.of(2025, 10, 23, 18, 0), "IKB Library");
            StudySession session2 = new StudySession("JAPN 100", LocalDateTime.of(2025, 10, 23, 16, 0), 
                    LocalDateTime.of(2025, 10, 23, 19, 0), "Walter Gage");

            user1.addSession(session1);
            user2.addSession(session2);

            st.addUser(user1);
            st.addUser(user2);
            
            writer.open();
            writer.write(st);
            writer.close();

            JsonReader reader = new JsonReader("./data/testWriterGeneralUsers.json");
            st = reader.read();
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
