package model;

import static org.junit.Assert.assertEquals;

import java.time.LocalDateTime;
    
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import ca.ubc.cs.ExcludeFromJacocoGeneratedReport;

@ExcludeFromJacocoGeneratedReport
public class StudySessionTest {
    private StudySession session1;

    @BeforeEach
    void runBefore() {
        session1 = new StudySession("CPSC 210", LocalDateTime.of(2025, 9, 30, 10, 0), 
        LocalDateTime.of(2025, 9, 30, 12, 0), "Irving K. Barber Library");
    }

    @Test
    void testConstructor() {
        assertEquals("CPSC 210", session1.getSubject());
        assertEquals(LocalDateTime.of(2025, 9, 30, 10, 0), session1.getStartTime());
        assertEquals(LocalDateTime.of(2025, 9, 30, 12, 0), session1.getEndTime());
        assertEquals("Irving K. Barber Library", session1.getLocation());
    }

    @Test
    void testGetDuration() {
        assertEquals(120, session1.getDuration());
    }
}
