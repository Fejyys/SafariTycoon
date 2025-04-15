package me.pixelbetyarok.util;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class DecisionTest {

    @Test
    void testPriorityValues() {
        assertEquals(1, Decision.FLEE.getPriority(), "FLEE priority should be 1");
        assertEquals(2, Decision.HUNT.getPriority(), "HUNT priority should be 2");
        assertEquals(2, Decision.HUNGER.getPriority(), "HUNGER priority should be 2");
        assertEquals(2, Decision.THIRST.getPriority(), "THIRST priority should be 2");
        assertEquals(3, Decision.REST.getPriority(), "REST priority should be 3");
        assertEquals(4, Decision.WANDER.getPriority(), "WANDER priority should be 4");
    }

    @Test
    void testAllEnumValuesPresent() {
        Decision[] expected = {
                Decision.FLEE, Decision.HUNT, Decision.HUNGER,
                Decision.THIRST, Decision.REST, Decision.WANDER
        };
        assertArrayEquals(expected, Decision.values(), "Decision enum should have all expected values");
    }
}
