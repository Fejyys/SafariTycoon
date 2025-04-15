package me.pixelbetyarok.core;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class DifficultyTest {

    @Test
    public void testEasyModifier() {
        assertEquals(1.0, Difficulty.EASY.getModifier(), "EASY modifier should be 1.0");
    }

    @Test
    public void testMediumModifier() {
        assertEquals(1.5, Difficulty.MEDIUM.getModifier(), "MEDIUM modifier should be 1.5");
    }

    @Test
    public void testHardModifier() {
        assertEquals(2.0, Difficulty.HARD.getModifier(), "HARD modifier should be 2.0");
    }

    @Test
    public void testAllValuesPresent() {
        Difficulty[] values = Difficulty.values();
        assertArrayEquals(
                new Difficulty[]{Difficulty.EASY, Difficulty.MEDIUM, Difficulty.HARD},
                values,
                "Difficulty enum should contain EASY, MEDIUM, and HARD"
        );
    }
}