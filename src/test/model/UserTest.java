package model;

import static org.junit.Assert.assertNull;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.time.LocalDateTime;
import java.util.ArrayList;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import ca.ubc.cs.ExcludeFromJacocoGeneratedReport;

@ExcludeFromJacocoGeneratedReport
public class UserTest {
    private User user1;
    private User user2;
    private StudySession session1;
    private StudySession session2;

    @BeforeEach
    void runBefore() {
        user1 = new User("ethanchung", "Ethan", new ArrayList<StudySession>());
        user2 = new User("jadenchung", "Jaden", new ArrayList<StudySession>());
        session1 = new StudySession("CPSC 210", LocalDateTime.of(2025, 9, 30, 10, 0), 
        LocalDateTime.of(2025, 9, 30, 12, 0), "Irving K. Barber Library");
        session2 = new StudySession("CPSC 210", LocalDateTime.of(2025, 10, 1, 12, 0), 
        LocalDateTime.of(2025, 10, 1, 15, 0), "Irving K. Barber Library");
        
    }

    @Test
    void testConstructor() {
        assertEquals("ethanchung", user1.getUserId());
        assertEquals("Ethan", user1.getDisplayName());
        assertEquals(new ArrayList<StudySession>(), user1.getSessions());
    }

    @Test
    void testAddSession() {
        user1.addSession(session1);
        assertEquals(1, user1.getSessions().size());
        assertTrue(user1.getSessions().contains(session1));
    }

    @Test 
    void testAddMultipleSessions() {
        user1.addSession(session1);
        user1.addSession(session2);
        
        assertEquals(2, user1.getSessions().size());
        assertEquals(session1, user1.getSessions().get(0));
        assertEquals(session2, user1.getSessions().get(1));
    }

    @Test
    void testGetTotalHours() {
        user1.addSession(session1);
        user1.addSession(session1);
        user1.addSession(session2);

        assertEquals(7.0, user1.getTotalHours());



    }

    @Test
    void testGetLongestSession() {

        assertNull(user1.getLongestSession());
        user1.addSession(session1);
        user1.addSession(session2);
        
        assertEquals(session2, user1.getLongestSession());
    }

    @Test
    void testRemoveSession() {
        user1.addSession(session1);
        user1.addSession(session2);
        assertEquals(2, user1.getSessions().size());
        user1.removeSession(session1);
        assertEquals(1, user1.getSessions().size());
        assertEquals(session2, user1.getSessions().get(0));
        user1.removeSession(session2);
        assertEquals(0, user1.getSessions().size());
        assertTrue(user1.getSessions().isEmpty());
    }


    @Test
    void testGetAverageDuration() {
        assertEquals(0, user1.getAverageDuration());

        user1.addSession(session1);
        user1.addSession(session2);
        assertEquals(2.5, user1.getAverageDuration(), 0.001);
    }

    @Test
    void testToString() {
        String expected = "User ID: ethanchung, Name: Ethan, Total Hours: 0.00";
        assertEquals(expected, user1.toString());

        user1.addSession(session1);

        String expected2 = "User ID: ethanchung, Name: Ethan, Total Hours: 2.00";
        assertEquals(expected2, user1.toString());
    }
}
