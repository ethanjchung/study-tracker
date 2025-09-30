package model;

import static org.junit.Assert.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.time.LocalDateTime;
import java.util.ArrayList;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class UserTest {
    private User user1;
    private StudySession session1;
    private StudySession session2;

    @BeforeEach
    void runBefore() {
        user1 = new User("ethanchung", "Ethan", new ArrayList<StudySession>());
        session1 = new StudySession("CPSC 210", LocalDateTime.of(2025, 9, 30, 10, 0), 
        LocalDateTime.of(2025, 9, 30, 12, 0), "Irving K. Barber Library");
        session2 = new StudySession("CPSC 210", LocalDateTime.of(2025, 9, 31, 12, 0), 
        LocalDateTime.of(2025, 9, 31, 14, 0), "Irving K. Barber Library");
        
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
}
