package me.pixelbetyarok.core;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class GameSpeedTest {

    @Test
    public void testPauseModifiers() {
        assertEquals(0.0, GameSpeed.PAUSE.getModifier(), "PAUSE modifier should be 0.0");
    }

    @Test
    public void testHourModifiers() {
        assertEquals(1.0, GameSpeed.HOUR.getModifier(), "HOUR modifier should be 1.0");
    }

    @Test
    public void testDayModifiers() {
        assertEquals(3.0, GameSpeed.DAY.getModifier(), "DAY modifier should be 3.0");

    }

    @Test
    public void testWeekModifiers() {
        assertEquals(10.0, GameSpeed.WEEK.getModifier(), "WEEK modifier should be 10.0");
    }

    @Test
    public void testAllValuesPresent() {
        GameSpeed[] values = GameSpeed.values();
        assertArrayEquals(
                new GameSpeed[]{GameSpeed.PAUSE, GameSpeed.HOUR, GameSpeed.DAY, GameSpeed.WEEK},
                values,
                "GameSpeed enum should contain PAUSE, HOUR, DAY, and WEEK"
        );
    }
}