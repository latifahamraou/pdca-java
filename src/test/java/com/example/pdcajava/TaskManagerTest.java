package com.example.pdcajava;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.time.LocalDate;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

class TaskManagerTest {

    private static final LocalDate TODAY = LocalDate.of(2026, 12, 4);
    private TaskManager m;

    @BeforeEach
    void setUp() {
        m = new TaskManager();
    }

    @Test
    void addAndList() {
        m.add(new Task("Rapport", 3, null, "work"));
        assertEquals(1, m.list().size());
    }

    @Test
    void completeExistingTask() {
        m.add(new Task("Rapport", 3, null, "work"));
        assertTrue(m.complete("Rapport"));
    }

    @Test
    void completeUnknownTask() {
        assertFalse(m.complete("Inconnue"));
    }

    // Ce test échoue avant la correction : division par zéro sur liste vide
    @Test
    void completionRateOnEmptyList() {
        assertEquals(0, m.completionRate());
    }

    @Test
    void completionRateHalfDone() {
        m.add(new Task("A", 3, null, "perso"));
        m.add(new Task("B", 3, null, "perso"));
        m.complete("A");
        assertEquals(50, m.completionRate());
    }

    @Test
    void urgencyScoreOfDoneTaskIsZero() {
        Task t = new Task("A", 5, null, "work");
        t.setDone(true);
        assertEquals(0, m.urgencyScore(t, TODAY));
    }

    @ParameterizedTest
    @CsvSource({"5,50", "4,40", "3,30", "2,20", "1,10"})
    void urgencyScoreByPriority(int priority, int expected) {
        Task t = new Task("A", priority, null, "perso");
        assertEquals(expected, m.urgencyScore(t, TODAY));
    }

    // priorité 1 (10 points) + points liés à l'échéance
    @ParameterizedTest
    @CsvSource({"-1,40", "0,30", "2,20", "7,10", "8,0"})
    void urgencyScoreByDueDate(long daysFromToday, int expectedDuePoints) {
        Task t = new Task("A", 1, TODAY.plusDays(daysFromToday), "perso");
        assertEquals(10 + expectedDuePoints, m.urgencyScore(t, TODAY));
    }

    @Test
    void urgencyScoreByCategory() {
        assertEquals(15, m.urgencyScore(new Task("A", 1, null, "work"), TODAY));
        assertEquals(18, m.urgencyScore(new Task("A", 1, null, "health"), TODAY));
        assertEquals(10, m.urgencyScore(new Task("A", 1, null, "perso"), TODAY));
    }

    @Test
    void exportCsv() {
        m.add(new Task("Rapport", 3, null, "work"));
        Task done = new Task("Sport", 2, null, "health");
        done.setDone(true);
        m.add(done);
        assertEquals("Rapport;3;todo\nSport;2;done\n", m.exportCsv());
    }

    @Test
    void exportText() {
        m.add(new Task("Rapport", 3, null, "work"));
        assertEquals("Rapport - 3 - todo\n", m.exportText());
    }
}
