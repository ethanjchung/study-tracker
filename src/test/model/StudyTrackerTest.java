package model;

import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayList;

import org.junit.jupiter.api.Test;

import ca.ubc.cs.ExcludeFromJacocoGeneratedReport;

import org.junit.jupiter.api.BeforeEach;

@ExcludeFromJacocoGeneratedReport
public class StudyTrackerTest {
    private User user1;
    private User user2;
    private StudyTracker users;

    @BeforeEach
    void runBefore() {
        user1 = new User("ethanchung", "Ethan", new ArrayList<StudySession>());
        user2 = new User("jadenchung", "Jaden", new ArrayList<StudySession>());
        users = new StudyTracker();
    }

    @Test
    void testAddUser() {
        users.addUser(user1);
        assertEquals(1, users.getUsers().size());
        assertEquals(user1, users.getUsers().get(0));
        users.addUser(user2);
        assertEquals(user2, users.getUsers().get(1));
    }

    @Test
    void testFindUser() {
        assertNull(users.findUser("ethanchung"));

        users.addUser(user1);
        assertEquals(user1, users.findUser("ethanchung"));

        users.addUser(user2);
        assertEquals(user2, users.findUser("jadenchung"));
        assertNull(users.findUser("does-not-exist"));
    }

    @Test
    void testGetUsers() {
        assertTrue(users.getUsers().isEmpty());

        users.addUser(user1);
        users.addUser(user2);

        assertEquals(2, users.getUsers().size());
        assertEquals(user1, users.getUsers().get(0));
        assertEquals(user2, users.getUsers().get(1));
    }
}

